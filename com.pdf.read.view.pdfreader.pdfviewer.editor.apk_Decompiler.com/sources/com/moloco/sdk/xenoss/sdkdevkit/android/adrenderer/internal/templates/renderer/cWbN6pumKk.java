package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.renderer;

import android.webkit.ValueCallback;
import android.webkit.WebResourceResponse;
import com.facebook.login.LoginLogger;
import com.ironsource.d9;
import com.itextpdf.text.pdf.PdfBoolean;
import com.moloco.sdk.acm.DxDJysLV5r;
import com.moloco.sdk.acm.HISPj7KHQ7;
import com.moloco.sdk.internal.MolocoLogger;
import com.moloco.sdk.internal.client_metrics_data.c;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.renderer.errors.a;
import kotlinx.coroutines.flow.C7031OooOo0o;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

public final /* synthetic */ class cWbN6pumKk implements ValueCallback {
    public final /* synthetic */ OyIbF7L6XB HISPj7KHQ7;
    public final /* synthetic */ WebResourceResponse Wja3o2vx62;

    public /* synthetic */ cWbN6pumKk(OyIbF7L6XB oyIbF7L6XB, WebResourceResponse webResourceResponse) {
        this.HISPj7KHQ7 = oyIbF7L6XB;
        this.Wja3o2vx62 = webResourceResponse;
    }

    public final void onReceiveValue(Object obj) {
        OyIbF7L6XB oyIbF7L6XB = this.HISPj7KHQ7;
        C8255OooO0o0.OooOOO0(oyIbF7L6XB, "this$0");
        WebResourceResponse webResourceResponse = this.Wja3o2vx62;
        C8255OooO0o0.OooOOO0(webResourceResponse, "$errorResponse");
        boolean parseBoolean = Boolean.parseBoolean((String) obj);
        MolocoLogger molocoLogger = MolocoLogger.INSTANCE;
        MolocoLogger.info$default(molocoLogger, "TemplateWebViewClientImpl", d9.i.d + Thread.currentThread().getName() + "] Content isRequired with http error: " + parseBoolean, (Throwable) null, false, 12, (Object) null);
        C7031OooOo0o oooOo0o = oyIbF7L6XB.o0000OOo;
        if (parseBoolean) {
            oyIbF7L6XB.o0000OoO.OooO0Oo(a.WEBVIEW_REQUIRED_CONTENT_HTTP_ERROR);
            oyIbF7L6XB.o0000ooO = String.valueOf(webResourceResponse.getStatusCode());
            HISPj7KHQ7 hISPj7KHQ7 = HISPj7KHQ7.HISPj7KHQ7;
            DxDJysLV5r dxDJysLV5r = new DxDJysLV5r(com.moloco.sdk.internal.client_metrics_data.a.WebviewHtmlAdError.b());
            dxDJysLV5r.BsUTWEAMAI(c.Result.b(), LoginLogger.EVENT_EXTRAS_FAILURE);
            dxDJysLV5r.BsUTWEAMAI("required", "true");
            dxDJysLV5r.BsUTWEAMAI(c.Reason.b(), String.valueOf(webResourceResponse.getStatusCode()));
            dxDJysLV5r.BsUTWEAMAI("is_loaded", String.valueOf(((Boolean) oooOo0o.getValue()).booleanValue()));
            HISPj7KHQ7.OooO0oO(dxDJysLV5r);
            MolocoLogger.warn$default(molocoLogger, "TemplateWebViewClientImpl", "Setting unrecoverable error: " + oyIbF7L6XB.o0000o0.getValue(), (Throwable) null, false, 12, (Object) null);
        } else {
            MolocoLogger.info$default(molocoLogger, "TemplateWebViewClientImpl", "Content is not required, not setting unrecoverable error", (Throwable) null, false, 12, (Object) null);
            HISPj7KHQ7 hISPj7KHQ72 = HISPj7KHQ7.HISPj7KHQ7;
            DxDJysLV5r dxDJysLV5r2 = new DxDJysLV5r(com.moloco.sdk.internal.client_metrics_data.a.WebviewHtmlAdError.b());
            dxDJysLV5r2.BsUTWEAMAI(c.Result.b(), LoginLogger.EVENT_EXTRAS_FAILURE);
            dxDJysLV5r2.BsUTWEAMAI("required", PdfBoolean.FALSE);
            dxDJysLV5r2.BsUTWEAMAI(c.Reason.b(), String.valueOf(webResourceResponse.getStatusCode()));
            dxDJysLV5r2.BsUTWEAMAI("is_loaded", String.valueOf(((Boolean) oooOo0o.getValue()).booleanValue()));
            HISPj7KHQ7.OooO0oO(dxDJysLV5r2);
        }
        Boolean bool = Boolean.FALSE;
        C7031OooOo0o oooOo0o2 = oyIbF7L6XB.o0000o0o;
        oooOo0o2.getClass();
        oooOo0o2.OooO0o0((Object) null, bool);
    }
}
