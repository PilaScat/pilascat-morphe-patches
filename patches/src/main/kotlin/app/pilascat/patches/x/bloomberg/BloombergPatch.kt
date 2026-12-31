package app.pilascat.patches.x.bloomberg

import app.morphe.patcher.Fingerprint
import app.morphe.patcher.extensions.InstructionExtensions.addInstructions
import app.morphe.patcher.patch.patch
import app.pilascat.patches.shared.Constants.COMPATIBILITY_BLOOMBERG

// AppsFlyer real implementation (facade AppsFlyerLib is abstract here).
// start() variants boot the attribution/session collectors; no-op kills them.
internal object AppsFlyerStartContextFingerprint : Fingerprint(
    definingClass = "Lcom/appsflyer/internal/AFa1tSDK;",
    name = "start",
    returnType = "V",
    parameters = listOf("Landroid/content/Context;")
)

internal object AppsFlyerStartContextStringFingerprint : Fingerprint(
    definingClass = "Lcom/appsflyer/internal/AFa1tSDK;",
    name = "start",
    returnType = "V",
    parameters = listOf("Landroid/content/Context;", "Ljava/lang/String;")
)

internal object AppsFlyerStartContextStringListenerFingerprint : Fingerprint(
    definingClass = "Lcom/appsflyer/internal/AFa1tSDK;",
    name = "start",
    returnType = "V",
    parameters = listOf("Landroid/content/Context;", "Ljava/lang/String;", "Lcom/appsflyer/attribution/AppsFlyerRequestListener;")
)

// Iterable marketing SDK: initialize boots the network layer; track is the
// event pipeline. No-op both and the SDK stays dormant without NPEs.
internal object IterableInitializeContextStringFingerprint : Fingerprint(
    definingClass = "Lcom/iterable/iterableapi/IterableApi;",
    name = "initialize",
    returnType = "V",
    parameters = listOf("Landroid/content/Context;", "Ljava/lang/String;")
)

internal object IterableInitializeContextStringConfigFingerprint : Fingerprint(
    definingClass = "Lcom/iterable/iterableapi/IterableApi;",
    name = "initialize",
    returnType = "V",
    parameters = listOf("Landroid/content/Context;", "Ljava/lang/String;", "Lcom/iterable/iterableapi/IterableConfig;")
)

internal object IterableTrackStringFingerprint : Fingerprint(
    definingClass = "Lcom/iterable/iterableapi/IterableApi;",
    name = "track",
    returnType = "V",
    parameters = listOf("Ljava/lang/String;")
)

internal object IterableTrackStringJsonFingerprint : Fingerprint(
    definingClass = "Lcom/iterable/iterableapi/IterableApi;",
    name = "track",
    returnType = "V",
    parameters = listOf("Ljava/lang/String;", "Lorg/json/JSONObject;")
)

@Suppress("unused")
val bloombergDisableTrackingPatch = patch(
    name = "Block data collection",
    description = "Blocks AppsFlyer attribution tracking and the Iterable " +
        "marketing SDK (initialization and event pipeline).",
    default = true
) {
    compatibleWith(COMPATIBILITY_BLOOMBERG)

    execute {
        for (fingerprint in listOf(
            AppsFlyerStartContextFingerprint,
            AppsFlyerStartContextStringFingerprint,
            AppsFlyerStartContextStringListenerFingerprint,
            IterableInitializeContextStringFingerprint,
            IterableInitializeContextStringConfigFingerprint,
            IterableTrackStringFingerprint,
            IterableTrackStringJsonFingerprint
        )) {
            fingerprint.method.addInstructions(0, "return-void")
        }
    }
}