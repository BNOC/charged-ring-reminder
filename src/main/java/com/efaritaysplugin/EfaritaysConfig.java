package com.efaritaysplugin;

import net.runelite.client.config.Config;
import net.runelite.client.config.ConfigGroup;
import net.runelite.client.config.ConfigItem;

@ConfigGroup(EfaritaysConfig.GROUP)
public interface EfaritaysConfig extends Config {

  String GROUP = "efaritaysaidnotifier";

  @ConfigItem(
      keyName = "itemIds",
      name = "Item IDs",
      description =
          "Comma-separated item IDs to watch. An icon is shown for each one that is not currently"
              + " equipped. Efaritay's aid is 21140, ring of recoil is 2550.",
      position = 1)
  default String itemIds() {
    return "21140";
  }

  @ConfigItem(
      keyName = "scale",
      name = "Scale",
      description = "Integer multiplier applied to each icon. Values of 0 or below are ignored.",
      position = 2)
  default int scale() {
    return 1;
  }
}
