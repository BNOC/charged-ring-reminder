package com.efaritaysplugin;

import com.efaritaysplugin.overlays.EfaritaysOverlay;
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
@PluginDescriptor(name = "Efaritays Aid Notifier")
public class EfaritaysPlugin extends Plugin {

  @Inject private Client client;

  @Inject private EfaritaysConfig config;

  @Inject private EfaritaysOverlay efaritaysOverlay;

  @Inject private OverlayManager overlayManager;

  private Set<Integer> watchedItemIds = Collections.emptySet();

  /** Read by the overlay on the client thread, written on the game tick. */
  private volatile List<Integer> missingItemIds = Collections.emptyList();

  @Override
  protected void startUp() {
    log.info("Efaritays Plugin started!");
    updateWatchedItemIds();
    overlayManager.add(efaritaysOverlay);
  }

  @Override
  protected void shutDown() {
    log.info("Efaritays plugin stopped!");
    overlayManager.remove(efaritaysOverlay);
    missingItemIds = Collections.emptyList();
  }

  @Subscribe
  public void onConfigChanged(ConfigChanged event) {
    if (EfaritaysConfig.GROUP.equals(event.getGroup())) {
      updateWatchedItemIds();
    }
  }

  @Subscribe
  public void onGameTick(GameTick event) {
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

  private void updateWatchedItemIds() {
    final Set<Integer> itemIds = new LinkedHashSet<>();
    for (String token : config.itemIds().split(",")) {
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
  EfaritaysConfig provideConfig(ConfigManager configManager) {
    return configManager.getConfig(EfaritaysConfig.class);
  }
}
