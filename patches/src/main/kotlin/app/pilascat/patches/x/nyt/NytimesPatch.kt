package app.pilascat.patches.x.nyt

import app.morphe.patcher.Fingerprint
import app.morphe.patcher.extensions.InstructionExtensions.replaceInstruction
import app.morphe.patcher.patch.patch
import app.pilascat.patches.shared.Constants.COMPATIBILITY_NYT

internal object MeterServiceResponseGetGrantedFingerprint : Fingerprint(
    definingClass = "Lcom/nytimes/android/meter/MeterServiceResponse;",
    name = "getGranted",
    returnType = "Z",
    parameters = listOf()
)

@Suppress("unused")
val nytUnlockPatch = patch(
    name = "Unlock all content",
    description = "Forces the metering service to always report full access to every article.",
    default = true
) {
    compatibleWith(COMPATIBILITY_NYT)

    execute {
        MeterServiceResponseGetGrantedFingerprint.method.replaceInstruction(
            0,
            "const/4 v0, 0x1"
        )
    }
}