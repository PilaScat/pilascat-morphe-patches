package app.pilascat.patches.x.guardian

import app.morphe.patcher.Fingerprint
import app.morphe.patcher.extensions.InstructionExtensions.addInstructions
import app.morphe.patcher.patch.patch
import app.pilascat.patches.shared.Constants.COMPATIBILITY_GUARDIAN

// Monetized reader experience: ShouldLoadAds gates every ad load, LoadAd is
// the single execution point for the AdManager request.
internal object ShouldLoadAdsFingerprint : Fingerprint(
    definingClass = "Lcom/guardian/feature/money/commercial/ads/ShouldLoadAds;",
    name = "invoke",
    returnType = "Z",
    parameters = emptyList()
)

internal object LoadAdFingerprint : Fingerprint(
    definingClass = "Lcom/guardian/feature/money/commercial/ads/LoadAd;",
    name = "invoke",
    returnType = "V",
    parameters = listOf("Lcom/google/android/gms/ads/admanager/AdManagerAdView;", "Lcom/guardian/feature/money/commercial/ads/AdRequestParams;")
)

// Sourcepoint CMP (custom Guardian wrapper). "All consented" everywhere.
internal object AcceptedAllFingerprint : Fingerprint(
    definingClass = "Lcom/guardian/feature/consent/usecase/SourcepointConsentManager;",
    name = "acceptedAll",
    returnType = "Z",
    parameters = emptyList()
)

internal object HaveConsentForSdkFingerprint : Fingerprint(
    definingClass = "Lcom/guardian/feature/consent/usecase/SourcepointConsentManager;",
    name = "haveConsentForSdk",
    returnType = "Z",
    parameters = listOf("Lcom/guardian/feature/consent/model/Sdk;")
)

// Paywall upsell overlay: never offer the premium overlay.
internal object ShouldPremiumOverlayBeShownFingerprint : Fingerprint(
    definingClass = "Lcom/guardian/premiumoverlay/PremiumOverlayFragment;",
    name = "shouldPremiumOverlayBeShown",
    returnType = "Z",
    parameters = emptyList()
)

// Ophan first-party telemetry transport (thrift over OkHttp).
internal object OphanSendEventFingerprint : Fingerprint(
    definingClass = "Lcom/guardian/ophan/tracking/OphanTrackerImpl;",
    name = "sendEvent",
    returnType = "V",
    parameters = listOf("Lophan/thrift/nativeapp/Event;")
)

@Suppress("unused")
val guardianRemoveAdsPatch = patch(
    name = "Remove ads",
    description = "Stops the AdManager from loading and rendering ads.",
    default = true
) {
    compatibleWith(COMPATIBILITY_GUARDIAN)

    execute {
        ShouldLoadAdsFingerprint.method.addInstructions(
            0,
            """
                const/4 v0, 0x0
                return v0
            """
        )
        LoadAdFingerprint.method.addInstructions(0, "return-void")
    }
}

@Suppress("unused")
val guardianBypassConsentPatch = patch(
    name = "Bypass consent",
    description = "Forces the Sourcepoint consent manager to report full " +
        "consent for every SDK and purpose.",
    default = true
) {
    compatibleWith(COMPATIBILITY_GUARDIAN)

    execute {
        for (fingerprint in listOf(
            AcceptedAllFingerprint,
            HaveConsentForSdkFingerprint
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
val guardianBlockTrackingPatch = patch(
    name = "Block data collection",
    description = "Blocks Ophan first-party event telemetry from being sent.",
    default = true
) {
    compatibleWith(COMPATIBILITY_GUARDIAN)

    execute {
        OphanSendEventFingerprint.method.addInstructions(0, "return-void")
    }
}

@Suppress("unused")
val guardianUnlockPremiumPatch = patch(
    name = "Unlock premium",
    description = "Never shows the premium subscription upsell overlay.",
    default = true
) {
    compatibleWith(COMPATIBILITY_GUARDIAN)

    execute {
        ShouldPremiumOverlayBeShownFingerprint.method.addInstructions(
            0,
            """
                const/4 v0, 0x0
                return v0
            """
        )
    }
}