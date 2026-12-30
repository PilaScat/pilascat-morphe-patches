package app.pilascat.patches.x.fuel

import app.morphe.patcher.Fingerprint
import app.morphe.patcher.extensions.InstructionExtensions.replaceInstructions
import app.morphe.patcher.patch.patch
import app.pilascat.patches.shared.Constants.COMPATIBILITY_FUEL

internal object MySettingsHasEntitlementPremiumFingerprint : Fingerprint(
    definingClass = "Lit/prezzibenzina/pb3/general/MySettings;",
    name = "hasEntitlementPremium",
    returnType = "Z",
    parameters = listOf("Landroid/content/Context;")
)

@Suppress("unused")
val fuelUnlockPatch = patch(
    name = "Unlock premium",
    description = "Enables the premium entitlement: advanced station data, history and filters.",
    default = true
) {
    compatibleWith(COMPATIBILITY_FUEL)

    execute {
        MySettingsHasEntitlementPremiumFingerprint.method.replaceInstructions(
            0,
            """
                const/4 v0, 0x1
                return v0
            """
        )
    }
}