# Patches

> Generated from `patches-list.json` — **v1.2.0-dev.1** (`dev`) · **11 patches** across **6 apps** · back to [README](README.md)

---

## 3B Meteo (com.Meteosolutions.Meteo3b)

**Supported versions:** `4.9.24`

| Patch | Details |
|---|---|
| **Disable consent popup** | Never launches the iubenda consent notice/popup activity. |
| **Remove ad banners** | Stops the in-app banner/promo slot from loading or adding any ad view. |
| **Unlock premium** | Reports the user as premium so premium maps, radar and features are enabled. |

---

## Reuters (com.thomsonreuters.reuters)

**Supported versions:** `8.2.1`

| Patch | Details |
|---|---|
| **Unlock paywall** | Rewrites the paywall score sent to the native UI to 0, so no paywall is shown on top of articles. |

---

## The New York Times (com.nytimes.android)

**Supported versions:** `12.5.0`

| Patch | Details |
|---|---|
| **Unlock all content** | Forces the metering service to always report full access to every article. |

---

## The Wall Street Journal (wsj.reader_sp)

**Supported versions:** `15.15.0.46456`

| Patch | Details |
|---|---|
| **Unlock entitlements** | Grants every entitlement check so all subscriber content is accessible. |

---

## WetterOnline (de.wetteronline.wetterapp)

**Supported versions:** `2026.23.1`

| Patch | Details |
|---|---|
| **Bypass consent manager** | Neutralizes the Sourcepoint consent flow so no cookie/privacy popup or blocking message is shown. |
| **Force dark theme** | Forces the Compose UI (and legacy night resources) to always use the Dark appearance, regardless of system or saved setting. |
| **Remove ads** | Blocks every gated ad placement (banner, stream, interstitial, ticker, radar slots) at the ad slot gate. |
| **Unlock subscription** | Forces the local purchase check to always succeed, unlocking premium radar, stream customization and other subscriber features. |

---

## X (com.twitter.android)

**Supported versions:** `12.48.1-prod.01` `12.43.0-prod.01`

| Patch | Details |
|---|---|
| **App lock** | Asks for the fingerprint, face or screen lock when the app opens and when it returns after the chosen delay. The preview in recent apps stays blank.<br><sub>Options: Lock again after</sub> |

---
