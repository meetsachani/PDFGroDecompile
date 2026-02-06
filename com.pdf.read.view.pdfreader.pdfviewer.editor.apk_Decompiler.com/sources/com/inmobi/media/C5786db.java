package com.inmobi.media;

import android.webkit.WebView;
import android.webkit.WebViewRenderProcess;
import android.webkit.WebViewRenderProcessClient;
import java.util.Map;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: com.inmobi.media.db  reason: case insensitive filesystem */
public final class C5786db extends WebViewRenderProcessClient {
    public final C5810f5 a;

    /* renamed from: b  reason: collision with root package name */
    public final C5816fb f4483b;

    public C5786db(C5810f5 f5Var, C5816fb fbVar) {
        this.a = f5Var;
        this.f4483b = fbVar;
    }

    public final void onRenderProcessResponsive(WebView webView, WebViewRenderProcess webViewRenderProcess) {
        C8255OooO0o0.OooOOO0(webView, "view");
        C5810f5 f5Var = this.a;
        if (f5Var != null) {
            ((C5825g5) f5Var).a("RenderViewRenderProcessClient", "onRenderProcessResponsive " + webView + ' ' + webViewRenderProcess);
        }
        C5816fb fbVar = this.f4483b;
        if (fbVar != null) {
            Map a2 = fbVar.a();
            a2.put("creativeId", fbVar.a.f);
            int i = fbVar.d + 1;
            fbVar.d = i;
            a2.put("count", Integer.valueOf(i));
            C5862ic icVar = C5862ic.a;
            C5862ic.b("RenderProcessResponsive", a2, C5922mc.SDK);
        }
    }

    public final void onRenderProcessUnresponsive(WebView webView, WebViewRenderProcess webViewRenderProcess) {
        C8255OooO0o0.OooOOO0(webView, "view");
        C5810f5 f5Var = this.a;
        if (f5Var != null) {
            ((C5825g5) f5Var).a("RenderViewRenderProcessClient", "onRenderProcessUnresponsive " + webView + ' ' + webViewRenderProcess);
        }
        C5816fb fbVar = this.f4483b;
        if (fbVar != null) {
            Map a2 = fbVar.a();
            a2.put("creativeId", fbVar.a.f);
            int i = fbVar.c + 1;
            fbVar.c = i;
            a2.put("count", Integer.valueOf(i));
            C5862ic icVar = C5862ic.a;
            C5862ic.b("RenderProcessUnResponsive", a2, C5922mc.SDK);
        }
    }
}
