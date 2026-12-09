package app.pilascat.patches.youtube.shorts

import app.morphe.patcher.extensions.InstructionExtensions.addInstructions
import app.morphe.patcher.patch.patch
import app.pilascat.patches.shared.Constants.COMPATIBILITY_YOUTUBE

@Suppress("unused")
val disableShortsScrollingPatch = patch(
    name = "Disable Shorts scrolling",
    description = "Disables swiping up or down between Shorts and pulling down to refresh them. " +
        "Shorts still open and play in the Shorts player.",
    default = true
) {
    compatibleWith(COMPATIBILITY_YOUTUBE)

    execute {
        ReelLayoutManagerCanScrollVerticallyFingerprint.method.addInstructions(
            0,
            """
                const/4 v0, 0x0
                return v0
            """
        )

        SwipeRefreshLayoutCanChildScrollUpFingerprint.let {
            val targetField = it.instructionMatches.first().fieldReference

            it.method.addInstructions(
                0,
                """
                    iget-object v0, p0, $targetField
                    instance-of v0, v0, $REEL_RECYCLER_VIEW_CLASS
                    if-eqz v0, :refresh_allowed
                    const/4 v0, 0x1
                    return v0
                    :refresh_allowed
                    nop
                """
            )
        }
    }
}
