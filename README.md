# Efaritays Aid Notifier

A RuneLite plugin that shows an on-screen reminder when a charged item you rely on is not
equipped. It defaults to Efaritay's aid, which shatters silently after 200 charges, but any
item can be watched by ID.

Icons are taken from the game's own item sprites, so any item ID works without shipping an
image for it. One icon is drawn per missing item, left to right. The overlay can be moved
like any other RuneLite overlay and scaled from the plugin's settings.

## Configuration

| Setting | Description |
| --- | --- |
| Item IDs | Comma-separated item IDs to watch. An icon appears for each one not currently equipped. Malformed entries are ignored. |
| Scale | Integer multiplier applied to each icon. Values of 0 or below are ignored. |

Some items worth watching, all of which are destroyed when their charges run out:

| Item | ID | Charges |
| --- | --- | --- |
| Efaritay's aid | 21140 | 200 (vampyric targets only) |
| Ring of recoil | 2550 | 40 damage reflected |
| Ring of forging | 2568 | 140 iron smelts |

Other candidates include the binding necklace (16), dodgy necklace (10), amulet of chemistry
(5), necklace of passage (5), games necklace (8) and digsite pendant. Look the item ID up on
the [OSRS Wiki](https://oldschool.runescape.wiki/) and add it to the list.

## Credits

This plugin is a fork of [Ring of Recoil Notifier](https://github.com/delps1001/recoil-plugin)
by Dalton DelPiano (delps1001), adapted to track Efaritay's aid (item ID 21140) instead of
the ring of recoil. The original BSD 2-Clause licence and copyright are retained in
[LICENSE](LICENSE).

The overlay implementation additionally derives from RuneLite client code originally
authored by Devin French, whose copyright notice is retained in the source header.

Overlay icons are resolved at runtime from the game's item sprites via RuneLite's
`ItemManager`. The plugin listing icon (`icon.png`) is the Efaritay's aid sprite from the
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
