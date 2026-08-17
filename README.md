# Efaritays Aid Notifier

A RuneLite plugin that displays an Efaritay's aid icon on screen when your character does
not have Efaritay's aid equipped, so you get a visual reminder before you need it.

The icon can be moved like any other RuneLite overlay, and optionally scaled to any size
from the plugin's settings.

## Configuration

| Setting | Description |
| --- | --- |
| Scale | Integer multiplier applied to the icon. Values of 0 or below are ignored. |

## Credits

This plugin is a fork of [Ring of Recoil Notifier](https://github.com/delps1001/recoil-plugin)
by Dalton DelPiano (delps1001), adapted to track Efaritay's aid (item ID 21140) instead of
the ring of recoil. The original BSD 2-Clause licence and copyright are retained in
[LICENSE](LICENSE).

The overlay implementation additionally derives from RuneLite client code originally
authored by Devin French, whose copyright notice is retained in the source header.

The item icon is the Efaritay's aid sprite from the
[OSRS Wiki](https://oldschool.runescape.wiki/w/Efaritay%27s_aid).

## Development

Sideloaded plugins only load when RuneLite is in developer mode, and the official launcher
makes that impossible — it sets `runelite.launcher.version`, and the client computes:

```java
developerMode = options.has("developer-mode") && getLauncherVersion() == null;
```

so `--developer-mode` is silently ignored when launched normally. Use `run-dev.ps1`, which
starts the client directly with the bundled JRE and without that property.

If you use a Jagex Account, first launch RuneLite once through the launcher with
`--insecure-write-credentials` in the Client arguments to write `~/.runelite/credentials.properties`,
which the dev client then reuses. Delete that file when you are done — it can be used to log
in to your account without your password.
