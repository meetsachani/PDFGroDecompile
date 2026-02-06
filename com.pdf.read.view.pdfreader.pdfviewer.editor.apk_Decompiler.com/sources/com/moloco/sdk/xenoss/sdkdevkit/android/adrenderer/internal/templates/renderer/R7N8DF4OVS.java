package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.renderer;

import android.webkit.ValueCallback;
import android.webkit.WebView;
import com.facebook.login.LoginLogger;
import com.ironsource.d9;
import com.itextpdf.text.pdf.PdfBoolean;
import com.moloco.sdk.acm.DxDJysLV5r;
import com.moloco.sdk.acm.HISPj7KHQ7;
import com.moloco.sdk.internal.MolocoLogger;
import com.moloco.sdk.internal.client_metrics_data.a;
import com.moloco.sdk.internal.client_metrics_data.c;
import java.util.concurrent.CancellationException;
import kotlinx.coroutines.flow.C7031OooOo0o;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOoO0.o0ooOOo;

public final /* synthetic */ class R7N8DF4OVS implements ValueCallback {
    public final /* synthetic */ WebView DxDJysLV5r;
    public final /* synthetic */ String HISPj7KHQ7;
    public final /* synthetic */ int Wja3o2vx62;
    public final /* synthetic */ OyIbF7L6XB eyd3OXAZgV;

    public /* synthetic */ R7N8DF4OVS(String str, int i, OyIbF7L6XB oyIbF7L6XB, WebView webView) {
        this.HISPj7KHQ7 = str;
        this.Wja3o2vx62 = i;
        this.eyd3OXAZgV = oyIbF7L6XB;
        this.DxDJysLV5r = webView;
    }

    public final void onReceiveValue(Object obj) {
        String str = this.HISPj7KHQ7;
        C8255OooO0o0.OooOOO0(str, "$description");
        OyIbF7L6XB oyIbF7L6XB = this.eyd3OXAZgV;
        C8255OooO0o0.OooOOO0(oyIbF7L6XB, "this$0");
        WebView webView = this.DxDJysLV5r;
        C8255OooO0o0.OooOOO0(webView, "$view");
        boolean parseBoolean = Boolean.parseBoolean((String) obj);
        MolocoLogger molocoLogger = MolocoLogger.INSTANCE;
        MolocoLogger.info$default(molocoLogger, "TemplateWebViewClientImpl", d9.i.d + Thread.currentThread().getName() + "] Content type with webview error is required: " + parseBoolean, (Throwable) null, false, 12, (Object) null);
        C7031OooOo0o oooOo0o = oyIbF7L6XB.o0000OOo;
        int i = this.Wja3o2vx62;
        if (parseBoolean) {
            HISPj7KHQ7 hISPj7KHQ7 = HISPj7KHQ7.HISPj7KHQ7;
            DxDJysLV5r dxDJysLV5r = new DxDJysLV5r(a.WebviewHtmlAdError.b());
            dxDJysLV5r.BsUTWEAMAI(c.Result.b(), LoginLogger.EVENT_EXTRAS_FAILURE);
            dxDJysLV5r.BsUTWEAMAI("required", "true");
            dxDJysLV5r.BsUTWEAMAI(c.Reason.b(), str);
            dxDJysLV5r.BsUTWEAMAI("status_code", String.valueOf(i));
            dxDJysLV5r.BsUTWEAMAI(c.RetryAttempt.b(), String.valueOf(oyIbF7L6XB.o0000o));
            dxDJysLV5r.BsUTWEAMAI("is_loaded", String.valueOf(((Boolean) oooOo0o.getValue()).booleanValue()));
            HISPj7KHQ7.OooO0oO(dxDJysLV5r);
            if (((Boolean) oooOo0o.getValue()).booleanValue() && i == -1 && str.equals("net::ERR_FAILED")) {
                MolocoLogger.info$default(molocoLogger, "TemplateWebViewClientImpl", "Webview is already loaded, not setting unrecoverable error for unknown error", (Throwable) null, false, 12, (Object) null);
            } else if (oyIbF7L6XB.DxDJysLV5r(i)) {
                oyIbF7L6XB.o0000o++;
                MolocoLogger.info$default(molocoLogger, "TemplateWebViewClientImpl", "Retrying... Attempt: " + oyIbF7L6XB.o0000o, (Throwable) null, false, 12, (Object) null);
                o0ooOOo o0ooooo = oyIbF7L6XB.o0000oOO;
                if (o0ooooo != null) {
                    o0ooooo.Wja3o2vx62((CancellationException) null);
                }
                webView.reload();
            } else {
                MolocoLogger.warn$default(molocoLogger, "TemplateWebViewClientImpl", "Retrying attempts complete. Setting unrecoverable error.", (Throwable) null, false, 12, (Object) null);
                oyIbF7L6XB.o0000ooO = str;
                oyIbF7L6XB.o0000OoO.OooO0Oo(com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.renderer.errors.a.WEBVIEW_RECEIVED_ERROR);
            }
        } else {
            MolocoLogger molocoLogger2 = molocoLogger;
            String str2 = LoginLogger.EVENT_EXTRAS_FAILURE;
            MolocoLogger.info$default(molocoLogger2, "TemplateWebViewClientImpl", "Content is not required, not setting unrecoverable error", (Throwable) null, false, 12, (Object) null);
            HISPj7KHQ7 hISPj7KHQ72 = HISPj7KHQ7.HISPj7KHQ7;
            DxDJysLV5r dxDJysLV5r2 = new DxDJysLV5r(a.WebviewHtmlAdError.b());
            dxDJysLV5r2.BsUTWEAMAI(c.Result.b(), str2);
            dxDJysLV5r2.BsUTWEAMAI("required", PdfBoolean.FALSE);
            dxDJysLV5r2.BsUTWEAMAI(c.Reason.b(), str);
            dxDJysLV5r2.BsUTWEAMAI("status_code", String.valueOf(i));
            dxDJysLV5r2.BsUTWEAMAI("is_loaded", String.valueOf(((Boolean) oooOo0o.getValue()).booleanValue()));
            HISPj7KHQ7.OooO0oO(dxDJysLV5r2);
        }
        Boolean bool = Boolean.FALSE;
        C7031OooOo0o oooOo0o2 = oyIbF7L6XB.o0000o0o;
        oooOo0o2.getClass();
        oooOo0o2.OooO0o0((Object) null, bool);
    }
}
