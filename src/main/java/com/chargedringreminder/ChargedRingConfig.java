package com.chargedringreminder;

import net.runelite.client.config.Config;
import net.runelite.client.config.ConfigGroup;
import net.runelite.client.config.ConfigItem;

@ConfigGroup(ChargedRingConfig.GROUP)
public interface ChargedRingConfig extends Config {

  String GROUP = "chargedringreminder";

  @ConfigItem(
      keyName = "efaritaysAid",
      name = "Efaritay's aid",
      description =
          "Remind me when Efaritay's aid is not equipped. It has 200 charges against vampyric"
              + " targets and then shatters.",
      position = 1)
  default boolean efaritaysAid() {
    return false;
  }

  @ConfigItem(
      keyName = "ringOfRecoil",
      name = "Ring of recoil",
      description =
          "Remind me when a ring of recoil is not equipped. It reflects 40 damage and then"
              + " shatters.",
      position = 2)
  default boolean ringOfRecoil() {
    return false;
  }

  @ConfigItem(
      keyName = "ringOfForging",
      name = "Ring of forging",
      description =
          "Remind me when a ring of forging is not equipped. It lasts 140 iron smelts and then"
              + " crumbles to dust.",
      position = 3)
  default boolean ringOfForging() {
    return false;
  }

  @ConfigItem(
      keyName = "additionalItemIds",
      name = "Additional item IDs",
      description =
          "Comma-separated item IDs to watch as well as the options above. Look IDs up on the OSRS"
              + " Wiki. Malformed entries are ignored.",
      position = 4)
  default String additionalItemIds() {
    return "";
  }

  @ConfigItem(
      keyName = "scale",
      name = "Scale",
      description = "Integer multiplier applied to each icon. Values of 0 or below are ignored.",
      position = 5)
  default int scale() {
    return 1;
  }
}
