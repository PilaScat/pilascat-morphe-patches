package app.pilascat.patches.x.wsj

import app.morphe.patcher.Fingerprint
import app.morphe.patcher.extensions.InstructionExtensions.addInstructions
import app.morphe.patcher.extensions.InstructionExtensions.replaceInstructions
import app.morphe.patcher.patch.patch
import app.pilascat.patches.shared.Constants.COMPATIBILITY_WSJ

// Google Mobile Ads: all display/interstitial surfaces boot through
// MobileAds.initialize; the auto-init ContentProvider must keep returning
// TRUE (ContentProvider contract) but skip the real initialization.
internal object MobileAdsInitializeFingerprint : Fingerprint(
    definingClass = "Lcom/google/android/gms/ads/MobileAds;",
    name = "initialize",
    returnType = "V",
    parameters = listOf("Landroid/content/Context;")
)

internal object MobileAdsInitializeListenerFingerprint : Fingerprint(
    definingClass = "Lcom/google/android/gms/ads/MobileAds;",
    name = "initialize",
    returnType = "V",
    parameters = listOf(
        "Landroid/content/Context;",
        "Lcom/google/android/gms/ads/initialization/OnInitializationCompleteListener;"
    )
)

internal object MobileAdsInitProviderFingerprint : Fingerprint(
    definingClass = "Lcom/google/android/gms/ads/MobileAdsInitProvider;",
    name = "onCreate",
    returnType = "Z",
    parameters = emptyList()
)

// Amazon AAX bidding SDK: initBidderSDK is the only network bootstrapper.
internal object AdRegistrationInitBidderFingerprint : Fingerprint(
    definingClass = "Lcom/amazon/device/ads/AdRegistration;",
    name = "initBidderSDK",
    returnType = "V",
    parameters = emptyList()
)

// AppsFlyer attribution SDK: in this build AppsFlyerLib.start() is native
// (no code to patch), so we kill the auto-init ContentProvider instead,
// which is what starts referrer/attribution collection at app launch.
internal object BaseReferrerInitProviderFingerprint : Fingerprint(
    definingClass = "Lcom/appsflyer/sdk_base/referrer/BaseReferrerInitProvider;",
    name = "onCreate",
    returnType = "Z",
    parameters = emptyList()
)

// Adobe Experience Cloud (ACP): every tracked action/state funnels through
// MobileCore.trackAction / trackState.
internal object MobileCoreTrackActionFingerprint : Fingerprint(
    definingClass = "Lcom/adobe/marketing/mobile/MobileCore;",
    name = "trackAction",
    returnType = "V",
    parameters = listOf("Ljava/lang/String;", "Ljava/util/Map;")
)

internal object MobileCoreTrackStateFingerprint : Fingerprint(
    definingClass = "Lcom/adobe/marketing/mobile/MobileCore;",
    name = "trackState",
    returnType = "V",
    parameters = listOf("Ljava/lang/String;", "Ljava/util/Map;")
)

internal object AnalyticsSendQueuedHitsFingerprint : Fingerprint(
    definingClass = "Lcom/adobe/marketing/mobile/Analytics;",
    name = "sendQueuedHits",
    returnType = "V",
    parameters = emptyList()
)

// Firebase auto-init: return TRUE with empty body (provider contract).
internal object FirebaseInitProviderFingerprint : Fingerprint(
    definingClass = "Lcom/google/firebase/provider/FirebaseInitProvider;",
    name = "onCreate",
    returnType = "Z",
    parameters = emptyList()
)

// Sourcepoint CMP: the two show* entry points render the GDPR/USNAT
// overlays; loadMessage() fetches the campaign, preload keeps a hidden
// WebView warm.
internal object ShowGDPRConsentViewFingerprint : Fingerprint(
    definingClass = "Lcom/dowjones/consent/util/SourcePointUtil;",
    name = "showGDPRConsentView",
    returnType = "V",
    parameters = emptyList()
)

internal object ShowUSNATConsentViewFingerprint : Fingerprint(
    definingClass = "Lcom/dowjones/consent/util/SourcePointUtil;",
    name = "showUSNATConsentView",
    returnType = "V",
    parameters = emptyList()
)

