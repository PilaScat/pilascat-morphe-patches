package app.pilascat.patches.x.reuters

import app.morphe.patcher.Fingerprint
import app.morphe.patcher.extensions.InstructionExtensions.replaceInstruction
import app.morphe.patcher.patch.patch
import app.pilascat.patches.shared.Constants.COMPATIBILITY_REUTERS

internal object PaywallKitModuleConvertDecisionFingerprint : Fingerprint(
    definingClass = "Lcom/paywallkit/PaywallKitModule;",
    name = "convertDecisionToMap",
    returnType = "Lcom/facebook/react/bridge/WritableMap;",
    parameters = listOf("Lio/sophi/paywall/WallDecision;")
)

@Suppress("unused")
val reutersUnlockPatch = patch(
    name = "Unlock paywall",
    description = "Rewrites the paywall score sent to the native UI to 0, " +
        "so no paywall is shown on top of articles.",
    default = true
) {
    compatibleWith(COMPATIBILITY_REUTERS)

    execute {
        // insn[26-31] compute the Integer score into v0; force it to 0
        // right before putInt("paywallScore", v0) at insn[33].
        PaywallKitModuleConvertDecisionFingerprint.method.replaceInstruction(
            31,
            "const/4 v0, 0"
        )
    }
}