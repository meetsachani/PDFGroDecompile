package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.renderer;

import android.graphics.Bitmap;
import android.webkit.RenderProcessGoneDetail;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import androidx.webkit.WebViewClientCompat;
import com.facebook.login.LoginLogger;
import com.ironsource.d9;
import com.moloco.sdk.acm.DxDJysLV5r;
import com.moloco.sdk.acm.HISPj7KHQ7;
import com.moloco.sdk.acm.SJowARcXwM;
import com.moloco.sdk.internal.MolocoLogger;
import com.moloco.sdk.internal.client_metrics_data.a;
import com.moloco.sdk.internal.client_metrics_data.c;
import com.moloco.sdk.internal.client_metrics_data.d;
import com.moloco.sdk.internal.publisher.C6887OooO0oo;
import java.util.concurrent.CancellationException;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.flow.BsUTWEAMAI;
import kotlinx.coroutines.flow.C7031OooOo0o;
import oOOO0O0O.o000ooo0.OooOOO0;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.o00o00o.C2736OooOO0O;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOoO0.C8374OooOooO;
import oOOO0O0O.oO0oOoO0.o0ooOOo;
import oOOO0O0O.oO0oOoo0.C8492OoooOOO;
import oOOO0O0O.oO0oOoo0.C8503Oooooo0;
import oOOO0O0O.oO0oo00O.C8562OooO0oo;
import oOOO0O0O.oO0oo00O.C8577R7N8DF4OVS;
import oOOO0O0O.oOo00OoO.C9869SJowARcXwM;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;

public final class OyIbF7L6XB extends WebViewClientCompat {
    public static final /* synthetic */ int o000 = 0;
    public final C8577R7N8DF4OVS o0000OO = C6887OooO0oo.HISPj7KHQ7(C8562OooO0oo.HISPj7KHQ7);
    public final com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.renderer.events.handlers.OyIbF7L6XB o0000OO0;
    public final C7031OooOo0o o0000OOO;
    public final C7031OooOo0o o0000OOo;
    public final C8492OoooOOO o0000Oo;
    public final C7031OooOo0o o0000Oo0;
    public final C7031OooOo0o o0000OoO;
    public int o0000o;
    public final C8492OoooOOO o0000o0;
    public o0ooOOo o0000o0O;
    public final C7031OooOo0o o0000o0o;
    public final int o0000oO0;
    public o0ooOOo o0000oOO;
    public SJowARcXwM o0000oOo;
    public SJowARcXwM o0000oo0;
    public String o0000ooO;

    public OyIbF7L6XB(com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.renderer.events.handlers.OyIbF7L6XB oyIbF7L6XB) {
        this.o0000OO0 = oyIbF7L6XB;
        int i = C8374OooOooO.HISPj7KHQ7;
        Boolean bool = Boolean.FALSE;
        C7031OooOo0o HISPj7KHQ7 = C8503Oooooo0.HISPj7KHQ7(bool);
        this.o0000OOO = HISPj7KHQ7;
        this.o0000OOo = HISPj7KHQ7;
        C7031OooOo0o HISPj7KHQ72 = C8503Oooooo0.HISPj7KHQ7(bool);
        this.o0000Oo0 = HISPj7KHQ72;
        this.o0000Oo = BsUTWEAMAI.eyd3OXAZgV(HISPj7KHQ72);
        C7031OooOo0o HISPj7KHQ73 = C8503Oooooo0.HISPj7KHQ7((Object) null);
        this.o0000OoO = HISPj7KHQ73;
        this.o0000o0 = BsUTWEAMAI.eyd3OXAZgV(HISPj7KHQ73);
        this.o0000o0o = C8503Oooooo0.HISPj7KHQ7(bool);
        this.o0000oO0 = 3;
    }

