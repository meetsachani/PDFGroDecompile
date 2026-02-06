package com.inmobi.media;

import android.webkit.RenderProcessGoneDetail;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

public final class Id extends WebViewClient {
    public final boolean onRenderProcessGone(WebView webView, RenderProcessGoneDetail renderProcessGoneDetail) {
        C8255OooO0o0.OooOOO0(webView, "view");
        return Jd.a(webView, renderProcessGoneDetail, "safe_web_view");
    }
}
