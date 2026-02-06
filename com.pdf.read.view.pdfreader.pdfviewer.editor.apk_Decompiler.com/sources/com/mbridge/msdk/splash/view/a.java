package com.mbridge.msdk.splash.view;

import android.graphics.Bitmap;
import android.webkit.ValueCallback;
import android.webkit.WebView;
import com.mbridge.msdk.foundation.tools.o0;
import com.mbridge.msdk.mbsignalcommon.base.b;
import com.mbridge.msdk.mbsignalcommon.windvane.WindVaneWebView;

public class a extends b {
    private final String c = "SplashWebViewClient";
    com.mbridge.msdk.splash.middle.a d;

    /* renamed from: com.mbridge.msdk.splash.view.a$a  reason: collision with other inner class name */
    public class C0232a implements ValueCallback<String> {
        public C0232a() {
        }

        /* renamed from: a */
        public void onReceiveValue(String str) {
        }
    }

    public void a(com.mbridge.msdk.splash.middle.a aVar) {
        if (aVar != null) {
            this.d = aVar;
        }
    }

    public void onPageStarted(WebView webView, String str, Bitmap bitmap) {
        super.onPageStarted(webView, str, bitmap);
        try {
            webView.evaluateJavascript("javascript:" + com.mbridge.msdk.setting.util.a.a().b(), new C0232a());
        } catch (Throwable th) {
            o0.b("SplashWebViewClient", "onPageStarted", th);
        }
    }

    public boolean shouldOverrideUrlLoading(WebView webView, String str) {
        try {
            WindVaneWebView windVaneWebView = (WindVaneWebView) webView;
            if (System.currentTimeMillis() - windVaneWebView.lastTouchTime > ((long) com.mbridge.msdk.click.utils.a.c) && com.mbridge.msdk.click.utils.a.a(((com.mbridge.msdk.splash.signal.b) windVaneWebView.getObject()).b().get(0), windVaneWebView.getUrl(), com.mbridge.msdk.click.utils.a.f5451b)) {
                return false;
            }
            com.mbridge.msdk.splash.middle.a aVar = this.d;
            if (aVar == null) {
                return true;
            }
            aVar.a(false, str);
            return true;
        } catch (Throwable th) {
            o0.b("SplashWebViewClient", "shouldOverrideUrlLoading", th);
            return false;
        }
    }
}
