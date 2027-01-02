package app.pilascat.patches.x.corriere

import app.morphe.patcher.Fingerprint
import app.morphe.patcher.extensions.InstructionExtensions.addInstructions
import app.morphe.patcher.patch.patch
import app.pilascat.patches.shared.Constants.COMPATIBILITY_CORRIERE

// --------------------------------------------------------------
// Fingerprint definitions (verified on Corriere 8.9.20 dex)
// --------------------------------------------------------------

// AppsFlyer: in this build AppsFlyerLib is an abstract facade
// (all methods without code); the compiled implementation lives
// in the obfuscated AFa1tSDK class.
private val AppsFlyerStart = Fingerprint(
    definingClass = "Lcom/appsflyer/internal/AFa1tSDK;",
    name = "start",
    parameters = listOf(
        "Landroid/content/Context;",
        "Ljava/lang/String;",
        "Lcom/appsflyer/attribution/AppsFlyerRequestListener;"
    )
)
private val AppsFlyerLogEvent = Fingerprint(
    definingClass = "Lcom/appsflyer/internal/AFa1tSDK;",
    name = "logEvent",
    parameters = listOf(
        "Landroid/content/Context;",
        "Ljava/lang/String;",
        "Ljava/util/Map;",
        "Lcom/appsflyer/attribution/AppsFlyerRequestListener;"
    )
)
private val AppsFlyerInit = Fingerprint(
    definingClass = "Lcom/appsflyer/internal/AFa1tSDK;",
    name = "init",
    parameters = listOf(
        "Ljava/lang/String;",
        "Lcom/appsflyer/AppsFlyerConversionListener;",
        "Landroid/content/Context;"
    )
)

// Adobe MobileCore
private val AdobeConfigure = Fingerprint(
    definingClass = "Lcom/adobe/marketing/mobile/MobileCore;",
    name = "configureWithAppID",
    parameters = listOf("Ljava/lang/String;")
)
private val AdobeDispatch = Fingerprint(
    definingClass = "Lcom/adobe/marketing/mobile/MobileCore;",
    name = "dispatchEvent",
    parameters = listOf("Lcom/adobe/marketing/mobile/Event;")
)
private val AdobeCollectPii = Fingerprint(
    definingClass = "Lcom/adobe/marketing/mobile/MobileCore;",
    name = "collectPii",
    parameters = listOf("Ljava/util/Map;")
)
private val AdobeCollectLaunch = Fingerprint(
    definingClass = "Lcom/adobe/marketing/mobile/MobileCore;",
    name = "collectLaunchInfo",
    parameters = listOf("Landroid/app/Activity;")
)
private val AdobeCollectMessage = Fingerprint(
    definingClass = "Lcom/adobe/marketing/mobile/MobileCore;",
    name = "collectMessageInfo",
    parameters = listOf("Ljava/util/Map;")
)

// Didomi consent
private val DidomiInit = Fingerprint(
    definingClass = "Lit/rcs/corriere/core/common/consent/DidomiManager;",
    name = "init",
    parameters = listOf("Landroid/app/Application;")
)
private val DidomiCheckUserConsent = Fingerprint(
    definingClass = "Lit/rcs/corriere/core/common/consent/DidomiManager;",
    name = "checkUserConsent",
    returnType = "Z",
    parameters = emptyList()
)
private val DidomiShouldCollect = Fingerprint(
    definingClass = "Lit/rcs/corriere/core/common/consent/DidomiManager;",
    name = "shouldCollectConsent",
    returnType = "Z",
    parameters = emptyList()
)
private val DidomiNavTracking = Fingerprint(
    definingClass = "Lit/rcs/corriere/core/common/consent/DidomiManager;",
    name = "isNavigationTrackingAllowed",
    returnType = "Z",
    parameters = emptyList()
)
private val PermutiveNavTracking = Fingerprint(
    definingClass = "Lit/rcs/corriere/core/permutive/consent/PermutiveConsentGate;",
    name = "isNavigationTrackingAllowed",
    returnType = "Z",
    parameters = emptyList()
)

// GAM interstitial ads
private val InterstitialPreCheck = Fingerprint(
    definingClass = "Lit/rcs/corriere/core/adv/gam/DefaultInterstitialAdvService;",
    name = "preCheck",
    returnType = "Ljava/lang/Boolean;",
    parameters = listOf("Lit/rcs/corriere/core/adv/api/InterstitialAdRequest;")
)
private val InterstitialShow = Fingerprint(
    definingClass = "Lit/rcs/corriere/core/adv/gam/DefaultInterstitialAdHandle;",
    name = "show",
    parameters = listOf("Landroid/app/Activity;")
)

