# Memory: context, decisions and gotchas of PilaScat Patches

## Why this bundle exists

The bundle has one patch, **Disable Shorts scrolling**, which blocks swiping between YouTube Shorts.
Nothing equivalent existed as of 2026-12-09:

- Official Morphe has *Open Shorts in regular player*, which skips the Shorts tab.
- Its *Disable horizontal swiping* (PR #5588) only removes horizontal carousels.
- A third-party "Disable Shorts scroll" by Lynx6319 was deleted and stopped at YouTube 20.47.

The same change is proposed upstream to MorpheApp/morphe-patches as a setting. When the PR is
merged, this bundle is archived.

## Decisions

- The hook blocks the touch input of the vertical Shorts pager, not the Shorts data. Emptying the
  Shorts sequence would leave an end page to swipe to. Data filtering also needs Morphe's proto
  hooks, which a separate bundle does not have.
- The patch is the switch and has no in-app setting. A third-party bundle cannot add preferences
  to the Morphe settings screen without bundling all of Morphe.
- Targets are only the YouTube versions tested on a phone: 21.35.448, the latest stable target of
  Morphe, and 21.47.483 as experimental.

## Build

- JDK 17 or newer.
- GitHub Packages needs a token with `read:packages`, in `GITHUB_ACTOR` and `GITHUB_TOKEN`:
  `GITHUB_ACTOR=PilaScat GITHUB_TOKEN=$(gh auth token) ./gradlew buildAndroid`
- The output is `patches/build/libs/patches-<version>.mpp`.

## Test

- Patch with [Morphe Desktop](https://github.com/MorpheApp/morphe-desktop) together with the
  official bundle, which provides GmsCore support. Use `--validate`: every fingerprint must match
  exactly one method.
- Install the test build as a clone with the *Clone app* patch and its own package name, so it
  does not replace the daily Morphe YouTube.

## Gotchas

- `release.yml` runs on every push to any branch. A `feat:` or `fix:` commit on `dev` makes a
  pre-release; merging `dev` into `main` makes a stable release.
- `CHANGELOG.md`, `patches-list.json`, `patches-bundle.json` and `PATCHES.md` are written by the
  release workflow. Do not edit them by hand.
- The root `gradle.properties` is listed in `.gitignore` but tracked, because the release bumps
  its `version`. A new copy needs `git add -f`.
