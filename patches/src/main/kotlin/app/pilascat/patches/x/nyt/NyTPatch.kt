package app.pilascat.patches.x.nyt

import app.morphe.patcher.Fingerprint
import app.morphe.patcher.extensions.InstructionExtensions.addInstruction
import app.morphe.patcher.extensions.InstructionExtensions.addInstructions
import app.morphe.patcher.extensions.InstructionExtensions.replaceInstructions
import app.morphe.patcher.patch.PatchException
import app.morphe.patcher.patch.patch
import app.pilascat.patches.shared.Constants.COMPATIBILITY_NYT
import com.android.tools.smali.dexlib2.Opcode
import com.android.tools.smali.dexlib2.iface.instruction.Instruction
import com.android.tools.smali.dexlib2.iface.instruction.OneRegisterInstruction
import com.android.tools.smali.dexlib2.iface.instruction.ReferenceInstruction
import com.android.tools.smali.dexlib2.iface.instruction.RegisterRangeInstruction
import com.android.tools.smali.dexlib2.iface.reference.FieldReference
import com.android.tools.smali.dexlib2.iface.reference.MethodReference

// Ad placement loaders: every ad surface resolves through these Flow builders.
internal object AdsNetworkRequestFingerprint : Fingerprint(
    definingClass = "Lcom/nytimes/android/ads/network/a;",
    name = "a",
    returnType = "Lkotlinx/coroutines/flow/Flow;",
    parameters = listOf("Ljava/lang/String;", "Ljava/lang/String;", "Ljava/lang/String;")
)

internal object AdsUseCaseCustomPositionFingerprint : Fingerprint(
    definingClass = "Lcom/nytimes/android/ads/usecase/b;",
    name = "l",
    returnType = "Lkotlinx/coroutines/flow/Flow;",
    parameters = listOf("Lcom/nytimes/android/ads/usecase/AdPositions\$CustomAdPosition;", "Ljava/lang/String;")
)

internal object AdsUseCaseListFingerprint : Fingerprint(
    definingClass = "Lcom/nytimes/android/ads/usecase/b;",
    name = "m",
    returnType = "Lkotlinx/coroutines/flow/Flow;",
    parameters = listOf("Ljava/lang/String;", "Ljava/util/List;")
)

internal object FirebaseInitProviderFingerprint : Fingerprint(
    definingClass = "Lcom/google/firebase/provider/FirebaseInitProvider;",
    name = "onCreate",
    returnType = "Z",
    parameters = emptyList()
)

internal object MobileAdsInitProviderFingerprint : Fingerprint(
    definingClass = "Lcom/google/android/gms/ads/MobileAdsInitProvider;",
    name = "onCreate",
    returnType = "Z",
    parameters = emptyList()
)

// Purr consent SDK internals.
// q() = shouldShowTCFUi: true when the directive value matches "SHOW".
internal object PurrShouldShowConsentFingerprint : Fingerprint(
    definingClass = "Lcom/nytimes/android/subauth/core/purr/b;",
    name = "q",
    returnType = "Z",
    parameters = emptyList()
)

// PrivacyConfiguration data class: getDirective is the single lookup every
// consent gate uses; consumers all null-check the result.
internal object PrivacyConfigurationGetDirectiveFingerprint : Fingerprint(
    definingClass = "Lcom/nytimes/android/subauth/core/purr/directive/PrivacyConfiguration;",
    name = "getDirective",
    returnType = "Lcom/nytimes/android/subauth/core/purr/directive/PurrPrivacyDirective;",
    parameters = listOf("Ljava/lang/Class;")
)

// Entitlement gates: every paywall/metered-content decision reads these.
internal object UserDataHasGpEntitlementFingerprint : Fingerprint(
    definingClass = "Lcom/nytimes/android/subauth/core/database/userdata/UserData;",
    name = "hasGooglePlayEntitlement",
    returnType = "Z",
    parameters = listOf("Lcom/nytimes/android/subauth/core/database/userdata/subscription/UserSubscriptionEntitlement;")
)