internal object PreloadWebViewConsentFingerprint : Fingerprint(
    definingClass = "Lcom/dowjones/consent/util/SourcePointUtil;",
    name = "preloadWebViewConsent",
    returnType = "V",
    parameters = listOf("Landroid/webkit/WebView;")
)

internal object LoadMessageFingerprint : Fingerprint(
    definingClass = "Lcom/sourcepoint/cmplibrary/SpConsentLibImpl;",
    name = "loadMessage",
    returnType = "V",
    parameters = emptyList()
)

// Paywall / entitlement gates (Dow Jones "content access" pipeline).
internal object HasPrimaryAccessFingerprint : Fingerprint(
    definingClass = "Lcom/dowjones/accesscontrol/DJAccessControlService;",
    name = "hasPrimaryAccess",
    returnType = "Z",
    parameters = emptyList()
)

internal object IsRegistrationGatedFingerprint : Fingerprint(
    definingClass = "Lcom/dowjones/accesscontrol/DJAccessControlService;",
    name = "isRegistrationGated",
    returnType = "Z",
    parameters = emptyList()
)

// NB: DjUser$AuthDataHolder.hasAccess(Set) is abstract (no code) — cannot
// be patched; AnonymousSubscriber implementations carry the real logic.
internal object AnonymousSubscriberHasAccessFingerprint : Fingerprint(
    definingClass = "Lcom/dowjones/model/user/DjUser\$AnonymousSubscriber;",
    name = "hasAccess",
    returnType = "Z",
    parameters = listOf("Ljava/util/Set;")
)

internal object AnonymousHasPrimaryAccessFingerprint : Fingerprint(
    definingClass = "Lcom/dowjones/model/user/DjUser\$AnonymousSubscriber;",
    name = "getHasPrimaryAccess",
    returnType = "Z",
    parameters = emptyList()
)

// Server-side paywall verdict: forcing this getter true routes the article
// renderer down the "allowed" branch regardless of the response.
internal object PaywallDecisionAccessGrantedFingerprint : Fingerprint(
    definingClass = "Lcom/dowjones/paywall/content_access/data/domain/PaywallDecision;",
    name = "getAccessGranted",
    returnType = "Z",
    parameters = emptyList()
)

@Suppress("unused")
val wsjUnlockPremiumPatch = patch(
    name = "Unlock premium",
    description = "Forces every local entitlement and access check to succeed and " +
        "the server paywall verdict to 'granted', unlocking the full paywall " +
        "and subscriber-only articles.",
    default = true
) {
    compatibleWith(COMPATIBILITY_WSJ)

    execute {
        for (fingerprint in listOf(
            HasPrimaryAccessFingerprint,
            AnonymousSubscriberHasAccessFingerprint,
            AnonymousHasPrimaryAccessFingerprint,
            PaywallDecisionAccessGrantedFingerprint
        )) {
            fingerprint.method.replaceInstructions(
                0,
                """
                    const/4 v0, 0x1
                    return v0
                """
            )
        }

        // Registration gate must report FALSE.
        IsRegistrationGatedFingerprint.method.replaceInstructions(
            0,
            """
                const/4 v0, 0x0
                return v0
            """
        )
    }
}

@Suppress("unused")
val wsjRemoveAdsPatch = patch(
    name = "Remove ads",
    description = "Disables Google Mobile Ads initialization and the Amazon AAX " +
        "bidder bootstrap, so no ad is ever requested or rendered.",
    default = true
) {
    compatibleWith(COMPATIBILITY_WSJ)

    execute {
        for (fingerprint in listOf(
            MobileAdsInitializeFingerprint,
            MobileAdsInitializeListenerFingerprint,
            AdRegistrationInitBidderFingerprint
        )) {
            fingerprint.method.addInstructions(0, "return-void")
        }

        // Provider contract: TRUE with an empty body blocks auto-init safely.
        MobileAdsInitProviderFingerprint.method.replaceInstructions(
            0,
            """
                const/4 v0, 0x1
                return v0
            """
        )
    }
}

