package com.inmobi.media;

import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.webkit.RenderProcessGoneDetail;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import com.ironsource.ko;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import oOOO0O0O.o0oo0OOO.C6573cWbN6pumKk;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

public abstract class W1 extends WebViewClient {
    public final C5810f5 a;

    /* renamed from: b  reason: collision with root package name */
    public int f4434b = -1;
    public boolean c;
    public boolean d;
    public final AtomicBoolean e = new AtomicBoolean(false);

    public W1(C5810f5 f5Var) {
        this.a = f5Var;
    }

    public final void a(WebView webView) {
        C8255OooO0o0.OooOOO0(webView, "view");
        this.e.set(true);
        webView.postDelayed(new C6573cWbN6pumKk(this, 2), 1000);
    }

    public final void b(WebView webView) {
        Y y;
        String b2;
        String str;
        Y y2;
        String m;
        R0 r0;
        int i = this.f4434b;
        if (-1 == i) {
            return;
        }
        if (i > 0) {
            this.f4434b = i - 1;
        } else if (!this.c) {
            new Handler(Looper.getMainLooper()).post(new C5829g9(webView));
            this.c = true;
            if (webView instanceof Ya) {
                Ya ya = (Ya) webView;
                C5810f5 f5Var = ya.i;
                if (f5Var != null) {
                    String str2 = Ya.P0;
                    ((C5825g5) f5Var).a(str2, Wa.a(ya, str2, "TAG", "sendTelemetryEventForNetworkLoad "));
                }
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                String creativeId = ya.getCreativeId();
                if (creativeId != null) {
                    linkedHashMap.put("creativeId", creativeId);
                }
                String impressionId = ya.getImpressionId();
                if (impressionId != null) {
                    linkedHashMap.put("impressionId", impressionId);
                }
                linkedHashMap.put(IronSourceConstants.EVENTS_ERROR_CODE, Short.valueOf(ya.m0 ? (short) 2212 : 2211));
                C5756bb bbVar = ya.h;
                if (!(bbVar == null || (r0 = bbVar.i) == null)) {
                    linkedHashMap.put("latency", Long.valueOf(SystemClock.elapsedRealtime() - r0.a.c));
                }
                C5756bb bbVar2 = ya.h;
                if (!(bbVar2 == null || (y2 = bbVar2.a) == null || (m = y2.m()) == null)) {
                    linkedHashMap.put("plType", m);
                }
                C5756bb bbVar3 = ya.h;
                if (bbVar3 != null) {
                    linkedHashMap.put("creativeType", bbVar3.e);
                }
                C5756bb bbVar4 = ya.h;
                if (!(bbVar4 == null || (str = bbVar4.f4466b) == null)) {
                    linkedHashMap.put("markupType", str);
                }
                C5756bb bbVar5 = ya.h;
                if (!(bbVar5 == null || (y = bbVar5.a) == null || (b2 = y.b()) == null)) {
                    linkedHashMap.put("adType", b2);
                }
                C5756bb bbVar6 = ya.h;
                if (bbVar6 != null) {
                    linkedHashMap.put("metadataBlob", bbVar6.c);
                }
                C5756bb bbVar7 = ya.h;
                if (bbVar7 != null) {
                    linkedHashMap.put("isRewarded", Boolean.valueOf(bbVar7.g));
                }
                C5810f5 f5Var2 = ya.i;
                if (f5Var2 != null) {
                    String str3 = Ya.P0;
                    ((C5825g5) f5Var2).a(str3, Wa.a(ya, str3, "TAG", "processTelemetryEvent "));
                }
                ya.getListener().a("NetworkLoadLimitExceeded", (Map) linkedHashMap);
            }
        }
    }

    public void onPageFinished(WebView webView, String str) {
        if (this.d) {
            this.d = false;
            if (webView != null) {
                webView.clearHistory();
            }
        }
        super.onPageFinished(webView, str);
    }

    public boolean onRenderProcessGone(WebView webView, RenderProcessGoneDetail renderProcessGoneDetail) {
        C8255OooO0o0.OooOOO0(webView, "view");
        C8255OooO0o0.OooOOO0(renderProcessGoneDetail, "detail");
        I6.a((byte) 1, "BaseWebViewClient", "WebView crash detected, destroying ad");
        webView.destroy();
        return true;
    }

    public final WebResourceResponse shouldInterceptRequest(WebView webView, String str) {
        C8255OooO0o0.OooOOO0(webView, "view");
        C8255OooO0o0.OooOOO0(str, "url");
        WebResourceResponse a2 = Dd.a(str, this.a);
        return a2 == null ? super.shouldInterceptRequest(webView, str) : a2;
    }

    public static final void a(W1 w1) {
        C8255OooO0o0.OooOOO0(w1, "this$0");
        w1.e.set(false);
    }

    public final WebResourceResponse shouldInterceptRequest(WebView webView, WebResourceRequest webResourceRequest) {
        WebResourceResponse webResourceResponse;
        C8255OooO0o0.OooOOO0(webView, "view");
        C8255OooO0o0.OooOOO0(webResourceRequest, "request");
        b(webView);
        C5810f5 f5Var = this.a;
        if (!ko.a.equalsIgnoreCase(webResourceRequest.getMethod())) {
            webResourceResponse = null;
        } else {
            String uri = webResourceRequest.getUrl().toString();
            C8255OooO0o0.OooOO0o(uri, "toString(...)");
            webResourceResponse = Dd.a(uri, f5Var);
        }
        return webResourceResponse == null ? super.shouldInterceptRequest(webView, webResourceRequest) : webResourceResponse;
    }
}
