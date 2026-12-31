package app.pilascat.patches.x.wapo

import app.morphe.patcher.Fingerprint
import app.morphe.patcher.extensions.InstructionExtensions.addInstructions
import app.morphe.patcher.patch.patch
import app.pilascat.patches.shared.Constants.COMPATIBILITY_WAPO

// OneTrust OTPublishers (headless). Persisted consent booleans; forcing TRUE
// makes the SDK answer "user consented to everything" for every stored key.
internal object OneTrustGetBooleanAProxyFingerprint : Fingerprint(
    definingClass = "Lcom/onetrust/otpublishers/headless/Internal/Preferences/a;",
    name = "getBoolean",
    returnType = "Z",
    parameters = listOf("Ljava/lang/String;", "Z")
)

internal object OneTrustGetBooleanHProxyFingerprint : Fingerprint(
    definingClass = "Lcom/onetrust/otpublishers/headless/Internal/Preferences/h;",
    name = "getBoolean",
    returnType = "Z",
    parameters = listOf("Ljava/lang/String;", "Z")
)

// AppsFlyer real implementation (facade AppsFlyerLib is abstract here).
// start() variants boot the attribution/session collectors; no-op kills them.
internal object AppsFlyerStartContextFingerprint : Fingerprint(
    definingClass = "Lcom/appsflyer/internal/AFa1ySDK;",
    name = "start",
    returnType = "V",
    parameters = listOf("Landroid/content/Context;")
)

internal object AppsFlyerStartContextStringFingerprint : Fingerprint(
    definingClass = "Lcom/appsflyer/internal/AFa1ySDK;",
    name = "start",
    returnType = "V",
    parameters = listOf("Landroid/content/Context;", "Ljava/lang/String;")
)

internal object AppsFlyerStartContextStringListenerFingerprint : Fingerprint(
    definingClass = "Lcom/appsflyer/internal/AFa1ySDK;",
    name = "start",
    returnType = "V",
    parameters = listOf("Landroid/content/Context;", "Ljava/lang/String;", "Lcom/appsflyer/attribution/AppsFlyerRequestListener;")
)

// Amazon APS GDPR handler: force the consent state so no consent UI/SDK
// blocking happens for personalized ads.
internal object ApsPurpose1ConsentedFingerprint : Fingerprint(
    definingClass = "Lcom/amazon/aps/ads/privacy/ApsGdprHandler;",
    name = "isPurpose1Consented",
    returnType = "Z",
    parameters = emptyList()
)

internal object ApsVendorConsentFingerprint : Fingerprint(
    definingClass = "Lcom/amazon/aps/ads/privacy/ApsGdprHandler;",
    name = "isVendorConsentOnForAps",
    returnType = "Z",
    parameters = emptyList()
)

internal object ApsCalculateConsentFingerprint : Fingerprint(
    definingClass = "Lcom/amazon/aps/ads/privacy/ApsGdprHandler;",
    name = "calculatePurpose1Consent",
    returnType = "V",
    parameters = emptyList()
)

@Suppress("unused")
val wapoDisableTrackingPatch = patch(
    name = "Block data collection",
    description = "Blocks AppsFlyer attribution/session tracking and forces " +
        "the Amazon APS GDPR consent state to always-on.",
    default = true
) {
    compatibleWith(COMPATIBILITY_WAPO)

    execute {
        for (fingerprint in listOf(
            AppsFlyerStartContextFingerprint,
            AppsFlyerStartContextStringFingerprint,
            AppsFlyerStartContextStringListenerFingerprint,
            ApsCalculateConsentFingerprint
        )) {
            fingerprint.method.addInstructions(0, "return-void")
        }

        for (fingerprint in listOf(
            ApsPurpose1ConsentedFingerprint,
            ApsVendorConsentFingerprint
        )) {
            fingerprint.method.addInstructions(
                0,
                """
                    const/4 v0, 0x1
                    return v0
                """
            )
        }
    }
}

@Suppress("unused")
val wapoBypassConsentPatch = patch(
    name = "Bypass consent",
    description = "Forces the OneTrust OTPublishers consent store to answer " +
        "'consented' for every purpose, removing all consent-gated behaviour.",
    default = true
) {
    compatibleWith(COMPATIBILITY_WAPO)

    execute {
        for (fingerprint in listOf(
            OneTrustGetBooleanAProxyFingerprint,
            OneTrustGetBooleanHProxyFingerprint
        )) {
            fingerprint.method.addInstructions(
                0,
                """
                    const/4 v0, 0x1
                    return v0
                """
            )
        }
    }
}