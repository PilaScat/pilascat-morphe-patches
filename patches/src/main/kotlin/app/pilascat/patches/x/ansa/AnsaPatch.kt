package app.pilascat.patches.x.ansa

import app.morphe.patcher.Fingerprint
import app.morphe.patcher.extensions.InstructionExtensions.addInstructions
import app.morphe.patcher.patch.patch
import app.pilascat.patches.shared.Constants.COMPATIBILITY_ANSA

// --------------------------------------------------------------
// Fingerprint definitions (verified on ANSA 1.0.21 dex, Flutter app)
// --------------------------------------------------------------

// AppLovin SDK bootstrap
private val AppLovinInitialize = Fingerprint(
    definingClass = "Lcom/applovin/sdk/AppLovinSdk;",
    name = "initialize",
    parameters = listOf(
        "Lcom/applovin/sdk/AppLovinSdkInitializationConfiguration;",
        "Lcom/applovin/sdk/AppLovinSdk\$SdkInitializationListener;"
    )
)

// AppLovin interstitial display: the public dialog class is an
// abstract facade in this build; the compiled implementation is
// the obfuscated h2 class.
private val InterstitialDialogShow = Fingerprint(
    definingClass = "Lcom/applovin/impl/h2;",
    name = "show",
    parameters = emptyList()
)
private val InterstitialShowAndRender = Fingerprint(
    definingClass = "Lcom/applovin/impl/h2;",
    name = "showAndRender",
    parameters = listOf("Lcom/applovin/sdk/AppLovinAd;")
)

// NOTE: AppLovinInterstitialAd has no show() of its own (only the
// dialog implementation does), and AppLovinMAX.initialize takes an
// obfuscated parameter type (LF7/q;) so it is skipped on purpose;
// blocking the classic SDK initialization is enough to stop ad serving.

// --------------------------------------------------------------
// Patches
// --------------------------------------------------------------

@Suppress("unused")
val ansaRemoveAdsPatch = patch(
    name = "Remove ads",
    description = "Blocks AppLovin SDK initialization and suppresses interstitial ad display.",
    default = true
) {
    compatibleWith(COMPATIBILITY_ANSA)

    execute {
        AppLovinInitialize.method.addInstructions(0, "return-void")
        InterstitialDialogShow.method.addInstructions(0, "return-void")
        InterstitialShowAndRender.method.addInstructions(0, "return-void")
    }
}