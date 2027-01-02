package app.pilascat.patches.x.skytg24

import app.morphe.patcher.Fingerprint
import app.morphe.patcher.extensions.InstructionExtensions.addInstructions
import app.morphe.patcher.patch.patch
import app.pilascat.patches.shared.Constants.COMPATIBILITY_SKYTG24

// --------------------------------------------------------------
// Fingerprint definitions (verified on Sky TG24 6.21.0 dex)
// --------------------------------------------------------------

// Google Mobile Ads bootstrap
private val MobileAdsInitialize = Fingerprint(
    definingClass = "Lcom/google/android/gms/ads/MobileAds;",
    name = "initialize",
    parameters = listOf("Landroid/content/Context;")
)
private val MobileAdsInitializeWithListener = Fingerprint(
    definingClass = "Lcom/google/android/gms/ads/MobileAds;",
    name = "initialize",
    parameters = listOf(
        "Landroid/content/Context;",
        "Lcom/google/android/gms/ads/initialization/OnInitializationCompleteListener;"
    )
)

// Google Ad Manager banner/in-feed loading
private val AdManagerAdViewLoadAd = Fingerprint(
    definingClass = "Lcom/google/android/gms/ads/admanager/AdManagerAdView;",
    name = "loadAd",
    parameters = listOf("Lcom/google/android/gms/ads/admanager/AdManagerAdRequest;")
)

// Sourcepoint consent management
private val SpLoadMessage = Fingerprint(
    definingClass = "Lcom/sourcepoint/cmplibrary/SpConsentLibImpl;",
    name = "loadMessage",
    parameters = emptyList()
)
private val SpLoadMessageWithSlot = Fingerprint(
    definingClass = "Lcom/sourcepoint/cmplibrary/SpConsentLibImpl;",
    name = "loadMessage",
    parameters = listOf("I")
)

// NOTE: the BSkyB interaction tracking network (TrackingService /
// InteractionsNetworkService) is fully R8-obfuscated (single-letter
// method names, obfuscated Ktor types), so it is intentionally not
// fingerprinted here to keep the patch robust across builds.

// --------------------------------------------------------------
// Patches
// --------------------------------------------------------------

@Suppress("unused")
val skyTg24RemoveAdsPatch = patch(
    name = "Remove ads",
    description = "Blocks Google Mobile Ads initialization and Ad Manager ad loading.",
    default = true
) {
    compatibleWith(COMPATIBILITY_SKYTG24)

    execute {
        MobileAdsInitialize.method.addInstructions(0, "return-void")
        MobileAdsInitializeWithListener.method.addInstructions(0, "return-void")
        AdManagerAdViewLoadAd.method.addInstructions(0, "return-void")
    }
}

@Suppress("unused")
val skyTg24BlockConsentPatch = patch(
    name = "Block consent prompts",
    description = "Prevents the Sourcepoint consent SDK from loading privacy messages.",
    default = true
) {
    compatibleWith(COMPATIBILITY_SKYTG24)

    execute {
        SpLoadMessage.method.addInstructions(0, "return-void")
        SpLoadMessageWithSlot.method.addInstructions(0, "return-void")
    }
}