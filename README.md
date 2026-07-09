# StringDuper

A tiny Paper plugin for [Horizons SMP](https://github.com/janibert1) that intentionally re-adds the classic tripwire-hook string duplication glitch.

## What it does

Mojang patched the original tripwire dupe glitch. A player on Horizons SMP asked for it back, so this plugin restores it deliberately as a server feature — it is **not** an accidental exploit or a bug. If you don't want item duplication on your server, don't install this plugin.

### Exact trigger conditions

The plugin listens for `BlockBreakEvent` and drops one bonus `STRING` item when **all** of the following are true:

- The broken block is a `TRIPWIRE_HOOK`.
- The tripwire hook's block data reports `isAttached() == true` — meaning both hooks in the pair are placed and connected by a string line.
- The breaking player is **not** in Creative mode (`GameMode.CREATIVE` is explicitly excluded).

When those conditions are met, breaking the hook drops one extra `String` at the block's location, on top of whatever vanilla drops normally occur.

### What it does *not* have

This is intentionally minimal — there is currently:

- No config file or toggle. The behavior is always on once the plugin is enabled.
- No cooldown or rate limiting.
- No permission node gating the effect — it applies to every non-creative player.
- No drop-rate randomness — it's a flat, guaranteed one extra string per attached hook broken.

See `src/main/java/nl/jdries/stringduper/StringDuper.java` for the full (very short) implementation.

## Building

Requires Java 21 and Maven.

```
mvn package
```

The built jar will be at `target/string-duper-1.0.jar`.

## Installing

Drop the built jar into your Paper server's `plugins/` folder and restart (or use a plugin manager that supports hot-loading). Built and tested against Paper API `26.1.2`.

## License

No license has been chosen yet; all rights reserved by default until one is added.