internal object UserDataHasActiveEntitlementFingerprint : Fingerprint(
    definingClass = "Lcom/nytimes/android/subauth/core/database/userdata/UserData;",
    name = "hasActiveEntitlement",
    returnType = "Z",
    parameters = listOf("Lcom/nytimes/android/subauth/core/database/userdata/subscription/UserSubscriptionEntitlement;")
)

internal object UserDataHasLinkedEntitlementFingerprint : Fingerprint(
    definingClass = "Lcom/nytimes/android/subauth/core/database/userdata/UserData;",
    name = "hasLinkedActiveEntitlement",
    returnType = "Z",
    parameters = listOf("Lcom/nytimes/android/subauth/core/database/userdata/subscription/UserSubscriptionEntitlement;")
)

internal object UserSubscriptionHasEntitlementFingerprint : Fingerprint(
    definingClass = "Lcom/nytimes/android/subauth/core/database/userdata/subscription/UserSubscription;",
    name = "hasActiveEntitlement",
    returnType = "Z",
    parameters = listOf("Lcom/nytimes/android/subauth/core/database/userdata/subscription/UserSubscriptionEntitlement;")
)

// Onboarding / offer interstitials: full-screen activities shown at launch.
internal object ComposeOnboardingOnCreateFingerprint : Fingerprint(
    definingClass = "Lcom/nytimes/android/onboarding/compose/ComposeOnboardingActivity;",
    name = "onCreate",
    returnType = "V",
    parameters = listOf("Landroid/os/Bundle;")
)

internal object PostFreeMonthInterstitialOnCreateFingerprint : Fingerprint(
    definingClass = "Lcom/nytimes/android/growthui/postfreemonthoffer/PostFreeMonthInterstitialActivity;",
    name = "onCreate",
    returnType = "V",
    parameters = listOf("Landroid/os/Bundle;")
)

// AppsFlyer SDK entry points. init returns AppsFlyerLib, so it is swapped
// for a plain getInstance() call (valid object, no network work); the rest
// are void no-ops.
internal object AppsFlyerInitFingerprint : Fingerprint(
    definingClass = "Lcom/appsflyer/internal/AFb1tSDK;",
    name = "init",
    returnType = "Lcom/appsflyer/AppsFlyerLib;",
    parameters = listOf("Ljava/lang/String;", "Lcom/appsflyer/AppsFlyerConversionListener;", "Landroid/content/Context;")
)

internal object AppsFlyerStartFingerprint : Fingerprint(
    definingClass = "Lcom/appsflyer/internal/AFb1tSDK;",
    name = "start",
    returnType = "V",
    parameters = listOf("Landroid/content/Context;")
)

internal object AppsFlyerStartKeyFingerprint : Fingerprint(
    definingClass = "Lcom/appsflyer/internal/AFb1tSDK;",
    name = "start",
    returnType = "V",
    parameters = listOf("Landroid/content/Context;", "Ljava/lang/String;")
)

internal object AppsFlyerStartListenerFingerprint : Fingerprint(
    definingClass = "Lcom/appsflyer/internal/AFb1tSDK;",
    name = "start",
    returnType = "V",
    parameters = listOf(
        "Landroid/content/Context;",
        "Ljava/lang/String;",
        "Lcom/appsflyer/attribution/AppsFlyerRequestListener;"
    )
)

internal object AppsFlyerLogEventFingerprint : Fingerprint(
    definingClass = "Lcom/appsflyer/internal/AFb1tSDK;",
    name = "logEvent",
    returnType = "V",
    parameters = listOf("Landroid/content/Context;", "Ljava/lang/String;", "Ljava/util/Map;")
)

internal object AppsFlyerLogEventListenerFingerprint : Fingerprint(
    definingClass = "Lcom/appsflyer/internal/AFb1tSDK;",
    name = "logEvent",
    returnType = "V",
    parameters = listOf(
        "Landroid/content/Context;",
        "Ljava/lang/String;",
        "Ljava/util/Map;",
        "Lcom/appsflyer/attribution/AppsFlyerRequestListener;"
    )
)

internal object AppsFlyerLogSessionFingerprint : Fingerprint(
    definingClass = "Lcom/appsflyer/internal/AFb1tSDK;",
    name = "logSession",
    returnType = "V",
    parameters = listOf("Landroid/content/Context;")
)

