# Windows compatibility runtime (experimental)

This directory is reserved for the Windows-on-Android runtime integration.

The intended stack is a Wine-based Windows API environment plus a compatible
ARM64 CPU-translation solution, graphics translation, and Android host
integration. Box64 by itself is not a complete Windows emulator and does not
load Windows PE executables on its own.

No runtime binaries or third-party source are vendored here yet. Before adding
any dependency, document its upstream URL, exact version/commit, licence,
Android ABI support, build instructions, and redistribution obligations.

See [the architecture and milestones](../../docs/WINDOWS_ANDROID_COMPATIBILITY.md).

**Status:** placeholder only; no Windows games can be launched from this
directory yet.
