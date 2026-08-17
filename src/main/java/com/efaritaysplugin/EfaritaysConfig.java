package com.efaritaysplugin;

import net.runelite.client.config.Config;
import net.runelite.client.config.ConfigGroup;
import net.runelite.client.config.ConfigItem;

@ConfigGroup("efaritaysaidnotifier")
public interface EfaritaysConfig extends Config {

  @ConfigItem(
      keyName = "scale",
      name = "Scale",
      description = "The scale of the Efaritays aid image.")
  default int scale() {
    return 1;
  }
}
