package oOOO0O0O.oO00oOo;

import android.os.Build;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.webkit.WebChromeClient;
import android.webkit.WebView;
import android.webkit.WebViewRenderProcessClient;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;

/* renamed from: oOOO0O0O.oO00oOo.eyd3OXAZgV  reason: case insensitive filesystem */
public final class C7537eyd3OXAZgV implements Runnable {
    @NotNull
    private final C7533R7N8DF4OVS widget;

    public C7537eyd3OXAZgV(@NotNull C7533R7N8DF4OVS r7n8df4ovs) {
        C8255OooO0o0.OooOOO0(r7n8df4ovs, "widget");
        this.widget = r7n8df4ovs;
    }

    public void run() {
        try {
            this.widget.removeAllViews();
            WebView access$getWebView$p = this.widget.webView;
            if (access$getWebView$p != null) {
                access$getWebView$p.setWebChromeClient((WebChromeClient) null);
                access$getWebView$p.stopLoading();
                access$getWebView$p.clearHistory();
                if (Build.VERSION.SDK_INT >= 29) {
                    access$getWebView$p.setWebViewRenderProcessClient((WebViewRenderProcessClient) null);
                }
                access$getWebView$p.loadUrl("about:blank");
                access$getWebView$p.removeAllViews();
                ViewParent parent = access$getWebView$p.getParent();
                ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
                if (viewGroup != null) {
                    viewGroup.removeView(access$getWebView$p);
                }
                access$getWebView$p.destroy();
            }
            this.widget.webView = null;
        } catch (Throwable unused) {
        }
    }
}
