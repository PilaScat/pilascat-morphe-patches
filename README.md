# PilaScat Patches

Morphe patches by PilaScat.

## ❓ About

| App | Patch | What it does | Use it with |
|---|---|---|---|
| YouTube | **Disable Shorts scrolling** | Blocks swiping up or down between Shorts, everywhere including the Shorts tab, and pulling down to refresh them. A Short still plays in the Shorts player, with likes and comments. | [Morphe patches](https://github.com/MorpheApp/morphe-patches) |
| X | **App lock** | Asks for the fingerprint, face or screen lock when the app opens and when it returns after the delay chosen in the patch options. The preview in recent apps stays blank. | [Piko](https://github.com/crimera/piko) |

Each patch is its own switch: include it when patching to turn it on, leave it out to keep the app
as it is. There is no setting inside the app.

How the patches work and how they are tested: [docs/MEMORY.md](docs/MEMORY.md).

### How to use these patches

Click the button below, or manually add this repo url to Morphe Manager: https://github.com/PilaScat/pilascat-morphe-patches

<a href="https://morphe.software/add-source?github=PilaScat/pilascat-morphe-patches">
  <img src=".github/assets/add-to-morphe.svg" alt="Add to Morphe" height="48">
</a>

## 🩹 Patches list

<!-- PATCHES_START -->
> **[v1.0.0-dev.2](https://github.com/PilaScat/pilascat-morphe-patches/releases/tag/v1.0.0-dev.2)**&nbsp;&nbsp;&middot;&nbsp;&nbsp;`dev`&nbsp;&nbsp;&middot;&nbsp;&nbsp;**2 patches** across **2 apps**&nbsp;&nbsp;&middot;&nbsp;&nbsp;[Full details](PATCHES.md)

| # | App | Patches | Version | Package |
|---|---|---|---|---|
| 1 | [**X**](PATCHES.md#x-comtwitterandroid) | 1 | `12.48.1-prod.01`, `12.43.0-prod.01` | [`com.twitter.android`](https://play.google.com/store/apps/details?id=com.twitter.android) |
| 2 | [**YouTube**](PATCHES.md#youtube-comgoogleandroidyoutube) | 1 | `experimental 21.47.483`, `21.35.448` | [`com.google.android.youtube`](https://play.google.com/store/apps/details?id=com.google.android.youtube) |
<!-- PATCHES_END -->

### 🛠️ Building locally

- Run `./gradlew buildAndroid`
- The built patches .mpp file is found in `patches/build/libs/patches-*.mpp`
- Patch the mpp file using [Morphe-Desktop](https://github.com/MorpheApp/morphe-desktop)
  like any other patch bundle.

See the [Morphe documentation](https://github.com/MorpheApp/morphe-documentation) for more information.

## 📜 License

PilaScat Patches are licensed under the [GNU General Public License v3.0](LICENSE)
