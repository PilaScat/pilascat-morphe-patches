# Patches

> Generated from `patches-list.json` — **v1.6.0-dev.5** (`dev`) · **48 patches** across **15 apps** · back to [README](README.md)

---

## 3B Meteo (com.Meteosolutions.Meteo3b)

**Supported versions:** `4.9.24`

| Patch | Details |
|---|---|
| **Block data collection** | Disables Sentry crash/telemetry upload so no diagnostic data leaves the device. |
| **Bypass consent manager** | Never launches the iubenda consent notice/popup activity. |
| **Remove ads** | Stops the in-app banner/promo slot from loading or adding any ad view. |
| **Unlock premium** | Reports the user as premium so premium maps, radar and features are enabled. |

---

## ANSA (it.ansa.app)

**Supported versions:** `1.0.21`

| Patch | Details |
|---|---|
| **Block data collection** | No-ops the Google telemetry upload job (Firebase Analytics and Crashlytics event batches), so no analytics events ever leave the device. FCM push delivery is untouched. |
| **Bypass consent manager** | Never shows the iubenda CMP popup and forces its consent queries to report full consent (GDPR + Google ADs personalized). SDK setup is left intact to avoid null-holder crashes. |
| **Remove ads** | Blocks AppLovin SDK initialization and suppresses interstitial ad display. |

---

## Bloomberg (com.bloomberg.android.plus)

**Supported versions:** `6.73.0.5765603.63ad99ac1`

| Patch | Details |
|---|---|
| **Block data collection** | Blocks AppsFlyer attribution tracking and the Iterable marketing SDK (initialization and event pipeline). |

---

## Corriere della Sera (it.rcs.corriere)

**Supported versions:** `8.1.0`

| Patch | Details |
|---|---|
| **Block data collection** | Prevents AppsFlyer and Adobe SDK from starting and sending analytics events. |
| **Bypass consent prompts** | Disables Didomi SDK initialization and reports consent as always granted, hiding cookie banners. |
| **Remove ads** | Blocks GAM interstitial ads pre-check and display. |
| **Unlock premium content** | Forces Piano paywall and subscription state to grant access to all premium articles and features. |

---

## Financial Times (com.ft.news)

**Supported versions:** `2.307.0-snapshot.120.188502857198963.18362+990b447`

| Patch | Details |
|---|---|
| **Block data collection** | Blocks the AppsFlyer attribution and event pipeline. |
| **Skip login check** | Makes the authentication manager report the user as logged in, skipping local login gates. |

---

## Il Sole 24 Ore (it.ilsole24ore.android)

**Supported versions:** `4.0.32`

| Patch | Details |
|---|---|
| **Block data collection** | Disables Facebook events, Google telemetry uploads (Firebase/Crashlytics/GA) and Mobile Ads init. |
| **Bypass login** | Forces the app user model to report an active session, enabling login-gated UI flows. |
| **Unlock premium content** | No-ops the subscription authorization checks so premium articles open without the paywall dialog. |

---

## la Repubblica (com.paperlit.android.repubblica)

**Supported versions:** `10.1.9`

| Patch | Details |
|---|---|
| **Block data collection** | Prevents AppsFlyer attribution and Google telemetry uploads (GA/Crashlytics/Firebase). |
| **Bypass login** | Forces the Gigya SDK to report an active session, enabling login-gated UI flows. |

---

## Reuters (com.thomsonreuters.reuters)

**Supported versions:** `8.2.1`

| Patch | Details |
|---|---|
| **Block data collection** | Prevents the Braze SDK from configuring, so no engagement events, sessions or push tokens are collected and transmitted. |
| **Bypass consent manager** | Blocks every OneTrust UI surface (auto banner, banner UI, purpose list and preference center), so no consent screen is shown. |
| **Unlock premium** | Forces the Sophi Paywall engine to always answer 'no wall' (WallVisibility.NEVER), unlocking paywalled and registration-gated articles. |

---

## Sky TG24 (com.bskyb.tg24.android)

**Supported versions:** `6.21.0`

