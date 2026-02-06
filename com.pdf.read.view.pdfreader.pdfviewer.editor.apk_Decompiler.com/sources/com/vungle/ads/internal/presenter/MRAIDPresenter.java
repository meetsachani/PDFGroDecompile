package com.vungle.ads.internal.presenter;

import android.content.Context;
import android.view.MotionEvent;
import android.webkit.WebView;
import android.webkit.WebViewRenderProcess;
import com.ironsource.ne;
import com.vungle.ads.AdNotLoadedCantPlay;
import com.vungle.ads.IndexHtmlError;
import com.vungle.ads.NetworkUnreachable;
import com.vungle.ads.ServiceLocator$Companion;
import com.vungle.ads.VungleError;
import com.vungle.ads.WebViewError;
import com.vungle.ads.WebViewRenderProcessUnresponsive;
import com.vungle.ads.WebViewRenderingProcessGone;
import com.vungle.ads.internal.ClickCoordinateTracker;
import com.vungle.ads.internal.ConfigManager;
import com.vungle.ads.internal.model.BidPayload;
import com.vungle.ads.internal.network.VungleApiClient;
import com.vungle.ads.internal.protos.Sdk$SDKError;
import com.vungle.ads.internal.protos.Sdk$SDKMetric;
import com.vungle.ads.internal.signals.SignalManager;
import com.vungle.ads.internal.util.SuspendableTimer;
import java.io.File;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.LazyThreadSafetyMode;
import kotlin.Pair;
import kotlin.collections.HISPj7KHQ7;
import oOOO0O0O.oO00oO0.C7449OooOo0;
import oOOO0O0O.oO00oO0.C7458OooOooo;
import oOOO0O0O.oO00oO0.C7474OoooOOo;
import oOOO0O0O.oO00oO0.o0000O00;
import oOOO0O0O.oO00oO0O.BsUTWEAMAI;
import oOOO0O0O.oO00oO0O.R7N8DF4OVS;
import oOOO0O0O.oO00oO0o.C7508BsUTWEAMAI;
import oOOO0O0O.oO00oO0o.C7511R7N8DF4OVS;
import oOOO0O0O.oO00oO0o.C7512Wja3o2vx62;
import oOOO0O0O.oO00oO0o.OooO0OO;
import oOOO0O0O.oO00oO0o.cWbN6pumKk;
import oOOO0O0O.oO00oOO0.C7519Wja3o2vx62;
import oOOO0O0O.oO00oOo.C7532OyIbF7L6XB;
import oOOO0O0O.oO00oOo.C7533R7N8DF4OVS;
import oOOO0O0O.oO00oOo.C7534SJowARcXwM;
import oOOO0O0O.oO00oOo0.OyIbF7L6XB;
import oOOO0O0O.oO0OO00O.C7753OooO0oO;
import oOOO0O0O.oO0OO00O.C7754OooO0oo;
import oOOO0O0O.oO0OO00O.C7756OooOOOo;
import oOOO0O0O.oO0OO00O.OooO;
import oOOO0O0O.oO0OO00O.OooO0O0;
import oOOO0O0O.oO0OOO0O.C7804OooO0Oo;
import oOOO0O0O.oO0OOO0O.OooOOO0;
import oOOO0O0O.oO0OOOo0.C7843OoooO;
import oOOO0O0O.oO0OOOo0.C7846OoooO0O;
import oOOO0O0O.oO0OOOo0.SJowARcXwM;
import oOOO0O0O.oO0OOOo0.eyd3OXAZgV;
import oOOO0O0O.oO0OoooO.C8038HISPj7KHQ7;
import oOOO0O0O.oO0OoooO.C8042OooO0Oo;
import oOOO0O0O.oO0OoooO.C8044OooO0oO;
import oOOO0O0O.oO0OoooO.OooOO0O;
import oOOO0O0O.oO0oO00o.C8218SJowARcXwM;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB;
import oOOO0O0O.oOo00ooo.C9918DxDJysLV5r;
import oOOO0O0O.oOo00ooo.C9920Wja3o2vx62;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class MRAIDPresenter implements C7534SJowARcXwM, C7532OyIbF7L6XB {
    @NotNull
    private static final String ACTION = "action";
    @NotNull
    public static final String ACTION_WITH_VALUE = "actionWithValue";
    @NotNull
    public static final String CLOSE = "close";
    @NotNull
    public static final String CONSENT_ACTION = "consentAction";
    @NotNull
    public static final String CREATIVE_HEARTBEAT = "creativeHeartbeat";
    @NotNull
    public static final C7511R7N8DF4OVS Companion = new C7511R7N8DF4OVS((C8263OyIbF7L6XB) null);
    @NotNull
    public static final String ERROR = "error";
    @NotNull
    public static final String GET_AVAILABLE_DISK_SPACE = "getAvailableDiskSpace";
    private static final double HEARTBEAT_INTERVAL = 6.0d;
    @NotNull
    public static final String OPEN = "open";
    @NotNull
    private static final String OPEN_NON_MRAID = "openNonMraid";
    @NotNull
    public static final String OPEN_PRIVACY = "openPrivacy";
    @NotNull
    public static final String PING_URL = "pingUrl";
    @NotNull
    public static final String SET_ORIENTATION_PROPERTIES = "setOrientationProperties";
    @NotNull
    public static final String SUCCESSFUL_VIEW = "successfulView";
    @NotNull
    private static final String TAG = "MRAIDPresenter";
    @NotNull
    public static final String TPAT = "tpat";
    @NotNull
    public static final String UPDATE_SIGNALS = "updateSignals";
    @NotNull
    private static final String USE_CUSTOM_CLOSE = "useCustomClose";
    @NotNull
    private static final String USE_CUSTOM_PRIVACY = "useCustomPrivacy";
    @NotNull
    public static final String VIDEO_LENGTH = "videoLength";
    @NotNull
    public static final String VIDEO_VIEWED = "videoViewed";
    /* access modifiers changed from: private */
    @NotNull
    public static final Map<String, Sdk$SDKMetric.SDKMetricType> eventMap = HISPj7KHQ7.SJowARcXwM(new Pair(C7804OooO0Oo.CHECKPOINT_0, Sdk$SDKMetric.SDKMetricType.AD_START_EVENT), new Pair(C7804OooO0Oo.CLICK_URL, Sdk$SDKMetric.SDKMetricType.AD_CLICK_EVENT));
    @Nullable
    private Long adStartTime;
    private boolean adViewed;
    /* access modifiers changed from: private */
    @NotNull
    public final C7533R7N8DF4OVS adWidget;
    /* access modifiers changed from: private */
    @NotNull
    public final C7449OooOo0 advertisement;
    private boolean backEnabled;
    @Nullable
    private final BidPayload bidPayload;
    @Nullable
    private C7512Wja3o2vx62 bus;
    @NotNull
    private final C8218SJowARcXwM clickCoordinateTracker$delegate;
    private boolean cp0Fired;
    @NotNull
    private Executor executor;
    private boolean heartbeatEnabled;
    @NotNull
    private final AtomicBoolean isDestroying = new AtomicBoolean(false);
    private long lastUserInteractionTimestamp;
    @NotNull
    private final C8218SJowARcXwM logEntry$delegate;
    @NotNull
    private final BsUTWEAMAI omTracker;
    @NotNull
    private final C8218SJowARcXwM pathProvider$delegate;
    @NotNull
    private final o0000O00 placement;
    @NotNull
    private final C9918DxDJysLV5r platform;
    @Nullable
    private OooO0OO presenterDelegate;
    @NotNull
    private final C8218SJowARcXwM scheduler$delegate;
    @NotNull
    private final AtomicBoolean sendReportIncentivized = new AtomicBoolean(false);
    @NotNull
    private final C8218SJowARcXwM signalManager$delegate;
    @NotNull
    private final C8218SJowARcXwM suspendableTimer$delegate;
    @NotNull
    private final C8218SJowARcXwM tpatSender$delegate;
    @Nullable
    private String userId;
    private long videoLength;
    @NotNull
    private final C8218SJowARcXwM vungleApiClient$delegate;
    @NotNull
    private final OyIbF7L6XB vungleWebClient;

    public MRAIDPresenter(@NotNull C7533R7N8DF4OVS r7n8df4ovs, @NotNull C7449OooOo0 oooOo0, @NotNull o0000O00 o0000o00, @NotNull OyIbF7L6XB oyIbF7L6XB, @NotNull Executor executor2, @NotNull BsUTWEAMAI bsUTWEAMAI, @Nullable BidPayload bidPayload2, @NotNull C9918DxDJysLV5r dxDJysLV5r) {
        C8255OooO0o0.OooOOO0(r7n8df4ovs, "adWidget");
        C8255OooO0o0.OooOOO0(oooOo0, "advertisement");
        C8255OooO0o0.OooOOO0(o0000o00, "placement");
        C8255OooO0o0.OooOOO0(oyIbF7L6XB, "vungleWebClient");
        C8255OooO0o0.OooOOO0(executor2, "executor");
        C8255OooO0o0.OooOOO0(bsUTWEAMAI, "omTracker");
        C8255OooO0o0.OooOOO0(dxDJysLV5r, ne.G);
        this.adWidget = r7n8df4ovs;
        this.advertisement = oooOo0;
        this.placement = o0000o00;
        this.vungleWebClient = oyIbF7L6XB;
        this.executor = executor2;
        this.omTracker = bsUTWEAMAI;
        this.bidPayload = bidPayload2;
        this.platform = dxDJysLV5r;
        ServiceLocator$Companion serviceLocator$Companion = C7846OoooO0O.Companion;
        Context context = r7n8df4ovs.getContext();
        C8255OooO0o0.OooOO0o(context, "adWidget.context");
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.SYNCHRONIZED;
        this.vungleApiClient$delegate = kotlin.HISPj7KHQ7.HISPj7KHQ7(lazyThreadSafetyMode, new MRAIDPresenter$special$$inlined$inject$1(context));
        Context context2 = r7n8df4ovs.getContext();
        C8255OooO0o0.OooOO0o(context2, "adWidget.context");
        this.pathProvider$delegate = kotlin.HISPj7KHQ7.HISPj7KHQ7(lazyThreadSafetyMode, new MRAIDPresenter$special$$inlined$inject$2(context2));
        Context context3 = r7n8df4ovs.getContext();
        C8255OooO0o0.OooOO0o(context3, "adWidget.context");
        this.signalManager$delegate = kotlin.HISPj7KHQ7.HISPj7KHQ7(lazyThreadSafetyMode, new MRAIDPresenter$special$$inlined$inject$3(context3));
        Context context4 = r7n8df4ovs.getContext();
        C8255OooO0o0.OooOO0o(context4, "adWidget.context");
        this.tpatSender$delegate = kotlin.HISPj7KHQ7.HISPj7KHQ7(lazyThreadSafetyMode, new MRAIDPresenter$special$$inlined$inject$4(context4));
        this.scheduler$delegate = kotlin.HISPj7KHQ7.Wja3o2vx62(MRAIDPresenter$scheduler$2.INSTANCE);
        this.logEntry$delegate = kotlin.HISPj7KHQ7.Wja3o2vx62(new MRAIDPresenter$logEntry$2(this));
        this.suspendableTimer$delegate = kotlin.HISPj7KHQ7.Wja3o2vx62(new MRAIDPresenter$suspendableTimer$2(this));
        this.clickCoordinateTracker$delegate = kotlin.HISPj7KHQ7.Wja3o2vx62(new MRAIDPresenter$clickCoordinateTracker$2(this));
    }

    private final void closeView() {
        Long l = this.adStartTime;
        if (l != null) {
            List<String> tpatUrls = this.advertisement.getTpatUrls(C7804OooO0Oo.AD_CLOSE, String.valueOf(System.currentTimeMillis() - l.longValue()), String.valueOf(((C9920Wja3o2vx62) this.platform).getVolumeLevel()));
            if (tpatUrls != null) {
                for (String oooO0oO : tpatUrls) {
                    OooOO0O.sendTpat$default(getTpatSender(), new C8044OooO0oO(oooO0oO).tpatKey(C7804OooO0Oo.AD_CLOSE).withLogEntry(getLogEntry()).build(), false, 2, (Object) null);
                }
            }
        }
        C7756OooOOOo.INSTANCE.runOnUiThread(new MRAIDPresenter$closeView$2(this));
    }

    public static /* synthetic */ void getAdStartTime$vungle_ads_release$annotations() {
    }

    public static /* synthetic */ void getBackEnabled$vungle_ads_release$annotations() {
    }

    public static /* synthetic */ void getBus$annotations() {
    }

    public static /* synthetic */ void getClickCoordinateTracker$vungle_ads_release$annotations() {
    }

    public static /* synthetic */ void getHeartbeatEnabled$vungle_ads_release$annotations() {
    }

    public static /* synthetic */ void getLastUserInteractionTimestamp$vungle_ads_release$annotations() {
    }

    /* access modifiers changed from: private */
    public final C7753OooO0oO getLogEntry() {
        return (C7753OooO0oO) this.logEntry$delegate.getValue();
    }

    private final oOOO0O0O.oO0OO00O.OooOO0O getPathProvider() {
        return (oOOO0O0O.oO0OO00O.OooOO0O) this.pathProvider$delegate.getValue();
    }

    private final OooO0O0 getScheduler() {
        return (OooO0O0) this.scheduler$delegate.getValue();
    }

    private final SignalManager getSignalManager() {
        return (SignalManager) this.signalManager$delegate.getValue();
    }

    public static /* synthetic */ void getSuspendableTimer$vungle_ads_release$annotations() {
    }

    /* access modifiers changed from: private */
    public final OooOO0O getTpatSender() {
        return (OooOO0O) this.tpatSender$delegate.getValue();
    }

    public static /* synthetic */ void getUserId$vungle_ads_release$annotations() {
    }

    public static /* synthetic */ void getVideoLength$vungle_ads_release$annotations() {
    }

    private final VungleApiClient getVungleApiClient() {
        return (VungleApiClient) this.vungleApiClient$delegate.getValue();
    }

    /* access modifiers changed from: private */
    public final void handleWebViewException(VungleError vungleError, boolean z, String str) {
        C7754OooO0oo oooO0oo = OooO.Companion;
        oooO0oo.e(TAG, "handleWebViewException: " + vungleError.getLocalizedMessage() + ", fatal: " + z + ", errorMsg: " + str);
        vungleError.setLogEntry$vungle_ads_release(getLogEntry()).logErrorNoReturnValue$vungle_ads_release();
        if (z) {
            makeBusError(vungleError);
            closeView();
        }
    }

    public static /* synthetic */ void handleWebViewException$default(MRAIDPresenter mRAIDPresenter, VungleError vungleError, boolean z, String str, int i, Object obj) {
        if ((i & 4) != 0) {
            str = null;
        }
        mRAIDPresenter.handleWebViewException(vungleError, z, str);
    }

    public static /* synthetic */ void isDestroying$vungle_ads_release$annotations() {
    }

    private final VungleError loadMraidAd(File file) {
        File file2 = new File(file.getPath(), C7804OooO0Oo.AD_INDEX_FILE_NAME);
        if (!file2.exists()) {
            Sdk$SDKError.Reason reason = Sdk$SDKError.Reason.AD_HTML_FAILED_TO_LOAD;
            return new IndexHtmlError(reason, "Fail to load html " + file2.getPath());
        }
        C7533R7N8DF4OVS r7n8df4ovs = this.adWidget;
        r7n8df4ovs.showWebsite(C7449OooOo0.FILE_SCHEME + file2.getPath());
        return null;
    }

    private final void makeBusError(VungleError vungleError) {
        C7512Wja3o2vx62 wja3o2vx62 = this.bus;
        if (wja3o2vx62 != null) {
            wja3o2vx62.onError(vungleError, this.placement.getReferenceId());
        }
    }

    /* access modifiers changed from: private */
    /* renamed from: prepare$lambda-14  reason: not valid java name */
    public static final void m4369prepare$lambda14(MRAIDPresenter mRAIDPresenter) {
        C8255OooO0o0.OooOOO0(mRAIDPresenter, "this$0");
        mRAIDPresenter.backEnabled = true;
    }

    /* access modifiers changed from: private */
    /* renamed from: processCommand$lambda-10  reason: not valid java name */
    public static final void m4370processCommand$lambda10(MRAIDPresenter mRAIDPresenter) {
        C8255OooO0o0.OooOOO0(mRAIDPresenter, "this$0");
        String referenceId = mRAIDPresenter.placement.getReferenceId();
        C8038HISPj7KHQ7 ri = mRAIDPresenter.getVungleApiClient().ri(new C7474OoooOOo((List) null, (C7458OooOooo) null, mRAIDPresenter.adStartTime, mRAIDPresenter.advertisement.advAppId(), referenceId, mRAIDPresenter.userId, 3, (C8263OyIbF7L6XB) null));
        if (ri == null) {
            OooO.Companion.e(TAG, "Invalid ri call.");
            new NetworkUnreachable("Error RI API for placement: " + mRAIDPresenter.placement.getReferenceId()).setLogEntry$vungle_ads_release(mRAIDPresenter.getLogEntry()).logErrorNoReturnValue$vungle_ads_release();
            return;
        }
        ((C8042OooO0Oo) ri).enqueue(new cWbN6pumKk(mRAIDPresenter));
    }

    /* access modifiers changed from: private */
    /* renamed from: processCommand$lambda-11  reason: not valid java name */
    public static final void m4371processCommand$lambda11(MRAIDPresenter mRAIDPresenter) {
        C8255OooO0o0.OooOOO0(mRAIDPresenter, "this$0");
        mRAIDPresenter.getSuspendableTimer$vungle_ads_release().reset();
    }

    /* access modifiers changed from: private */
    /* renamed from: processCommand$lambda-12  reason: not valid java name */
    public static final void m4372processCommand$lambda12(MRAIDPresenter mRAIDPresenter, long j) {
        C8255OooO0o0.OooOOO0(mRAIDPresenter, "this$0");
        mRAIDPresenter.vungleWebClient.notifyDiskAvailableSize(j);
    }

    /* access modifiers changed from: private */
    /* renamed from: processCommand$lambda-5  reason: not valid java name */
    public static final void m4373processCommand$lambda5(MRAIDPresenter mRAIDPresenter) {
        C8255OooO0o0.OooOOO0(mRAIDPresenter, "this$0");
        mRAIDPresenter.adWidget.setVisibility(0);
    }

    private final void recordPlayAssetMetric() {
        SJowARcXwM.logMetric$vungle_ads_release$default(SJowARcXwM.INSTANCE, new C7843OoooO(this.advertisement.getAssetsFullyDownloaded() ? Sdk$SDKMetric.SDKMetricType.LOCAL_ASSETS_USED : Sdk$SDKMetric.SDKMetricType.REMOTE_ASSETS_USED), getLogEntry(), (String) null, 4, (Object) null);
    }

    /* access modifiers changed from: private */
    public final void reportErrorAndCloseAd(VungleError vungleError) {
        vungleError.setLogEntry$vungle_ads_release(getLogEntry()).logErrorNoReturnValue$vungle_ads_release();
        makeBusError(vungleError);
        closeView();
    }

    private final void triggerEventMetricForTpat(String str) {
        Sdk$SDKMetric.SDKMetricType sDKMetricType = eventMap.get(str);
        if (sDKMetricType != null) {
            SJowARcXwM.logMetric$vungle_ads_release$default(SJowARcXwM.INSTANCE, new C7843OoooO(sDKMetricType), getLogEntry(), (String) null, 4, (Object) null);
        }
    }

    public final void detach(int i) {
        C7512Wja3o2vx62 wja3o2vx62;
        OooO.Companion.d(TAG, "detach()");
        boolean z = false;
        boolean z2 = (i & 1) != 0;
        if ((i & 2) != 0) {
            z = true;
        }
        this.vungleWebClient.setWebViewObserver((R7N8DF4OVS) null);
        this.vungleWebClient.setMraidDelegate((C7534SJowARcXwM) null);
        if (!z2 && z && !this.isDestroying.getAndSet(true) && (wja3o2vx62 = this.bus) != null) {
            wja3o2vx62.onNext(TtmlNode.END, (String) null, this.placement.getReferenceId());
        }
        this.adWidget.destroyWebView(this.omTracker.stop());
        if (this.heartbeatEnabled) {
            getSuspendableTimer$vungle_ads_release().cancel();
        }
    }

    @Nullable
    public final Long getAdStartTime$vungle_ads_release() {
        return this.adStartTime;
    }

    public final boolean getBackEnabled$vungle_ads_release() {
        return this.backEnabled;
    }

    @Nullable
    public final C7512Wja3o2vx62 getBus() {
        return this.bus;
    }

    @NotNull
    public final ClickCoordinateTracker getClickCoordinateTracker$vungle_ads_release() {
        return (ClickCoordinateTracker) this.clickCoordinateTracker$delegate.getValue();
    }

    public final boolean getHeartbeatEnabled$vungle_ads_release() {
        return this.heartbeatEnabled;
    }

    public final long getLastUserInteractionTimestamp$vungle_ads_release() {
        return this.lastUserInteractionTimestamp;
    }

    @NotNull
    public final SuspendableTimer getSuspendableTimer$vungle_ads_release() {
        return (SuspendableTimer) this.suspendableTimer$delegate.getValue();
    }

    @Nullable
    public final String getUserId$vungle_ads_release() {
        return this.userId;
    }

    public final long getVideoLength$vungle_ads_release() {
        return this.videoLength;
    }

    @Nullable
    public final Long getViewStatus() {
        boolean z = this.adViewed;
        if (!z && !this.cp0Fired) {
            return 3L;
        }
        if (!this.cp0Fired) {
            return 1L;
        }
        return !z ? 2L : null;
    }

    public final void handleExit() {
        if (this.backEnabled) {
            this.adWidget.showWebsite("javascript:window.vungle.mraidBridgeExt.requestMRAIDClose()");
        }
    }

    @NotNull
    public final AtomicBoolean isDestroying$vungle_ads_release() {
        return this.isDestroying;
    }

    public void onReceivedError(@NotNull String str, boolean z) {
        C8255OooO0o0.OooOOO0(str, "errorDesc");
        if (z) {
            reportErrorAndCloseAd(new WebViewError(str));
        }
    }

    public void onRenderProcessUnresponsive(@Nullable WebView webView, @Nullable WebViewRenderProcess webViewRenderProcess) {
        handleWebViewException$default(this, new WebViewRenderProcessUnresponsive("fatal=true"), true, (String) null, 4, (Object) null);
    }

    public final void onViewConfigurationChanged() {
        this.vungleWebClient.notifyPropertiesChange(true);
    }

    public final void onViewTouched(@Nullable MotionEvent motionEvent) {
        if (motionEvent != null) {
            OooO.Companion.d(TAG, "user interaction");
            this.lastUserInteractionTimestamp = System.currentTimeMillis();
            getClickCoordinateTracker$vungle_ads_release().trackCoordinate(motionEvent);
        }
    }

    public boolean onWebRenderingProcessGone(@Nullable WebView webView, @Nullable Boolean bool) {
        boolean booleanValue = bool != null ? bool.booleanValue() : true;
        handleWebViewException$default(this, new WebViewRenderingProcessGone("didCrash=" + booleanValue), booleanValue, (String) null, 4, (Object) null);
        return true;
    }

    public final void prepare() {
        String str;
        String str2;
        String str3;
        String str4;
        int settings;
        boolean z = false;
        this.isDestroying.set(false);
        this.adWidget.linkWebView(this.vungleWebClient, this.advertisement.getWebViewSettings());
        eyd3OXAZgV adConfig = this.advertisement.getAdConfig();
        if (adConfig != null && (settings = adConfig.getSettings()) > 0) {
            this.backEnabled = (settings & 2) == 2;
        }
        this.heartbeatEnabled = this.advertisement.heartbeatEnabled();
        eyd3OXAZgV adConfig2 = this.advertisement.getAdConfig();
        String str5 = null;
        Integer valueOf = adConfig2 != null ? Integer.valueOf(adConfig2.getAdOrientation()) : null;
        this.adWidget.setOrientation((valueOf != null && valueOf.intValue() == 0) ? 7 : (valueOf != null && valueOf.intValue() == 1) ? 6 : 4);
        this.omTracker.start();
        this.vungleWebClient.setMraidDelegate(this);
        this.vungleWebClient.setErrorHandler(this);
        File assetDirectory = this.advertisement.getAssetDirectory();
        if (assetDirectory == null || !assetDirectory.exists()) {
            StringBuilder sb = new StringBuilder("adv dir not exists: ");
            if (assetDirectory != null) {
                str5 = assetDirectory.getPath();
            }
            sb.append(str5);
            reportErrorAndCloseAd(new AdNotLoadedCantPlay(sb.toString()));
            return;
        }
        VungleError loadMraidAd = loadMraidAd(assetDirectory);
        if (loadMraidAd != null) {
            reportErrorAndCloseAd(loadMraidAd);
            return;
        }
        this.adStartTime = Long.valueOf(System.currentTimeMillis());
        OooO0OO oooO0OO = this.presenterDelegate;
        this.userId = oooO0OO != null ? ((OooOOO0) oooO0OO).getUserId() : null;
        OooO0OO oooO0OO2 = this.presenterDelegate;
        if (oooO0OO2 == null || (str = ((OooOOO0) oooO0OO2).getAlertTitleText()) == null) {
            str = "";
        }
        OooO0OO oooO0OO3 = this.presenterDelegate;
        if (oooO0OO3 == null || (str2 = ((OooOOO0) oooO0OO3).getAlertBodyText()) == null) {
            str2 = "";
        }
        OooO0OO oooO0OO4 = this.presenterDelegate;
        if (oooO0OO4 == null || (str3 = ((OooOOO0) oooO0OO4).getAlertContinueButtonText()) == null) {
            str3 = "";
        }
        OooO0OO oooO0OO5 = this.presenterDelegate;
        if (oooO0OO5 == null || (str4 = ((OooOOO0) oooO0OO5).getAlertCloseButtonText()) == null) {
            str4 = "";
        }
        this.advertisement.setIncentivizedText(str, str2, str3, str4);
        ConfigManager configManager = ConfigManager.INSTANCE;
        if (configManager.getGDPRIsCountryDataProtected() && "unknown".equals(C7519Wja3o2vx62.INSTANCE.getConsentStatus())) {
            z = true;
        }
        this.vungleWebClient.setConsentStatus(z, configManager.getGDPRConsentTitle(), configManager.getGDPRConsentMessage(), configManager.getGDPRButtonAccept(), configManager.getGDPRButtonDeny());
        if (z) {
            C7519Wja3o2vx62.INSTANCE.updateGdprConsent("opted_out_by_timeout", "vungle_modal", "");
        }
        int showCloseDelay = this.advertisement.getShowCloseDelay(Boolean.valueOf(this.placement.isRewardedVideo()));
        if (showCloseDelay > 0) {
            getScheduler().schedule(new C7508BsUTWEAMAI(this, 3), (long) showCloseDelay);
        } else {
            this.backEnabled = true;
        }
        C7512Wja3o2vx62 wja3o2vx62 = this.bus;
        if (wja3o2vx62 != null) {
            wja3o2vx62.onNext("start", (String) null, this.placement.getReferenceId());
        }
        if (this.heartbeatEnabled) {
            getSuspendableTimer$vungle_ads_release().start();
        }
        if (this.advertisement.adLoadOptimizationEnabled()) {
            recordPlayAssetMetric();
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:100:0x02a4, code lost:
        return true;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:208:0x0542, code lost:
        new com.vungle.ads.MraidJsError(com.vungle.ads.internal.protos.Sdk$SDKError.Reason.MRAID_JS_CALL_EMPTY, "Unknown MRAID Command: ".concat(r0)).setLogEntry$vungle_ads_release(getLogEntry()).logErrorNoReturnValue$vungle_ads_release();
        oOOO0O0O.oO0OO00O.OooO.Companion.w(TAG, "processCommand# Unknown MRAID Command: ".concat(r0));
     */
    /* JADX WARNING: Code restructure failed: missing block: B:209:0x0565, code lost:
        return true;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:77:0x01fa, code lost:
        if (r0.equals(OPEN) == false) goto L_0x0542;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:82:0x020f, code lost:
        if (r0.equals(OPEN_NON_MRAID) == false) goto L_0x0542;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:83:0x0213, code lost:
        r0 = r1.advertisement.adUnit();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:84:0x0219, code lost:
        if (r0 == null) goto L_0x021f;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:85:0x021b, code lost:
        r8 = r0.getDeeplinkUrl();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:86:0x021f, code lost:
        r0 = oOOO0O0O.oO0OO00O.OooO0o.INSTANCE.getContentStringValue(r2, "url");
     */
    /* JADX WARNING: Code restructure failed: missing block: B:87:0x022b, code lost:
        if (oOOO0O0O.oO0OO00O.OooO00o.INSTANCE.isValidUrl(r0) != false) goto L_0x0245;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:88:0x022d, code lost:
        new com.vungle.ads.InvalidCTAUrl(oOOO0O0O.o000ooo0.OooOOO0.eyd3OXAZgV(')', "Unable to open CTA Url (", r0)).setLogEntry$vungle_ads_release(getLogEntry()).logErrorNoReturnValue$vungle_ads_release();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:90:0x0249, code lost:
        if (shouldBlockAutoRedirect$vungle_ads_release() == false) goto L_0x0268;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:91:0x024b, code lost:
        r1.lastUserInteractionTimestamp = 0;
        oOOO0O0O.oO0OOOo0.SJowARcXwM.logMetric$vungle_ads_release$default(oOOO0O0O.oO0OOOo0.SJowARcXwM.INSTANCE, new oOOO0O0O.oO0OOOo0.C7843OoooO(com.vungle.ads.internal.protos.Sdk$SDKMetric.SDKMetricType.BANNER_AUTO_REDIRECT), getLogEntry(), (java.lang.String) null, 4, (java.lang.Object) null);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:92:0x0267, code lost:
        return true;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:93:0x0268, code lost:
        r1.lastUserInteractionTimestamp = 0;
        r2 = r1.adWidget.getContext();
        oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r2, "adWidget.context");
        r0 = oOOO0O0O.oO0OO00O.SJowARcXwM.launch(r8, r0, r2, getLogEntry(), new oOOO0O0O.oO00oO0o.SJowARcXwM(r8, r1));
        r2 = r1.bus;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:94:0x0284, code lost:
        if (r2 == null) goto L_0x0293;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:95:0x0286, code lost:
        r2.onNext(OPEN, "adClick", r1.placement.getReferenceId());
        r2 = kotlin.Unit.INSTANCE;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:96:0x0293, code lost:
        if (r0 == false) goto L_0x02a4;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:97:0x0295, code lost:
        r0 = r1.bus;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:98:0x0297, code lost:
        if (r0 == null) goto L_0x02a4;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:99:0x0299, code lost:
        r0.onNext(OPEN, "adLeftApplication", r1.placement.getReferenceId());
        r0 = kotlin.Unit.INSTANCE;
     */
    /* JADX WARNING: Removed duplicated region for block: B:199:0x04ff A[LOOP:1: B:197:0x04f9->B:199:0x04ff, LOOP_END] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public boolean processCommand(@org.jetbrains.annotations.NotNull java.lang.String r24, @org.jetbrains.annotations.NotNull kotlinx.serialization.json.DxDJysLV5r r25) {
        /*
            r23 = this;
            r1 = r23
            r0 = r24
            r2 = r25
            java.lang.Class<java.lang.String> r3 = java.lang.String.class
            java.lang.String r4 = "command"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r0, r4)
            java.lang.String r4 = "arguments"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r2, r4)
            android.os.Handler r4 = new android.os.Handler
            android.os.Looper r5 = android.os.Looper.getMainLooper()
            r4.<init>(r5)
            int r5 = r24.hashCode()
            java.lang.String r6 = "adLeftApplication"
            java.lang.String r7 = "adWidget.context"
            java.lang.String r10 = "url"
            r11 = 2
            r12 = 0
            java.lang.String r13 = "event"
            java.lang.String r14 = "MRAIDPresenter"
            java.lang.String r15 = "open"
            r8 = 0
            r9 = 1
            switch(r5) {
                case -1912374177: goto L_0x053a;
                case -1422950858: goto L_0x0530;
                case -735200587: goto L_0x0469;
                case -660787472: goto L_0x0439;
                case -568000867: goto L_0x0334;
                case -511324706: goto L_0x02a5;
                case -418575596: goto L_0x0209;
                case -348095344: goto L_0x01fe;
                case 3417674: goto L_0x01f6;
                case 3566511: goto L_0x0141;
                case 94756344: goto L_0x0133;
                case 96784904: goto L_0x00f4;
                case 133423073: goto L_0x00b1;
                case 592314818: goto L_0x008e;
                case 1496446614: goto L_0x0056;
                case 1614272768: goto L_0x004b;
                case 1850430989: goto L_0x0034;
                default: goto L_0x0032;
            }
        L_0x0032:
            goto L_0x0542
        L_0x0034:
            java.lang.String r2 = "creativeHeartbeat"
            boolean r2 = r0.equals(r2)
            if (r2 != 0) goto L_0x003e
            goto L_0x0542
        L_0x003e:
            boolean r0 = r1.heartbeatEnabled
            if (r0 == 0) goto L_0x004a
            oOOO0O0O.oO00oO0o.BsUTWEAMAI r0 = new oOOO0O0O.oO00oO0o.BsUTWEAMAI
            r0.<init>(r1, r11)
            r4.post(r0)
        L_0x004a:
            return r9
        L_0x004b:
            java.lang.String r2 = "useCustomClose"
            boolean r2 = r0.equals(r2)
            if (r2 != 0) goto L_0x0055
            goto L_0x0542
        L_0x0055:
            return r9
        L_0x0056:
            java.lang.String r2 = "getAvailableDiskSpace"
            boolean r2 = r0.equals(r2)
            if (r2 != 0) goto L_0x0060
            goto L_0x0542
        L_0x0060:
            oOOO0O0O.oO00oOo.R7N8DF4OVS r0 = r1.adWidget     // Catch:{ Exception -> 0x0086 }
            android.content.Context r0 = r0.getContext()     // Catch:{ Exception -> 0x0086 }
            java.io.File r0 = r0.getNoBackupFilesDir()     // Catch:{ Exception -> 0x0086 }
            oOOO0O0O.oO0OO00O.OooOO0O r2 = r23.getPathProvider()     // Catch:{ Exception -> 0x0086 }
            java.lang.String r0 = r0.getPath()     // Catch:{ Exception -> 0x0086 }
            java.lang.String r3 = "dir.path"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r0, r3)     // Catch:{ Exception -> 0x0086 }
            long r2 = r2.getAvailableBytes(r0)     // Catch:{ Exception -> 0x0086 }
            oOOO0O0O.o00O00oO.OooO r0 = new oOOO0O0O.o00O00oO.OooO     // Catch:{ Exception -> 0x0086 }
            r5 = 10
            r0.<init>(r1, r2, r5)     // Catch:{ Exception -> 0x0086 }
            r4.post(r0)     // Catch:{ Exception -> 0x0086 }
            goto L_0x008d
        L_0x0086:
            oOOO0O0O.oO0OO00O.OooO0oo r0 = oOOO0O0O.oO0OO00O.OooO.Companion
            java.lang.String r2 = "Failed to get available disk space"
            r0.e(r14, r2)
        L_0x008d:
            return r9
        L_0x008e:
            java.lang.String r3 = "updateSignals"
            boolean r3 = r0.equals(r3)
            if (r3 != 0) goto L_0x0098
            goto L_0x0542
        L_0x0098:
            oOOO0O0O.oO0OO00O.OooO0o r0 = oOOO0O0O.oO0OO00O.OooO0o.INSTANCE
            java.lang.String r3 = "signals"
            java.lang.String r0 = r0.getContentStringValue(r2, r3)
            if (r0 == 0) goto L_0x00b0
            int r2 = r0.length()
            if (r2 != 0) goto L_0x00a9
            goto L_0x00b0
        L_0x00a9:
            com.vungle.ads.internal.signals.SignalManager r2 = r23.getSignalManager()
            r2.updateTemplateSignals(r0)
        L_0x00b0:
            return r9
        L_0x00b1:
            java.lang.String r3 = "setOrientationProperties"
            boolean r3 = r0.equals(r3)
            if (r3 != 0) goto L_0x00bb
            goto L_0x0542
        L_0x00bb:
            oOOO0O0O.oO0OO00O.OooO0o r0 = oOOO0O0O.oO0OO00O.OooO0o.INSTANCE
            java.lang.String r3 = "forceOrientation"
            java.lang.String r0 = r0.getContentStringValue(r2, r3)
            if (r0 == 0) goto L_0x00f3
            int r2 = r0.length()
            if (r2 != 0) goto L_0x00cc
            goto L_0x00f3
        L_0x00cc:
            java.util.Locale r2 = java.util.Locale.ENGLISH
            java.lang.String r3 = "ENGLISH"
            java.lang.String r4 = "this as java.lang.String).toLowerCase(locale)"
            java.lang.String r0 = oOOO0O0O.o000ooo0.OooOOO0.OooO0o(r2, r3, r0, r2, r4)
            java.lang.String r2 = "landscape"
            boolean r2 = r0.equals(r2)
            if (r2 == 0) goto L_0x00e5
            oOOO0O0O.oO00oOo.R7N8DF4OVS r0 = r1.adWidget
            r2 = 6
            r0.setOrientation(r2)
            goto L_0x00f3
        L_0x00e5:
            java.lang.String r2 = "portrait"
            boolean r0 = r0.equals(r2)
            if (r0 == 0) goto L_0x00f3
            oOOO0O0O.oO00oOo.R7N8DF4OVS r0 = r1.adWidget
            r2 = 7
            r0.setOrientation(r2)
        L_0x00f3:
            return r9
        L_0x00f4:
            java.lang.String r3 = "error"
            boolean r3 = r0.equals(r3)
            if (r3 != 0) goto L_0x00fe
            goto L_0x0542
        L_0x00fe:
            oOOO0O0O.oO0OO00O.OooO0o r0 = oOOO0O0O.oO0OO00O.OooO0o.INSTANCE
            java.lang.String r3 = "code"
            java.lang.String r3 = r0.getContentStringValue(r2, r3)
            java.lang.String r4 = "fatal"
            java.lang.String r4 = r0.getContentStringValue(r2, r4)
            boolean r4 = java.lang.Boolean.parseBoolean(r4)
            java.lang.String r5 = "errorMessage"
            java.lang.String r0 = r0.getContentStringValue(r2, r5)
            if (r4 == 0) goto L_0x011b
            com.vungle.ads.internal.protos.Sdk$SDKError$Reason r2 = com.vungle.ads.internal.protos.Sdk$SDKError.Reason.AD_CLOSED_TEMPLATE_ERROR
            goto L_0x011d
        L_0x011b:
            com.vungle.ads.internal.protos.Sdk$SDKError$Reason r2 = com.vungle.ads.internal.protos.Sdk$SDKError.Reason.MRAID_ERROR
        L_0x011d:
            java.lang.String r5 = " : "
            java.lang.String r0 = oOOO0O0O.OoooOoo.C0810OooO0o.OooO0oo(r3, r5, r0)
            com.vungle.ads.MraidTemplateError r3 = new com.vungle.ads.MraidTemplateError
            r3.<init>(r2, r0)
            oOOO0O0O.oO0OO00O.OooOOOo r2 = oOOO0O0O.oO0OO00O.C7756OooOOOo.INSTANCE
            com.vungle.ads.internal.presenter.MRAIDPresenter$processCommand$8 r5 = new com.vungle.ads.internal.presenter.MRAIDPresenter$processCommand$8
            r5.<init>(r1, r3, r4, r0)
            r2.runOnUiThread(r5)
            return r9
        L_0x0133:
            java.lang.String r2 = "close"
            boolean r2 = r0.equals(r2)
            if (r2 != 0) goto L_0x013d
            goto L_0x0542
        L_0x013d:
            r23.closeView()
            return r9
        L_0x0141:
            java.lang.String r3 = "tpat"
            boolean r3 = r0.equals(r3)
            if (r3 != 0) goto L_0x014b
            goto L_0x0542
        L_0x014b:
            oOOO0O0O.oO0OO00O.OooO0o r0 = oOOO0O0O.oO0OO00O.OooO0o.INSTANCE
            java.lang.String r0 = r0.getContentStringValue(r2, r13)
            if (r0 == 0) goto L_0x01e1
            int r2 = r0.length()
            if (r2 != 0) goto L_0x015b
            goto L_0x01e1
        L_0x015b:
            r1.triggerEventMetricForTpat(r0)
            java.lang.String r10 = "checkpoint.0"
            boolean r2 = r0.equals(r10)
            if (r2 == 0) goto L_0x0181
            oOOO0O0O.oO00oO0.OooOo0 r2 = r1.advertisement
            oOOO0O0O.oOo00ooo.DxDJysLV5r r3 = r1.platform
            oOOO0O0O.oOo00ooo.Wja3o2vx62 r3 = (oOOO0O0O.oOo00ooo.C9920Wja3o2vx62) r3
            java.lang.String r3 = r3.getCarrierName()
            oOOO0O0O.oOo00ooo.DxDJysLV5r r4 = r1.platform
            oOOO0O0O.oOo00ooo.Wja3o2vx62 r4 = (oOOO0O0O.oOo00ooo.C9920Wja3o2vx62) r4
            float r4 = r4.getVolumeLevel()
            java.lang.String r4 = java.lang.String.valueOf(r4)
            java.util.List r2 = r2.getTpatUrls(r0, r3, r4)
            goto L_0x01a5
        L_0x0181:
            java.lang.String r2 = "video.length"
            boolean r2 = r0.equals(r2)
            if (r2 == 0) goto L_0x019a
            oOOO0O0O.oO00oO0.OooOo0 r2 = r1.advertisement
            long r3 = r1.videoLength
            java.lang.String r4 = java.lang.String.valueOf(r3)
            r7 = 0
            r5 = 0
            r6 = 4
            r3 = r0
            java.util.List r2 = oOOO0O0O.oO00oO0.C7449OooOo0.getTpatUrls$default(r2, r3, r4, r5, r6, r7)
            goto L_0x01a5
        L_0x019a:
            oOOO0O0O.oO00oO0.OooOo0 r2 = r1.advertisement
            r4 = 0
            r5 = 0
            r6 = 6
            r7 = 0
            r3 = r0
            java.util.List r2 = oOOO0O0O.oO00oO0.C7449OooOo0.getTpatUrls$default(r2, r3, r4, r5, r6, r7)
        L_0x01a5:
            if (r2 == 0) goto L_0x01d8
            java.lang.Iterable r2 = (java.lang.Iterable) r2
            java.util.Iterator r2 = r2.iterator()
        L_0x01ad:
            boolean r3 = r2.hasNext()
            if (r3 == 0) goto L_0x01d6
            java.lang.Object r3 = r2.next()
            java.lang.String r3 = (java.lang.String) r3
            oOOO0O0O.oO0OoooO.OooO0oO r4 = new oOOO0O0O.oO0OoooO.OooO0oO
            r4.<init>(r3)
            oOOO0O0O.oO0OoooO.OooO0oO r3 = r4.tpatKey(r0)
            oOOO0O0O.oO0OO00O.OooO0oO r4 = r23.getLogEntry()
            oOOO0O0O.oO0OoooO.OooO0oO r3 = r3.withLogEntry(r4)
            oOOO0O0O.oO0OoooO.OooO r3 = r3.build()
            oOOO0O0O.oO0OoooO.OooOO0O r4 = r23.getTpatSender()
            oOOO0O0O.oO0OoooO.OooOO0O.sendTpat$default(r4, r3, r12, r11, r8)
            goto L_0x01ad
        L_0x01d6:
            kotlin.Unit r2 = kotlin.Unit.INSTANCE
        L_0x01d8:
            boolean r0 = r0.equals(r10)
            if (r0 == 0) goto L_0x01e0
            r1.cp0Fired = r9
        L_0x01e0:
            return r9
        L_0x01e1:
            com.vungle.ads.TpatError r0 = new com.vungle.ads.TpatError
            com.vungle.ads.internal.protos.Sdk$SDKError$Reason r2 = com.vungle.ads.internal.protos.Sdk$SDKError.Reason.EMPTY_TPAT_ERROR
            java.lang.String r3 = "Empty tpat key"
            r0.<init>(r2, r3)
            oOOO0O0O.oO0OO00O.OooO0oO r2 = r23.getLogEntry()
            com.vungle.ads.VungleError r0 = r0.setLogEntry$vungle_ads_release(r2)
            r0.logErrorNoReturnValue$vungle_ads_release()
            return r9
        L_0x01f6:
            boolean r3 = r0.equals(r15)
            if (r3 != 0) goto L_0x0213
            goto L_0x0542
        L_0x01fe:
            java.lang.String r2 = "useCustomPrivacy"
            boolean r2 = r0.equals(r2)
            if (r2 != 0) goto L_0x0208
            goto L_0x0542
        L_0x0208:
            return r9
        L_0x0209:
            java.lang.String r3 = "openNonMraid"
            boolean r3 = r0.equals(r3)
            if (r3 != 0) goto L_0x0213
            goto L_0x0542
        L_0x0213:
            oOOO0O0O.oO00oO0.OooOo0 r0 = r1.advertisement
            oOOO0O0O.oO00oO0.SJowARcXwM r0 = r0.adUnit()
            if (r0 == 0) goto L_0x021f
            java.lang.String r8 = r0.getDeeplinkUrl()
        L_0x021f:
            oOOO0O0O.oO0OO00O.OooO0o r0 = oOOO0O0O.oO0OO00O.OooO0o.INSTANCE
            java.lang.String r0 = r0.getContentStringValue(r2, r10)
            oOOO0O0O.oO0OO00O.OooO00o r2 = oOOO0O0O.oO0OO00O.OooO00o.INSTANCE
            boolean r2 = r2.isValidUrl(r0)
            if (r2 != 0) goto L_0x0245
            com.vungle.ads.InvalidCTAUrl r2 = new com.vungle.ads.InvalidCTAUrl
            java.lang.String r3 = "Unable to open CTA Url ("
            r4 = 41
            java.lang.String r3 = oOOO0O0O.o000ooo0.OooOOO0.eyd3OXAZgV(r4, r3, r0)
            r2.<init>(r3)
            oOOO0O0O.oO0OO00O.OooO0oO r3 = r23.getLogEntry()
            com.vungle.ads.VungleError r2 = r2.setLogEntry$vungle_ads_release(r3)
            r2.logErrorNoReturnValue$vungle_ads_release()
        L_0x0245:
            boolean r2 = r23.shouldBlockAutoRedirect$vungle_ads_release()
            if (r2 == 0) goto L_0x0268
            r2 = 0
            r1.lastUserInteractionTimestamp = r2
            oOOO0O0O.oO0OOOo0.SJowARcXwM r16 = oOOO0O0O.oO0OOOo0.SJowARcXwM.INSTANCE
            oOOO0O0O.oO0OOOo0.OoooO r0 = new oOOO0O0O.oO0OOOo0.OoooO
            com.vungle.ads.internal.protos.Sdk$SDKMetric$SDKMetricType r2 = com.vungle.ads.internal.protos.Sdk$SDKMetric.SDKMetricType.BANNER_AUTO_REDIRECT
            r0.<init>(r2)
            oOOO0O0O.oO0OO00O.OooO0oO r18 = r23.getLogEntry()
            r21 = 0
            r19 = 0
            r20 = 4
            r17 = r0
            oOOO0O0O.oO0OOOo0.SJowARcXwM.logMetric$vungle_ads_release$default((oOOO0O0O.oO0OOOo0.SJowARcXwM) r16, (oOOO0O0O.oO0OOOo0.C7843OoooO) r17, (oOOO0O0O.oO0OO00O.C7753OooO0oO) r18, (java.lang.String) r19, (int) r20, (java.lang.Object) r21)
            return r9
        L_0x0268:
            r2 = 0
            r1.lastUserInteractionTimestamp = r2
            oOOO0O0O.oO00oOo.R7N8DF4OVS r2 = r1.adWidget
            android.content.Context r2 = r2.getContext()
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r2, r7)
            oOOO0O0O.oO0OO00O.OooO0oO r3 = r23.getLogEntry()
            oOOO0O0O.oO00oO0o.SJowARcXwM r4 = new oOOO0O0O.oO00oO0o.SJowARcXwM
            r4.<init>(r8, r1)
            boolean r0 = oOOO0O0O.oO0OO00O.SJowARcXwM.launch(r8, r0, r2, r3, r4)
            oOOO0O0O.oO00oO0o.Wja3o2vx62 r2 = r1.bus
            if (r2 == 0) goto L_0x0293
            oOOO0O0O.oO00oO0.o0000O00 r3 = r1.placement
            java.lang.String r3 = r3.getReferenceId()
            java.lang.String r4 = "adClick"
            r2.onNext(r15, r4, r3)
            kotlin.Unit r2 = kotlin.Unit.INSTANCE
        L_0x0293:
            if (r0 == 0) goto L_0x02a4
            oOOO0O0O.oO00oO0o.Wja3o2vx62 r0 = r1.bus
            if (r0 == 0) goto L_0x02a4
            oOOO0O0O.oO00oO0.o0000O00 r2 = r1.placement
            java.lang.String r2 = r2.getReferenceId()
            r0.onNext(r15, r6, r2)
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
        L_0x02a4:
            return r9
        L_0x02a5:
            java.lang.String r3 = "openPrivacy"
            boolean r3 = r0.equals(r3)
            if (r3 != 0) goto L_0x02af
            goto L_0x0542
        L_0x02af:
            oOOO0O0O.oO0OOOo0.SJowARcXwM r16 = oOOO0O0O.oO0OOOo0.SJowARcXwM.INSTANCE
            oOOO0O0O.oO0OOOo0.OoooO r0 = new oOOO0O0O.oO0OOOo0.OoooO
            com.vungle.ads.internal.protos.Sdk$SDKMetric$SDKMetricType r3 = com.vungle.ads.internal.protos.Sdk$SDKMetric.SDKMetricType.PRIVACY_URL_OPENED
            r0.<init>(r3)
            oOOO0O0O.oO0OO00O.OooO0oO r18 = r23.getLogEntry()
            r21 = 0
            r19 = 0
            r20 = 4
            r17 = r0
            oOOO0O0O.oO0OOOo0.SJowARcXwM.logMetric$vungle_ads_release$default((oOOO0O0O.oO0OOOo0.SJowARcXwM) r16, (oOOO0O0O.oO0OOOo0.C7843OoooO) r17, (oOOO0O0O.oO0OO00O.C7753OooO0oO) r18, (java.lang.String) r19, (int) r20, (java.lang.Object) r21)
            oOOO0O0O.oO0OO00O.OooO0o r0 = oOOO0O0O.oO0OO00O.OooO0o.INSTANCE
            java.lang.String r0 = r0.getContentStringValue(r2, r10)
            if (r0 == 0) goto L_0x031f
            int r2 = r0.length()
            if (r2 != 0) goto L_0x02d6
            goto L_0x031f
        L_0x02d6:
            oOOO0O0O.oO0OO00O.OooO00o r2 = oOOO0O0O.oO0OO00O.OooO00o.INSTANCE
            boolean r2 = r2.isValidUrl(r0)
            if (r2 != 0) goto L_0x02df
            goto L_0x031f
        L_0x02df:
            oOOO0O0O.oO00oOo.R7N8DF4OVS r2 = r1.adWidget
            android.content.Context r2 = r2.getContext()
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r2, r7)
            oOOO0O0O.oO0OO00O.OooO0oO r19 = r23.getLogEntry()
            r16 = 0
            r20 = 0
            r21 = 16
            r22 = 0
            r17 = r0
            r18 = r2
            boolean r2 = oOOO0O0O.oO0OO00O.SJowARcXwM.launch$default(r16, r17, r18, r19, r20, r21, r22)
            if (r2 == 0) goto L_0x030e
            oOOO0O0O.oO00oO0o.Wja3o2vx62 r0 = r1.bus
            if (r0 == 0) goto L_0x031e
            oOOO0O0O.oO00oO0.o0000O00 r2 = r1.placement
            java.lang.String r2 = r2.getReferenceId()
            r0.onNext(r15, r6, r2)
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            goto L_0x031e
        L_0x030e:
            com.vungle.ads.PrivacyUrlError r2 = new com.vungle.ads.PrivacyUrlError
            r2.<init>(r0)
            oOOO0O0O.oO0OO00O.OooO0oO r0 = r23.getLogEntry()
            com.vungle.ads.VungleError r0 = r2.setLogEntry$vungle_ads_release(r0)
            r0.logErrorNoReturnValue$vungle_ads_release()
        L_0x031e:
            return r9
        L_0x031f:
            com.vungle.ads.PrivacyUrlError r2 = new com.vungle.ads.PrivacyUrlError
            if (r0 != 0) goto L_0x0325
            java.lang.String r0 = "nonePrivacyUrl"
        L_0x0325:
            r2.<init>(r0)
            oOOO0O0O.oO0OO00O.OooO0oO r0 = r23.getLogEntry()
            com.vungle.ads.VungleError r0 = r2.setLogEntry$vungle_ads_release(r0)
            r0.logErrorNoReturnValue$vungle_ads_release()
            return r9
        L_0x0334:
            java.lang.String r4 = "pingUrl"
            boolean r5 = r0.equals(r4)
            if (r5 != 0) goto L_0x033e
            goto L_0x0542
        L_0x033e:
            oOOO0O0O.oO0OO00O.OooO0o r0 = oOOO0O0O.oO0OO00O.OooO0o.INSTANCE
            java.lang.String r5 = "requestType"
            java.lang.String r5 = r0.getContentStringValue(r2, r5)
            if (r5 == 0) goto L_0x0354
            java.util.Locale r6 = java.util.Locale.ROOT
            java.lang.String r5 = r5.toUpperCase(r6)
            java.lang.String r6 = "this as java.lang.String).toUpperCase(Locale.ROOT)"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r5, r6)
            goto L_0x0355
        L_0x0354:
            r5 = r8
        L_0x0355:
            java.lang.String r6 = "GET"
            java.lang.String r7 = "POST"
            java.lang.String[] r7 = new java.lang.String[]{r6, r7}
            java.util.List r7 = oOOO0O0O.oO0oO0.OooOO0O.o00Ooo(r7)
            java.lang.Iterable r7 = (java.lang.Iterable) r7
            boolean r7 = oOOO0O0O.oO0oO0.OooOO0.o00000(r7, r5)
            if (r7 != 0) goto L_0x0384
            com.vungle.ads.TpatError r0 = new com.vungle.ads.TpatError
            com.vungle.ads.internal.protos.Sdk$SDKError$Reason r2 = com.vungle.ads.internal.protos.Sdk$SDKError.Reason.TPAT_ERROR
            java.lang.String r3 = "Invalid request type: "
            java.lang.String r4 = ". Only 'GET' and 'POST' are supported"
            java.lang.String r3 = oOOO0O0O.o000ooo0.OooOOO0.OooO00o(r3, r5, r4)
            r0.<init>(r2, r3)
            oOOO0O0O.oO0OO00O.OooO0oO r2 = r23.getLogEntry()
            com.vungle.ads.VungleError r0 = r0.setLogEntry$vungle_ads_release(r2)
            r0.logErrorNoReturnValue$vungle_ads_release()
            return r9
        L_0x0384:
            java.lang.String r7 = r0.getContentStringValue(r2, r10)
            java.lang.String r10 = "requestData"
            java.lang.String r10 = r0.getContentStringValue(r2, r10)
            java.lang.String r13 = "retry"
            java.lang.String r13 = r0.getContentStringValue(r2, r13)
            boolean r13 = java.lang.Boolean.parseBoolean(r13)
            java.lang.String r14 = "headers"
            java.lang.String r0 = r0.getContentStringValue(r2, r14)
            if (r0 == 0) goto L_0x03e0
            oOOO0O0O.oO0ooO0.HISPj7KHQ7 r2 = oOOO0O0O.oO0ooO0.C8639Wja3o2vx62.HISPj7KHQ7     // Catch:{ Exception -> 0x03c7 }
            oOOO0O0O.oO0ooO0o.eyd3OXAZgV r14 = r2.DxDJysLV5r()     // Catch:{ Exception -> 0x03c7 }
            kotlin.reflect.KTypeProjection$Companion r15 = kotlin.reflect.KTypeProjection.Companion     // Catch:{ Exception -> 0x03c7 }
            oOOO0O0O.oO0oOO0O.OooOOO r8 = oOOO0O0O.oO0oOO0O.C8256OooO0oO.OooO0Oo(r3)     // Catch:{ Exception -> 0x03c7 }
            kotlin.reflect.KTypeProjection r8 = r15.invariant(r8)     // Catch:{ Exception -> 0x03c7 }
            oOOO0O0O.oO0oOO0O.OooOOO r3 = oOOO0O0O.oO0oOO0O.C8256OooO0oO.OooO0Oo(r3)     // Catch:{ Exception -> 0x03c7 }
            kotlin.reflect.KTypeProjection r3 = r15.invariant(r3)     // Catch:{ Exception -> 0x03c7 }
            oOOO0O0O.oO0oOO0O.OooOOO r3 = oOOO0O0O.oO0oOO0O.C8256OooO0oO.OooO0o(r8, r3)     // Catch:{ Exception -> 0x03c7 }
            kotlinx.serialization.KSerializer r3 = oOOO0O0O.oO0oOoO0.C8368OooOo0o.OoooOoo(r14, r3)     // Catch:{ Exception -> 0x03c7 }
            java.lang.Object r2 = r2.HISPj7KHQ7(r0, r3)     // Catch:{ Exception -> 0x03c7 }
            java.util.Map r2 = (java.util.Map) r2     // Catch:{ Exception -> 0x03c7 }
            goto L_0x03e1
        L_0x03c7:
            com.vungle.ads.TpatError r2 = new com.vungle.ads.TpatError
            com.vungle.ads.internal.protos.Sdk$SDKError$Reason r3 = com.vungle.ads.internal.protos.Sdk$SDKError.Reason.TPAT_ERROR
            java.lang.String r4 = "Failed to decode header: "
            java.lang.String r0 = r4.concat(r0)
            r2.<init>(r3, r0)
            oOOO0O0O.oO0OO00O.OooO0oO r0 = r23.getLogEntry()
            com.vungle.ads.VungleError r0 = r2.setLogEntry$vungle_ads_release(r0)
            r0.logErrorNoReturnValue$vungle_ads_release()
            return r9
        L_0x03e0:
            r2 = 0
        L_0x03e1:
            oOOO0O0O.oO0OO00O.OooOOoo r0 = oOOO0O0O.oO0OO00O.C7759OooOOoo.INSTANCE
            boolean r0 = r0.isUrlValid(r7)
            if (r0 != 0) goto L_0x03fe
            com.vungle.ads.TpatError r0 = new com.vungle.ads.TpatError
            com.vungle.ads.internal.protos.Sdk$SDKError$Reason r2 = com.vungle.ads.internal.protos.Sdk$SDKError.Reason.EMPTY_TPAT_ERROR
            java.lang.String r3 = "URL is missing in params from a template for generic tpat"
            r0.<init>(r2, r3)
            oOOO0O0O.oO0OO00O.OooO0oO r2 = r23.getLogEntry()
            com.vungle.ads.VungleError r0 = r0.setLogEntry$vungle_ads_release(r2)
            r0.logErrorNoReturnValue$vungle_ads_release()
            return r9
        L_0x03fe:
            if (r7 == 0) goto L_0x0438
            oOOO0O0O.oO0OoooO.OooO0oO r0 = new oOOO0O0O.oO0OoooO.OooO0oO
            r0.<init>(r7)
            oOOO0O0O.oO0OoooO.OooO0oO r0 = r0.headers(r2)
            oOOO0O0O.oO0OoooO.OooO0oO r0 = r0.body(r10)
            oOOO0O0O.oO0OoooO.OooO0oO r0 = r0.regularRetry(r13)
            oOOO0O0O.oO0OoooO.OooO0oO r0 = r0.tpatKey(r4)
            oOOO0O0O.oO0OO00O.OooO0oO r2 = r23.getLogEntry()
            oOOO0O0O.oO0OoooO.OooO0oO r0 = r0.withLogEntry(r2)
            boolean r2 = oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooO0o(r5, r6)
            if (r2 == 0) goto L_0x0427
            r0.get()
            goto L_0x042a
        L_0x0427:
            r0.post()
        L_0x042a:
            kotlin.Unit r2 = kotlin.Unit.INSTANCE
            oOOO0O0O.oO0OoooO.OooO r0 = r0.build()
            oOOO0O0O.oO0OoooO.OooOO0O r2 = r23.getTpatSender()
            r3 = 0
            oOOO0O0O.oO0OoooO.OooOO0O.sendTpat$default(r2, r0, r12, r11, r3)
        L_0x0438:
            return r9
        L_0x0439:
            java.lang.String r3 = "consentAction"
            boolean r3 = r0.equals(r3)
            if (r3 != 0) goto L_0x0443
            goto L_0x0542
        L_0x0443:
            oOOO0O0O.oO0OO00O.OooO0o r0 = oOOO0O0O.oO0OO00O.OooO0o.INSTANCE
            java.lang.String r0 = r0.getContentStringValue(r2, r13)
            com.vungle.ads.internal.privacy.PrivacyConsent r2 = com.vungle.ads.internal.privacy.PrivacyConsent.OPT_OUT
            java.lang.String r3 = r2.getValue()
            boolean r0 = oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooO0o(r0, r3)
            if (r0 == 0) goto L_0x045a
            java.lang.String r0 = r2.getValue()
            goto L_0x0460
        L_0x045a:
            com.vungle.ads.internal.privacy.PrivacyConsent r0 = com.vungle.ads.internal.privacy.PrivacyConsent.OPT_IN
            java.lang.String r0 = r0.getValue()
        L_0x0460:
            oOOO0O0O.oO00oOO0.Wja3o2vx62 r2 = oOOO0O0O.oO00oOO0.C7519Wja3o2vx62.INSTANCE
            java.lang.String r3 = "vungle_modal"
            r4 = 0
            r2.updateGdprConsent(r0, r3, r4)
            return r9
        L_0x0469:
            r5 = 0
            java.lang.String r3 = "actionWithValue"
            boolean r3 = r0.equals(r3)
            if (r3 != 0) goto L_0x0475
            goto L_0x0542
        L_0x0475:
            oOOO0O0O.oO0OO00O.OooO0o r0 = oOOO0O0O.oO0OO00O.OooO0o.INSTANCE
            java.lang.String r3 = r0.getContentStringValue(r2, r13)
            java.lang.String r7 = "value"
            java.lang.String r2 = r0.getContentStringValue(r2, r7)
            java.lang.String r0 = "videoLength"
            boolean r0 = r0.equalsIgnoreCase(r3)
            if (r0 == 0) goto L_0x04b5
            if (r2 == 0) goto L_0x0496
            long r7 = java.lang.Long.parseLong(r2)     // Catch:{ all -> 0x0494 }
            java.lang.Long r0 = java.lang.Long.valueOf(r7)     // Catch:{ all -> 0x0494 }
            goto L_0x0497
        L_0x0494:
            r0 = move-exception
            goto L_0x049c
        L_0x0496:
            r0 = 0
        L_0x0497:
            java.lang.Object r0 = kotlin.Result.m4391constructorimpl(r0)     // Catch:{ all -> 0x0494 }
            goto L_0x04a4
        L_0x049c:
            kotlin.Result$Failure r0 = kotlin.Wja3o2vx62.HISPj7KHQ7(r0)
            java.lang.Object r0 = kotlin.Result.m4391constructorimpl(r0)
        L_0x04a4:
            boolean r7 = kotlin.Result.m4397isFailureimpl(r0)
            if (r7 == 0) goto L_0x04ab
            r0 = 0
        L_0x04ab:
            java.lang.Long r0 = (java.lang.Long) r0
            if (r0 == 0) goto L_0x04b3
            long r5 = r0.longValue()
        L_0x04b3:
            r1.videoLength = r5
        L_0x04b5:
            java.lang.String r0 = "videoViewed"
            boolean r0 = r0.equalsIgnoreCase(r3)
            if (r0 == 0) goto L_0x0527
            r0 = 0
            if (r2 == 0) goto L_0x04cc
            float r2 = java.lang.Float.parseFloat(r2)     // Catch:{ NumberFormatException -> 0x04c5 }
            goto L_0x04cd
        L_0x04c5:
            oOOO0O0O.oO0OO00O.OooO0oo r2 = oOOO0O0O.oO0OO00O.OooO.Companion
            java.lang.String r3 = "value for videoViewed is null !"
            r2.e(r14, r3)
        L_0x04cc:
            r2 = r0
        L_0x04cd:
            oOOO0O0O.oO00oO0o.Wja3o2vx62 r3 = r1.bus
            if (r3 == 0) goto L_0x0527
            int r0 = (r2 > r0 ? 1 : (r2 == r0 ? 0 : -1))
            if (r0 <= 0) goto L_0x0527
            boolean r0 = r1.adViewed
            if (r0 != 0) goto L_0x0527
            r1.adViewed = r9
            oOOO0O0O.oO00oO0.o0000O00 r0 = r1.placement
            java.lang.String r0 = r0.getReferenceId()
            java.lang.String r2 = "adViewed"
            r5 = 0
            r3.onNext(r2, r5, r0)
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            com.vungle.ads.internal.model.BidPayload r0 = r1.bidPayload
            if (r0 == 0) goto L_0x0527
            java.util.List r0 = r0.getImpression()
            if (r0 == 0) goto L_0x0527
            java.lang.Iterable r0 = (java.lang.Iterable) r0
            java.util.Iterator r0 = r0.iterator()
        L_0x04f9:
            boolean r2 = r0.hasNext()
            if (r2 == 0) goto L_0x0525
            java.lang.Object r2 = r0.next()
            java.lang.String r2 = (java.lang.String) r2
            oOOO0O0O.oO0OoooO.OooO0oO r3 = new oOOO0O0O.oO0OoooO.OooO0oO
            r3.<init>(r2)
            java.lang.String r2 = "impression"
            oOOO0O0O.oO0OoooO.OooO0oO r2 = r3.tpatKey(r2)
            oOOO0O0O.oO0OO00O.OooO0oO r3 = r23.getLogEntry()
            oOOO0O0O.oO0OoooO.OooO0oO r2 = r2.withLogEntry(r3)
            oOOO0O0O.oO0OoooO.OooO r2 = r2.build()
            oOOO0O0O.oO0OoooO.OooOO0O r3 = r23.getTpatSender()
            r5 = 0
            oOOO0O0O.oO0OoooO.OooOO0O.sendTpat$default(r3, r2, r12, r11, r5)
            goto L_0x04f9
        L_0x0525:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
        L_0x0527:
            oOOO0O0O.oO00oO0o.BsUTWEAMAI r0 = new oOOO0O0O.oO00oO0o.BsUTWEAMAI
            r0.<init>(r1, r12)
            r4.post(r0)
            return r9
        L_0x0530:
            java.lang.String r2 = "action"
            boolean r2 = r0.equals(r2)
            if (r2 != 0) goto L_0x0539
            goto L_0x0542
        L_0x0539:
            return r9
        L_0x053a:
            java.lang.String r2 = "successfulView"
            boolean r3 = r0.equals(r2)
            if (r3 != 0) goto L_0x0566
        L_0x0542:
            com.vungle.ads.MraidJsError r2 = new com.vungle.ads.MraidJsError
            com.vungle.ads.internal.protos.Sdk$SDKError$Reason r3 = com.vungle.ads.internal.protos.Sdk$SDKError.Reason.MRAID_JS_CALL_EMPTY
            java.lang.String r4 = "Unknown MRAID Command: "
            java.lang.String r4 = r4.concat(r0)
            r2.<init>(r3, r4)
            oOOO0O0O.oO0OO00O.OooO0oO r3 = r23.getLogEntry()
            com.vungle.ads.VungleError r2 = r2.setLogEntry$vungle_ads_release(r3)
            r2.logErrorNoReturnValue$vungle_ads_release()
            oOOO0O0O.oO0OO00O.OooO0oo r2 = oOOO0O0O.oO0OO00O.OooO.Companion
            java.lang.String r3 = "processCommand# Unknown MRAID Command: "
            java.lang.String r0 = r3.concat(r0)
            r2.w(r14, r0)
            return r9
        L_0x0566:
            oOOO0O0O.oO00oO0o.Wja3o2vx62 r0 = r1.bus
            if (r0 == 0) goto L_0x0576
            oOOO0O0O.oO00oO0.o0000O00 r3 = r1.placement
            java.lang.String r3 = r3.getReferenceId()
            r4 = 0
            r0.onNext(r2, r4, r3)
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
        L_0x0576:
            oOOO0O0O.oO00oO0.o0000O00 r0 = r1.placement
            boolean r0 = r0.isRewardedVideo()
            if (r0 == 0) goto L_0x0598
            com.vungle.ads.internal.ConfigManager r0 = com.vungle.ads.internal.ConfigManager.INSTANCE
            boolean r0 = r0.isReportIncentivizedEnabled()
            if (r0 == 0) goto L_0x0598
            java.util.concurrent.atomic.AtomicBoolean r0 = r1.sendReportIncentivized
            boolean r0 = r0.getAndSet(r9)
            if (r0 != 0) goto L_0x0598
            java.util.concurrent.Executor r0 = r1.executor
            oOOO0O0O.oO00oO0o.BsUTWEAMAI r2 = new oOOO0O0O.oO00oO0o.BsUTWEAMAI
            r2.<init>(r1, r9)
            r0.execute(r2)
        L_0x0598:
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.vungle.ads.internal.presenter.MRAIDPresenter.processCommand(java.lang.String, kotlinx.serialization.json.DxDJysLV5r):boolean");
    }

    public final void setAdStartTime$vungle_ads_release(@Nullable Long l) {
        this.adStartTime = l;
    }

    public final void setAdVisibility(boolean z) {
        this.vungleWebClient.setAdVisibility(z);
    }

    public final void setBackEnabled$vungle_ads_release(boolean z) {
        this.backEnabled = z;
    }

    public final void setBus(@Nullable C7512Wja3o2vx62 wja3o2vx62) {
        this.bus = wja3o2vx62;
    }

    public final void setEventListener(@Nullable C7512Wja3o2vx62 wja3o2vx62) {
        this.bus = wja3o2vx62;
    }

    public final void setHeartbeatEnabled$vungle_ads_release(boolean z) {
        this.heartbeatEnabled = z;
    }

    public final void setLastUserInteractionTimestamp$vungle_ads_release(long j) {
        this.lastUserInteractionTimestamp = j;
    }

    public final void setPresenterDelegate$vungle_ads_release(@Nullable OooO0OO oooO0OO) {
        this.presenterDelegate = oooO0OO;
    }

    public final void setUserId$vungle_ads_release(@Nullable String str) {
        this.userId = str;
    }

    public final void setVideoLength$vungle_ads_release(long j) {
        this.videoLength = j;
    }

    public final boolean shouldBlockAutoRedirect$vungle_ads_release() {
        ConfigManager configManager = ConfigManager.INSTANCE;
        if (configManager.allowAutoRedirects()) {
            return false;
        }
        if (this.lastUserInteractionTimestamp == 0) {
            return true;
        }
        return System.currentTimeMillis() - this.lastUserInteractionTimestamp > configManager.afterClickDuration();
    }

    public final void start() {
        OooO.Companion.d(TAG, "start()");
        this.adWidget.resumeWeb();
        setAdVisibility(true);
    }

    public final void stop() {
        OooO.Companion.d(TAG, "stop()");
        this.adWidget.pauseWeb();
        setAdVisibility(false);
    }
}
