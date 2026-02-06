package com.inmobi.media;

import android.webkit.WebSettings;
import android.webkit.WebView;
import java.lang.ref.WeakReference;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: com.inmobi.media.g9  reason: case insensitive filesystem */
public final class C5829g9 implements Runnable {
    public final WeakReference a;

    public C5829g9(WebView webView) {
        C8255OooO0o0.OooOOO0(webView, "webView");
        this.a = new WeakReference(webView);
    }

    public final void run() {
        WebView webView = (WebView) this.a.get();
        WebSettings settings = webView != null ? webView.getSettings() : null;
        if (settings != null) {
            settings.setBlockNetworkLoads(true);
        }
    }
}
