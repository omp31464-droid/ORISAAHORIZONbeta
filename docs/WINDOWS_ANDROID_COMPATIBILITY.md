# ORISAA HORIZON — Windows-on-Android experiment

## Goal

Explore a native Android ARM64 application that can run a *selected, compatible*
Windows PC game through a compatibility stack. This is an experimental
engineering direction, not a working emulator or a promise that every Windows
game will run.

The desired user experience is one ORISAA HORIZON app: open the app, see the OP
GAMES splash, select or automatically start a game that has already been
installed and configured. A first-time environment and game installation may
still be required; an Android app cannot manufacture missing game files.

## Scope change

This experiment is **not an Xbox 360 emulator** and does not use Xbox 360
instruction translation as its compatibility method. The existing Pinyon
Shift / Forza Horizon recompilation code in the inherited repository is
project-specific legacy material, not a reusable Windows-game compatibility
runtime. It must not be described as providing Windows compatibility.

Do not delete or rewrite upstream code blindly. Before removing legacy files,
map their dependencies, licences, attribution, and build references. Keep this
experimental work isolated from the existing `orisaahorizon-betav1` branch.

## Candidate architecture

A Windows-on-Android stack generally needs several distinct layers:

1. **Android host app** — lifecycle, storage permissions, input, audio routing,
   display/surface management, and the OP GAMES interface.
2. **Windows API compatibility** — a Wine-based environment for Windows APIs.
3. **CPU translation** — a suitable x86/x86-64-to-ARM64 solution. Box64 alone
   translates Linux x86-64 ELF programs; it is not by itself a Windows PE
   loader or a complete Windows compatibility solution. It must be paired
   with a compatible Wine/loader arrangement, or another maintained solution.
4. **Graphics translation** — game/API-specific Direct3D-to-Vulkan or
   OpenGL translation, plus a compatible Android GPU driver. DXVK and VKD3D
   are possible components for supported Direct3D versions, not universal
   fixes.
5. **Audio and input** — Windows audio API integration and mapping Android
   touch/gamepad input to the guest environment.
6. **Runtime manager** — isolated prefixes, per-game settings, logs, and
   graceful failure reporting.

All third-party components must be added only after checking their current
Android support, licences, maintenance status, ABI requirements, and
redistribution terms. Prefer pinned upstream releases or submodules with
recorded commit IDs; do not copy random prebuilt binaries into this repository.

## Milestones

### M0 — Feasibility and legal review
- Choose one small, legally distributable Windows test application.
- Confirm the target Android API level, ARM64 ABI, minimum RAM, and GPU/Vulkan
  requirements.
- Select a compatible Wine + CPU translation combination.
- Record licences and notices for every dependency.

### M1 — Android host shell
- Build an Android ARM64 app that opens reliably.
- Add OP GAMES branding and the existing black OP splash.
- Implement a basic log viewer and runtime status screen for development.
- Do not claim that this milestone runs Windows games.

### M2 — Compatibility runtime prototype
- Build or integrate the chosen Wine/CPU-translation stack for Android ARM64.
- Launch a harmless test executable.
- Validate filesystem access, process startup, input, audio, and shutdown.
- Keep the runtime isolated from the old FH1-specific source.

### M3 — Graphics and game test
- Add a supported graphics translation path.
- Test only a legally obtained, compatible Windows application.
- Document per-game compatibility; do not claim universal support.

### M4 — One-app experience
- Package the runtime and host app into one installable application where
  licensing and Android packaging permit.
- Provide first-run setup only when required, then support direct launch for
  an already-installed and configured game.
- Produce signed APKs through a reproducible build.

## Current status

This branch contains planning documentation only. It does **not** yet contain
Wine, Box64, DXVK, VKD3D, an Android Windows runtime, a Windows game, or a
playable APK. The uploaded ReImagined Windows launcher is a Windows package and
cannot be used as an Android runtime.

## Distribution and game content

Do not commit commercial Windows game executables, assets, disc images, keys,
or other copyrighted game data. Users must obtain and install game content
through lawful means. Keep proprietary game data out of public GitHub and
ordinary CI artifacts.

## Definition of done for the first prototype

- A reproducible ARM64 Android build succeeds.
- A harmless Windows test program launches through the selected compatibility
  stack on a real Android device.
- Logs show the selected Wine and CPU translation versions.
- Input and clean shutdown work.
- No claim is made that Forza Horizon 1 or arbitrary PC games are supported
  until each is separately validated.
