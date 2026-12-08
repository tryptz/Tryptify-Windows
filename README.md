# Tryptify for Windows: the December port

This branch, `windows-dec`, is the December port of the
[Tryptify](https://github.com/tryptz/Tryptify) Android app to 64-bit Windows:
a Compose Multiplatform for Desktop app drawn in the phone's own glass, from
the phone's own code.

- **Where it came from.** Copied from tryptz/Tryptify's branch `windows` at
  `c2d5c418` on 2026-12-08, with everything its build, tests and CI read from
  the app's repository, so it builds from this repository alone.
- **The shared code is a copy.** `shared/`, the strings, the icons, the
  fonts, MilkDrop's presets and the projectM bridge under `app/` do not
  follow the phone app. A change on either side reaches the other only when
  someone carries it over.
- **`main` still holds the October port**, a different port. This branch
  shares no history with it.

Read [`docs/windows-port.md`](docs/windows-port.md) first: what the port is,
how it builds, what was copied, and what is proven on Windows.

```
git submodule update --init --recursive --depth 1   # projectM, for MilkDrop
xvfb-run -a ./gradlew :desktop:test                 # Linux: the window tests need a display
./gradlew :desktop:run                              # on a PC
./gradlew :desktop:packageMsi :desktop:packagePortableZip   # on Windows only
```

Every push to `windows-dec` is built, tested and packaged on GitHub's Windows
machine (`.github/workflows/windows.yml`); the installer and the portable zip
are that run's artifacts.