// Piano paywall / subscription state
private val EvaluateArticleAccess = Fingerprint(
    definingClass = "Lit/rcs/corriere/core/data/article/usecase/EvaluateArticleAccessUseCase;",
    name = "invoke",
    returnType = "Lit/rcs/corriere/core/domain/article/model/ArticleAccessDecision;",
    parameters = listOf(
        "Lit/rcs/corriere/core/domain/article/model/PriceType;",
        "Lit/rcs/corriere/core/inapp/model/subscription/Subscriptions;"
    )
)
private val SubscriptionAccessResultCanAccess = Fingerprint(
    definingClass = "Lit/rcs/corriere/core/domain/webview/subscription/SubscriptionAccessResult;",
    name = "getCanAccess",
    returnType = "Z",
    parameters = emptyList()
)
private val SubscriptionStateCanAccess = Fingerprint(
    definingClass = "Lit/rcs/corriere/core/domain/subscription/model/SubscriptionState;",
    name = "getCanAccess",
    returnType = "Z",
    parameters = emptyList()
)
private val SubscriptionStateIsSubscribed = Fingerprint(
    definingClass = "Lit/rcs/corriere/core/domain/subscription/model/SubscriptionState;",
    name = "isSubscribed",
    returnType = "Z",
    parameters = emptyList()
)
private val SubscriptionStateHasAny = Fingerprint(
    definingClass = "Lit/rcs/corriere/core/domain/subscription/model/SubscriptionState;",
    name = "getHasAnySubscription",
    returnType = "Z",
    parameters = emptyList()
)
private val SubscriptionStateHasFreeRead = Fingerprint(
    definingClass = "Lit/rcs/corriere/core/domain/subscription/model/SubscriptionState;",
    name = "getHasFreeReadEntitlement",
    returnType = "Z",
    parameters = emptyList()
)
private val SubscriptionStateHasGames = Fingerprint(
    definingClass = "Lit/rcs/corriere/core/domain/subscription/model/SubscriptionState;",
    name = "getHasGamesEntitlement",
    returnType = "Z",
    parameters = emptyList()
)

private const val ARTICLE_OPEN = "Lit/rcs/corriere/core/domain/article/model/ArticleAccessDecision\$Open;"

// --------------------------------------------------------------
// Patches
// --------------------------------------------------------------

@Suppress("unused")
val corriereBlockTrackingPatch = patch(
    name = "Block data collection",
    description = "Prevents AppsFlyer and Adobe SDK from starting and sending analytics events.",
    default = true
) {
    compatibleWith(COMPATIBILITY_CORRIERE)

    execute {
        AppsFlyerStart.method.addInstructions(0, "return-void")
        AppsFlyerLogEvent.method.addInstructions(0, "return-void")
        // init() returns the AppsFlyerLib instance: keep the chain alive
        // by returning the (now inert) singleton.
        AppsFlyerInit.method.addInstructions(
            0,
            "invoke-static {}, Lcom/appsflyer/AppsFlyerLib;->getInstance()Lcom/appsflyer/AppsFlyerLib;\n" +
                "move-result-object v1\nreturn-object v1"
        )

        AdobeConfigure.method.addInstructions(0, "return-void")
        AdobeDispatch.method.addInstructions(0, "return-void")
        AdobeCollectPii.method.addInstructions(0, "return-void")
        AdobeCollectLaunch.method.addInstructions(0, "return-void")
        AdobeCollectMessage.method.addInstructions(0, "return-void")
    }
}

@Suppress("unused")
val corriereBypassConsentPatch = patch(
    name = "Bypass consent prompts",
    description = "Disables Didomi SDK initialization and reports consent as always granted, hiding cookie banners.",
    default = true
) {
    compatibleWith(COMPATIBILITY_CORRIERE)

    execute {
        DidomiInit.method.addInstructions(0, "return-void")
        DidomiCheckUserConsent.method.addInstructions(0, "const/4 v0, 0x1\nreturn v0")
        DidomiShouldCollect.method.addInstructions(0, "const/4 v0, 0x0\nreturn v0")
        DidomiNavTracking.method.addInstructions(0, "const/4 v0, 0x1\nreturn v0")
        PermutiveNavTracking.method.addInstructions(0, "const/4 v0, 0x1\nreturn v0")
    }
}

@Suppress("unused")
val corriereRemoveAdsPatch = patch(
    name = "Remove ads",
    description = "Blocks GAM interstitial ads pre-check and display.",
    default = true
) {
    compatibleWith(COMPATIBILITY_CORRIERE)

    execute {
        InterstitialPreCheck.method.addInstructions(0, "const/4 v0, 0x0\nreturn-object v0")
        InterstitialShow.method.addInstructions(0, "return-void")
    }
}

@Suppress("unused")
val corriereUnlockPremiumPatch = patch(
    name = "Unlock premium content",
    description = "Forces Piano paywall and subscription state to grant access to all premium articles and features.",
    default = true
) {
    compatibleWith(COMPATIBILITY_CORRIERE)

    execute {
        EvaluateArticleAccess.method.addInstructions(
            0,
            "sget-object v0, $ARTICLE_OPEN->INSTANCE:$ARTICLE_OPEN\nreturn-object v0"
        )
        SubscriptionAccessResultCanAccess.method.addInstructions(0, "const/4 v0, 0x1\nreturn v0")
        SubscriptionStateCanAccess.method.addInstructions(0, "const/4 v0, 0x1\nreturn v0")
        SubscriptionStateIsSubscribed.method.addInstructions(0, "const/4 v0, 0x1\nreturn v0")
        SubscriptionStateHasAny.method.addInstructions(0, "const/4 v0, 0x1\nreturn v0")
        SubscriptionStateHasFreeRead.method.addInstructions(0, "const/4 v0, 0x1\nreturn v0")
        SubscriptionStateHasGames.method.addInstructions(0, "const/4 v0, 0x1\nreturn v0")
    }
}