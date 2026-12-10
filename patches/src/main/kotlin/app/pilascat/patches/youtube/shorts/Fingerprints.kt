/*
 * Copyright 2026 Morphe <https://github.com/MorpheApp/morphe-patches>
 *
 * See the included NOTICE file for GPLv3 §7 terms that apply to this code.
 */

package app.pilascat.patches.youtube.shorts

import app.morphe.patcher.Fingerprint
import app.morphe.patcher.InstructionLocation.MatchAfterImmediately
import app.morphe.patcher.InstructionLocation.MatchAfterWithin
import app.morphe.patcher.fieldAccess
import app.morphe.patcher.methodCall
import app.morphe.patcher.opcode
import com.android.tools.smali.dexlib2.AccessFlags
import com.android.tools.smali.dexlib2.Opcode

internal const val REEL_RECYCLER_VIEW_CLASS =
    "Lcom/google/android/libraries/youtube/reel/internal/pager/ReelRecyclerView;"

private const val RECYCLER_VIEW_CLASS = "Landroid/support/v7/widget/RecyclerView;"

internal const val LAYOUT_MANAGER_FIELD_MATCH = 2
internal const val CAN_SCROLL_VERTICALLY_RESULT_MATCH = 4

private fun layoutManagerCanScrollFilters() = listOf(
    methodCall(opcode = Opcode.INVOKE_VIRTUAL, returnType = "Z", parameters = listOf()),
    opcode(Opcode.MOVE_RESULT, location = MatchAfterImmediately()),
    fieldAccess(opcode = Opcode.IGET_OBJECT, definingClass = "this", location = MatchAfterWithin(5)),
    methodCall(
        opcode = Opcode.INVOKE_VIRTUAL,
        returnType = "Z",
        parameters = listOf(),
        location = MatchAfterImmediately()
    ),
    opcode(Opcode.MOVE_RESULT, location = MatchAfterImmediately()),
    fieldAccess(
        opcode = Opcode.IGET_OBJECT,
        definingClass = "this",
        type = "Landroid/view/VelocityTracker;",
        location = MatchAfterWithin(5)
    )
)

internal object RecyclerViewOnInterceptTouchEventFingerprint : Fingerprint(
    definingClass = RECYCLER_VIEW_CLASS,
    name = "onInterceptTouchEvent",
    returnType = "Z",
    parameters = listOf("Landroid/view/MotionEvent;"),
    filters = layoutManagerCanScrollFilters()
)

internal object RecyclerViewOnTouchEventFingerprint : Fingerprint(
    definingClass = RECYCLER_VIEW_CLASS,
    name = "onTouchEvent",
    returnType = "Z",
    parameters = listOf("Landroid/view/MotionEvent;"),
    filters = layoutManagerCanScrollFilters()
)

internal object SwipeRefreshLayoutCanChildScrollUpFingerprint : Fingerprint(
    definingClass = "Landroidx/swiperefreshlayout/widget/SwipeRefreshLayout;",
    accessFlags = listOf(AccessFlags.PUBLIC, AccessFlags.FINAL),
    returnType = "Z",
    parameters = listOf(),
    filters = listOf(
        fieldAccess(
            opcode = Opcode.IGET_OBJECT,
            definingClass = "this",
            type = "Landroid/view/View;"
        ),
        methodCall(smali = "Landroid/widget/ListView;->canScrollList(I)Z"),
        methodCall(smali = "Landroid/view/View;->canScrollVertically(I)Z")
    )
)
