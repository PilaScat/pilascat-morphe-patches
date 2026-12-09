# PilaScat Patches

Morphe patches by PilaScat.

## ❓ About

**Disable Shorts scrolling** blocks swiping up or down between YouTube Shorts, everywhere in the
app, including the Shorts tab, and pulling down to refresh them. A Short still opens and plays in
the Shorts player, with likes, comments and the rest of its overlay.

The patch is the switch: include it when patching to block the swipe, leave it out to keep it.
Use it together with the official [Morphe patches](https://github.com/MorpheApp/morphe-patches).

How it works and how it is tested: [docs/MEMORY.md](docs/MEMORY.md).

### How to use these patches

Click the button below, or manually add this repo url to Morphe Manager: https://github.com/PilaScat/pilascat-morphe-patches

<a href="https://morphe.software/add-source?github=PilaScat/pilascat-morphe-patches">
  <img src=".github/assets/add-to-morphe.svg" alt="Add to Morphe" height="48">
</a>

## 🩹 Patches list

<!-- PATCHES_START -->
> **[v1.0.0-dev.1](https://github.com/PilaScat/pilascat-morphe-patches/releases/tag/v1.0.0-dev.1)**&nbsp;&nbsp;&middot;&nbsp;&nbsp;`dev`&nbsp;&nbsp;&middot;&nbsp;&nbsp;**1 patch** across **1 app**&nbsp;&nbsp;&middot;&nbsp;&nbsp;[Full details](PATCHES.md)

| # | App | Patches | Version | Package |
|---|---|---|---|---|
| 1 | [**YouTube**](PATCHES.md#youtube-comgoogleandroidyoutube) | 1 | `experimental 21.47.483`, `21.35.448` | [`com.google.android.youtube`](https://play.google.com/store/apps/details?id=com.google.android.youtube) |
<!-- PATCHES_END -->

### 🛠️ Building locally

- Run `./gradlew buildAndroid`
- The built patches .mpp file is found in `patches/build/libs/patches-*.mpp`
- Patch the mpp file using [Morphe-Desktop](https://github.com/MorpheApp/morphe-desktop)
  like any other patch bundle.

See the [Morphe documentation](https://github.com/MorpheApp/morphe-documentation) for more information.

## 📜 License

PilaScat Patches are licensed under the [GNU General Public License v3.0](LICENSE)
