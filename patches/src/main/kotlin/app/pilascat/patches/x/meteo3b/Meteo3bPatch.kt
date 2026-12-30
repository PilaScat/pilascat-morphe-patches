package app.pilascat.patches.x.meteo3b

import app.morphe.patcher.Fingerprint
import app.morphe.patcher.extensions.InstructionExtensions.replaceInstructions
import app.morphe.patcher.patch.patch
import app.pilascat.patches.shared.Constants.COMPATIBILITY_METEO3B

internal object UserIsPremiumFingerprint : Fingerprint(
    definingClass = "Lcom/Meteosolutions/Meteo3b/data/models/User;",
    name = "isPremium",
    returnType = "Z",
    parameters = listOf()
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