package app.pilascat.patches.youtube.shorts

import app.morphe.patcher.Fingerprint
import app.morphe.patcher.fieldAccess
import app.morphe.patcher.methodCall
import com.android.tools.smali.dexlib2.AccessFlags
import com.android.tools.smali.dexlib2.Opcode

internal const val REEL_RECYCLER_VIEW_CLASS =
    "Lcom/google/android/libraries/youtube/reel/internal/pager/ReelRecyclerView;"

internal object ReelLayoutManagerCanScrollVerticallyFingerprint : Fingerprint(
    definingClass = "Lcom/google/android/libraries/youtube/reel/internal/pager/ReelLinearLayoutManager;",
    accessFlags = listOf(AccessFlags.PUBLIC, AccessFlags.FINAL),
    returnType = "Z",
    parameters = listOf(),
    filters = listOf(
        fieldAccess(
            opcode = Opcode.IGET_BOOLEAN,
            definingClass = "this"
        ),
        methodCall(
            opcode = Opcode.INVOKE_SUPER,
            definingClass = "Landroid/support/v7/widget/LinearLayoutManager;",
            returnType = "Z",
            parameters = listOf()
        )
    )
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
