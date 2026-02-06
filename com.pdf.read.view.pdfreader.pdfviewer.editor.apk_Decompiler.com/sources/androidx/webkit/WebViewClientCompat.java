package androidx.webkit;

import android.app.PendingIntent;
import android.webkit.SafeBrowsingResponse;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import java.lang.reflect.InvocationHandler;
import oOOO0O0O.o00O0O.SJowARcXwM;
import oOOO0O0O.o00o00o.C2724DxDJysLV5r;
import oOOO0O0O.o00o00o.C2731OooO0o;
import oOOO0O0O.o00o00o.C2736OooOO0O;
import oOOO0O0O.o00o00o.C2738OooOOO;
import org.chromium.support_lib_boundary.WebViewClientBoundaryInterface;

public class WebViewClientCompat extends WebViewClient implements WebViewClientBoundaryInterface {
    private static final String[] sSupportedFeatures = {"VISUAL_STATE_CALLBACK", "RECEIVE_WEB_RESOURCE_ERROR", "RECEIVE_HTTP_ERROR", "SHOULD_OVERRIDE_WITH_REDIRECTS", "SAFE_BROWSING_HIT"};

    public void eyd3OXAZgV(WebView webView, WebResourceRequest webResourceRequest, C2736OooOO0O oooOO0O) {
        if (SJowARcXwM.OooOo0O("WEB_RESOURCE_ERROR_GET_CODE") && SJowARcXwM.OooOo0O("WEB_RESOURCE_ERROR_GET_DESCRIPTION") && C2724DxDJysLV5r.Wja3o2vx62(webResourceRequest)) {
            onReceivedError(webView, oooOO0O.Wja3o2vx62(), oooOO0O.HISPj7KHQ7().toString(), C2724DxDJysLV5r.HISPj7KHQ7(webResourceRequest).toString());
        }
    }

    public final String[] getSupportedFeatures() {
        return sSupportedFeatures;
    }

    public final void onPageCommitVisible(WebView webView, String str) {
    }

    public final void onReceivedError(WebView webView, WebResourceRequest webResourceRequest, InvocationHandler invocationHandler) {
        eyd3OXAZgV(webView, webResourceRequest, new C2736OooOO0O(invocationHandler));
    }

    public void onReceivedHttpError(WebView webView, WebResourceRequest webResourceRequest, WebResourceResponse webResourceResponse) {
    }

    public final void onSafeBrowsingHit(WebView webView, WebResourceRequest webResourceRequest, int i, InvocationHandler invocationHandler) {
        C2731OooO0o oooO0o = new C2731OooO0o(invocationHandler);
        if (SJowARcXwM.OooOo0O("SAFE_BROWSING_RESPONSE_SHOW_INTERSTITIAL")) {
            oooO0o.HISPj7KHQ7();
            return;
        }
        throw C2738OooOOO.HISPj7KHQ7();
    }

    public final boolean onWebAuthnIntent(WebView webView, PendingIntent pendingIntent, InvocationHandler invocationHandler) {
        return false;
    }

    public final boolean shouldOverrideUrlLoading(WebView webView, WebResourceRequest webResourceRequest) {
        return shouldOverrideUrlLoading(webView, C2724DxDJysLV5r.HISPj7KHQ7(webResourceRequest).toString());
    }

    public final void onReceivedError(WebView webView, WebResourceRequest webResourceRequest, WebResourceError webResourceError) {
        eyd3OXAZgV(webView, webResourceRequest, new C2736OooOO0O(webResourceError));
    }

    public final void onSafeBrowsingHit(WebView webView, WebResourceRequest webResourceRequest, int i, SafeBrowsingResponse safeBrowsingResponse) {
        C2731OooO0o oooO0o = new C2731OooO0o(safeBrowsingResponse);
        if (SJowARcXwM.OooOo0O("SAFE_BROWSING_RESPONSE_SHOW_INTERSTITIAL")) {
            oooO0o.HISPj7KHQ7();
            return;
        }
        throw C2738OooOOO.HISPj7KHQ7();
    }
}
