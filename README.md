# PilaScat Patches

Morphe patches proposed upstream, to use before they are merged.

## ❓ About

| App | Patch | What it does | Use it with |
|---|---|---|---|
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
> **[v1.1.0](https://github.com/PilaScat/pilascat-morphe-patches/releases/tag/v1.1.0)**&nbsp;&nbsp;&middot;&nbsp;&nbsp;`main`&nbsp;&nbsp;&middot;&nbsp;&nbsp;**7 patches** across **7 apps**&nbsp;&nbsp;&middot;&nbsp;&nbsp;[Full details](PATCHES.md)

| # | App | Patches | Version | Package |
|---|---|---|---|---|
| 1 | [**3B Meteo**](PATCHES.md#3b-meteo-commeteosolutionsmeteo3b) | 1 | `4.9.24` | [`com.Meteosolutions.Meteo3b`](https://play.google.com/store/apps/details?id=com.Meteosolutions.Meteo3b) |
| 2 | [**Prezzi Benzina**](PATCHES.md#prezzi-benzina-orgvernazzaandroidfuel) | 1 | `3.26.10.16` | [`org.vernazza.androidfuel`](https://play.google.com/store/apps/details?id=org.vernazza.androidfuel) |
| 3 | [**Reuters**](PATCHES.md#reuters-comthomsonreutersreuters) | 1 | `8.2.1` | [`com.thomsonreuters.reuters`](https://play.google.com/store/apps/details?id=com.thomsonreuters.reuters) |
| 4 | [**The New York Times**](PATCHES.md#the-new-york-times-comnytimesandroid) | 1 | `12.5.0` | [`com.nytimes.android`](https://play.google.com/store/apps/details?id=com.nytimes.android) |
| 5 | [**The Wall Street Journal**](PATCHES.md#the-wall-street-journal-wsjreader_sp) | 1 | `15.15.0.46456` | [`wsj.reader_sp`](https://play.google.com/store/apps/details?id=wsj.reader_sp) |
| 6 | [**WetterOnline**](PATCHES.md#wetteronline-dewetteronlinewetterapp) | 1 | `2026.23.1` | [`de.wetteronline.wetterapp`](https://play.google.com/store/apps/details?id=de.wetteronline.wetterapp) |
| 7 | [**X**](PATCHES.md#x-comtwitterandroid) | 1 | `12.48.1-prod.01`, `12.43.0-prod.01` | [`com.twitter.android`](https://play.google.com/store/apps/details?id=com.twitter.android) |
<!-- PATCHES_END -->

### 🛠️ Building locally

- Run `./gradlew buildAndroid`
- The built patches .mpp file is found in `patches/build/libs/patches-*.mpp`
- Patch the mpp file using [Morphe-Desktop](https://github.com/MorpheApp/morphe-desktop)
  like any other patch bundle.

See the [Morphe documentation](https://github.com/MorpheApp/morphe-documentation) for more information.

## 📜 License

PilaScat Patches are licensed under the [GNU General Public License v3.0](LICENSE)
