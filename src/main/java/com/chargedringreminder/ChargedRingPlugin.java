package com.chargedringreminder;

import com.chargedringreminder.overlays.ChargedRingOverlay;
import com.google.inject.Provides;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import javax.inject.Inject;
import lombok.extern.slf4j.Slf4j;
import net.runelite.api.Client;
import net.runelite.api.InventoryID;
import net.runelite.api.ItemContainer;
import net.runelite.api.events.GameTick;
import net.runelite.client.config.ConfigManager;
import net.runelite.client.eventbus.Subscribe;
import net.runelite.client.events.ConfigChanged;
import net.runelite.client.plugins.Plugin;
import net.runelite.client.plugins.PluginDescriptor;
import net.runelite.client.ui.overlay.OverlayManager;

@Slf4j
@PluginDescriptor(name = "Charged Ring Reminder")
public class ChargedRingPlugin extends Plugin {

  private static final int EFARITAYS_AID = 21140;
  private static final int RING_OF_RECOIL = 2550;
  private static final int RING_OF_FORGING = 2568;

  @Inject private Client client;

  @Inject private ChargedRingConfig config;

  @Inject private ChargedRingOverlay chargedRingOverlay;

  @Inject private OverlayManager overlayManager;

  private Set<Integer> watchedItemIds = Collections.emptySet();

  /** Read by the overlay on the client thread, written on the game tick. */
  private volatile List<Integer> missingItemIds = Collections.emptyList();

  @Override
  protected void startUp() {
    log.info("Charged Ring Reminder started!");
    updateWatchedItemIds();
    overlayManager.add(chargedRingOverlay);
  }

  @Override
  protected void shutDown() {
    log.info("Charged Ring Reminder stopped!");
    overlayManager.remove(chargedRingOverlay);
    missingItemIds = Collections.emptyList();
  }

  @Subscribe
  public void onConfigChanged(ConfigChanged event) {
    if (ChargedRingConfig.GROUP.equals(event.getGroup())) {
      updateWatchedItemIds();
    }
  }

  @Subscribe
  public void onGameTick(GameTick event) {
    if (watchedItemIds.isEmpty()) {
      return;
    }

    final ItemContainer equipment = client.getItemContainer(InventoryID.EQUIPMENT);
    if (equipment == null) {
      // No equipment container yet (e.g. on the login screen); keep the last known state
      // rather than claiming everything is missing.
      return;
    }

    final List<Integer> missing = new ArrayList<>(watchedItemIds.size());
    for (int itemId : watchedItemIds) {
      if (!equipment.contains(itemId)) {
        missing.add(itemId);
      }
    }
    this.missingItemIds = missing;
  }

  /** Watched item IDs that are not currently equipped, in the order they were configured. */
  public List<Integer> getMissingItemIds() {
    return missingItemIds;
  }

  /**
   * Only rings the user has explicitly enabled are watched, so someone who only cares about a ring
   * of recoil is never told about the others.
   */
  private void updateWatchedItemIds() {
    final Set<Integer> itemIds = new LinkedHashSet<>();

    if (config.efaritaysAid()) {
      itemIds.add(EFARITAYS_AID);
    }
    if (config.ringOfRecoil()) {
      itemIds.add(RING_OF_RECOIL);
    }
    if (config.ringOfForging()) {
      itemIds.add(RING_OF_FORGING);
    }

    for (String token : config.additionalItemIds().split(",")) {
      final String trimmed = token.trim();
      if (trimmed.isEmpty()) {
        continue;
      }
      try {
        itemIds.add(Integer.parseInt(trimmed));
      } catch (NumberFormatException e) {
        log.debug("Ignoring malformed item id '{}'", trimmed);
      }
    }

    watchedItemIds = itemIds;
    // Recomputed on the next game tick.
    missingItemIds = Collections.emptyList();
  }

  @Provides
  ChargedRingConfig provideConfig(ConfigManager configManager) {
    return configManager.getConfig(ChargedRingConfig.class);
  }
}
