package app.pilascat.patches.x.reuters

import app.morphe.patcher.Fingerprint
import app.morphe.patcher.extensions.InstructionExtensions.addInstructions
import app.morphe.patcher.extensions.InstructionExtensions.replaceInstructions
import app.morphe.patcher.patch.patch
import app.pilascat.patches.shared.Constants.COMPATIBILITY_REUTERS

// Sophi Paywall (Thomson Reuters in-house): Policy.evaluate decides whether
// a wall is shown for an article. We fabricate an "allow" Decision:
// Outcome(WallType.PAYWALL, WallVisibility.NEVER) — the wall never shows.
internal object EvaluatePaywallFingerprint : Fingerprint(
    definingClass = "Lio/sophi/paywall/client/Policy;",
    name = "evaluate\$paywall",
    returnType = "Lio/sophi/paywall/client/Decision;",
    parameters = listOf(
        "Lio/sophi/paywall/client/Context;",
        "Ljava/util/List;",
        "Ljava/lang/Throwable;"
    )
)

// OneTrust OTPublishers (React Native bridge). UI entry points only; the
// SDK itself is left running so consent-gated APIs keep resolving.
internal object ShowBannerAutomaticallyFingerprint : Fingerprint(
    definingClass = "Lcom/onetrust/OneTrust;",
    name = "showBannerAutomatically",
    returnType = "V",
    parameters = listOf("Lcom/facebook/react/bridge/ReadableMap;")
)

internal object ShowBannerUIFingerprint : Fingerprint(
    definingClass = "Lcom/onetrust/OneTrust;",
    name = "showBannerUI",
    returnType = "V",
    parameters = listOf("Lcom/facebook/react/bridge/ReadableMap;")
)

internal object ShowConsentPurposesUIFingerprint : Fingerprint(
    definingClass = "Lcom/onetrust/OneTrust;",
    name = "showConsentPurposesUI",
    returnType = "V",
    parameters = emptyList()
)

internal object ShowPreferenceCenterUIFingerprint : Fingerprint(
    definingClass = "Lcom/onetrust/OneTrust;",
    name = "showPreferenceCenterUI",
    returnType = "V",
    parameters = listOf("Lcom/facebook/react/bridge/ReadableMap;")
)

// Braze engagement SDK: configure() is the single bootstrap; returning false
// stops the network layer (event queue, push registration, session tracking).
internal object BrazeConfigureFingerprint : Fingerprint(
    definingClass = "Lcom/braze/Braze;",
    name = "configure",
    returnType = "Z",
    parameters = listOf("Landroid/content/Context;", "Lcom/braze/configuration/BrazeConfig;")
)

@Suppress("unused")
val reutersUnlockPremiumPatch = patch(
    name = "Unlock premium",
    description = "Forces the Sophi Paywall engine to always answer 'no wall' " +
        "(WallVisibility.NEVER), unlocking paywalled and registration-gated articles.",
    default = true
) {
    compatibleWith(COMPATIBILITY_REUTERS)

    execute {
        EvaluatePaywallFingerprint.method.addInstructions(
            0,
            """
                sget-object v0, Lio/sophi/paywall/WallType;->PAYWALL:Lio/sophi/paywall/WallType;
                sget-object v1, Lio/sophi/paywall/WallVisibility;->NEVER:Lio/sophi/paywall/WallVisibility;
                new-instance v2, Lio/sophi/paywall/Outcome;
                invoke-direct {v2, v0, v1}, Lio/sophi/paywall/Outcome;-><init>(Lio/sophi/paywall/WallType;Lio/sophi/paywall/WallVisibility;)V
                const-string v3, "unlocked"
                const/4 v4, 0x0
                invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;
                move-result-object v4
                new-instance v5, Lio/sophi/paywall/client/Decision;
                invoke-direct {v5, v3, v2, v4}, Lio/sophi/paywall/client/Decision;-><init>(Ljava/lang/String;Lio/sophi/paywall/Outcome;Ljava/lang/Integer;)V
                return-object v5
            """
        )
    }
}

@Suppress("unused")
val reutersBypassConsentPatch = patch(
    name = "Bypass consent manager",
    description = "Blocks every OneTrust UI surface (auto banner, banner UI, " +
        "purpose list and preference center), so no consent screen is shown.",
    default = true
) {
    compatibleWith(COMPATIBILITY_REUTERS)

    execute {
        for (fingerprint in listOf(
            ShowBannerAutomaticallyFingerprint,
            ShowBannerUIFingerprint,
            ShowConsentPurposesUIFingerprint,
            ShowPreferenceCenterUIFingerprint
        )) {
            fingerprint.method.addInstructions(0, "return-void")
        }
    }
}

@Suppress("unused")
val reutersBlockTrackingPatch = patch(
    name = "Block data collection",
    description = "Prevents the Braze SDK from configuring, so no engagement " +
        "events, sessions or push tokens are collected and transmitted.",
    default = true
) {
    compatibleWith(COMPATIBILITY_REUTERS)

    execute {
        BrazeConfigureFingerprint.method.replaceInstructions(
            0,
            """
                const/4 v0, 0x0
                return v0
            """
        )
    }
}