internal object AppsFlyerLogLocationFingerprint : Fingerprint(
    definingClass = "Lcom/appsflyer/internal/AFb1tSDK;",
    name = "logLocation",
    returnType = "V",
    parameters = listOf("Landroid/content/Context;", "D", "D")
)

internal object AppsFlyerOnPauseFingerprint : Fingerprint(
    definingClass = "Lcom/appsflyer/internal/AFb1tSDK;",
    name = "onPause",
    returnType = "V",
    parameters = listOf("Landroid/content/Context;")
)

// comScore: the *Native methods are JNI (no Dalvik code), so we no-op their
// public Java wrappers instead — every wrapper forwards to the native bridge.
internal object ComscoreStartFingerprint : Fingerprint(
    definingClass = "Lcom/comscore/Analytics;",
    name = "start",
    returnType = "V",
    parameters = listOf("Landroid/content/Context;")
)

internal object ComscoreEnterForegroundFingerprint : Fingerprint(
    definingClass = "Lcom/comscore/Analytics;",
    name = "notifyEnterForeground",
    returnType = "V",
    parameters = emptyList()
)

internal object ComscoreExitForegroundFingerprint : Fingerprint(
    definingClass = "Lcom/comscore/Analytics;",
    name = "notifyExitForeground",
    returnType = "V",
    parameters = emptyList()
)

internal object ComscoreViewEventFingerprint : Fingerprint(
    definingClass = "Lcom/comscore/Analytics;",
    name = "notifyViewEvent",
    returnType = "V",
    parameters = listOf("Ljava/util/Map;")
)

internal object ComscoreViewEventInfoFingerprint : Fingerprint(
    definingClass = "Lcom/comscore/Analytics;",
    name = "notifyViewEvent",
    returnType = "V",
    parameters = listOf("Lcom/comscore/EventInfo;")
)

internal object ComscoreHiddenEventFingerprint : Fingerprint(
    definingClass = "Lcom/comscore/Analytics;",
    name = "notifyHiddenEvent",
    returnType = "V",
    parameters = listOf("Ljava/util/Map;")
)

internal object ComscoreHiddenEventInfoFingerprint : Fingerprint(
    definingClass = "Lcom/comscore/Analytics;",
    name = "notifyHiddenEvent",
    returnType = "V",
    parameters = listOf("Lcom/comscore/EventInfo;")
)

internal object ComscoreUxActiveFingerprint : Fingerprint(
    definingClass = "Lcom/comscore/Analytics;",
    name = "notifyUxActive",
    returnType = "V",
    parameters = emptyList()
)

internal object ComscoreUxInactiveFingerprint : Fingerprint(
    definingClass = "Lcom/comscore/Analytics;",
    name = "notifyUxInactive",
    returnType = "V",
    parameters = emptyList()
)

@Suppress("unused")
val nytUnlockPremiumPatch = patch(
    name = "Unlock premium",
    description = "Forces every local entitlement check to succeed, unlocking the " +
        "full paywall, metered articles and subscriber-only features.",
    default = true
) {
    compatibleWith(COMPATIBILITY_NYT)

    execute {
        for (fingerprint in listOf(
            UserDataHasGpEntitlementFingerprint,
            UserDataHasActiveEntitlementFingerprint,
            UserDataHasLinkedEntitlementFingerprint,
            UserSubscriptionHasEntitlementFingerprint
        )) {
            fingerprint.method.replaceInstructions(
                0,
                """
                    const/4 v0, 0x1
                    return v0
                """
            )
        }
    }
}

@Suppress("unused")
val nytRemoveAdsPatch = patch(
    name = "Remove ads",
    description = "Empties every ad placement flow so no ad is ever requested or " +
        "rendered, and disables the Google Mobile Ads auto-init provider.",
    default = true
) {
    compatibleWith(COMPATIBILITY_NYT)

    execute {
        val emptyFlow =
            """
                invoke-static {}, Lkotlinx/coroutines/flow/FlowKt;->emptyFlow()Lkotlinx/coroutines/flow/Flow;
                move-result-object v0
                return-object v0
            """
        AdsNetworkRequestFingerprint.method.replaceInstructions(0, emptyFlow)
        AdsUseCaseCustomPositionFingerprint.method.replaceInstructions(0, emptyFlow)
        AdsUseCaseListFingerprint.method.replaceInstructions(0, emptyFlow)

        MobileAdsInitProviderFingerprint.method.replaceInstructions(
            0,
            """
                const/4 v0, 0x0
                return v0
            """
        )
    }
}

