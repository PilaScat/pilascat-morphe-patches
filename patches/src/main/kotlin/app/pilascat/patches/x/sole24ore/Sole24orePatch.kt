package app.pilascat.patches.x.sole24ore

import app.morphe.patcher.Fingerprint
import app.morphe.patcher.extensions.InstructionExtensions.addInstructions
import app.morphe.patcher.patch.patch
import app.pilascat.patches.shared.Constants.COMPATIBILITY_SOLE24ORE

// --------------------------------------------------------------
// Fingerprint definitions (verified on Il Sole 24 Ore 4.0.32 dex)
// --------------------------------------------------------------

// Subscription authorization gate (shows the "not authorized" dialog)
private val CheckAuthorization = Fingerprint(
    definingClass = "Lit/ilsole24ore/android/activities/S24Activity\$Companion;",
    name = "checkAuthorization",
    parameters = listOf(
        "Landroid/content/Context;",
        "Lit/ilsole24ore/android/model/Insert;"
    )
)
private val CheckAuthorizationNew = Fingerprint(
    definingClass = "Lit/ilsole24ore/android/activities/S24Activity\$Companion;",
    name = "checkAuthorizationNew",
    parameters = listOf(
        "Landroid/content/Context;",
        "Ljava/lang/String;",
        "Ljava/lang/String;",
        "Ljava/lang/String;",
        "Ljava/lang/String;",
        "Z"
    )
)

// Login state
private val UserIsLogged = Fingerprint(
    definingClass = "Lit/ilsole24ore/android/model/User;",
    name = "isLogged",
    returnType = "Z",
    parameters = emptyList()
)

// Google telemetry upload (Firebase/GA/Crashlytics events all go through here)
private val TransportSchedule = Fingerprint(
    definingClass = "Lcom/google/android/datatransport/runtime/scheduling/jobscheduling/JobInfoScheduler;",
    name = "schedule",
    parameters = listOf(
        "Lcom/google/android/datatransport/runtime/TransportContext;",
        "I"
    )
)
private val TransportScheduleFull = Fingerprint(
    definingClass = "Lcom/google/android/datatransport/runtime/scheduling/jobscheduling/JobInfoScheduler;",
    name = "schedule",
    parameters = listOf(
        "Lcom/google/android/datatransport/runtime/TransportContext;",
        "I",
        "Z"
    )
)

// Google Mobile Ads SDK init (blocks all ad loading)
private val MobileAdsInit = Fingerprint(
    definingClass = "Lcom/google/android/gms/ads/MobileAds;",
    name = "initialize",
    parameters = listOf("Landroid/content/Context;")
)
private val MobileAdsInitListener = Fingerprint(
    definingClass = "Lcom/google/android/gms/ads/MobileAds;",
    name = "initialize",
    parameters = listOf(
        "Landroid/content/Context;",
        "Lcom/google/android/gms/ads/initialization/OnInitializationCompleteListener;"
    )
)

// Facebook auto-events / attribution
private val FbActivateApp = Fingerprint(
    definingClass = "Lcom/facebook/appevents/AppEventsLogger;",
    name = "activateApp",
    parameters = listOf("Landroid/app/Application;")
)
private val FbActivateAppWithPid = Fingerprint(
    definingClass = "Lcom/facebook/appevents/AppEventsLogger;",
    name = "activateApp",
    parameters = listOf("Landroid/app/Application;", "Ljava/lang/String;")
)
private val FbLogEvent = Fingerprint(
    definingClass = "Lcom/facebook/appevents/AppEventsLogger;",
    name = "logEvent",
    parameters = listOf("Ljava/lang/String;")
)

// --------------------------------------------------------------
// Patches
// --------------------------------------------------------------

@Suppress("unused")
val sole24oreUnlockPaywallPatch = patch(
    name = "Unlock premium content",
    description = "No-ops the subscription authorization checks so premium articles open without the paywall dialog.",
    default = true
) {
    compatibleWith(COMPATIBILITY_SOLE24ORE)

    execute {
        CheckAuthorization.method.addInstructions(0, "return-void")
        CheckAuthorizationNew.method.addInstructions(0, "return-void")
    }
}

@Suppress("unused")
val sole24oreBlockTrackingPatch = patch(
    name = "Block data collection",
    description = "Disables Facebook events, Google telemetry uploads (Firebase/Crashlytics/GA) and Mobile Ads init.",
    default = true
) {
    compatibleWith(COMPATIBILITY_SOLE24ORE)

    execute {
        FbActivateApp.method.addInstructions(0, "return-void")
        FbActivateAppWithPid.method.addInstructions(0, "return-void")
        FbLogEvent.method.addInstructions(0, "return-void")
        TransportSchedule.method.addInstructions(0, "return-void")
        TransportScheduleFull.method.addInstructions(0, "return-void")
        MobileAdsInit.method.addInstructions(0, "return-void")
        MobileAdsInitListener.method.addInstructions(0, "return-void")
    }
}

@Suppress("unused")
val sole24oreBypassLoginPatch = patch(
    name = "Bypass login",
    description = "Forces the app user model to report an active session, enabling login-gated UI flows.",
    default = true
) {
    compatibleWith(COMPATIBILITY_SOLE24ORE)

    execute {
        UserIsLogged.method.addInstructions(0, "const/4 v0, 0x1\nreturn v0")
    }
}