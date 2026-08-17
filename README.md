# Charged Ring Reminder

A RuneLite plugin that shows an on-screen icon when a charged ring you rely on is not
equipped. Rings like these run out of charges and shatter mid-activity, and it is easy to
carry on for a while without noticing you are unprotected.

Every ring is **opt-in**. Nothing is shown until you tick the ones you care about, so if you
only use a ring of recoil you are never nagged about the others.

## Supported rings

| Ring | Item ID | Charges |
| --- | --- | --- |
| Efaritay's aid | 21140 | 200, against vampyric targets only |
| Ring of recoil | 2550 | 40 damage reflected |
| Ring of forging | 2568 | 140 iron smelts |

These three carry their charges on the player rather than in the item, so each has a single
item ID that can be matched reliably. Items that store charges in the item itself — the ring
of dueling, ring of wealth or amulet of glory — have a different ID per charge level (an
amulet of glory has seven), so a single ID cannot match them and they are deliberately not
supported.

Icons are taken from the game's own item sprites via RuneLite's `ItemManager`, so no image
is bundled for them.

## Configuration

| Setting | Description |
| --- | --- |
| Efaritay's aid | Remind me when Efaritay's aid is not equipped. |
| Ring of recoil | Remind me when a ring of recoil is not equipped. |
| Ring of forging | Remind me when a ring of forging is not equipped. |
| Scale | Integer multiplier applied to each icon. Values of 0 or below are ignored. |

One icon is drawn per missing ring, left to right. The overlay can be moved like any other
RuneLite overlay.

## Credits

This plugin began as a fork of
[Ring of Recoil Notifier](https://github.com/delps1001/recoil-plugin) by Dalton DelPiano
(delps1001), and has since been generalised to cover any charged ring. The original
BSD 2-Clause licence and copyright are retained in [LICENSE](LICENSE).

The overlay implementation additionally derives from RuneLite client code originally
authored by Devin French, whose copyright notice is retained in the source header.

Overlay icons are resolved at runtime from the game's item sprites via RuneLite's
`ItemManager`. The plugin listing icon (`icon.png`) is from the
[OSRS Wiki](https://oldschool.runescape.wiki/).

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
