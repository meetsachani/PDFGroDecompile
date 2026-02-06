package com.bytedance.sdk.component.utils;

import android.webkit.ValueCallback;
import android.webkit.WebView;

public class Bm {
    private static final Is Is = new vDE();

    public static class Is {
        private Is() {
        }

        public void Is(WebView webView, String str) {
            if (webView != null) {
                try {
                    webView.loadUrl(str);
                } catch (Throwable unused) {
                }
            }
        }
    }

    public static class vDE extends Is {
        private vDE() {
            super();
        }

        public void Is(WebView webView, String str) {
            if (webView != null) {
                if (str != null && str.startsWith("javascript:")) {
                    try {
                        webView.evaluateJavascript(str, (ValueCallback) null);
                        return;
                    } catch (Throwable th) {
                        boolean z = th instanceof IllegalStateException;
                    }
                }
                try {
                    webView.loadUrl(str);
                } catch (Throwable unused) {
                }
            }
        }
    }

    public static void Is(WebView webView, String str) {
        Is.Is(webView, str);
    }
}