@Suppress("unused")
val nytBlockTrackingPatch = patch(
    name = "Block data collection",
    description = "No-ops AppsFlyer and comScore tracking (events, sessions, " +
        "locations, lifecycle) and disables Firebase auto-initialization, so no " +
        "analytics data leaves the device.",
    default = true
) {
    compatibleWith(COMPATIBILITY_NYT)

    execute {
        // init() returns AppsFlyerLib: hand back the real singleton instead of
        // null so chained calls cannot NPE, but skip all SDK boot work.
        AppsFlyerInitFingerprint.method.replaceInstructions(
            0,
            """
                invoke-static {}, Lcom/appsflyer/AppsFlyerLib;->getInstance()Lcom/appsflyer/AppsFlyerLib;
                move-result-object v0
                return-object v0
            """
        )

        for (fingerprint in listOf(
            AppsFlyerStartFingerprint,
            AppsFlyerStartKeyFingerprint,
            AppsFlyerStartListenerFingerprint,
            AppsFlyerLogEventFingerprint,
            AppsFlyerLogEventListenerFingerprint,
            AppsFlyerLogSessionFingerprint,
            AppsFlyerLogLocationFingerprint,
            AppsFlyerOnPauseFingerprint,
            ComscoreStartFingerprint,
            ComscoreEnterForegroundFingerprint,
            ComscoreExitForegroundFingerprint,
            ComscoreViewEventFingerprint,
            ComscoreViewEventInfoFingerprint,
            ComscoreHiddenEventFingerprint,
            ComscoreHiddenEventInfoFingerprint,
            ComscoreUxActiveFingerprint,
            ComscoreUxInactiveFingerprint
        )) {
            fingerprint.method.addInstructions(0, "return-void")
        }

        // Must return TRUE: ContentProvider contract — false aborts provider
        // install and crashes FirebaseApp.getInstance(). True with an empty
        // body blocks all Firebase work without breaking the app.
        FirebaseInitProviderFingerprint.method.replaceInstructions(
            0,
            """
                const/4 v0, 0x1
                return v0
            """
        )
    }
}

@Suppress("unused")
val nytBypassConsentPatch = patch(
    name = "Bypass consent manager",
    description = "Neutralizes the Purr consent SDK: directive lookups return null " +
        "and the consent UI never offers to show, so no cookie/privacy popup or " +
        "blocking message appears.",
    default = true
) {
    compatibleWith(COMPATIBILITY_NYT)

    execute {
        PrivacyConfigurationGetDirectiveFingerprint.method.replaceInstructions(
            0,
            """
                const/4 v0, 0x0
                return-object v0
            """
        )

        PurrShouldShowConsentFingerprint.method.replaceInstructions(
            0,
            """
                const/4 v0, 0x0
                return v0
            """
        )
    }
}

// On-site messaging (OMA) upsell units. The provider builds the server unit
// list and gates each unit behind a boolean flag checked right after a
// SGET_OBJECT of the unit field; forcing the checked register to 0 turns the
// full-screen takeover and top-of-app banner off.
private const val MOBILE_UNIT = "Lcom/nytimes/onsitemessaging/core/MobileUnit;"
private val UPSELL_UNITS = listOf("MOBILE_NEWS_FSTO", "MOBILE_NEWS_TOP_APP")

private fun unitIndex(instructions: List<Instruction>, unit: String) =
    instructions.indexOfFirst {
        it.opcode == Opcode.SGET_OBJECT &&
            ((it as ReferenceInstruction).reference as FieldReference).let { field ->
                field.definingClass == MOBILE_UNIT && field.name == unit
            }
    }

