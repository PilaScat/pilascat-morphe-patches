# PilaScat Patches

Morphe patches by PilaScat.

## ❓ About

| App | Patch | What it does | Use it with |
|---|---|---|---|
| 3B Meteo | **Unlock premium** | Reports the user as premium so premium maps, radar and features are enabled. | [Morphe](https://morphe.software) |
| 3B Meteo | **Remove ads** | Stops the in-app banner/promo slot from loading or adding any ad view. | [Morphe](https://morphe.software) |
| 3B Meteo | **Bypass consent manager** | Never launches the iubenda consent notice/popup activity and stops the consent SDK setup/refresh, so no consent config is ever fetched. | [Morphe](https://morphe.software) |
| 3B Meteo | **Block data collection** | Disables the Sentry crash/telemetry auto-init provider, so no diagnostic data leaves the device. Firebase init is deliberately left untouched to avoid a startup deadlock. | [Morphe](https://morphe.software) |
| WetterOnline | **Unlock premium** | Forces the local purchase check to always succeed, unlocking premium radar, stream customization and other subscriber features. | [Morphe](https://morphe.software) |
| WetterOnline | **Bypass consent manager** | Neutralizes the Sourcepoint consent flow so no cookie/privacy popup or blocking message is shown. | [Morphe](https://morphe.software) |
| WetterOnline | **Force dark theme** | Forces the Compose UI (and legacy night resources) to always use the Dark appearance, regardless of system or saved setting. | [Morphe](https://morphe.software) |
| WetterOnline | **Remove ads** | Blocks every gated ad placement (banner, stream, interstitial, ticker, radar slots) at the ad slot gate. | [Morphe](https://morphe.software) |
| WetterOnline | **Block data collection** | Neutralizes every AppsFlyer entry point (start, events, sessions, location) and disables the Firebase auto-init provider, so no tracking data leaves the device. | [Morphe](https://morphe.software) |
| The New York Times | **Unlock premium** | Forces every local entitlement check to succeed, unlocking the full paywall, metered articles and subscriber-only features. | [Morphe](https://morphe.software) |
| The New York Times | **Bypass consent manager** | Neutralizes the Purr consent SDK so no cookie/privacy popup or blocking message appears. | [Morphe](https://morphe.software) |
| The New York Times | **Remove ads** | Empties every ad placement flow so no ad is ever requested or rendered, and disables the Google Mobile Ads auto-init provider. | [Morphe](https://morphe.software) |
| The New York Times | **Block data collection** | No-ops AppsFlyer and comScore tracking (events, sessions, locations, lifecycle) and disables Firebase auto-initialization, so no analytics data leaves the device. | [Morphe](https://morphe.software) |
| The New York Times | **Skip onboarding & offers** | Immediately finishes the launch onboarding flow and the free-month offer interstitial instead of showing them. | [Morphe](https://morphe.software) |
| Wall Street Journal | **Unlock premium** | Forces every local entitlement and access check to succeed and the server paywall verdict to 'granted', unlocking the full paywall and subscriber-only articles. | [Morphe](https://morphe.software) |
| Wall Street Journal | **Bypass consent manager** | Neutralizes the Sourcepoint CMP: consent overlays are never shown and the consent message is never fetched. | [Morphe](https://morphe.software) |
| Wall Street Journal | **Remove ads** | Disables Google Mobile Ads initialization and the Amazon AAX bidder bootstrap, so no ad is ever requested or rendered. | [Morphe](https://morphe.software) |
| Wall Street Journal | **Block data collection** | No-ops Adobe Experience Cloud tracking, stops the AppsFlyer referrer collector and disables Firebase auto-initialization, so no analytics data leaves the device. | [Morphe](https://morphe.software) |
| Reuters | **Unlock premium** | Forces the Sophi paywall decision to 'never show a wall', unlocking the paywall, regwall and metered articles. | [Morphe](https://morphe.software) |
| Reuters | **Bypass consent manager** | Neutralizes the OneTrust SDK: banner, preference center and consent UI are never shown. | [Morphe](https://morphe.software) |
| Reuters | **Block data collection** | Disables the Braze SDK at configuration time, so no Braze events or sessions are ever sent. | [Morphe](https://morphe.software) |
| Washington Post | **Block data collection** | No-ops AppsFlyer attribution tracking and the Amazon APS GDPR consent calculation, so no analytics data leaves the device. | [Morphe](https://morphe.software) |
| Washington Post | **Bypass consent manager** | Neutralizes the OneTrust publishers SDK so every consent lookup returns 'granted' and no cookie/privacy popup or blocking message appears. | [Morphe](https://morphe.software) |
| The Guardian | **Remove ads** | Blocks every ad slot at the load gate and no-ops the ad request pipeline, so no ad is ever requested or rendered. | [Morphe](https://morphe.software) |
| The Guardian | **Bypass consent manager** | Neutralizes the Sourcepoint consent manager so consent is always reported as accepted and no popup is shown. | [Morphe](https://morphe.software) |
| The Guardian | **Block data collection** | No-ops the Ophan analytics event transport, so no tracking events leave the device. | [Morphe](https://morphe.software) |
| The Guardian | **Unlock premium** | Never shows the premium subscription overlay for subscribers. | [Morphe](https://morphe.software) |
| Bloomberg | **Block data collection** | Blocks AppsFlyer attribution tracking and the Iterable marketing SDK (initialization and event pipeline). | [Morphe](https://morphe.software) |
| Financial Times | **Block data collection** | Neutralizes the AppsFlyer SDK (start and event tracking), so no analytics data leaves the device. | [Morphe](https://morphe.software) |
| Financial Times | **Skip login** | Reports the user as already logged in so the login screen is skipped. Disabled by default. | [Morphe](https://morphe.software) |
| Corriere della Sera | **Unlock premium content** | Forces the Piano paywall and subscription state to grant access to all premium articles and features. | [Morphe](https://morphe.software) |
| Corriere della Sera | **Bypass consent prompts** | Disables the Didomi SDK initialization and reports consent as always granted, hiding cookie banners. | [Morphe](https://morphe.software) |
| Corriere della Sera | **Remove ads** | Blocks the GAM interstitial ad pre-check and display, so no interstitial ad is shown. | [Morphe](https://morphe.software) |
| Corriere della Sera | **Block data collection** | Prevents the AppsFlyer and Adobe SDK from starting and sending analytics events. | [Morphe](https://morphe.software) |
| Repubblica | **Bypass login** | Forces the Gigya SDK to report an active session, enabling login-gated UI flows. | [Morphe](https://morphe.software) |
| Repubblica | **Block data collection** | Prevents AppsFlyer attribution and Google telemetry uploads (GA/Crashlytics/Firebase). | [Morphe](https://morphe.software) |
| Sole 24 Ore | **Unlock premium content** | No-ops the subscription authorization checks so premium articles open without the paywall dialog. | [Morphe](https://morphe.software) |
| Sole 24 Ore | **Bypass login** | Forces the app user model to report an active session, enabling login-gated UI flows. | [Morphe](https://morphe.software) |
| Sole 24 Ore | **Block data collection** | Disables Facebook events, Google telemetry uploads (Firebase/Crashlytics/GA) and Mobile Ads init. | [Morphe](https://morphe.software) |
| ANSA | **Bypass consent manager** | Never shows the iubenda CMP popup and forces its consent queries to report full consent. SDK setup is left intact to avoid null-holder crashes. | [Morphe](https://morphe.software) |
| ANSA | **Remove ads** | Blocks the AppLovin SDK initialization and suppresses interstitial ad display. | [Morphe](https://morphe.software) |
| ANSA | **Block data collection** | No-ops the Google telemetry upload job (Firebase Analytics and Crashlytics event batches). FCM push delivery is untouched. | [Morphe](https://morphe.software) |
| Sky TG24 | **Block consent prompts** | Prevents the Sourcepoint consent SDK from loading privacy messages. | [Morphe](https://morphe.software) |
| Sky TG24 | **Remove ads** | Blocks Google Mobile Ads initialization and Ad Manager ad loading. | [Morphe](https://morphe.software) |
| Sky TG24 | **Block data collection** | No-ops the Google telemetry upload job (Firebase Analytics and Crashlytics event batches). FCM push delivery is untouched. | [Morphe](https://morphe.software) |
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
> **[v1.6.0-dev.4](https://github.com/PilaScat/pilascat-morphe-patches/releases/tag/v1.6.0-dev.4)**&nbsp;&nbsp;&middot;&nbsp;&nbsp;`dev`&nbsp;&nbsp;&middot;&nbsp;&nbsp;**46 patches** across **15 apps**&nbsp;&nbsp;&middot;&nbsp;&nbsp;[Full details](PATCHES.md)

| # | App | Patches | Version | Package |
|---|---|---|---|---|
| 1 | [**3B Meteo**](PATCHES.md#3b-meteo-commeteosolutionsmeteo3b) | 4 | `4.9.24` | [`com.Meteosolutions.Meteo3b`](https://play.google.com/store/apps/details?id=com.Meteosolutions.Meteo3b) |
| 2 | [**ANSA**](PATCHES.md#ansa-itansaapp) | 3 | `1.0.21` | [`it.ansa.app`](https://play.google.com/store/apps/details?id=it.ansa.app) |
| 3 | [**Bloomberg**](PATCHES.md#bloomberg-combloombergandroidplus) | 1 | `6.73.0.5765603.63ad99ac1` | [`com.bloomberg.android.plus`](https://play.google.com/store/apps/details?id=com.bloomberg.android.plus) |
| 4 | [**Corriere della Sera**](PATCHES.md#corriere-della-sera-itrcscorriere) | 4 | `8.1.0` | [`it.rcs.corriere`](https://play.google.com/store/apps/details?id=it.rcs.corriere) |
| 5 | [**Financial Times**](PATCHES.md#financial-times-comftnews) | 2 | `2.307.0-snapshot.120.188502857198963.18362+990b447` | [`com.ft.news`](https://play.google.com/store/apps/details?id=com.ft.news) |
| 6 | [**Il Sole 24 Ore**](PATCHES.md#il-sole-24-ore-itilsole24oreandroid) | 3 | `4.0.32` | [`it.ilsole24ore.android`](https://play.google.com/store/apps/details?id=it.ilsole24ore.android) |
| 7 | [**la Repubblica**](PATCHES.md#la-repubblica-compaperlitandroidrepubblica) | 2 | `10.1.9` | [`com.paperlit.android.repubblica`](https://play.google.com/store/apps/details?id=com.paperlit.android.repubblica) |
| 8 | [**Reuters**](PATCHES.md#reuters-comthomsonreutersreuters) | 3 | `8.2.1` | [`com.thomsonreuters.reuters`](https://play.google.com/store/apps/details?id=com.thomsonreuters.reuters) |
| 9 | [**Sky TG24**](PATCHES.md#sky-tg24-combskybtg24android) | 3 | `6.21.0` | [`com.bskyb.tg24.android`](https://play.google.com/store/apps/details?id=com.bskyb.tg24.android) |
| 10 | [**The Guardian**](PATCHES.md#the-guardian-comguardian) | 4 | `6.174.121373` | [`com.guardian`](https://play.google.com/store/apps/details?id=com.guardian) |
| 11 | [**The New York Times**](PATCHES.md#the-new-york-times-comnytimesandroid) | 5 | `12.5.0` | [`com.nytimes.android`](https://play.google.com/store/apps/details?id=com.nytimes.android) |
| 12 | [**The Wall Street Journal**](PATCHES.md#the-wall-street-journal-wsjreader_sp) | 4 | `15.15.0.46456` | [`wsj.reader_sp`](https://play.google.com/store/apps/details?id=wsj.reader_sp) |
| 13 | [**The Washington Post**](PATCHES.md#the-washington-post-comwashingtonpostandroid) | 2 | `7.23.1` | [`com.washingtonpost.android`](https://play.google.com/store/apps/details?id=com.washingtonpost.android) |
| 14 | [**WetterOnline**](PATCHES.md#wetteronline-dewetteronlinewetterapp) | 5 | `2026.23.1` | [`de.wetteronline.wetterapp`](https://play.google.com/store/apps/details?id=de.wetteronline.wetterapp) |
| 15 | [**X**](PATCHES.md#x-comtwitterandroid) | 1 | `12.48.1-prod.01`, `12.43.0-prod.01` | [`com.twitter.android`](https://play.google.com/store/apps/details?id=com.twitter.android) |
<!-- PATCHES_END -->

### 🛠️ Building locally

- Run `./gradlew buildAndroid`
- The built patches .mpp file is found in `patches/build/libs/patches-*.mpp`
- Patch the mpp file using [Morphe-Desktop](https://github.com/MorpheApp/morphe-desktop)
  like any other patch bundle.

See the [Morphe documentation](https://github.com/MorpheApp/morphe-documentation) for more information.

## 📜 License

PilaScat Patches are licensed under the [GNU General Public License v3.0](LICENSE)
