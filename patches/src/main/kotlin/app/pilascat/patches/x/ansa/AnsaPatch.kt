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

// iubenda CMP: in ANSA the SDK holder is the obfuscated `a` class
// (3B Meteo uses `f`); method letters are per-app, verified against
// the ANSA 1.0.21 dex:
//   f(Context)V          -> launchConsentActivity (shows the popup)
//   d()Z                 -> "has consent" query (reads cached prefs)
//   e()Z                 -> "has consent" query (derefences the SDK
//                           holder, NPEs if setup was blocked)
//   b(Context,config)V   -> setup; deliberately left ALONE so the
//                           holder is initialized (see 3B lessons)
private val IubendaLaunchConsent = Fingerprint(
    definingClass = "Lcom/iubenda/iab/a;",
    name = "f",
    parameters = listOf("Landroid/content/Context;")
)
private val IubendaHasConsentD = Fingerprint(
    definingClass = "Lcom/iubenda/iab/a;",
    name = "d",
    parameters = emptyList()
)
private val IubendaHasConsentE = Fingerprint(
    definingClass = "Lcom/iubenda/iab/a;",
    name = "e",
    parameters = emptyList()
)

// Google telemetry upload job (Firebase Analytics / Crashlytics batches)
private val JobStartUpload = Fingerprint(
    definingClass = "Lcom/google/android/datatransport/runtime/scheduling/jobscheduling/JobInfoSchedulerService;",
    name = "onStartJob",
    parameters = listOf("Landroid/app/job/JobParameters;")
)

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

@Suppress("unused")
val ansaBypassConsentPatch = patch(
    name = "Bypass consent manager",
    description = "Never shows the iubenda CMP popup and forces its consent queries to report full consent (GDPR + Google ADs personalized). SDK setup is left intact to avoid null-holder crashes.",
    default = true
) {
    compatibleWith(COMPATIBILITY_ANSA)

    execute {
        IubendaLaunchConsent.method.addInstructions(0, "return-void")
        IubendaHasConsentD.method.addInstructions(0, "const/4 v0, 0x1\nreturn v0")
        IubendaHasConsentE.method.addInstructions(0, "const/4 v0, 0x1\nreturn v0")
    }
}

@Suppress("unused")
val ansaBlockDataCollectionPatch = patch(
    name = "Block data collection",
    description = "No-ops the Google telemetry upload job (Firebase Analytics and Crashlytics event batches), so no analytics events ever leave the device. FCM push delivery is untouched.",
    default = true
) {
    compatibleWith(COMPATIBILITY_ANSA)

    execute {
        JobStartUpload.method.addInstructions(0, "const/4 v0, 0x0\nreturn v0")
    }
}