// 11.98.0: OMAFormalMessageProvider's companion builds the list from the two
// flags it is passed.
internal object OmaUnitListLegacyFingerprint : Fingerprint(
    definingClass = "Lcom/nytimes/onsitemessaging/core/OMAFormalMessageProvider\$a;",
    returnType = "Ljava/util/List;",
    parameters = listOf("Lcom/nytimes/onsitemessaging/core/MigrationPhase;", "Z", "Z")
)

// 11.99.0+: the list is built inline in the (renamed) provider.
internal object OmaUnitListFingerprint : Fingerprint(
    custom = { method, classDef ->
        classDef.type.startsWith("Lcom/nytimes/onsitemessaging/core/") &&
            classDef.type != MOBILE_UNIT &&
            method.implementation?.instructions?.toList()?.let { instructions ->
                UPSELL_UNITS.all { unit ->
                    val index = unitIndex(instructions, unit)
                    index > 0 && instructions[index - 1].opcode == Opcode.IF_EQZ
                }
            } == true
    }
)

// 12.4.0+: the free-trial day-count bar. Its optional offer link is the last
// argument of the banner content builder; nulling it keeps only the count.
internal object FreeTrialBannerFingerprint : Fingerprint(
    strings = listOf("free-month-banner"),
    custom = { _, classDef ->
        classDef.type.startsWith("Lcom/nytimes/android/features/abovenavbanner/freemonth/")
    }
)

private fun Instruction.buildsBannerContent() = opcode == Opcode.INVOKE_DIRECT_RANGE &&
    ((this as ReferenceInstruction).reference as MethodReference).parameterTypes.map { it.toString() }
        .let { it.size == 6 && it.first() == "Ljava/util/List;" && it.last() == "I" }

@Suppress("unused")
val nytHideUpsellPopupsPatch = patch(
    name = "Hide upsell pop-ups",
    description = "Stops the full-screen subscription takeover and the promo " +
        "banner at the top of the app, and removes the offer link next to the " +
        "free trial's day-count bar.",
    default = true
) {
    compatibleWith(COMPATIBILITY_NYT)

    execute {
        // 11.98.0: .locals 0, so p2/p3 are v2/v3.
        OmaUnitListLegacyFingerprint.methodOrNull?.addInstructions(
            0,
            """
                const/4 p2, 0x0
                const/4 p3, 0x0
            """
        ) ?: OmaUnitListFingerprint.method.apply {
            val instructions = implementation!!.instructions.toList()
            // Insert from the last check back so earlier indexes stay valid.
            UPSELL_UNITS.map { unit -> unitIndex(instructions, unit) - 1 }
                .sortedDescending()
                .forEach { check ->
                    if (check < 0) throw PatchException("Upsell unit check not found")
                    val register = (instructions[check] as OneRegisterInstruction).registerA
                    addInstruction(check, "const/16 v$register, 0x0")
                }
        }

        FreeTrialBannerFingerprint.methodOrNull?.apply {
            val index = implementation!!.instructions.indexOfFirst { it.buildsBannerContent() }
            if (index < 0) throw PatchException("Free trial banner content not found")
            // New object first, then text, then the link.
            val link = (implementation!!.instructions.elementAt(index) as RegisterRangeInstruction).startRegister + 2
            addInstruction(index, "const/16 v$link, 0x0")
        }
    }
}

@Suppress("unused")
val nytSkipOnboardingPatch = patch(
    name = "Skip onboarding & offers",
    description = "Immediately finishes the launch onboarding flow and the " +
        "free-month offer interstitial instead of showing them.",
    default = true
) {
    compatibleWith(COMPATIBILITY_NYT)

    execute {
        // super.onCreate must run, otherwise Android throws SuperNotCalledException.
        val finishAndReturn =
            """
                invoke-super {p0, p1}, Landroid/app/Activity;->onCreate(Landroid/os/Bundle;)V
                invoke-virtual {p0}, Landroid/app/Activity;->finish()V
                return-void
            """
        ComposeOnboardingOnCreateFingerprint.method.addInstructions(0, finishAndReturn)
        PostFreeMonthInterstitialOnCreateFingerprint.method.addInstructions(0, finishAndReturn)
    }
}