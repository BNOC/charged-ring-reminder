package com.chargedringreminder;

import net.runelite.client.RuneLite;
import net.runelite.client.externalplugins.ExternalPluginManager;

public class ChargedRingPluginTest {

  public static void main(String[] args) throws Exception {
    ExternalPluginManager.loadBuiltin(ChargedRingPlugin.class);
    RuneLite.main(args);
  }
}