@Suppress("unused")
val wsjBlockTrackingPatch = patch(
    name = "Block data collection",
    description = "No-ops AppsFlyer attribution, Adobe Experience Cloud " +
        "tracking and Firebase auto-initialization, so no analytics data " +
        "leaves the device.",
    default = true
) {
    compatibleWith(COMPATIBILITY_WSJ)

    execute {
        for (fingerprint in listOf(
            MobileCoreTrackActionFingerprint,
            MobileCoreTrackStateFingerprint,
            AnalyticsSendQueuedHitsFingerprint
        )) {
            fingerprint.method.addInstructions(0, "return-void")
        }

        // AppsFlyer referrer collector: return TRUE (provider contract).
        BaseReferrerInitProviderFingerprint.method.replaceInstructions(
            0,
            """
                const/4 v0, 0x1
                return v0
            """
        )

        // Must return TRUE: ContentProvider contract — false aborts provider
        // install and crashes FirebaseApp.getInstance().
        FirebaseInitProviderFingerprint.method.replaceInstructions(
            0,
            """
                const/4 v0, 0x1
                return v0
            """
        )
    }
}

// Polymarket prediction-market story cards: the flag exists in two layers.
// 1. The data-class getter StoryCardsFeatureFlags.isPolymarketTopStoriesEnabled()Z.
internal object PolymarketFlagFingerprint : Fingerprint(
    name = "isPolymarketTopStoriesEnabled",
    returnType = "Z",
    parameters = emptyList(),
    custom = { _, classDef ->
        classDef.type.startsWith("Lcom/dowjones/storycard/")
    }
)

// 2. The reactive layer: DJStoryCardFlagsMediator exposes the same flag as
// a StateFlow<Boolean> property (getter returns ()Lkotlinx/coroutines/flow/StateFlow;).
// The value is seeded once in <init>; we replace the getter body with a
// fresh StateFlow seeded with false so every collector sees "off".
internal object PolymarketFlagFlowFingerprint : Fingerprint(
    name = "isPolymarketTopStoriesEnabled",
    returnType = "Lkotlinx/coroutines/flow/StateFlow;",
    parameters = emptyList(),
    custom = { _, classDef ->
        classDef.type.startsWith("Lcom/dowjones/storycardadapter/")
    }
)

@Suppress("unused")
val wsjHidePredictionMarketsPatch = patch(
    name = "Hide prediction markets",
    description = "Forces the Polymarket top-stories feature flag to false, " +
        "removing prediction-market cards from the WSJ story feed.",
    default = true
) {
    compatibleWith(COMPATIBILITY_WSJ)

    execute {
        // Data-class getter: plain false.
        PolymarketFlagFingerprint.method.addInstructions(
            0,
            """
                const/4 v0, 0x0
                return v0
            """
        )

        // StateFlow getter: a fresh MutableStateFlow seeded with false.
        PolymarketFlagFlowFingerprint.method.addInstructions(
            0,
            """
                sget-object v0, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;
                invoke-static {v0}, Lkotlinx/coroutines/flow/StateFlowKt;->MutableStateFlow(Ljava/lang/Object;)Lkotlinx/coroutines/flow/MutableStateFlow;
                move-result-object v0
                invoke-static {v0}, Lkotlinx/coroutines/flow/FlowKt;->asStateFlow(Lkotlinx/coroutines/flow/MutableStateFlow;)Lkotlinx/coroutines/flow/StateFlow;
                move-result-object v0
                return-object v0
            """
        )
    }
}

@Suppress("unused")
val wsjBypassConsentPatch = patch(
    name = "Bypass consent manager",
    description = "Neutralizes the Sourcepoint CMP: consent overlays are never " +
        "shown, the campaign message is never loaded and the hidden consent " +
        "WebView is not preloaded.",
    default = true
) {
    compatibleWith(COMPATIBILITY_WSJ)

    execute {
        for (fingerprint in listOf(
            ShowGDPRConsentViewFingerprint,
            ShowUSNATConsentViewFingerprint,
            PreloadWebViewConsentFingerprint,
            LoadMessageFingerprint
        )) {
            fingerprint.method.addInstructions(0, "return-void")
        }
    }
}