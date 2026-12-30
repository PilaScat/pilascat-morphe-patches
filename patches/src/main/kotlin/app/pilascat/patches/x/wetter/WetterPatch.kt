package app.pilascat.patches.x.wetter

import app.morphe.patcher.Fingerprint
import app.morphe.patcher.extensions.InstructionExtensions.replaceInstruction
import app.morphe.patcher.patch.patch
import app.pilascat.patches.shared.Constants.COMPATIBILITY_WETTER

internal object AccessCheckPurchaseFingerprint : Fingerprint(
    definingClass = "Lde/wetteronline/wetterapp/shared/access/d;",
    name = "g",
    returnType = "Ljava/io/Serializable;",
    parameters = listOf("Z", "Ljt2;")
)

@Suppress("unused")
val wetterUnlockPatch = patch(
    name = "Unlock subscription",
    description = "Forces the local purchase check to always succeed, unlocking " +
        "premium radar and other subscriber features.",
    default = true
) {
    compatibleWith(COMPATIBILITY_WETTER)

    execute {
        val method = AccessCheckPurchaseFingerprint.method

        // insn[124] if-lez v2, +02ah — long-distance branch that skips the
        // z2 decision when no purchase record exists; disable it.
        method.replaceInstruction(124, "nop")

        // Every "purchase invalid" path assigned false; make them all true
        // (v10 holds the constant 1, v6 the constant 0).
        method.replaceInstruction(133, "move v2, v10")
        method.replaceInstruction(145, "move v0, v10")
        method.replaceInstruction(150, "move v0, v10")
    }
}