    public final boolean DxDJysLV5r(int i) {
        MolocoLogger molocoLogger = MolocoLogger.INSTANCE;
        StringBuilder OooOO0 = C2371HISPj7KHQ7.OooOO0(i, "errorCode: ", ", (errorCode == UNKNOWN_ERROR || errorCode == NETWORK_ERROR): ");
        OooOO0.append(i == -1 || i == -2);
        MolocoLogger.debug$default(molocoLogger, "TemplateWebViewClientImpl", OooOO0.toString(), false, 4, (Object) null);
        StringBuilder sb = new StringBuilder("retryCount: ");
        sb.append(this.o0000o);
        sb.append(", MAX_RETRY_LIMIT: ");
        int i2 = this.o0000oO0;
        sb.append(i2);
        sb.append(", retryCount < MAX_RETRY_LIMIT: ");
        sb.append(this.o0000o < i2);
        MolocoLogger.debug$default(molocoLogger, "TemplateWebViewClientImpl", sb.toString(), false, 4, (Object) null);
        return (i == -1 || i == -2) && this.o0000o < i2;
    }

    public final void d() {
        MolocoLogger molocoLogger = MolocoLogger.INSTANCE;
        StringBuilder sb = new StringBuilder("HTML Page finished loading is success: ");
        C8492OoooOOO ooooOOO = this.o0000o0;
        sb.append(ooooOOO.getValue() == null);
        MolocoLogger.info$default(molocoLogger, "TemplateWebViewClientImpl", sb.toString(), (Throwable) null, false, 12, (Object) null);
        Boolean bool = Boolean.TRUE;
        C7031OooOo0o oooOo0o = this.o0000Oo0;
        oooOo0o.getClass();
        oooOo0o.OooO0o0((Object) null, bool);
        if (ooooOOO.getValue() != null) {
            MolocoLogger.info$default(molocoLogger, "TemplateWebViewClientImpl", "Unrecoverable error occurred, not setting isLoaded to true", (Throwable) null, false, 12, (Object) null);
            Boolean bool2 = Boolean.FALSE;
            C7031OooOo0o oooOo0o2 = this.o0000OOO;
            oooOo0o2.getClass();
            oooOo0o2.OooO0o0((Object) null, bool2);
            o0ooOOo o0ooooo = this.o0000oOO;
            if (o0ooooo != null) {
                o0ooooo.Wja3o2vx62((CancellationException) null);
            }
            HISPj7KHQ7 hISPj7KHQ7 = HISPj7KHQ7.HISPj7KHQ7;
            DxDJysLV5r dxDJysLV5r = new DxDJysLV5r(a.WebviewPageLoadEnd.b());
            c cVar = c.Result;
            dxDJysLV5r.BsUTWEAMAI(cVar.b(), LoginLogger.EVENT_EXTRAS_FAILURE);
            c cVar2 = c.Reason;
            String b2 = cVar2.b();
            String str = this.o0000ooO;
            String str2 = "unknown";
            if (str == null) {
                str = str2;
            }
            dxDJysLV5r.BsUTWEAMAI(b2, str);
            HISPj7KHQ7.OooO0oO(dxDJysLV5r);
            SJowARcXwM sJowARcXwM = this.o0000oOo;
            if (sJowARcXwM != null) {
                sJowARcXwM.R7N8DF4OVS(cVar.b(), LoginLogger.EVENT_EXTRAS_FAILURE);
                String b3 = cVar2.b();
                String str3 = this.o0000ooO;
                if (str3 != null) {
                    str2 = str3;
                }
                sJowARcXwM.R7N8DF4OVS(b3, str2);
                HISPj7KHQ7.OooO0oo(sJowARcXwM);
                return;
            }
            return;
        }
        MolocoLogger.info$default(molocoLogger, "TemplateWebViewClientImpl", "Waiting for content HTML assets to load or error out", (Throwable) null, false, 12, (Object) null);
        HISPj7KHQ7 hISPj7KHQ72 = HISPj7KHQ7.HISPj7KHQ7;
        DxDJysLV5r dxDJysLV5r2 = new DxDJysLV5r(a.WebviewPageLoadEnd.b());
        c cVar3 = c.Result;
        dxDJysLV5r2.BsUTWEAMAI(cVar3.b(), "success");
        HISPj7KHQ7.OooO0oO(dxDJysLV5r2);
        SJowARcXwM sJowARcXwM2 = this.o0000oOo;
        if (sJowARcXwM2 != null) {
            sJowARcXwM2.R7N8DF4OVS(cVar3.b(), "success");
            HISPj7KHQ7.OooO0oo(sJowARcXwM2);
        }
        this.o0000oOO = kotlinx.coroutines.HISPj7KHQ7.SJowARcXwM(this.o0000OO, (C9869SJowARcXwM) null, (CoroutineStart) null, new c$c(this, (C9872eyd3OXAZgV<? super c$c>) null), 3);
    }