| Patch | Details |
|---|---|
| **Block consent prompts** | Prevents the Sourcepoint consent SDK from loading privacy messages. |
| **Block data collection** | No-ops the Google telemetry upload job (Firebase Analytics and Crashlytics event batches), so no analytics events ever leave the device. FCM push delivery is untouched. |
| **Remove ads** | Blocks Google Mobile Ads initialization and Ad Manager ad loading. |

---

## The Guardian (com.guardian)

**Supported versions:** `6.174.121373`

| Patch | Details |
|---|---|
| **Block data collection** | Blocks Ophan first-party event telemetry from being sent. |
| **Bypass consent** | Forces the Sourcepoint consent manager to report full consent for every SDK and purpose. |
| **Remove ads** | Stops the AdManager from loading and rendering ads. |
| **Unlock premium** | Never shows the premium subscription upsell overlay. |

---

## The New York Times (com.nytimes.android)

**Supported versions:** `12.5.0`

| Patch | Details |
|---|---|
| **Block data collection** | No-ops AppsFlyer and comScore tracking (events, sessions, locations, lifecycle) and disables Firebase auto-initialization, so no analytics data leaves the device. |
| **Bypass consent manager** | Neutralizes the Purr consent SDK: directive lookups return null and the consent UI never offers to show, so no cookie/privacy popup or blocking message appears. |
| **Hide upsell pop-ups** | Stops the full-screen subscription takeover and the promo banner at the top of the app, and removes the offer link next to the free trial's day-count bar. |
| **Remove ads** | Empties every ad placement flow so no ad is ever requested or rendered, and disables the Google Mobile Ads auto-init provider. |
| **Skip onboarding &amp; offers** | Immediately finishes the launch onboarding flow and the free-month offer interstitial instead of showing them. |
| **Unlock premium** | Forces every local entitlement check to succeed, unlocking the full paywall, metered articles and subscriber-only features. |

---

## The Wall Street Journal (wsj.reader_sp)

**Supported versions:** `15.15.0.46456`

| Patch | Details |
|---|---|
| **Block data collection** | No-ops AppsFlyer attribution, Adobe Experience Cloud tracking and Firebase auto-initialization, so no analytics data leaves the device. |
| **Bypass consent manager** | Neutralizes the Sourcepoint CMP: consent overlays are never shown, the campaign message is never loaded and the hidden consent WebView is not preloaded. |
| **Hide prediction markets** | Forces the Polymarket top-stories feature flag to false, removing prediction-market cards from the WSJ story feed. |
| **Remove ads** | Disables Google Mobile Ads initialization and the Amazon AAX bidder bootstrap, so no ad is ever requested or rendered. |
| **Unlock premium** | Forces every local entitlement and access check to succeed and the server paywall verdict to 'granted', unlocking the full paywall and subscriber-only articles. |

---

## The Washington Post (com.washingtonpost.android)

**Supported versions:** `7.23.1`

| Patch | Details |
|---|---|
| **Block data collection** | Blocks AppsFlyer attribution/session tracking and forces the Amazon APS GDPR consent state to always-on. |
| **Bypass consent** | Forces the OneTrust OTPublishers consent store to answer 'consented' for every purpose, removing all consent-gated behaviour. |

---

## WetterOnline (de.wetteronline.wetterapp)

**Supported versions:** `2026.23.1`

| Patch | Details |
|---|---|
| **Block data collection** | Stops AppsFlyer from starting or uploading events/sessions/locations and disables Firebase auto-initialization, so no analytics data leaves the device. |
| **Bypass consent manager** | Neutralizes the Sourcepoint consent flow so no cookie/privacy popup or blocking message is shown. |
| **Force dark theme** | Forces the Compose UI (and legacy night resources) to always use the Dark appearance, regardless of system or saved setting. |
| **Remove ads** | Blocks every gated ad placement (banner, stream, interstitial, ticker, radar slots) at the ad slot gate. |
| **Unlock premium** | Forces the local purchase check to always succeed, unlocking premium radar, stream customization and other subscriber features. |

---

## X (com.twitter.android)

**Supported versions:** `12.48.1-prod.01` `12.43.0-prod.01`

| Patch | Details |
|---|---|
| **App lock** | Asks for the fingerprint, face or screen lock when the app opens and when it returns after the chosen delay. The preview in recent apps stays blank.<br><sub>Options: Lock again after</sub> |

---
