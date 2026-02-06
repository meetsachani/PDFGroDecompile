package com.inmobi.media;

import android.graphics.Bitmap;
import android.os.Handler;
import android.webkit.RenderProcessGoneDetail;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import com.inmobi.commons.core.configs.AdConfig;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.atomic.AtomicBoolean;
import oOOO0O0O.o00O00oO.OooOo;
import oOOO0O0O.o00ooOO.C3375BsUTWEAMAI;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: com.inmobi.media.n2  reason: case insensitive filesystem */
public final class C5927n2 extends WebViewClient {
    public final AtomicBoolean a = new AtomicBoolean(false);

    /* renamed from: b  reason: collision with root package name */
    public boolean f4540b;
    public final /* synthetic */ C5852i2 c;
    public final /* synthetic */ Handler d;
    public final /* synthetic */ C5942o2 e;

    public C5927n2(C5852i2 i2Var, C5942o2 o2Var, Handler handler) {
        this.c = i2Var;
        this.d = handler;
        this.e = o2Var;
    }

    public static final void a(C5927n2 n2Var, C5852i2 i2Var, Handler handler, C5942o2 o2Var, WebView webView) {
        C8255OooO0o0.OooOOO0(n2Var, "this$0");
        C8255OooO0o0.OooOOO0(i2Var, "$click");
        C8255OooO0o0.OooOOO0(handler, "$handler");
        C8255OooO0o0.OooOOO0(o2Var, "this$1");
        try {
            AdConfig.ImaiConfig c2 = C6027u2.g;
            Thread.sleep((long) ((c2 != null ? c2.getPingInterval() : 0) * 1000));
        } catch (InterruptedException unused) {
        }
        if (!n2Var.a.get()) {
            C8255OooO0o0.OooOO0o(C6027u2.f(), "access$getTAG$p(...)");
            i2Var.i.set(true);
            handler.post(new C3375BsUTWEAMAI(webView, 4));
            o2Var.a.a(i2Var, C5764c4.e);
        }
    }

    public final void onPageFinished(WebView webView, String str) {
        this.a.set(true);
        if (!this.f4540b && !this.c.i.get()) {
            this.e.a.a(this.c);
        }
    }

    public final void onPageStarted(WebView webView, String str, Bitmap bitmap) {
        this.f4540b = false;
        ((ScheduledThreadPoolExecutor) C5914m4.f4532b.getValue()).submit(new OooOo(this, this.c, this.d, this.e, webView, 7));
    }

    public final void onReceivedError(WebView webView, int i, String str, String str2) {
        C8255OooO0o0.OooOOO0(webView, "view");
        C8255OooO0o0.OooOOO0(str, "description");
        C8255OooO0o0.OooOOO0(str2, "failingUrl");
        this.f4540b = true;
        this.e.a.a(this.c, C5764c4.e);
    }

    public final void onReceivedHttpError(WebView webView, WebResourceRequest webResourceRequest, WebResourceResponse webResourceResponse) {
        C8255OooO0o0.OooOOO0(webView, "view");
        C8255OooO0o0.OooOOO0(webResourceRequest, "request");
        C8255OooO0o0.OooOOO0(webResourceResponse, "errorResponse");
        this.f4540b = true;
        this.e.a.a(this.c, C5764c4.e);
    }

    public final boolean onRenderProcessGone(WebView webView, RenderProcessGoneDetail renderProcessGoneDetail) {
        C8255OooO0o0.OooOOO0(webView, "view");
        C8255OooO0o0.OooOOO0(renderProcessGoneDetail, "detail");
        return Jd.a(webView, renderProcessGoneDetail, "click_mgr");
    }

    public final boolean shouldOverrideUrlLoading(WebView webView, WebResourceRequest webResourceRequest) {
        C8255OooO0o0.OooOOO0(webView, "view");
        C8255OooO0o0.OooOOO0(webResourceRequest, "request");
        return !this.c.d && !C8255OooO0o0.OooO0o(webResourceRequest.getUrl().toString(), this.c.f4511b);
    }

    public final void onReceivedError(WebView webView, WebResourceRequest webResourceRequest, WebResourceError webResourceError) {
        C8255OooO0o0.OooOOO0(webView, "view");
        C8255OooO0o0.OooOOO0(webResourceRequest, "request");
        C8255OooO0o0.OooOOO0(webResourceError, "error");
        this.f4540b = true;
        this.e.a.a(this.c, C5764c4.e);
    }

    public final boolean shouldOverrideUrlLoading(WebView webView, String str) {
        C8255OooO0o0.OooOOO0(webView, "view");
        C8255OooO0o0.OooOOO0(str, "url");
        C5852i2 i2Var = this.c;
        return !i2Var.d && !str.equals(i2Var.f4511b);
    }

    public static final void a(WebView webView) {
        try {
            Gd gd = webView instanceof Gd ? (Gd) webView : null;
            if (gd != null && !gd.a) {
                ((Gd) webView).stopLoading();
            }
        } catch (Throwable th) {
            C6058w5 w5Var = C6058w5.a;
            C6058w5.d.a(new C5777d2(th));
        }
    }
}