    public final void eyd3OXAZgV(WebView webView, WebResourceRequest webResourceRequest, C2736OooOO0O oooOO0O) {
        C8255OooO0o0.OooOOO0(webView, "view");
        C8255OooO0o0.OooOOO0(webResourceRequest, "request");
        Boolean bool = Boolean.TRUE;
        C7031OooOo0o oooOo0o = this.o0000o0o;
        oooOo0o.getClass();
        oooOo0o.OooO0o0((Object) null, bool);
        MolocoLogger molocoLogger = MolocoLogger.INSTANCE;
        MolocoLogger.info$default(molocoLogger, "TemplateWebViewClientImpl", "Received error: " + oooOO0O.Wja3o2vx62() + ", with description: " + oooOO0O.HISPj7KHQ7() + " for url: " + webResourceRequest.getUrl(), (Throwable) null, false, 12, (Object) null);
        String uri = webResourceRequest.getUrl().toString();
        C8255OooO0o0.OooOO0o(uri, "request.url.toString()");
        webView.evaluateJavascript(OooOOO0.OooO00o("ContentChecker.isRequiredContent('", uri, "');"), new BsUTWEAMAI(oooOO0O, this, webView));
        super.eyd3OXAZgV(webView, webResourceRequest, oooOO0O);
    }

    public final void onPageFinished(WebView webView, String str) {
        super.onPageFinished(webView, str);
        MolocoLogger molocoLogger = MolocoLogger.INSTANCE;
        StringBuilder sb = new StringBuilder("Webview page finished loading has pending error: ");
        C7031OooOo0o oooOo0o = this.o0000o0o;
        sb.append(((Boolean) oooOo0o.getValue()).booleanValue());
        MolocoLogger.info$default(molocoLogger, "TemplateWebViewClientImpl", sb.toString(), (Throwable) null, false, 12, (Object) null);
        HISPj7KHQ7 hISPj7KHQ7 = HISPj7KHQ7.HISPj7KHQ7;
        DxDJysLV5r dxDJysLV5r = new DxDJysLV5r(a.WebviewPageLoadFinishCallback.b());
        dxDJysLV5r.BsUTWEAMAI("pending_error", String.valueOf(((Boolean) oooOo0o.getValue()).booleanValue()));
        HISPj7KHQ7.OooO0oO(dxDJysLV5r);
        if (!((Boolean) oooOo0o.getValue()).booleanValue()) {
            d();
            return;
        }
        this.o0000o0O = kotlinx.coroutines.HISPj7KHQ7.SJowARcXwM(this.o0000OO, (C9869SJowARcXwM) null, (CoroutineStart) null, new c$b(this, (C9872eyd3OXAZgV<? super c$b>) null), 3);
    }

    public final void onPageStarted(WebView webView, String str, Bitmap bitmap) {
        super.onPageStarted(webView, str, bitmap);
        MolocoLogger.info$default(MolocoLogger.INSTANCE, "TemplateWebViewClientImpl", "HTML Page started loading", (Throwable) null, false, 12, (Object) null);
        HISPj7KHQ7 hISPj7KHQ7 = HISPj7KHQ7.HISPj7KHQ7;
        HISPj7KHQ7.OooO0oO(new DxDJysLV5r(a.WebviewPageLoadStart.b()));
        this.o0000oOo = HISPj7KHQ7.OooO(d.WebviewPageLoadLatency.b());
        this.o0000oo0 = HISPj7KHQ7.OooO(d.WebviewRequiredContentLoadLatency.b());
    }

