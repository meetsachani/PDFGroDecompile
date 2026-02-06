package com.bytedance.sdk.openadsdk.core.widget.Is;

import android.content.Context;
import android.graphics.Paint;
import android.webkit.WebSettings;
import android.webkit.WebView;
import com.bytedance.sdk.component.VH.rJU;
import com.bytedance.sdk.component.utils.ySz;
import com.bytedance.sdk.openadsdk.feP.Is;
import java.lang.ref.WeakReference;

public class Eq {
    private final boolean EM = true;
    private final boolean Eq = true;
    private final WeakReference<Context> Is;
    private boolean bTR = true;
    private final boolean eV = false;
    private final boolean rJU = true;
    private boolean vDE = true;

    private Eq(Context context) {
        this.Is = new WeakReference<>(context);
    }

    public static Eq Is(Context context) {
        return new Eq(context);
    }

    public Eq vDE(boolean z) {
        this.vDE = z;
        return this;
    }

    public static void vDE(WebView webView) {
        try {
            webView.removeJavascriptInterface("searchBoxJavaBridge_");
            webView.removeJavascriptInterface("accessibility");
            webView.removeJavascriptInterface("accessibilityTraversal");
        } catch (Throwable th) {
            ySz.Eq(th.toString(), new Object[0]);
        }
    }

    public Eq Is(boolean z) {
        this.bTR = z;
        return this;
    }

    public void Is(WebView webView) {
        if (webView != null && this.Is.get() != null) {
            vDE(webView);
            WebSettings settings = webView.getSettings();
            Is(settings);
            if (settings != null) {
                try {
                    settings.setJavaScriptEnabled(true);
                } catch (Exception e) {
                    ySz.Eq("SSWebSettings", e.getMessage());
                }
                try {
                    if (this.vDE) {
                        settings.setSupportZoom(true);
                        settings.setBuiltInZoomControls(true);
                    } else {
                        settings.setSupportZoom(false);
                    }
                } catch (Throwable th) {
                    ySz.Eq("SSWebSettings", th.getMessage());
                }
                settings.setLoadWithOverviewMode(true);
                settings.setUseWideViewPort(true);
                settings.setDomStorageEnabled(true);
                settings.setAllowFileAccess(false);
                settings.setBlockNetworkImage(false);
                settings.setSavePassword(false);
                try {
                    if (this.bTR) {
                        webView.setLayerType(2, (Paint) null);
                    } else {
                        webView.setLayerType(0, (Paint) null);
                    }
                } catch (Throwable th2) {
                    ySz.Eq("SSWebSettings", th2.getMessage());
                }
            }
        }
    }

    private void Is(WebSettings webSettings) {
        try {
            webSettings.setMediaPlaybackRequiresUserGesture(false);
        } catch (Throwable th) {
            ySz.Eq(th.toString(), new Object[0]);
        }
    }

    public static void Is(rJU rju) {
        if (rju != null) {
            int Is2 = Is.Is("clear_web_cache_new", 0);
            if (Is2 == 0) {
                rju.Is(true);
            } else if (Is2 == 1) {
                rju.Is(false);
            }
        }
    }
}
