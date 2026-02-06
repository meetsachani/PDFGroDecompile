package com.moloco.sdk.publisher;

import android.content.Context;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.ironsource.ne;
import com.moloco.sdk.BuildConfig;
import com.moloco.sdk.C4968Oooo00o;
import com.moloco.sdk.C4983OoooOoO;
import com.moloco.sdk.C4984OoooOoo;
import com.moloco.sdk.C4987OooooO0;
import com.moloco.sdk.C4988OooooOO;
import com.moloco.sdk.internal.MolocoLogger;
import com.moloco.sdk.internal.configs.Wja3o2vx62;
import com.moloco.sdk.internal.publisher.C6887OooO0oo;
import com.moloco.sdk.internal.publisher.OooOo00;
import com.moloco.sdk.internal.publisher.eyd3OXAZgV;
import com.moloco.sdk.internal.services.C6898OooO0Oo;
import com.moloco.sdk.internal.services.bidtoken.R7N8DF4OVS;
import com.moloco.sdk.internal.services.g$b;
import com.moloco.sdk.publisher.MolocoAdError;
import com.moloco.sdk.publisher.init.MolocoInitParams;
import com.moloco.sdk.service_locator.BsUTWEAMAI;
import com.moloco.sdk.service_locator.OooO0O0;
import com.moloco.sdk.service_locator.OyIbF7L6XB;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import kotlin.HISPj7KHQ7;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineStart;
import oOOO0O0O.o0000O0.DxDJysLV5r;
import oOOO0O0O.o0o00oo0.C6147OoooOOo;
import oOOO0O0O.oO0oO0.C8181OooOO0o;
import oOOO0O0O.oO0oO00o.C8218SJowARcXwM;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOo00.C8337OooOOo0;
import oOOO0O0O.oO0oOoO0.C8365OooOo0;
import oOOO0O0O.oO0oOoO0.C8374OooOooO;
import oOOO0O0O.oO0oOoO0.C8395OoooOoO;
import oOOO0O0O.oO0oo00O.C8562OooO0oo;
import oOOO0O0O.oOo00OoO.C9869SJowARcXwM;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class Moloco {
    public static final int $stable = 8;
    @NotNull
    public static final Moloco INSTANCE = new Moloco();
    @NotNull
    private static final C8218SJowARcXwM adCreator$delegate = HISPj7KHQ7.Wja3o2vx62(Moloco$adCreator$2.INSTANCE);
    @NotNull
    private static final C8218SJowARcXwM bidTokenHandler$delegate = HISPj7KHQ7.Wja3o2vx62(Moloco$bidTokenHandler$2.INSTANCE);
    @Nullable
    private static C8395OoooOoO initJob;
    @Nullable
    private static MolocoInitParams initParams;
    @NotNull
    private static final C8218SJowARcXwM initializationHandler$delegate = HISPj7KHQ7.Wja3o2vx62(Moloco$initializationHandler$2.INSTANCE);
    @NotNull
    private static final C8365OooOo0 scope = C6887OooO0oo.HISPj7KHQ7(C8562OooO0oo.HISPj7KHQ7);

    static {
        int i = C8374OooOooO.HISPj7KHQ7;
    }

    private Moloco() {
    }

    public static final void createBanner(@NotNull String str, @Nullable String str2, @NotNull Function2<? super Banner, ? super MolocoAdError.AdCreateError, Unit> function2) {
        C8255OooO0o0.OooOOO0(str, "adUnitId");
        C8255OooO0o0.OooOOO0(function2, "callback");
        MolocoLogger molocoLogger = MolocoLogger.INSTANCE;
        MolocoLogger.info$default(molocoLogger, "Moloco", "[Thread id: " + Thread.currentThread().getId() + ", name: " + Thread.currentThread().getName() + "] Creating banner async for adUnitId: " + str, (Throwable) null, false, 12, (Object) null);
        kotlinx.coroutines.HISPj7KHQ7.SJowARcXwM(scope, (C9869SJowARcXwM) null, (CoroutineStart) null, new Moloco$createBanner$1(str, str2, function2, (C9872eyd3OXAZgV<? super Moloco$createBanner$1>) null), 3);
    }

    public static /* synthetic */ void createBanner$default(String str, String str2, Function2 function2, int i, Object obj) {
        if ((i & 2) != 0) {
            str2 = null;
        }
        createBanner(str, str2, function2);
    }

    public static final void createBannerTablet(@NotNull String str, @Nullable String str2, @NotNull Function2<? super Banner, ? super MolocoAdError.AdCreateError, Unit> function2) {
        C8255OooO0o0.OooOOO0(str, "adUnitId");
        C8255OooO0o0.OooOOO0(function2, "callback");
        MolocoLogger molocoLogger = MolocoLogger.INSTANCE;
        MolocoLogger.info$default(molocoLogger, "Moloco", "[Thread id: " + Thread.currentThread().getId() + ", name: " + Thread.currentThread().getName() + "] Creating banner tablet async for adUnitId: " + str, (Throwable) null, false, 12, (Object) null);
        kotlinx.coroutines.HISPj7KHQ7.SJowARcXwM(scope, (C9869SJowARcXwM) null, (CoroutineStart) null, new Moloco$createBannerTablet$1(str, str2, function2, (C9872eyd3OXAZgV<? super Moloco$createBannerTablet$1>) null), 3);
    }

    public static /* synthetic */ void createBannerTablet$default(String str, String str2, Function2 function2, int i, Object obj) {
        if ((i & 2) != 0) {
            str2 = null;
        }
        createBannerTablet(str, str2, function2);
    }

    public static final void createInterstitial(@NotNull String str, @Nullable String str2, @NotNull Function2<? super InterstitialAd, ? super MolocoAdError.AdCreateError, Unit> function2) {
        C8255OooO0o0.OooOOO0(str, "adUnitId");
        C8255OooO0o0.OooOOO0(function2, "callback");
        MolocoLogger molocoLogger = MolocoLogger.INSTANCE;
        MolocoLogger.info$default(molocoLogger, "Moloco", "[Thread id: " + Thread.currentThread().getId() + ", name: " + Thread.currentThread().getName() + "] Creating interstitial ad for mediation async for adUnitId: " + str, (Throwable) null, false, 12, (Object) null);
        kotlinx.coroutines.HISPj7KHQ7.SJowARcXwM(scope, (C9869SJowARcXwM) null, (CoroutineStart) null, new Moloco$createInterstitial$1(str, str2, function2, (C9872eyd3OXAZgV<? super Moloco$createInterstitial$1>) null), 3);
    }

    public static /* synthetic */ void createInterstitial$default(String str, String str2, Function2 function2, int i, Object obj) {
        if ((i & 2) != 0) {
            str2 = null;
        }
        createInterstitial(str, str2, function2);
    }

    public static final void createMREC(@NotNull String str, @Nullable String str2, @NotNull Function2<? super Banner, ? super MolocoAdError.AdCreateError, Unit> function2) {
        C8255OooO0o0.OooOOO0(str, "adUnitId");
        C8255OooO0o0.OooOOO0(function2, "callback");
        MolocoLogger molocoLogger = MolocoLogger.INSTANCE;
        MolocoLogger.info$default(molocoLogger, "Moloco", "[Thread id: " + Thread.currentThread().getId() + ", name: " + Thread.currentThread().getName() + "] Creating banner MREC async for adUnitId: " + str, (Throwable) null, false, 12, (Object) null);
        kotlinx.coroutines.HISPj7KHQ7.SJowARcXwM(scope, (C9869SJowARcXwM) null, (CoroutineStart) null, new Moloco$createMREC$1(str, str2, function2, (C9872eyd3OXAZgV<? super Moloco$createMREC$1>) null), 3);
    }

    public static /* synthetic */ void createMREC$default(String str, String str2, Function2 function2, int i, Object obj) {
        if ((i & 2) != 0) {
            str2 = null;
        }
        createMREC(str, str2, function2);
    }

    public static final void createNativeAd(@NotNull String str, @Nullable String str2, @NotNull Function2<? super NativeAd, ? super MolocoAdError.AdCreateError, Unit> function2) {
        C8255OooO0o0.OooOOO0(str, "adUnitId");
        C8255OooO0o0.OooOOO0(function2, "callback");
        MolocoLogger molocoLogger = MolocoLogger.INSTANCE;
        MolocoLogger.info$default(molocoLogger, "Moloco", "[Thread id: " + Thread.currentThread().getId() + ", name: " + Thread.currentThread().getName() + "] Creating native ad for mediation async for adUnitId: " + str, (Throwable) null, false, 12, (Object) null);
        kotlinx.coroutines.HISPj7KHQ7.SJowARcXwM(scope, (C9869SJowARcXwM) null, (CoroutineStart) null, new Moloco$createNativeAd$1(str, str2, function2, (C9872eyd3OXAZgV<? super Moloco$createNativeAd$1>) null), 3);
    }

    public static /* synthetic */ void createNativeAd$default(String str, String str2, Function2 function2, int i, Object obj) {
        if ((i & 2) != 0) {
            str2 = null;
        }
        createNativeAd(str, str2, function2);
    }

    public static final void createRewardedInterstitial(@NotNull String str, @Nullable String str2, @NotNull Function2<? super RewardedInterstitialAd, ? super MolocoAdError.AdCreateError, Unit> function2) {
        C8255OooO0o0.OooOOO0(str, "adUnitId");
        C8255OooO0o0.OooOOO0(function2, "callback");
        MolocoLogger molocoLogger = MolocoLogger.INSTANCE;
        MolocoLogger.info$default(molocoLogger, "Moloco", "[Thread id: " + Thread.currentThread().getId() + ", name: " + Thread.currentThread().getName() + "] Creating rewarded ad for mediation async for adUnitId: " + str, (Throwable) null, false, 12, (Object) null);
        kotlinx.coroutines.HISPj7KHQ7.SJowARcXwM(scope, (C9869SJowARcXwM) null, (CoroutineStart) null, new Moloco$createRewardedInterstitial$1(str, str2, function2, (C9872eyd3OXAZgV<? super Moloco$createRewardedInterstitial$1>) null), 3);
    }

    public static /* synthetic */ void createRewardedInterstitial$default(String str, String str2, Function2 function2, int i, Object obj) {
        if ((i & 2) != 0) {
            str2 = null;
        }
        createRewardedInterstitial(str, str2, function2);
    }

    /* access modifiers changed from: private */
    public final eyd3OXAZgV getAdCreator() {
        return (eyd3OXAZgV) adCreator$delegate.getValue();
    }

    @Nullable
    public static final String getBidRequestEndpoint() {
        String Wja3o2vx62;
        C4988OooooOO oooooOO = INSTANCE.getInitializationHandler().DxDJysLV5r;
        if (oooooOO == null || (Wja3o2vx62 = oooooOO.Wja3o2vx62()) == null) {
            return null;
        }
        return (C8337OooOOo0.o0ooOOo(Wja3o2vx62, "http://", false) || C8337OooOOo0.o0ooOOo(Wja3o2vx62, "https://", false)) ? Wja3o2vx62 : "https://".concat(Wja3o2vx62);
    }

    public static /* synthetic */ void getBidRequestEndpoint$annotations() {
    }

    public static final void getBidToken(@NotNull Context context, @NotNull MolocoBidTokenListener molocoBidTokenListener) {
        C8255OooO0o0.OooOOO0(context, "context");
        C8255OooO0o0.OooOOO0(molocoBidTokenListener, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        DxDJysLV5r.eyd3OXAZgV(context);
        MolocoLogger molocoLogger = MolocoLogger.INSTANCE;
        MolocoLogger.info$default(molocoLogger, "Moloco", "[Thread id: " + Thread.currentThread().getId() + ", name: " + Thread.currentThread().getName() + "] Fetching bid token", (Throwable) null, false, 12, (Object) null);
        kotlinx.coroutines.HISPj7KHQ7.SJowARcXwM(com.moloco.sdk.internal.scheduling.HISPj7KHQ7.HISPj7KHQ7, (C9869SJowARcXwM) null, (CoroutineStart) null, new Moloco$getBidToken$1(molocoBidTokenListener, (C9872eyd3OXAZgV<? super Moloco$getBidToken$1>) null), 3);
    }

    /* access modifiers changed from: private */
    public final R7N8DF4OVS getBidTokenHandler() {
        return (R7N8DF4OVS) bidTokenHandler$delegate.getValue();
    }

    public static /* synthetic */ void getInitJob$annotations() {
    }

    public static /* synthetic */ void getInitParams$annotations() {
    }

    /* access modifiers changed from: private */
    public final OooOo00 getInitializationHandler() {
        return (OooOo00) initializationHandler$delegate.getValue();
    }

    public static final void initialize(@NotNull MolocoInitParams molocoInitParams) {
        C8255OooO0o0.OooOOO0(molocoInitParams, "initParam");
        initialize$default(molocoInitParams, (MolocoInitializationListener) null, 2, (Object) null);
    }

    public static /* synthetic */ void initialize$default(MolocoInitParams molocoInitParams, MolocoInitializationListener molocoInitializationListener, int i, Object obj) {
        if ((i & 2) != 0) {
            molocoInitializationListener = null;
        }
        initialize(molocoInitParams, molocoInitializationListener);
    }

    /* access modifiers changed from: private */
    public final void initializeAndroidClientMetrics(MolocoInitParams molocoInitParams) {
        String str;
        getInitializationHandler().getClass();
        try {
            OyIbF7L6XB.Wja3o2vx62();
            com.moloco.sdk.internal.configs.HISPj7KHQ7 hISPj7KHQ7 = Wja3o2vx62.HISPj7KHQ7;
            com.moloco.sdk.acm.HISPj7KHQ7 hISPj7KHQ72 = com.moloco.sdk.acm.HISPj7KHQ7.HISPj7KHQ7;
            String appKey = molocoInitParams.getAppKey();
            String str2 = hISPj7KHQ7.HISPj7KHQ7;
            Context appContext = molocoInitParams.getAppContext();
            long j = (long) hISPj7KHQ7.Wja3o2vx62;
            Pair pair = new Pair("AppKey", molocoInitParams.getAppKey());
            Pair pair2 = new Pair("AppBundle", BsUTWEAMAI.HISPj7KHQ7().HISPj7KHQ7().HISPj7KHQ7);
            Pair pair3 = new Pair("AppVersion", BsUTWEAMAI.HISPj7KHQ7().HISPj7KHQ7().Wja3o2vx62);
            Pair pair4 = new Pair("SdkVersion", BuildConfig.SDK_VERSION_NAME);
            BsUTWEAMAI.Wja3o2vx62().HISPj7KHQ7();
            Pair pair5 = new Pair("OS", "android");
            Pair pair6 = new Pair(ne.F, BsUTWEAMAI.Wja3o2vx62().HISPj7KHQ7().BsUTWEAMAI);
            MediationInfo mediationInfo$moloco_sdk_release = getMediationInfo$moloco_sdk_release();
            if (mediationInfo$moloco_sdk_release == null || (str = mediationInfo$moloco_sdk_release.getName()) == null) {
                str = "";
            }
            com.moloco.sdk.acm.HISPj7KHQ7.OooO0o(new com.moloco.sdk.acm.R7N8DF4OVS(appKey, str2, appContext, j, kotlin.collections.HISPj7KHQ7.SJowARcXwM(pair, pair2, pair3, pair4, pair5, pair6, new Pair("Mediator", str))));
        } catch (IllegalStateException unused) {
            MolocoLogger.warn$default(MolocoLogger.INSTANCE, "Moloco", "ACM cannot be initialized as Moloco SDK cannot be initialized", (Throwable) null, false, 12, (Object) null);
        }
    }

    public static final boolean isInitialized() {
        return INSTANCE.getInitializationHandler().eyd3OXAZgV.getValue() == Initialization.SUCCESS;
    }

    public static /* synthetic */ void isInitialized$annotations() {
    }

    private final void logMolocoInfo(MolocoInitParams molocoInitParams) {
        MolocoLogger molocoLogger = MolocoLogger.INSTANCE;
        MolocoLogger molocoLogger2 = molocoLogger;
        MolocoLogger.info$default(molocoLogger2, "Moloco", "=====================================", (Throwable) null, false, 12, (Object) null);
        MolocoLogger.info$default(molocoLogger2, "Moloco", "Moloco SDK initializing", (Throwable) null, false, 12, (Object) null);
        MolocoLogger.info$default(molocoLogger2, "Moloco", "SDK Version: 3.12.0", (Throwable) null, false, 12, (Object) null);
        MolocoLogger.info$default(molocoLogger, "Moloco", "Mediation: " + molocoInitParams.getMediationInfo().getName(), (Throwable) null, false, 12, (Object) null);
        MolocoLogger molocoLogger3 = molocoLogger;
        MolocoLogger.info$default(molocoLogger3, "Moloco", "isInitialized: " + isInitialized(), (Throwable) null, false, 12, (Object) null);
        MolocoLogger.info$default(molocoLogger3, "Moloco", "=====================================", (Throwable) null, false, 12, (Object) null);
    }

    /* access modifiers changed from: private */
    public final void processInitConfigs(C4988OooooOO oooooOO) {
        LinkedHashMap linkedHashMap;
        com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.OyIbF7L6XB oyIbF7L6XB;
        com.moloco.sdk.internal.configs.HISPj7KHQ7 hISPj7KHQ7;
        if (oooooOO.OooO0Oo()) {
            C4983OoooOoO R7N8DF4OVS = oooooOO.R7N8DF4OVS();
            MolocoLogger molocoLogger = MolocoLogger.INSTANCE;
            MolocoLogger molocoLogger2 = molocoLogger;
            MolocoLogger.debug$default(molocoLogger2, "Moloco", "Init response has eventCollectionConfig", false, 4, (Object) null);
            MolocoLogger.debug$default(molocoLogger2, "Moloco", "eventCollectionConfig:", false, 4, (Object) null);
            MolocoLogger.debug$default(molocoLogger, "Moloco", "eventCollectionEnabled: " + R7N8DF4OVS.BsUTWEAMAI(), false, 4, (Object) null);
            MolocoLogger.debug$default(molocoLogger, "Moloco", "mrefCollectionEnabled: " + R7N8DF4OVS.R7N8DF4OVS(), false, 4, (Object) null);
            MolocoLogger.debug$default(molocoLogger, "Moloco", "appFgUrl: " + R7N8DF4OVS.eyd3OXAZgV(), false, 4, (Object) null);
            MolocoLogger.debug$default(molocoLogger, "Moloco", "appBgUrl: " + R7N8DF4OVS.Wja3o2vx62(), false, 4, (Object) null);
            com.moloco.sdk.internal.services.events.eyd3OXAZgV eyd3oxazgv = (com.moloco.sdk.internal.services.events.eyd3OXAZgV) OooO0O0.eyd3OXAZgV.getValue();
            boolean BsUTWEAMAI = R7N8DF4OVS.BsUTWEAMAI();
            boolean R7N8DF4OVS2 = R7N8DF4OVS.R7N8DF4OVS();
            String eyd3OXAZgV = R7N8DF4OVS.eyd3OXAZgV();
            C8255OooO0o0.OooOO0o(eyd3OXAZgV, "appForegroundTrackingUrl");
            String Wja3o2vx62 = R7N8DF4OVS.Wja3o2vx62();
            C8255OooO0o0.OooOO0o(Wja3o2vx62, "appBackgroundTrackingUrl");
            eyd3oxazgv.getClass();
            eyd3oxazgv.HISPj7KHQ7 = new com.moloco.sdk.internal.services.events.BsUTWEAMAI(eyd3OXAZgV, Wja3o2vx62, BsUTWEAMAI, R7N8DF4OVS2);
            if (R7N8DF4OVS.BsUTWEAMAI()) {
                C6898OooO0Oo HISPj7KHQ7 = com.moloco.sdk.service_locator.Wja3o2vx62.HISPj7KHQ7();
                HISPj7KHQ7.getClass();
                MolocoLogger.debug$default(molocoLogger, "AnalyticsApplicationLifecycleTrackerImpl", "Start observing application lifecycle events", false, 4, (Object) null);
                kotlinx.coroutines.HISPj7KHQ7.SJowARcXwM(HISPj7KHQ7.eyd3OXAZgV, (C9869SJowARcXwM) null, (CoroutineStart) null, new g$b(HISPj7KHQ7, (C9872eyd3OXAZgV<? super g$b>) null), 3);
            }
        } else {
            MolocoLogger.debug$default(MolocoLogger.INSTANCE, "Moloco", "Init response does not have eventCollectionConfig", false, 4, (Object) null);
        }
        com.moloco.sdk.internal.services.config.HISPj7KHQ7 hISPj7KHQ72 = (com.moloco.sdk.internal.services.config.HISPj7KHQ7) com.moloco.sdk.service_locator.eyd3OXAZgV.HISPj7KHQ7.getValue();
        hISPj7KHQ72.getClass();
        Iterator it2 = hISPj7KHQ72.eyd3OXAZgV.iterator();
        while (true) {
            boolean hasNext = it2.hasNext();
            linkedHashMap = hISPj7KHQ72.HISPj7KHQ7;
            if (!hasNext) {
                break;
            }
            ((com.moloco.sdk.internal.services.config.handlers.HISPj7KHQ7) it2.next()).getClass();
            if (oooooOO.OooO0o()) {
                C4987OooooO0 OyIbF7L6XB = oooooOO.OyIbF7L6XB();
                String DxDJysLV5r = OyIbF7L6XB.DxDJysLV5r();
                C8255OooO0o0.OooOO0o(DxDJysLV5r, "operationalMetricsConfig.url");
                hISPj7KHQ7 = new com.moloco.sdk.internal.configs.HISPj7KHQ7(DxDJysLV5r, OyIbF7L6XB.eyd3OXAZgV());
            } else {
                hISPj7KHQ7 = Wja3o2vx62.HISPj7KHQ7;
            }
            Class<com.moloco.sdk.internal.configs.HISPj7KHQ7> cls = com.moloco.sdk.internal.configs.HISPj7KHQ7.class;
            linkedHashMap.put(cls.getName(), hISPj7KHQ7);
            MolocoLogger.info$default(MolocoLogger.INSTANCE, "RemoteConfigService", "Adding config: ".concat(cls.getName()), (Throwable) null, false, 12, (Object) null);
        }
        String name = com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.OyIbF7L6XB.class.getName();
        C6147OoooOOo<C4984OoooOoo> cWbN6pumKk = oooooOO.cWbN6pumKk();
        C8255OooO0o0.OooOO0o(cWbN6pumKk, "sdkInitResponse.experimentalFeatureFlagsList");
        ArrayList arrayList = new ArrayList(C8181OooOO0o.o0ooOO0(cWbN6pumKk, 10));
        for (C4984OoooOoo name2 : cWbN6pumKk) {
            arrayList.add(name2.getName());
        }
        boolean contains = arrayList.contains("ANDROID_STREAMING_ENABLED");
        MolocoLogger molocoLogger3 = MolocoLogger.INSTANCE;
        MolocoLogger.info$default(molocoLogger3, "RemoteConfigService", "Adding StreamingEnabled: " + contains, (Throwable) null, false, 12, (Object) null);
        double d = 1.0d;
        int i = 512000;
        if (!oooooOO.OooO0OO() || !oooooOO.DxDJysLV5r().DxDJysLV5r() || !oooooOO.DxDJysLV5r().Wja3o2vx62().DxDJysLV5r()) {
            oyIbF7L6XB = new com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.OyIbF7L6XB(512000, contains, 1.0d);
        } else {
            C4968Oooo00o eyd3OXAZgV2 = oooooOO.DxDJysLV5r().Wja3o2vx62().eyd3OXAZgV();
            if (((int) oooooOO.DxDJysLV5r().Wja3o2vx62().eyd3OXAZgV().DxDJysLV5r()) > 0) {
                i = ((int) eyd3OXAZgV2.DxDJysLV5r()) * 1024;
            }
            if (oooooOO.DxDJysLV5r().Wja3o2vx62().eyd3OXAZgV().eyd3OXAZgV() > 0.0d) {
                d = eyd3OXAZgV2.eyd3OXAZgV();
            }
            oyIbF7L6XB = new com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.OyIbF7L6XB(i, contains, d);
        }
        com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.OyIbF7L6XB oyIbF7L6XB2 = oyIbF7L6XB;
        MolocoLogger.debug$default(molocoLogger3, "RemoteConfigService", "Parsed and adding MediaConfig: " + oyIbF7L6XB2.HISPj7KHQ7 + ", " + oyIbF7L6XB2.Wja3o2vx62 + ", " + oyIbF7L6XB2.eyd3OXAZgV + ", 209715200 ", false, 4, (Object) null);
        linkedHashMap.put(name, oyIbF7L6XB2);
        C6147OoooOOo<C4984OoooOoo> cWbN6pumKk2 = oooooOO.cWbN6pumKk();
        C8255OooO0o0.OooOO0o(cWbN6pumKk2, "sdkInitResponse.experimentalFeatureFlagsList");
        for (C4984OoooOoo ooooOoo : cWbN6pumKk2) {
            MolocoLogger molocoLogger4 = MolocoLogger.INSTANCE;
            MolocoLogger.info$default(molocoLogger4, "RemoteConfigService", "Adding ExperimentalFeatureFlag: " + ooooOoo.getName(), (Throwable) null, false, 12, (Object) null);
            LinkedHashMap linkedHashMap2 = hISPj7KHQ72.Wja3o2vx62;
            String name3 = ooooOoo.getName();
            C8255OooO0o0.OooOO0o(name3, "flag.name");
            String Wja3o2vx622 = ooooOoo.Wja3o2vx62();
            linkedHashMap2.put(name3, (Wja3o2vx622 == null || Wja3o2vx622.length() == 0) ? null : ooooOoo.Wja3o2vx62());
        }
    }

    /* access modifiers changed from: private */
    public final Object updateAndroidClientMetricsOnInitSuccess(C9872eyd3OXAZgV<? super Unit> eyd3oxazgv) {
        com.moloco.sdk.internal.configs.HISPj7KHQ7 hISPj7KHQ7 = (com.moloco.sdk.internal.configs.HISPj7KHQ7) ((com.moloco.sdk.internal.services.config.HISPj7KHQ7) com.moloco.sdk.service_locator.eyd3OXAZgV.HISPj7KHQ7.getValue()).HISPj7KHQ7(com.moloco.sdk.internal.configs.HISPj7KHQ7.class, Wja3o2vx62.HISPj7KHQ7);
        Object OooOO0 = com.moloco.sdk.acm.HISPj7KHQ7.HISPj7KHQ7.OooOO0(new com.moloco.sdk.acm.OyIbF7L6XB(hISPj7KHQ7.HISPj7KHQ7, new Long((long) hISPj7KHQ7.Wja3o2vx62)), eyd3oxazgv);
        return OooOO0 == CoroutineSingletons.COROUTINE_SUSPENDED ? OooOO0 : Unit.INSTANCE;
    }

    /* JADX WARNING: Removed duplicated region for block: B:14:0x003c  */
    /* JADX WARNING: Removed duplicated region for block: B:22:0x0092  */
    /* JADX WARNING: Removed duplicated region for block: B:24:0x0097  */
    /* JADX WARNING: Removed duplicated region for block: B:26:0x009c  */
    /* JADX WARNING: Removed duplicated region for block: B:28:0x00a0 A[RETURN] */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0023  */
    @org.jetbrains.annotations.Nullable
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object clearState$moloco_sdk_release(@org.jetbrains.annotations.NotNull oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV<? super kotlin.Unit> r13) {
        /*
            r12 = this;
            boolean r0 = r13 instanceof com.moloco.sdk.publisher.Moloco$clearState$1
            if (r0 == 0) goto L_0x0013
            r0 = r13
            com.moloco.sdk.publisher.Moloco$clearState$1 r0 = (com.moloco.sdk.publisher.Moloco$clearState$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.label = r1
            goto L_0x0018
        L_0x0013:
            com.moloco.sdk.publisher.Moloco$clearState$1 r0 = new com.moloco.sdk.publisher.Moloco$clearState$1
            r0.<init>(r12, r13)
        L_0x0018:
            java.lang.Object r13 = r0.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 2
            r4 = 1
            r5 = 0
            if (r2 == 0) goto L_0x003c
            if (r2 == r4) goto L_0x0034
            if (r2 != r3) goto L_0x002c
            kotlin.Wja3o2vx62.Wja3o2vx62(r13)
            goto L_0x00a1
        L_0x002c:
            java.lang.IllegalStateException r13 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r13.<init>(r0)
            throw r13
        L_0x0034:
            java.lang.Object r2 = r0.L$0
            com.moloco.sdk.publisher.Moloco r2 = (com.moloco.sdk.publisher.Moloco) r2
            kotlin.Wja3o2vx62.Wja3o2vx62(r13)
            goto L_0x005d
        L_0x003c:
            kotlin.Wja3o2vx62.Wja3o2vx62(r13)
            com.moloco.sdk.internal.MolocoLogger r6 = com.moloco.sdk.internal.MolocoLogger.INSTANCE
            java.lang.String r8 = "clearState() unit testing function called"
            r9 = 0
            java.lang.String r7 = "Moloco"
            r10 = 4
            r11 = 0
            com.moloco.sdk.internal.MolocoLogger.debug$default(r6, r7, r8, r9, r10, r11)
            initParams = r5
            oOOO0O0O.oO0oOoO0.OoooOoO r13 = initJob
            if (r13 == 0) goto L_0x005c
            r0.L$0 = r12
            r0.label = r4
            java.lang.Object r13 = oOOO0O0O.o00O0O.SJowARcXwM.OooO0oO(r13, r0)
            if (r13 != r1) goto L_0x005c
            return r1
        L_0x005c:
            r2 = r12
        L_0x005d:
            initJob = r5
            com.moloco.sdk.internal.publisher.OooOo00 r13 = r2.getInitializationHandler()
            r0.L$0 = r5
            r0.label = r3
            r13.DxDJysLV5r = r5
            kotlinx.coroutines.flow.OooOo0o r2 = r13.BsUTWEAMAI
            r2.OooO0Oo(r5)
            kotlinx.coroutines.flow.OooOo0o r13 = r13.Wja3o2vx62
            r13.OooO0Oo(r5)
            com.moloco.sdk.service_locator.R7N8DF4OVS r13 = com.moloco.sdk.service_locator.R7N8DF4OVS.HISPj7KHQ7
            oOOO0O0O.oO0oO00o.SJowARcXwM r13 = com.moloco.sdk.service_locator.R7N8DF4OVS.BsUTWEAMAI
            java.lang.Object r13 = r13.getValue()
            com.moloco.sdk.internal.services.init.SJowARcXwM r13 = (com.moloco.sdk.internal.services.init.SJowARcXwM) r13
            r13.DxDJysLV5r = r5
            com.moloco.sdk.internal.services.init.DxDJysLV5r r13 = r13.Wja3o2vx62
            r13.getClass()
            com.moloco.sdk.internal.services.init.h$b r2 = new com.moloco.sdk.internal.services.init.h$b
            r2.<init>(r13, r5)
            oOOO0O0O.oOo00OoO.SJowARcXwM r13 = r13.Wja3o2vx62
            java.lang.Object r13 = kotlinx.coroutines.HISPj7KHQ7.OooO0Oo(r13, r2, r0)
            if (r13 != r1) goto L_0x0092
            goto L_0x0094
        L_0x0092:
            kotlin.Unit r13 = kotlin.Unit.INSTANCE
        L_0x0094:
            if (r13 != r1) goto L_0x0097
            goto L_0x0099
        L_0x0097:
            kotlin.Unit r13 = kotlin.Unit.INSTANCE
        L_0x0099:
            if (r13 != r1) goto L_0x009c
            goto L_0x009e
        L_0x009c:
            kotlin.Unit r13 = kotlin.Unit.INSTANCE
        L_0x009e:
            if (r13 != r1) goto L_0x00a1
            return r1
        L_0x00a1:
            kotlin.Unit r13 = kotlin.Unit.INSTANCE
            return r13
        */
        throw new UnsupportedOperationException("Method not decompiled: com.moloco.sdk.publisher.Moloco.clearState$moloco_sdk_release(oOOO0O0O.oOo00OoO.eyd3OXAZgV):java.lang.Object");
    }

    @Nullable
    public final String getAppKey$moloco_sdk_release() {
        MolocoInitParams molocoInitParams = initParams;
        if (molocoInitParams != null) {
            return molocoInitParams.getAppKey();
        }
        return null;
    }

    @Nullable
    public final C8395OoooOoO getInitJob() {
        return initJob;
    }

    @Nullable
    public final MolocoInitParams getInitParams() {
        return initParams;
    }

    @Nullable
    public final MediationInfo getMediationInfo$moloco_sdk_release() {
        MolocoInitParams molocoInitParams = initParams;
        if (molocoInitParams != null) {
            return molocoInitParams.getMediationInfo();
        }
        return null;
    }

    public final void setInitJob(@Nullable C8395OoooOoO ooooOoO) {
        initJob = ooooOoO;
    }

    public final void setInitParams(@Nullable MolocoInitParams molocoInitParams) {
        initParams = molocoInitParams;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:11:0x002c, code lost:
        return;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final synchronized void initialize(@org.jetbrains.annotations.NotNull com.moloco.sdk.publisher.init.MolocoInitParams r10, @org.jetbrains.annotations.Nullable com.moloco.sdk.publisher.MolocoInitializationListener r11) {
        /*
            java.lang.Class<com.moloco.sdk.publisher.Moloco> r0 = com.moloco.sdk.publisher.Moloco.class
            monitor-enter(r0)
            java.lang.String r1 = "initParam"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r10, r1)     // Catch:{ all -> 0x0029 }
            com.moloco.sdk.publisher.Moloco r1 = INSTANCE     // Catch:{ all -> 0x0029 }
            r1.logMolocoInfo(r10)     // Catch:{ all -> 0x0029 }
            boolean r1 = isInitialized()     // Catch:{ all -> 0x0029 }
            if (r1 == 0) goto L_0x002d
            com.moloco.sdk.internal.MolocoLogger r2 = com.moloco.sdk.internal.MolocoLogger.INSTANCE     // Catch:{ all -> 0x0029 }
            java.lang.String r3 = "Moloco"
            java.lang.String r4 = "Already initialized. Returning and notifying listener"
            r5 = 0
            r6 = 0
            r7 = 12
            r8 = 0
            com.moloco.sdk.internal.MolocoLogger.info$default(r2, r3, r4, r5, r6, r7, r8)     // Catch:{ all -> 0x0029 }
            if (r11 == 0) goto L_0x002b
            com.moloco.sdk.publisher.MolocoInitStatus r10 = com.moloco.sdk.internal.publisher.OooOo00.R7N8DF4OVS     // Catch:{ all -> 0x0029 }
            oOOO0O0O.o0ooO00o.C6676OooO0o.OooOoo(r11, r10)     // Catch:{ all -> 0x0029 }
            goto L_0x002b
        L_0x0029:
            r10 = move-exception
            goto L_0x007a
        L_0x002b:
            monitor-exit(r0)
            return
        L_0x002d:
            oOOO0O0O.oO0oOoO0.OoooOoO r1 = initJob     // Catch:{ all -> 0x0029 }
            if (r1 == 0) goto L_0x0048
            boolean r1 = r1.isActive()     // Catch:{ all -> 0x0029 }
            r2 = 1
            if (r1 != r2) goto L_0x0048
            com.moloco.sdk.internal.MolocoLogger r3 = com.moloco.sdk.internal.MolocoLogger.INSTANCE     // Catch:{ all -> 0x0029 }
            java.lang.String r4 = "Moloco"
            java.lang.String r5 = "Job active. Returning"
            r6 = 0
            r7 = 0
            r8 = 12
            r9 = 0
            com.moloco.sdk.internal.MolocoLogger.info$default(r3, r4, r5, r6, r7, r8, r9)     // Catch:{ all -> 0x0029 }
            monitor-exit(r0)
            return
        L_0x0048:
            java.lang.String r1 = r10.getAppKey()     // Catch:{ all -> 0x0029 }
            int r1 = r1.length()     // Catch:{ all -> 0x0029 }
            if (r1 == 0) goto L_0x0072
            initParams = r10     // Catch:{ all -> 0x0029 }
            android.content.Context r1 = r10.getAppContext()     // Catch:{ all -> 0x0029 }
            oOOO0O0O.o0000O0.DxDJysLV5r.eyd3OXAZgV(r1)     // Catch:{ all -> 0x0029 }
            kotlinx.coroutines.eyd3OXAZgV r1 = oOOO0O0O.oO0oOoO0.C8374OooOooO.Wja3o2vx62()     // Catch:{ all -> 0x0029 }
            oOOO0O0O.oO0oo00O.R7N8DF4OVS r1 = com.moloco.sdk.internal.publisher.C6887OooO0oo.HISPj7KHQ7(r1)     // Catch:{ all -> 0x0029 }
            com.moloco.sdk.publisher.Moloco$initialize$1 r2 = new com.moloco.sdk.publisher.Moloco$initialize$1     // Catch:{ all -> 0x0029 }
            r3 = 0
            r2.<init>(r10, r11, r3)     // Catch:{ all -> 0x0029 }
            r10 = 3
            oOOO0O0O.oO0oOoO0.o0ooOOo r10 = kotlinx.coroutines.HISPj7KHQ7.SJowARcXwM(r1, r3, r3, r2, r10)     // Catch:{ all -> 0x0029 }
            initJob = r10     // Catch:{ all -> 0x0029 }
            monitor-exit(r0)
            return
        L_0x0072:
            java.lang.IllegalArgumentException r10 = new java.lang.IllegalArgumentException     // Catch:{ all -> 0x0029 }
            java.lang.String r11 = "Moloco SDK initialized with empty appKey"
            r10.<init>(r11)     // Catch:{ all -> 0x0029 }
            throw r10     // Catch:{ all -> 0x0029 }
        L_0x007a:
            monitor-exit(r0)
            throw r10
        */
        throw new UnsupportedOperationException("Method not decompiled: com.moloco.sdk.publisher.Moloco.initialize(com.moloco.sdk.publisher.init.MolocoInitParams, com.moloco.sdk.publisher.MolocoInitializationListener):void");
    }
}
