package oOOO0O0O.o00o00o;

import android.content.pm.PackageInfo;
import android.webkit.WebChromeClient;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;

/* renamed from: oOOO0O0O.o00o00o.SJowARcXwM  reason: case insensitive filesystem */
public abstract class C2747SJowARcXwM {
    public static void BsUTWEAMAI(WebSettings webSettings, boolean z) {
        webSettings.setSafeBrowsingEnabled(z);
    }

    public static WebViewClient DxDJysLV5r(WebView webView) {
        return webView.getWebViewClient();
    }

    public static PackageInfo HISPj7KHQ7() {
        return WebView.getCurrentWebViewPackage();
    }

    public static boolean Wja3o2vx62(WebSettings webSettings) {
        return webSettings.getSafeBrowsingEnabled();
    }

    public static WebChromeClient eyd3OXAZgV(WebView webView) {
        return webView.getWebChromeClient();
    }
}
