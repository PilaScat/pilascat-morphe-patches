package app.pilascat.patches.x.repubblica

import app.morphe.patcher.Fingerprint
import app.morphe.patcher.extensions.InstructionExtensions.addInstructions
import app.morphe.patcher.patch.patch
import app.pilascat.patches.shared.Constants.COMPATIBILITY_REPBBLICA

// --------------------------------------------------------------
// Fingerprint definitions (verified on Repubblica 10.1.9 dex)
// --------------------------------------------------------------

// AppsFlyer: AppsFlyerLib is an abstract facade in this build;
// the compiled implementation lives in the obfuscated AFa1uSDK class.
private val AppsFlyerStart = Fingerprint(
    definingClass = "Lcom/appsflyer/internal/AFa1uSDK;",
    name = "start",
    parameters = listOf(
        "Landroid/content/Context;",
        "Ljava/lang/String;",
        "Lcom/appsflyer/attribution/AppsFlyerRequestListener;"
    )
)
private val AppsFlyerLogEvent = Fingerprint(
    definingClass = "Lcom/appsflyer/internal/AFa1uSDK;",
    name = "logEvent",
    parameters = listOf(
        "Landroid/content/Context;",
        "Ljava/lang/String;",
        "Ljava/util/Map;",
        "Lcom/appsflyer/attribution/AppsFlyerRequestListener;"
    )
)
private val AppsFlyerInit = Fingerprint(
    definingClass = "Lcom/appsflyer/internal/AFa1uSDK;",
    name = "init",
    parameters = listOf(
        "Ljava/lang/String;",
        "Lcom/appsflyer/AppsFlyerConversionListener;",
        "Landroid/content/Context;"
    )
)


// Google telemetry upload service (GA / Crashlytics / Firebase events)
private val JobStartUpload = Fingerprint(
    definingClass = "Lcom/google/android/datatransport/runtime/scheduling/jobscheduling/JobInfoSchedulerService;",
    name = "onStartJob",
    parameters = listOf("Landroid/app/job/JobParameters;")
)

// Gigya login state
private val GigyaIsLoggedIn = Fingerprint(
    definingClass = "Lcom/gigya/android/sdk/Gigya;",
    name = "isLoggedIn",
    returnType = "Z",
    parameters = emptyList()
)

// NOTE: there is no native paywall entitlement hook in this app.
// The paywall is rendered by the React Native bundle and enforced
// server-side (only "dsh://open/paywall" deeplinks exist in native code),
// so a reliable "Unlock premium content" patch is not possible.

// --------------------------------------------------------------
// Patches
// --------------------------------------------------------------

@Suppress("unused")
val republicaBlockTrackingPatch = patch(
    name = "Block data collection",
    description = "Prevents AppsFlyer attribution and Google telemetry uploads (GA/Crashlytics/Firebase).",
    default = true
) {
    compatibleWith(COMPATIBILITY_REPBBLICA)

    execute {
        AppsFlyerStart.method.addInstructions(0, "return-void")
        AppsFlyerLogEvent.method.addInstructions(0, "return-void")
        JobStartUpload.method.addInstructions(0, "const/4 v0, 0x0\nreturn v0")
        // init() returns the AppsFlyerLib instance: keep the chain alive
        // by returning the (now inert) singleton.
        AppsFlyerInit.method.addInstructions(
            0,
            "invoke-static {}, Lcom/appsflyer/AppsFlyerLib;->getInstance()Lcom/appsflyer/AppsFlyerLib;\n" +
                "move-result-object v1\nreturn-object v1"
        )
    }
}

@Suppress("unused")
val republicaBypassLoginPatch = patch(
    name = "Bypass login",
    description = "Forces the Gigya SDK to report an active session, enabling login-gated UI flows.",
    default = true
) {
    compatibleWith(COMPATIBILITY_REPBBLICA)

    execute {
        GigyaIsLoggedIn.method.addInstructions(0, "const/4 v0, 0x1\nreturn v0")
    }
}