    public final void onReceivedError(WebView webView, int i, String str, String str2) {
        C8255OooO0o0.OooOOO0(webView, "view");
        C8255OooO0o0.OooOOO0(str, "description");
        C8255OooO0o0.OooOOO0(str2, "failingUrl");
        Boolean bool = Boolean.TRUE;
        C7031OooOo0o oooOo0o = this.o0000o0o;
        oooOo0o.getClass();
        oooOo0o.OooO0o0((Object) null, bool);
        MolocoLogger molocoLogger = MolocoLogger.INSTANCE;
        MolocoLogger.info$default(molocoLogger, "TemplateWebViewClientImpl", "Received error: " + i + ", with description: " + str + " for url: " + str2, (Throwable) null, false, 12, (Object) null);
        webView.evaluateJavascript(OooOOO0.OooO00o("ContentChecker.isRequiredContent('", str2, "');"), new R7N8DF4OVS(str, i, this, webView));
        super.onReceivedError(webView, i, str, str2);
    }

    public final void onReceivedHttpError(WebView webView, WebResourceRequest webResourceRequest, WebResourceResponse webResourceResponse) {
        C8255OooO0o0.OooOOO0(webView, "view");
        C8255OooO0o0.OooOOO0(webResourceRequest, "request");
        C8255OooO0o0.OooOOO0(webResourceResponse, "errorResponse");
        Boolean bool = Boolean.TRUE;
        C7031OooOo0o oooOo0o = this.o0000o0o;
        oooOo0o.getClass();
        oooOo0o.OooO0o0((Object) null, bool);
        MolocoLogger molocoLogger = MolocoLogger.INSTANCE;
        MolocoLogger.info$default(molocoLogger, "TemplateWebViewClientImpl", d9.i.d + Thread.currentThread().getName() + "] Received HTTP error: " + Integer.valueOf(webResourceResponse.getStatusCode()) + ", with description: " + webResourceResponse.getReasonPhrase() + " for url: " + webResourceRequest.getUrl(), (Throwable) null, false, 12, (Object) null);
        String uri = webResourceRequest.getUrl().toString();
        C8255OooO0o0.OooOO0o(uri, "request.url.toString()");
        webView.evaluateJavascript(OooOOO0.OooO00o("ContentChecker.isRequiredContent('", uri, "');"), new cWbN6pumKk(this, webResourceResponse));
    }

    public final boolean onRenderProcessGone(WebView webView, RenderProcessGoneDetail renderProcessGoneDetail) {
        C8255OooO0o0.OooOOO0(webView, "view");
        HISPj7KHQ7 hISPj7KHQ7 = HISPj7KHQ7.HISPj7KHQ7;
        DxDJysLV5r dxDJysLV5r = new DxDJysLV5r(a.WebviewHtmlAdError.b());
        dxDJysLV5r.BsUTWEAMAI(c.Result.b(), LoginLogger.EVENT_EXTRAS_FAILURE);
        dxDJysLV5r.BsUTWEAMAI(c.Reason.b(), "render_process_gone_error");
        dxDJysLV5r.BsUTWEAMAI("is_loaded", String.valueOf(((Boolean) this.o0000OOo.getValue()).booleanValue()));
        HISPj7KHQ7.OooO0oO(dxDJysLV5r);
        this.o0000OoO.OooO0Oo(com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.renderer.errors.a.WEBVIEW_RENDER_PROCESS_GONE_ERROR);
        MolocoLogger.error$default(MolocoLogger.INSTANCE, "TemplateWebViewClientImpl", "onRenderProcessGone", (Throwable) null, false, 12, (Object) null);
        Boolean bool = Boolean.FALSE;
        C7031OooOo0o oooOo0o = this.o0000o0o;
        oooOo0o.getClass();
        oooOo0o.OooO0o0((Object) null, bool);
        return true;
    }
}
