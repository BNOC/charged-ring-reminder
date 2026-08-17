package com.efaritaysplugin;

import net.runelite.client.RuneLite;
import net.runelite.client.externalplugins.ExternalPluginManager;

public class EfaritaysPluginTest {

  public static void main(String[] args) throws Exception {
    ExternalPluginManager.loadBuiltin(EfaritaysPlugin.class);
    RuneLite.main(args);
  }
}
