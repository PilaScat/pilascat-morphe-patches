package app.pilascat.patches.x.meteo3b

import app.morphe.patcher.Fingerprint
import app.morphe.patcher.extensions.InstructionExtensions.addInstructions
import app.morphe.patcher.extensions.InstructionExtensions.replaceInstructions
import app.morphe.patcher.patch.patch
import app.pilascat.patches.shared.Constants.COMPATIBILITY_METEO3B

internal object UserIsPremiumFingerprint : Fingerprint(
    definingClass = "Lcom/Meteosolutions/Meteo3b/data/models/User;",
    name = "isPremium",
    returnType = "Z",
    parameters = listOf()
)

// Server-driven promo slot: never load the promo view.
internal object ViewBannerAddAutopromoFingerprint : Fingerprint(
    definingClass = "Lcom/Meteosolutions/Meteo3b/manager/adv/ViewBanner;",
    name = "addAutopromoView",
    returnType = "V",
    parameters = listOf("Landroid/view/View;")
)

// iubenda CMP (IubendaCMP class obfuscated as com.iubenda.iab.f): the single
// choke point that starts the consent popup activity.
internal object IubendaLaunchConsentFingerprint : Fingerprint(
    definingClass = "Lcom/iubenda/iab/f;",
    name = "i",
    returnType = "V",
    parameters = listOf("Landroid/content/Context;", "Ljava/lang/String;", "Z")
)

// iubenda SDK setup: d(Context, IubendaCMPConfig) loads the remote config,
// e/f are the fetch/refresh entry points.
internal object IubendaSetupFingerprint : Fingerprint(
    definingClass = "Lcom/iubenda/iab/f;",
    name = "d",
    returnType = "V",
    parameters = listOf("Landroid/content/Context;", "Lcom/iubenda/iab/IubendaCMPConfig;")
)

internal object IubendaFetchFingerprint : Fingerprint(
    definingClass = "Lcom/iubenda/iab/f;",
    name = "e",
    returnType = "V",
    parameters = listOf("Landroid/content/Context;")
)

internal object IubendaRefreshFingerprint : Fingerprint(
    definingClass = "Lcom/iubenda/iab/f;",
    name = "f",
    returnType = "V",
    parameters = listOf("Landroid/content/Context;")
)

// Sentry crash/telemetry auto-init provider.
internal object SentryInitProviderFingerprint : Fingerprint(
    definingClass = "Lio/sentry/android/core/SentryInitProvider;",
    name = "onCreate",
    returnType = "Z",
    parameters = emptyList()
)

internal object FirebaseInitProviderFingerprint : Fingerprint(
    definingClass = "Lcom/google/firebase/provider/FirebaseInitProvider;",
    name = "onCreate",
    returnType = "Z",
    parameters = emptyList()
)

internal object MobileAdsInitProviderFingerprint : Fingerprint(
    definingClass = "Lcom/google/android/gms/ads/MobileAdsInitProvider;",
    name = "onCreate",
    returnType = "Z",
    parameters = emptyList()
)

@Suppress("unused")
val meteo3bUnlockPatch = patch(
    name = "Unlock premium",
    description = "Reports the user as premium so premium maps, radar and features are enabled.",
    default = true
) {
    compatibleWith(COMPATIBILITY_METEO3B)

    execute {
        UserIsPremiumFingerprint.method.replaceInstructions(
            0,
            """
                const/4 v0, 0x1
                return v0
            """
        )
    }
}

@Suppress("unused")
val meteo3bRemoveAdsPatch = patch(
    name = "Remove ad banners",
    description = "Stops the in-app banner/promo slot from loading or adding any ad view.",
    default = true
) {
    compatibleWith(COMPATIBILITY_METEO3B)

    execute {
        // Never attach the server-driven promo/autopromo view.
        ViewBannerAddAutopromoFingerprint.method.addInstructions(
            0,
            """
                return-void
            """
        )

        // Kill the ad SDK auto-init so no ad ID / config fetch happens either.
        MobileAdsInitProviderFingerprint.method.replaceInstructions(
            0,
            """
                const/4 v0, 0x0
                return v0
            """
        )
    }
}

@Suppress("unused")
val meteo3bConsentPatch = patch(
    name = "Disable consent popup",
    description = "Never launches the iubenda consent notice/popup activity.",
    default = true
) {
    compatibleWith(COMPATIBILITY_METEO3B)

    execute {
        IubendaLaunchConsentFingerprint.method.addInstructions(
            0,
            """
                return-void
            """
        )

        // Also kill SDK setup/refresh so no consent config is downloaded or
        // stored — the popup removal alone would still allow collection.
        // NOTE: IubendaFetchFingerprint (f->e) must NOT be killed here: it
        // lazily creates the SDK instance and the app NPEs without it.
        for (fingerprint in listOf(
            IubendaSetupFingerprint,
            IubendaRefreshFingerprint
        )) {
            fingerprint.method.addInstructions(0, "return-void")
        }
    }
}

@Suppress("unused")
val meteo3bBlockTrackingPatch = patch(
    name = "Block data collection",
    description = "Disables Sentry crash/telemetry upload and Firebase auto-initialization " +
        "so no diagnostic or analytics data leaves the device.",
    default = true
) {
    compatibleWith(COMPATIBILITY_METEO3B)

    execute {
        for (fingerprint in listOf(
            SentryInitProviderFingerprint,
            FirebaseInitProviderFingerprint
        )) {
            fingerprint.method.replaceInstructions(
                0,
                """
                    const/4 v0, 0x0
                    return v0
                """
            )
        }
    }
}