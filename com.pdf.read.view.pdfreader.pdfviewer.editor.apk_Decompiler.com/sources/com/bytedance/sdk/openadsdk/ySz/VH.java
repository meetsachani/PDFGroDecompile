package com.bytedance.sdk.openadsdk.ySz;

import android.graphics.Paint;
import android.webkit.WebSettings;
import android.webkit.WebView;

public class VH {
    private static void Is(WebSettings webSettings) {
        try {
            webSettings.setMediaPlaybackRequiresUserGesture(false);
        } catch (Throwable th) {
            bTR.Is("WebViewSettings", "allowMediaPlayWithoutUserGesture error", th);
        }
    }

    private static void vDE(WebView webView) {
        try {
            webView.removeJavascriptInterface("searchBoxJavaBridge_");
            webView.removeJavascriptInterface("accessibility");
            webView.removeJavascriptInterface("accessibilityTraversal");
        } catch (Throwable th) {
            bTR.Is("WebViewSettings", "removeJavascriptInterfacesSafe error", th);
        }
    }

    public static void Is(WebView webView) {
        if (webView != null) {
            vDE(webView);
            WebSettings settings = webView.getSettings();
            Is(settings);
            if (settings != null) {
                try {
                    settings.setJavaScriptEnabled(true);
                } catch (Throwable th) {
                    bTR.Is("WebViewSettings", "setJavaScriptEnabled error", th);
                }
                try {
                    settings.setSupportZoom(false);
                } catch (Throwable th2) {
                    bTR.Is("WebViewSettings", "setSupportZoom error", th2);
                }
                settings.setLoadWithOverviewMode(true);
                settings.setUseWideViewPort(true);
                settings.setDomStorageEnabled(true);
                settings.setAllowFileAccess(false);
                settings.setBlockNetworkImage(false);
                settings.setDisplayZoomControls(false);
                settings.setAllowFileAccessFromFileURLs(false);
                settings.setAllowUniversalAccessFromFileURLs(false);
                settings.setSavePassword(false);
                try {
                    webView.setLayerType(2, (Paint) null);
                } catch (Throwable th3) {
                    bTR.Is("WebViewSettings", "setLayerType error", th3);
                }
                webView.getSettings().setMixedContentMode(0);
            }
        }
    }
}
