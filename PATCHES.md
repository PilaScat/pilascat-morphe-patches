# Patches

> Generated from `patches-list.json` — **v1.6.0-dev.1** (`dev`) · **31 patches** across **10 apps** · back to [README](README.md)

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

## Bloomberg (com.bloomberg.android.plus)

**Supported versions:** `6.73.0`

| Patch | Details |
|---|---|
| **Block data collection** | Blocks AppsFlyer attribution tracking and the Iterable marketing SDK (initialization and event pipeline). |

---

## Financial Times (com.ft.news)

**Supported versions:** `2.307.0`

| Patch | Details |
|---|---|
| **Block data collection** | Neutralizes the AppsFlyer SDK (start and event tracking), so no analytics data leaves the device. |
| **Skip login** | Reports the user as already logged in so the login screen is skipped.<br><sub>Options: Skip login (disabled by default)</sub> |

---

## The Guardian (com.guardian)

**Supported versions:** `6.174.1`

| Patch | Details |
|---|---|
| **Block data collection** | No-ops the Ophan analytics event transport, so no tracking events leave the device. |
| **Bypass consent manager** | Neutralizes the Sourcepoint consent manager so consent is always reported as accepted and no popup is shown. |
| **Remove ads** | Blocks every ad slot at the load gate and no-ops the ad request pipeline, so no ad is ever requested or rendered. |
| **Unlock premium** | Never shows the premium subscription overlay for subscribers. |

---

## Reuters (com.thomsonreuters.reuters)

**Supported versions:** `8.2.1`

| Patch | Details |
|---|---|
| **Block data collection** | Disables the Braze SDK at configuration time, so no Braze events or sessions are ever sent. |
| **Bypass consent manager** | Neutralizes the OneTrust SDK: banner, preference center and consent UI are never shown. |
| **Unlock premium** | Forces the Sophi paywall decision to 'never show a wall', unlocking the paywall, regwall and metered articles. |

---

## The New York Times (com.nytimes.android)

**Supported versions:** `12.5.0`

| Patch | Details |
|---|---|
| **Block data collection** | No-ops AppsFlyer and comScore tracking (events, sessions, locations, lifecycle) and disables Firebase auto-initialization, so no analytics data leaves the device. |
| **Bypass consent manager** | Neutralizes the Purr consent SDK: directive lookups return null and the consent UI never offers to show, so no cookie/privacy popup or blocking message appears. |
| **Remove ads** | Empties every ad placement flow so no ad is ever requested or rendered, and disables the Google Mobile Ads auto-init provider. |
| **Skip onboarding &amp; offers** | Immediately finishes the launch onboarding flow and the free-month offer interstitial instead of showing them. |
| **Unlock premium** | Forces every local entitlement check to succeed, unlocking the full paywall, metered articles and subscriber-only features. |

---

## Wall Street Journal (wsj.reader_sp)

**Supported versions:** `15.15.0.46456`

| Patch | Details |
|---|---|
| **Block data collection** | No-ops Adobe Experience Cloud tracking, stops the AppsFlyer referrer collector and disables Firebase auto-initialization, so no analytics data leaves the device. |
| **Bypass consent manager** | Neutralizes the Sourcepoint CMP: consent overlays are never shown and the consent message is never fetched. |
| **Remove ads** | Disables Google Mobile Ads initialization and the Amazon AAX bidder bootstrap, so no ad is ever requested or rendered. |
| **Unlock premium** | Forces every local entitlement and access check to succeed and the server paywall verdict to 'granted', unlocking the full paywall and subscriber-only articles. |

---

## Washington Post (com.washingtonpost.android)

**Supported versions:** `7.23.1`

| Patch | Details |
|---|---|
| **Block data collection** | No-ops AppsFlyer attribution tracking and the Amazon APS GDPR consent calculation, so no analytics data leaves the device. |
| **Bypass consent manager** | Neutralizes the OneTrust publishers SDK so every consent lookup returns 'granted' and no cookie/privacy popup or blocking message appears. |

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
