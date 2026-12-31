package app.pilascat.patches.x.ft

import app.morphe.patcher.Fingerprint
import app.morphe.patcher.extensions.InstructionExtensions.addInstructions
import app.morphe.patcher.patch.patch
import app.pilascat.patches.shared.Constants.COMPATIBILITY_FT

// FT's own AppsFlyer wrapper (no public AppsFlyerLib in this build).
internal object AppsFlyerStartSdkStringStringFingerprint : Fingerprint(
    definingClass = "Lcom/ft/news/presentation/appsflyersdk/AppsFlyerSdkImpl;",
    name = "startAppsFlyerSDK",
    returnType = "V",
    parameters = listOf("Ljava/lang/String;", "Ljava/lang/String;")
)

internal object AppsFlyerStartFingerprint : Fingerprint(
    definingClass = "Lcom/ft/news/presentation/appsflyersdk/AppsFlyerSdkImpl;",
    name = "start",
    returnType = "V",
    parameters = emptyList()
)

internal object AppsFlyerTrackFingerprint : Fingerprint(
    definingClass = "Lcom/ft/news/presentation/appsflyersdk/AppsFlyerSdkImpl;",
    name = "track",
    returnType = "V",
    parameters = listOf("Lcom/ft/news/presentation/appsflyersdk/AppsFlyerSdkEvent;")
)

// Login check: the server remains authoritative for entitlements, so a
// spoofed TRUE only skips the login gate locally, not the wall itself.
internal object IsUserLoggedInFingerprint : Fingerprint(
    definingClass = "Lcom/ft/news/domain/authentication/AuthenticationManagerImpl;",
    name = "isUserLoggedIn",
    returnType = "Z",
    parameters = emptyList()
)

@Suppress("unused")
val ftDisableTrackingPatch = patch(
    name = "Block data collection",
    description = "Blocks the AppsFlyer attribution and event pipeline.",
    default = true
) {
    compatibleWith(COMPATIBILITY_FT)

    execute {
        for (fingerprint in listOf(
            AppsFlyerStartSdkStringStringFingerprint,
            AppsFlyerStartFingerprint,
            AppsFlyerTrackFingerprint
        )) {
            fingerprint.method.addInstructions(0, "return-void")
        }
    }
}

@Suppress("unused")
val ftSkipLoginPatch = patch(
    name = "Skip login check",
    description = "Makes the authentication manager report the user as " +
        "logged in, skipping local login gates.",
    default = false
) {
    compatibleWith(COMPATIBILITY_FT)

    execute {
        IsUserLoggedInFingerprint.method.addInstructions(
            0,
            """
                const/4 v0, 0x1
                return v0
            """
        )
    }
}