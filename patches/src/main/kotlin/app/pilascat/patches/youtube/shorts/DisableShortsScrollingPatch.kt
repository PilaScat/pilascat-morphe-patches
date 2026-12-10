/*
 * Copyright 2026 Morphe <https://github.com/MorpheApp/morphe-patches>
 *
 * See the included NOTICE file for GPLv3 §7 terms that apply to this code.
 */

package app.pilascat.patches.youtube.shorts

import app.morphe.patcher.extensions.InstructionExtensions.addInstructions
import app.morphe.patcher.extensions.InstructionExtensions.getInstruction
import app.morphe.patcher.patch.patch
import app.pilascat.patches.shared.Constants.COMPATIBILITY_YOUTUBE
import com.android.tools.smali.dexlib2.iface.instruction.OneRegisterInstruction
import com.android.tools.smali.dexlib2.iface.instruction.TwoRegisterInstruction

@Suppress("unused")
val disableShortsScrollingPatch = patch(
    name = "Disable Shorts scrolling",
    description = "Disables swiping up or down between Shorts and pulling down to refresh them. " +
        "Shorts still open and play in the Shorts player.",
    default = true
) {
    compatibleWith(COMPATIBILITY_YOUTUBE)

    execute {
        arrayOf(
            RecyclerViewOnInterceptTouchEventFingerprint,
            RecyclerViewOnTouchEventFingerprint
        ).forEach { fingerprint ->
            fingerprint.method.apply {
                val recyclerViewRegister = getInstruction<TwoRegisterInstruction>(
                    fingerprint.instructionMatches[LAYOUT_MANAGER_FIELD_MATCH].index
                ).registerB
                val moveResultIndex = fingerprint.instructionMatches[CAN_SCROLL_VERTICALLY_RESULT_MATCH].index
                val canScrollVerticallyRegister =
                    getInstruction<OneRegisterInstruction>(moveResultIndex).registerA

                addInstructions(
                    moveResultIndex + 1,
                    """
                        instance-of t0, v$recyclerViewRegister, $REEL_RECYCLER_VIEW_CLASS
                        if-eqz t0, :not_shorts_pager
                        const/16 v$canScrollVerticallyRegister, 0x0
                        :not_shorts_pager
                        nop
                    """
                )
            }
        }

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
