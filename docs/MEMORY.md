# Memory: context, decisions and gotchas of PilaScat Patches

## Why this bundle exists

The bundle holds patches proposed upstream, so they can be used before the upstream PR is merged.
A patch leaves the bundle when its PR is merged, and the bundle is archived when none is left.

- **Disable Shorts scrolling** (YouTube) blocks swiping between Shorts. Nothing equivalent existed
  as of 2026-12-09:
  - Official Morphe has *Open Shorts in regular player*, which skips the Shorts tab.
  - Its *Disable horizontal swiping* (PR #5588) only removes horizontal carousels.
  - A third-party "Disable Shorts scroll" by Lynx6319 was deleted and stopped at YouTube 20.47.

  It is proposed to MorpheApp/morphe-patches as a setting of *Hide Shorts components*. PR #6164 was
  merged into `dev` on 2026-12-09, with a maintainer fix that keeps Shorts autoplay working. The
  merged version still lets pulling down on the first Short load new Shorts; blocking it is
  proposed in a second PR.
- **App lock** (X) is the NewX *App lock* of crimera/piko PR #2318.

## Disable Shorts scrolling

The Shorts pager is `ReelRecyclerView` (`reel_recycler`), inside the `SwipeRefreshLayout`
`reel_watch_refresher` of the `reel_watch_fragment` layout. Its layout manager is
`ReelLinearLayoutManager`. These class names are not obfuscated.

- **Swipe.** `RecyclerView.onInterceptTouchEvent` and `onTouchEvent` read `canScrollHorizontally()`
  and `canScrollVertically()` of the layout manager before handling a touch. Right after the
  vertical read, the patch sets the result to false when the view is a `ReelRecyclerView`. A finger
  never scrolls the pager, while its touch listeners still get every event: tap, double tap to like
  and the other Shorts gestures keep working. The hook is the one of Morphe PR #6164.
- **Autoplay.** Scrolls started by the app, such as Shorts autoplay going to the next Short, ask
  the layout manager, which is not changed. The first version made `canScrollVertically()` of
  `ReelLinearLayoutManager` return false: the smooth scroller then moved 0 pixels and autoplay
  stopped.
- **Pull to refresh.** On the first Short, `SwipeRefreshLayout` sees the pager at the top, and
  pulling down loads new Shorts. The patch makes the
  `canChildScrollUp` method of `SwipeRefreshLayout` (obfuscated, matched by its
  `ListView.canScrollList` and `View.canScrollVertically` calls) return true when the child is
  `ReelRecyclerView`.
  - The hook is at the start of the method. Morphe's internal `FixVerticalScrollPatch` overrides
    the `View.canScrollVertically` result of the same method to false. An override of
    `canScrollVertically` in `ReelRecyclerView` would therefore not work.

## App lock

`extensions/extension/.../x/AppLock.java` is the extension of piko PR #2318, with these changes:

- It reads no Piko settings: the patch is the switch.
- The delay before locking again comes from the `timeoutMinutes` patch option. The patch replaces
  the body of `AppLock.timeoutMinutes()` with that constant.
- Texts are constants in English, or Italian when the device language is Italian.
- It logs with `android.util.Log` and shows its toast with `Toast`.
- Tags start with `pilascat_`, so the Piko version can run beside it without sharing a cover.

The patch calls `AppLock.install(Application)` at the start of `onCreate()` of the class that
extends `android.app.Application` (`com.x.android.XApplication`), where Piko runs its own setup.
The base context is already attached there. X 12.48.1 calls `super.onCreate()` in three
branches, and the first is for isolated processes: a call placed after the first
`super.onCreate()` never ran in the app's main process.

The patch also adds `USE_BIOMETRIC` to the manifest, because `BiometricPrompt` throws without it.
The code is GPLv3 with the Piko and Hushfeed attribution of [NOTICE](../NOTICE).

## Decisions

- The hook blocks the touch input of the vertical Shorts pager, not the Shorts data. Emptying the
  Shorts sequence would leave an end page to swipe to. Data filtering also needs Morphe's proto
  hooks, which a separate bundle does not have.
- The patch is the switch and has no in-app setting. A third-party bundle cannot add preferences
  to the Morphe settings screen without bundling all of Morphe.
- Targets are only the YouTube versions tested on a phone: 21.35.448, the latest stable target of
  Morphe, and 21.47.483 as experimental.
- X targets are 12.48.1-prod.01, the newest version of Piko 3.12.0, and 12.43.0-prod.01, tested
  on a phone. 12.48.1 passes `--validate` with all the default Piko patches; Piko's own target
  declares minSdk 29 for an APK that needs 32, an error that comes from Piko.

## Build

- JDK 17 or newer.
- The Android SDK with the `platforms/android-37.0` package, in `ANDROID_HOME`, for the extension.
- GitHub Packages needs a token with `read:packages`, in `GITHUB_ACTOR` and `GITHUB_TOKEN`:
  `GITHUB_ACTOR=PilaScat GITHUB_TOKEN=$(gh auth token) ./gradlew buildAndroid`
- The output is `patches/build/libs/patches-<version>.mpp`.

## Test

- Patch with [Morphe Desktop](https://github.com/MorpheApp/morphe-desktop) together with the
  official bundle, which provides GmsCore support. Use `--validate`: every fingerprint must match
  exactly one method.
- Install the test build as a clone with the *Clone app* patch and its own package name, so it
  does not replace the daily Morphe YouTube.
- In the Morphe Desktop CLI, `-O` and `-e` belong to the `-p` before them, with `-O` written before
  its `-e`. A patch named after the wrong bundle is ignored without an error:
  ```
  java -jar morphe-desktop-<version>-all.jar patch \
    -p patches-<official>.mpp -O packageName=app.morphe.android.youtube.test -e "Clone app" \
    -p patches/build/libs/patches-<version>.mpp \
    --validate -o youtube-test.apk youtube.apk
  ```
- Checks on the phone:
  1. Swiping up and down in the Shorts tab does not change the Short.
  2. Pulling down on the first Short of the Shorts tab does not change the Short.
  3. With Shorts autoplay on, a Short that ends moves to the next one.
  4. Tap to pause, double tap to like, the comments panel and its list, and back still work.
  5. The Home feed scrolls as before.

## Gotchas

- `release.yml` runs on every push to any branch. A `feat:` or `fix:` commit on `dev` makes a
  pre-release; merging `dev` into `main` makes a stable release. Until a stable 1.0.0 exists,
  every pre-release is 1.0.0-dev.N, whatever the commit type.
- The release notes turn a bare `#N` in a commit message into a link to an issue of this
  repository, and add "closes #N". Another repository's issue or PR is written `owner/repo#N`.
- `CHANGELOG.md`, `patches-list.json`, `patches-bundle.json` and `PATCHES.md` are written by the
  release workflow. Do not edit them by hand.
- The root `gradle.properties` is listed in `.gitignore` but tracked, because the release bumps
  its `version`. A new copy needs `git add -f`.
- `gradlew` must stay executable in git (mode 100755). A copy added from Windows loses the bit,
  and the release fails with `spawn ./gradlew EACCES`.
