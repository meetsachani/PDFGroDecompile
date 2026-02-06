package oOOO0O0O.oO00oOo0;

import android.net.Uri;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.webkit.RenderProcessGoneDetail;
import android.webkit.ValueCallback;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import com.facebook.gamingservices.cloudgaming.internal.SDKConstants;
import com.facebook.gamingservices.internal.TournamentShareDialogURIBuilder;
import com.facebook.internal.ServerProtocol;
import com.ironsource.d9;
import com.ironsource.ne;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.vungle.ads.EvaluateJsError;
import com.vungle.ads.internal.ConfigManager;
import com.vungle.ads.internal.presenter.MRAIDPresenter;
import com.vungle.ads.internal.signals.SignalManager;
import java.util.concurrent.ExecutorService;
import kotlinx.serialization.json.DxDJysLV5r;
import oOOO0O0O.o00ooOo.C3416Wja3o2vx62;
import oOOO0O0O.o0oo0OoO.C6610SJowARcXwM;
import oOOO0O0O.oO000O0O.OooOO0O;
import oOOO0O0O.oO00oO0.C7449OooOo0;
import oOOO0O0O.oO00oO0.o0000O00;
import oOOO0O0O.oO00oO0O.BsUTWEAMAI;
import oOOO0O0O.oO00oO0O.R7N8DF4OVS;
import oOOO0O0O.oO00oOo.C7531OooO00o;
import oOOO0O0O.oO00oOo.C7532OyIbF7L6XB;
import oOOO0O0O.oO00oOo.C7534SJowARcXwM;
import oOOO0O0O.oO0OO00O.C7754OooO0oo;
import oOOO0O0O.oO0OO00O.OooO;
import oOOO0O0O.oO0oO00o.C8197BsUTWEAMAI;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB;
import oOOO0O0O.oO0ooO0.C8631OooOO0;
import oOOO0O0O.oO0ooO0.C8636OyIbF7L6XB;
import oOOO0O0O.oOOoOoOO.C9591OooOO0o;
import oOOO0O0O.oOo00ooo.C9918DxDJysLV5r;
import oOOO0O0O.oOo00ooo.C9920Wja3o2vx62;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class OyIbF7L6XB extends WebViewClient implements C7531OooO00o {
    @NotNull
    public static final cWbN6pumKk Companion = new cWbN6pumKk((C8263OyIbF7L6XB) null);
    @NotNull
    private static final String TAG = "VungleWebClient";
    @NotNull
    private final C7449OooOo0 advertisement;
    private boolean collectConsent;
    @Nullable
    private C7532OyIbF7L6XB errorHandler;
    @Nullable
    private String gdprAccept;
    @Nullable
    private String gdprBody;
    @Nullable
    private String gdprDeny;
    @Nullable
    private String gdprTitle;
    @Nullable
    private Boolean isViewable;
    @Nullable
    private WebView loadedWebView;
    @Nullable
    private C7534SJowARcXwM mraidDelegate;
    @NotNull
    private final ExecutorService offloadExecutor;
    @NotNull
    private final o0000O00 placement;
    @Nullable
    private final C9918DxDJysLV5r platform;
    private boolean ready;
    @Nullable
    private final SignalManager signalManager;
    @Nullable
    private R7N8DF4OVS webViewObserver;

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ OyIbF7L6XB(C7449OooOo0 oooOo0, o0000O00 o0000o00, ExecutorService executorService, SignalManager signalManager2, C9918DxDJysLV5r dxDJysLV5r, int i, C8263OyIbF7L6XB oyIbF7L6XB) {
        this(oooOo0, o0000o00, executorService, (i & 8) != 0 ? null : signalManager2, (i & 16) != 0 ? null : dxDJysLV5r);
    }

    public static /* synthetic */ void getCollectConsent$vungle_ads_release$annotations() {
    }

    public static /* synthetic */ void getErrorHandler$vungle_ads_release$annotations() {
    }

    public static /* synthetic */ void getGdprAccept$vungle_ads_release$annotations() {
    }

    public static /* synthetic */ void getGdprBody$vungle_ads_release$annotations() {
    }

    public static /* synthetic */ void getGdprDeny$vungle_ads_release$annotations() {
    }

    public static /* synthetic */ void getGdprTitle$vungle_ads_release$annotations() {
    }

    public static /* synthetic */ void getLoadedWebView$vungle_ads_release$annotations() {
    }

    public static /* synthetic */ void getMraidDelegate$vungle_ads_release$annotations() {
    }

    public static /* synthetic */ void getReady$vungle_ads_release$annotations() {
    }

    public static /* synthetic */ void getWebViewObserver$vungle_ads_release$annotations() {
    }

    private final void handleWebViewError(String str, String str2, boolean z) {
        String str3 = str2 + ' ' + str;
        C7532OyIbF7L6XB oyIbF7L6XB = this.errorHandler;
        if (oyIbF7L6XB != null) {
            ((MRAIDPresenter) oyIbF7L6XB).onReceivedError(str3, z);
        }
    }

    private final boolean isCriticalAsset(String str) {
        if (str.length() > 0) {
            return this.advertisement.isCriticalAsset(str);
        }
        return false;
    }

    public static /* synthetic */ void isViewable$vungle_ads_release$annotations() {
    }

    private final void runJavascriptOnWebView(WebView webView, String str) {
        try {
            C7754OooO0oo oooO0oo = OooO.Companion;
            oooO0oo.w(TAG, "mraid Injecting JS " + str);
            if (webView != null) {
                webView.evaluateJavascript(str, (ValueCallback) null);
            }
        } catch (Throwable th) {
            new EvaluateJsError("Evaluate js failed " + th.getLocalizedMessage()).setLogEntry$vungle_ads_release(this.advertisement.getLogEntry$vungle_ads_release()).logErrorNoReturnValue$vungle_ads_release();
        }
    }

    /* access modifiers changed from: private */
    /* renamed from: shouldOverrideUrlLoading$lambda-6$lambda-1  reason: not valid java name */
    public static final void m4408shouldOverrideUrlLoading$lambda6$lambda1(OyIbF7L6XB oyIbF7L6XB, Handler handler, WebView webView) {
        C8255OooO0o0.OooOOO0(oyIbF7L6XB, "this$0");
        C8255OooO0o0.OooOOO0(handler, "$handler");
        DxDJysLV5r createMRAIDArgs = oyIbF7L6XB.advertisement.createMRAIDArgs();
        handler.post(new C6610SJowARcXwM(oyIbF7L6XB, 10, webView, "window.vungle.mraidBridge.notifyReadyEvent(" + createMRAIDArgs + ')'));
    }

    /* access modifiers changed from: private */
    /* renamed from: shouldOverrideUrlLoading$lambda-6$lambda-1$lambda-0  reason: not valid java name */
    public static final void m4409shouldOverrideUrlLoading$lambda6$lambda1$lambda0(OyIbF7L6XB oyIbF7L6XB, WebView webView, String str) {
        C8255OooO0o0.OooOOO0(oyIbF7L6XB, "this$0");
        C8255OooO0o0.OooOOO0(str, "$injectJs");
        oyIbF7L6XB.runJavascriptOnWebView(webView, str);
    }

    /* access modifiers changed from: private */
    /* renamed from: shouldOverrideUrlLoading$lambda-6$lambda-5$lambda-4  reason: not valid java name */
    public static final void m4410shouldOverrideUrlLoading$lambda6$lambda5$lambda4(C7534SJowARcXwM sJowARcXwM, String str, DxDJysLV5r dxDJysLV5r, Handler handler, OyIbF7L6XB oyIbF7L6XB, WebView webView) {
        C8255OooO0o0.OooOOO0(sJowARcXwM, "$it");
        C8255OooO0o0.OooOOO0(str, "$command");
        C8255OooO0o0.OooOOO0(dxDJysLV5r, "$args");
        C8255OooO0o0.OooOOO0(handler, "$handler");
        C8255OooO0o0.OooOOO0(oyIbF7L6XB, "this$0");
        if (((MRAIDPresenter) sJowARcXwM).processCommand(str, dxDJysLV5r)) {
            handler.post(new OooOO0O(1, oyIbF7L6XB, webView));
        }
    }

    /* access modifiers changed from: private */
    /* renamed from: shouldOverrideUrlLoading$lambda-6$lambda-5$lambda-4$lambda-3  reason: not valid java name */
    public static final void m4411shouldOverrideUrlLoading$lambda6$lambda5$lambda4$lambda3(OyIbF7L6XB oyIbF7L6XB, WebView webView) {
        C8255OooO0o0.OooOOO0(oyIbF7L6XB, "this$0");
        oyIbF7L6XB.runJavascriptOnWebView(webView, "window.vungle.mraidBridge.notifyCommandComplete()");
    }

    public final boolean getCollectConsent$vungle_ads_release() {
        return this.collectConsent;
    }

    @Nullable
    public final C7532OyIbF7L6XB getErrorHandler$vungle_ads_release() {
        return this.errorHandler;
    }

    @Nullable
    public final String getGdprAccept$vungle_ads_release() {
        return this.gdprAccept;
    }

    @Nullable
    public final String getGdprBody$vungle_ads_release() {
        return this.gdprBody;
    }

    @Nullable
    public final String getGdprDeny$vungle_ads_release() {
        return this.gdprDeny;
    }

    @Nullable
    public final String getGdprTitle$vungle_ads_release() {
        return this.gdprTitle;
    }

    @Nullable
    public final WebView getLoadedWebView$vungle_ads_release() {
        return this.loadedWebView;
    }

    @Nullable
    public final C7534SJowARcXwM getMraidDelegate$vungle_ads_release() {
        return this.mraidDelegate;
    }

    public final boolean getReady$vungle_ads_release() {
        return this.ready;
    }

    @Nullable
    public final R7N8DF4OVS getWebViewObserver$vungle_ads_release() {
        return this.webViewObserver;
    }

    @Nullable
    public final Boolean isViewable$vungle_ads_release() {
        return this.isViewable;
    }

    public final void notifyDiskAvailableSize(long j) {
        WebView webView = this.loadedWebView;
        if (webView != null) {
            runJavascriptOnWebView(webView, "window.vungle.mraidBridgeExt.notifyAvailableDiskSpace(" + j + ')');
        }
    }

    public void notifyPropertiesChange(boolean z) {
        WebView webView = this.loadedWebView;
        if (webView != null) {
            C8631OooOO0 oooOO0 = new C8631OooOO0();
            C8631OooOO0 oooOO02 = new C8631OooOO0();
            oooOO02.Wja3o2vx62("width", C8636OyIbF7L6XB.HISPj7KHQ7(Integer.valueOf(webView.getWidth())));
            oooOO02.Wja3o2vx62("height", C8636OyIbF7L6XB.HISPj7KHQ7(Integer.valueOf(webView.getHeight())));
            DxDJysLV5r HISPj7KHQ7 = oooOO02.HISPj7KHQ7();
            C8631OooOO0 oooOO03 = new C8631OooOO0();
            oooOO03.Wja3o2vx62("x", C8636OyIbF7L6XB.HISPj7KHQ7(0));
            oooOO03.Wja3o2vx62("y", C8636OyIbF7L6XB.HISPj7KHQ7(0));
            oooOO03.Wja3o2vx62("width", C8636OyIbF7L6XB.HISPj7KHQ7(Integer.valueOf(webView.getWidth())));
            oooOO03.Wja3o2vx62("height", C8636OyIbF7L6XB.HISPj7KHQ7(Integer.valueOf(webView.getHeight())));
            DxDJysLV5r HISPj7KHQ72 = oooOO03.HISPj7KHQ7();
            C8631OooOO0 oooOO04 = new C8631OooOO0();
            Boolean bool = Boolean.FALSE;
            C9591OooOO0o.Oooo00O(oooOO04, "sms", bool);
            C9591OooOO0o.Oooo00O(oooOO04, "tel", bool);
            C9591OooOO0o.Oooo00O(oooOO04, "calendar", bool);
            C9591OooOO0o.Oooo00O(oooOO04, "storePicture", bool);
            C9591OooOO0o.Oooo00O(oooOO04, "inlineVideo", bool);
            DxDJysLV5r HISPj7KHQ73 = oooOO04.HISPj7KHQ7();
            oooOO0.Wja3o2vx62(SDKConstants.PARAM_CONTEXT_MAX_SIZE, HISPj7KHQ7);
            oooOO0.Wja3o2vx62("screenSize", HISPj7KHQ7);
            oooOO0.Wja3o2vx62("defaultPosition", HISPj7KHQ72);
            oooOO0.Wja3o2vx62("currentPosition", HISPj7KHQ72);
            oooOO0.Wja3o2vx62("supports", HISPj7KHQ73);
            C9591OooOO0o.Oooo00o(oooOO0, "placementType", this.advertisement.templateType());
            Boolean bool2 = this.isViewable;
            if (bool2 != null) {
                C9591OooOO0o.Oooo00O(oooOO0, d9.h.o, bool2);
            }
            C9591OooOO0o.Oooo00o(oooOO0, ne.E, "android");
            C9591OooOO0o.Oooo00o(oooOO0, "osVersion", String.valueOf(Build.VERSION.SDK_INT));
            C9591OooOO0o.Oooo00O(oooOO0, "incentivized", Boolean.valueOf(this.placement.isRewardedVideo()));
            C9591OooOO0o.Oooo00o(oooOO0, ServerProtocol.FALLBACK_DIALOG_PARAM_VERSION, "1.0");
            C9918DxDJysLV5r dxDJysLV5r = this.platform;
            if (dxDJysLV5r != null) {
                C9591OooOO0o.Oooo00O(oooOO0, "isSilent", Boolean.valueOf(((C9920Wja3o2vx62) dxDJysLV5r).isSilentModeEnabled()));
            }
            if (this.collectConsent) {
                C9591OooOO0o.Oooo00O(oooOO0, "consentRequired", Boolean.TRUE);
                C9591OooOO0o.Oooo00o(oooOO0, "consentTitleText", this.gdprTitle);
                C9591OooOO0o.Oooo00o(oooOO0, "consentBodyText", this.gdprBody);
                C9591OooOO0o.Oooo00o(oooOO0, "consentAcceptButtonText", this.gdprAccept);
                C9591OooOO0o.Oooo00o(oooOO0, "consentDenyButtonText", this.gdprDeny);
            } else {
                C9591OooOO0o.Oooo00O(oooOO0, "consentRequired", bool);
            }
            if (!ConfigManager.INSTANCE.signalsDisabled()) {
                SignalManager signalManager2 = this.signalManager;
                String str = null;
                String uuid = signalManager2 != null ? signalManager2.getUuid() : null;
                if (!(uuid == null || uuid.length() == 0)) {
                    SignalManager signalManager3 = this.signalManager;
                    if (signalManager3 != null) {
                        str = signalManager3.getUuid();
                    }
                    C9591OooOO0o.Oooo00o(oooOO0, "sessionId", str);
                }
            }
            C9591OooOO0o.Oooo00o(oooOO0, "sdkVersion", oOOO0O0O.oO0OOOo0.OooOO0O.VERSION_NAME);
            DxDJysLV5r HISPj7KHQ74 = oooOO0.HISPj7KHQ7();
            runJavascriptOnWebView(webView, "window.vungle.mraidBridge.notifyPropertiesChange(" + HISPj7KHQ74 + ',' + z + ')');
        }
    }

    public final void notifySilentModeChange(boolean z) {
        WebView webView = this.loadedWebView;
        if (webView != null) {
            C8631OooOO0 oooOO0 = new C8631OooOO0();
            C9591OooOO0o.Oooo00O(oooOO0, "isSilent", Boolean.valueOf(z));
            DxDJysLV5r HISPj7KHQ7 = oooOO0.HISPj7KHQ7();
            runJavascriptOnWebView(webView, "window.vungle.mraidBridge.notifyPropertiesChange(" + HISPj7KHQ7 + ')');
        }
    }

    public void onPageFinished(@Nullable WebView webView, @Nullable String str) {
        super.onPageFinished(webView, str);
        if (webView != null) {
            this.loadedWebView = webView;
            webView.setVisibility(0);
            notifyPropertiesChange(true);
            if (Build.VERSION.SDK_INT >= 29) {
                webView.setWebViewRenderProcessClient(new SJowARcXwM(this.errorHandler));
            }
            R7N8DF4OVS r7n8df4ovs = this.webViewObserver;
            if (r7n8df4ovs != null) {
                ((BsUTWEAMAI) r7n8df4ovs).onPageFinished(webView);
            }
        }
    }

    @C8197BsUTWEAMAI
    public void onReceivedError(@Nullable WebView webView, int i, @NotNull String str, @NotNull String str2) {
        C8255OooO0o0.OooOOO0(str, "description");
        C8255OooO0o0.OooOOO0(str2, "failingUrl");
        super.onReceivedError(webView, i, str, str2);
    }

    public void onReceivedHttpError(@Nullable WebView webView, @Nullable WebResourceRequest webResourceRequest, @Nullable WebResourceResponse webResourceResponse) {
        super.onReceivedHttpError(webView, webResourceRequest, webResourceResponse);
        Uri uri = null;
        String valueOf = String.valueOf(webResourceResponse != null ? Integer.valueOf(webResourceResponse.getStatusCode()) : null);
        if (webResourceRequest != null) {
            uri = webResourceRequest.getUrl();
        }
        String valueOf2 = String.valueOf(uri);
        boolean z = false;
        boolean z2 = webResourceRequest != null && webResourceRequest.isForMainFrame();
        OooO.Companion.e(TAG, "Http Error desc " + valueOf + ' ' + z2 + " for URL " + valueOf2);
        if (isCriticalAsset(valueOf2) && z2) {
            z = true;
        }
        handleWebViewError(valueOf, valueOf2, z);
    }

    public boolean onRenderProcessGone(@Nullable WebView webView, @Nullable RenderProcessGoneDetail renderProcessGoneDetail) {
        Boolean bool = null;
        this.loadedWebView = null;
        C7754OooO0oo oooO0oo = OooO.Companion;
        StringBuilder sb = new StringBuilder("onRenderProcessGone url: ");
        sb.append(webView != null ? webView.getUrl() : null);
        sb.append(", did crash: ");
        sb.append(renderProcessGoneDetail != null ? Boolean.valueOf(renderProcessGoneDetail.didCrash()) : null);
        oooO0oo.w(TAG, sb.toString());
        C7532OyIbF7L6XB oyIbF7L6XB = this.errorHandler;
        if (oyIbF7L6XB == null) {
            return super.onRenderProcessGone(webView, renderProcessGoneDetail);
        }
        if (renderProcessGoneDetail != null) {
            bool = Boolean.valueOf(renderProcessGoneDetail.didCrash());
        }
        return ((MRAIDPresenter) oyIbF7L6XB).onWebRenderingProcessGone(webView, bool);
    }

    public void setAdVisibility(boolean z) {
        this.isViewable = Boolean.valueOf(z);
        notifyPropertiesChange(false);
    }

    public final void setCollectConsent$vungle_ads_release(boolean z) {
        this.collectConsent = z;
    }

    public void setConsentStatus(boolean z, @Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4) {
        this.collectConsent = z;
        this.gdprTitle = str;
        this.gdprBody = str2;
        this.gdprAccept = str3;
        this.gdprDeny = str4;
    }

    public void setErrorHandler(@NotNull C7532OyIbF7L6XB oyIbF7L6XB) {
        C8255OooO0o0.OooOOO0(oyIbF7L6XB, "errorHandler");
        this.errorHandler = oyIbF7L6XB;
    }

    public final void setErrorHandler$vungle_ads_release(@Nullable C7532OyIbF7L6XB oyIbF7L6XB) {
        this.errorHandler = oyIbF7L6XB;
    }

    public final void setGdprAccept$vungle_ads_release(@Nullable String str) {
        this.gdprAccept = str;
    }

    public final void setGdprBody$vungle_ads_release(@Nullable String str) {
        this.gdprBody = str;
    }

    public final void setGdprDeny$vungle_ads_release(@Nullable String str) {
        this.gdprDeny = str;
    }

    public final void setGdprTitle$vungle_ads_release(@Nullable String str) {
        this.gdprTitle = str;
    }

    public final void setLoadedWebView$vungle_ads_release(@Nullable WebView webView) {
        this.loadedWebView = webView;
    }

    public void setMraidDelegate(@Nullable C7534SJowARcXwM sJowARcXwM) {
        this.mraidDelegate = sJowARcXwM;
    }

    public final void setMraidDelegate$vungle_ads_release(@Nullable C7534SJowARcXwM sJowARcXwM) {
        this.mraidDelegate = sJowARcXwM;
    }

    public final void setReady$vungle_ads_release(boolean z) {
        this.ready = z;
    }

    public final void setViewable$vungle_ads_release(@Nullable Boolean bool) {
        this.isViewable = bool;
    }

    public void setWebViewObserver(@Nullable R7N8DF4OVS r7n8df4ovs) {
        this.webViewObserver = r7n8df4ovs;
    }

    public final void setWebViewObserver$vungle_ads_release(@Nullable R7N8DF4OVS r7n8df4ovs) {
        this.webViewObserver = r7n8df4ovs;
    }

    @C8197BsUTWEAMAI
    public boolean shouldOverrideUrlLoading(@Nullable WebView webView, @Nullable String str) {
        C7754OooO0oo oooO0oo = OooO.Companion;
        oooO0oo.d(TAG, "MRAID Command " + str);
        if (str == null || str.length() == 0) {
            oooO0oo.e(TAG, "Invalid URL ");
            return false;
        }
        Uri parse = Uri.parse(str);
        if (parse == null || parse.getScheme() == null) {
            return false;
        }
        String scheme = parse.getScheme();
        if (C8255OooO0o0.OooO0o(scheme, CampaignEx.JSON_KEY_MRAID)) {
            String host = parse.getHost();
            if (host != null) {
                if (!"propertiesChangeCompleted".equals(host)) {
                    C7534SJowARcXwM sJowARcXwM = this.mraidDelegate;
                    if (sJowARcXwM != null) {
                        C8631OooOO0 oooOO0 = new C8631OooOO0();
                        for (String next : parse.getQueryParameterNames()) {
                            C8255OooO0o0.OooOO0o(next, "param");
                            C9591OooOO0o.Oooo00o(oooOO0, next, parse.getQueryParameter(next));
                        }
                        this.offloadExecutor.submit(new C3416Wja3o2vx62(sJowARcXwM, host, oooOO0.HISPj7KHQ7(), new Handler(Looper.getMainLooper()), this, webView, 6));
                    }
                } else if (!this.ready) {
                    this.ready = true;
                    this.offloadExecutor.submit(new C6610SJowARcXwM(this, 11, new Handler(Looper.getMainLooper()), webView));
                }
                return true;
            }
        } else if ("http".equalsIgnoreCase(scheme) || TournamentShareDialogURIBuilder.scheme.equalsIgnoreCase(scheme)) {
            oooO0oo.d(TAG, "Open URL".concat(str));
            C7534SJowARcXwM sJowARcXwM2 = this.mraidDelegate;
            if (sJowARcXwM2 != null) {
                C8631OooOO0 oooOO02 = new C8631OooOO0();
                C9591OooOO0o.Oooo00o(oooOO02, "url", str);
                ((MRAIDPresenter) sJowARcXwM2).processCommand("openNonMraid", oooOO02.HISPj7KHQ7());
            }
            return true;
        }
        return false;
    }

    public OyIbF7L6XB(@NotNull C7449OooOo0 oooOo0, @NotNull o0000O00 o0000o00, @NotNull ExecutorService executorService, @Nullable SignalManager signalManager2, @Nullable C9918DxDJysLV5r dxDJysLV5r) {
        C8255OooO0o0.OooOOO0(oooOo0, "advertisement");
        C8255OooO0o0.OooOOO0(o0000o00, "placement");
        C8255OooO0o0.OooOOO0(executorService, "offloadExecutor");
        this.advertisement = oooOo0;
        this.placement = o0000o00;
        this.offloadExecutor = executorService;
        this.signalManager = signalManager2;
        this.platform = dxDJysLV5r;
    }

    public void onReceivedError(@Nullable WebView webView, @Nullable WebResourceRequest webResourceRequest, @Nullable WebResourceError webResourceError) {
        super.onReceivedError(webView, webResourceRequest, webResourceError);
        Uri uri = null;
        String valueOf = String.valueOf(webResourceError != null ? webResourceError.getDescription() : null);
        if (webResourceRequest != null) {
            uri = webResourceRequest.getUrl();
        }
        String valueOf2 = String.valueOf(uri);
        boolean z = false;
        boolean z2 = webResourceRequest != null && webResourceRequest.isForMainFrame();
        OooO.Companion.e(TAG, "Error desc " + valueOf + ' ' + z2 + " for URL " + valueOf2);
        if (isCriticalAsset(valueOf2) && z2) {
            z = true;
        }
        handleWebViewError(valueOf, valueOf2, z);
    }
}
