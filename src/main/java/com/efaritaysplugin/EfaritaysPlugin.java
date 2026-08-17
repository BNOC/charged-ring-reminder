package com.efaritaysplugin;

import com.efaritaysplugin.overlays.EfaritaysOverlay;
import com.google.inject.Provides;
import java.util.Optional;
import javax.inject.Inject;
import lombok.extern.slf4j.Slf4j;
import net.runelite.api.Client;
import net.runelite.api.InventoryID;
import net.runelite.api.ItemContainer;
import net.runelite.api.events.GameTick;
import net.runelite.client.config.ConfigManager;
import net.runelite.client.eventbus.Subscribe;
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

  private boolean efaritaysPresent = true;

  @Override
  protected void startUp() {
    log.info("Efaritays Plugin started!");
    overlayManager.add(efaritaysOverlay);
  }

  @Override
  protected void shutDown() {
    log.info("Efaritays plugin stopped!");
    overlayManager.remove(efaritaysOverlay);
  }

  @Subscribe
  public void onGameTick(GameTick event) {
    final ItemContainer equipment = client.getItemContainer(InventoryID.EQUIPMENT);
    if (Optional.ofNullable(equipment).isPresent()) {
      this.efaritaysPresent = !equipment.contains(21140);
    }
  }

  @Provides
  EfaritaysConfig provideConfig(ConfigManager configManager) {
    return configManager.getConfig(EfaritaysConfig.class);
  }

  public boolean isEfaritaysPresent() {
    return efaritaysPresent;
  }

  private void setEfaritaysPresent(boolean efaritaysPresent) {
    this.efaritaysPresent = efaritaysPresent;
  }
}
