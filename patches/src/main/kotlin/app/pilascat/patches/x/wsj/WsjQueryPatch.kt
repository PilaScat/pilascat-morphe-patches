package app.pilascat.patches.x.wsj

import app.morphe.patcher.Fingerprint
import app.morphe.patcher.extensions.InstructionExtensions.replaceInstructions
import app.morphe.patcher.patch.patch
import app.pilascat.patches.shared.Constants.COMPATIBILITY_WSJ

internal object DjAuthDataHolderHasAccessFingerprint : Fingerprint(
    definingClass = "Lcom/dowjones/model/user/DjUser\$DjAuthDataHolder;",
    name = "hasAccess",
    returnType = "Z",
    parameters = listOf("Ljava/util/Set;")
)

@Suppress("unused")
val wsjUnlockPatch = patch(
    name = "Unlock entitlements",
    description = "Grants every entitlement check so all subscriber content is accessible.",
    default = true
) {
    compatibleWith(COMPATIBILITY_WSJ)

    execute {
        DjAuthDataHolderHasAccessFingerprint.method.replaceInstructions(
            0,
            """
                const/4 v0, 0x1
                return v0
            """
        )
    }
}