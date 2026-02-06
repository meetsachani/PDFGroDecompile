package com.applovin.impl.adview;

import android.webkit.WebView;
import android.webkit.WebViewRenderProcess;
import android.webkit.WebViewRenderProcessClient;
import com.applovin.impl.sdk.ad.b;
import com.applovin.impl.sdk.k;
import com.applovin.impl.sdk.o;

class d {
    /* access modifiers changed from: private */
    public final k a;

    /* renamed from: b  reason: collision with root package name */
    private final WebViewRenderProcessClient f3269b = new a();

    public class a extends WebViewRenderProcessClient {
        public a() {
        }

        public void onRenderProcessResponsive(WebView webView, WebViewRenderProcess webViewRenderProcess) {
        }

        public void onRenderProcessUnresponsive(WebView webView, WebViewRenderProcess webViewRenderProcess) {
            if (webView instanceof b) {
                b currentAd = ((b) webView).getCurrentAd();
                d.this.a.O();
                if (o.a()) {
                    o O = d.this.a.O();
                    O.b("AdWebViewRenderProcessClient", "WebView render process unresponsive for ad: " + currentAd);
                }
            }
        }
    }

    public d(k kVar) {
        this.a = kVar;
    }

    public WebViewRenderProcessClient a() {
        return this.f3269b;
    }
}
