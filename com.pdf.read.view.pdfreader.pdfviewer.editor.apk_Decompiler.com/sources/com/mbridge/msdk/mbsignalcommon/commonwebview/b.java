package com.mbridge.msdk.mbsignalcommon.commonwebview;

import android.graphics.Bitmap;
import android.net.http.SslError;
import android.os.Message;
import android.view.KeyEvent;
import android.view.ViewGroup;
import android.webkit.ClientCertRequest;
import android.webkit.HttpAuthHandler;
import android.webkit.RenderProcessGoneDetail;
import android.webkit.SafeBrowsingResponse;
import android.webkit.SslErrorHandler;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import com.mbridge.msdk.foundation.tools.o0;
import com.mbridge.msdk.mbsignalcommon.windvane.WindVaneWebView;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;

public class b extends WebViewClient {
    private CopyOnWriteArrayList<WebViewClient> a = new CopyOnWriteArrayList<>();

    public void a(WebViewClient webViewClient) {
        this.a.add(webViewClient);
    }

    public void b(WebViewClient webViewClient) {
        this.a.remove(webViewClient);
    }

    public void doUpdateVisitedHistory(WebView webView, String str, boolean z) {
        Iterator<WebViewClient> it2 = this.a.iterator();
        while (it2.hasNext()) {
            it2.next().doUpdateVisitedHistory(webView, str, z);
        }
    }

    public void onFormResubmission(WebView webView, Message message, Message message2) {
        Iterator<WebViewClient> it2 = this.a.iterator();
        while (it2.hasNext()) {
            it2.next().onFormResubmission(webView, message, message2);
        }
    }

    public void onLoadResource(WebView webView, String str) {
        Iterator<WebViewClient> it2 = this.a.iterator();
        while (it2.hasNext()) {
            it2.next().onLoadResource(webView, str);
        }
    }

    public void onPageCommitVisible(WebView webView, String str) {
        try {
            Iterator<WebViewClient> it2 = this.a.iterator();
            while (it2.hasNext()) {
                it2.next().onPageCommitVisible(webView, str);
            }
        } catch (Exception e) {
            o0.b("CommonWebViewClient", e.getMessage());
        }
    }

    public void onPageFinished(WebView webView, String str) {
        Iterator<WebViewClient> it2 = this.a.iterator();
        while (it2.hasNext()) {
            it2.next().onPageFinished(webView, str);
        }
    }

    public void onPageStarted(WebView webView, String str, Bitmap bitmap) {
        Iterator<WebViewClient> it2 = this.a.iterator();
        while (it2.hasNext()) {
            it2.next().onPageStarted(webView, str, bitmap);
        }
    }

    public void onReceivedClientCertRequest(WebView webView, ClientCertRequest clientCertRequest) {
        try {
            Iterator<WebViewClient> it2 = this.a.iterator();
            while (it2.hasNext()) {
                it2.next().onReceivedClientCertRequest(webView, clientCertRequest);
            }
        } catch (Exception e) {
            o0.b("CommonWebViewClient", e.getMessage());
        }
    }

    @Deprecated
    public void onReceivedError(WebView webView, int i, String str, String str2) {
        Iterator<WebViewClient> it2 = this.a.iterator();
        while (it2.hasNext()) {
            it2.next().onReceivedError(webView, i, str, str2);
        }
    }

    public void onReceivedHttpAuthRequest(WebView webView, HttpAuthHandler httpAuthHandler, String str, String str2) {
        Iterator<WebViewClient> it2 = this.a.iterator();
        while (it2.hasNext()) {
            it2.next().onReceivedHttpAuthRequest(webView, httpAuthHandler, str, str2);
        }
    }

    public void onReceivedHttpError(WebView webView, WebResourceRequest webResourceRequest, WebResourceResponse webResourceResponse) {
        try {
            Iterator<WebViewClient> it2 = this.a.iterator();
            while (it2.hasNext()) {
                it2.next().onReceivedHttpError(webView, webResourceRequest, webResourceResponse);
            }
        } catch (Exception e) {
            o0.b("CommonWebViewClient", e.getMessage());
        }
    }

    public void onReceivedLoginRequest(WebView webView, String str, String str2, String str3) {
        Iterator<WebViewClient> it2 = this.a.iterator();
        while (it2.hasNext()) {
            it2.next().onReceivedLoginRequest(webView, str, str2, str3);
        }
    }

    public void onReceivedSslError(WebView webView, SslErrorHandler sslErrorHandler, SslError sslError) {
        Iterator<WebViewClient> it2 = this.a.iterator();
        while (it2.hasNext()) {
            it2.next().onReceivedSslError(webView, sslErrorHandler, sslError);
        }
    }

    public boolean onRenderProcessGone(WebView webView, RenderProcessGoneDetail renderProcessGoneDetail) {
        if (webView != null) {
            try {
                ViewGroup viewGroup = (ViewGroup) webView.getParent();
                if (viewGroup != null) {
                    viewGroup.removeView(webView);
                }
                if (webView instanceof WindVaneWebView) {
                    ((WindVaneWebView) webView).release();
                } else {
                    webView.destroy();
                }
            } catch (Throwable th) {
                o0.b("CommonWebViewClient", th.getMessage());
            }
        }
        return true;
    }

    public void onSafeBrowsingHit(WebView webView, WebResourceRequest webResourceRequest, int i, SafeBrowsingResponse safeBrowsingResponse) {
        try {
            Iterator<WebViewClient> it2 = this.a.iterator();
            while (it2.hasNext()) {
                it2.next().onSafeBrowsingHit(webView, webResourceRequest, i, safeBrowsingResponse);
            }
        } catch (Exception e) {
            o0.b("CommonWebViewClient", e.getMessage());
        }
    }

    public void onScaleChanged(WebView webView, float f, float f2) {
        Iterator<WebViewClient> it2 = this.a.iterator();
        while (it2.hasNext()) {
            it2.next().onScaleChanged(webView, f, f2);
        }
    }

    @Deprecated
    public void onTooManyRedirects(WebView webView, Message message, Message message2) {
        Iterator<WebViewClient> it2 = this.a.iterator();
        while (it2.hasNext()) {
            it2.next().onTooManyRedirects(webView, message, message2);
        }
    }

    public void onUnhandledKeyEvent(WebView webView, KeyEvent keyEvent) {
        Iterator<WebViewClient> it2 = this.a.iterator();
        while (it2.hasNext()) {
            it2.next().onUnhandledKeyEvent(webView, keyEvent);
        }
    }

    @Deprecated
    public WebResourceResponse shouldInterceptRequest(WebView webView, String str) {
        Iterator<WebViewClient> it2 = this.a.iterator();
        WebResourceResponse webResourceResponse = null;
        while (it2.hasNext()) {
            webResourceResponse = it2.next().shouldInterceptRequest(webView, str);
        }
        return webResourceResponse;
    }

    public boolean shouldOverrideKeyEvent(WebView webView, KeyEvent keyEvent) {
        Iterator<WebViewClient> it2 = this.a.iterator();
        boolean z = false;
        while (it2.hasNext()) {
            z = it2.next().shouldOverrideKeyEvent(webView, keyEvent);
        }
        return z;
    }

    public boolean shouldOverrideUrlLoading(WebView webView, String str) {
        Iterator<WebViewClient> it2 = this.a.iterator();
        boolean z = false;
        while (it2.hasNext()) {
            boolean shouldOverrideUrlLoading = it2.next().shouldOverrideUrlLoading(webView, str);
            if (shouldOverrideUrlLoading) {
                z = shouldOverrideUrlLoading;
            }
        }
        return z;
    }

    public void onReceivedError(WebView webView, WebResourceRequest webResourceRequest, WebResourceError webResourceError) {
        try {
            Iterator<WebViewClient> it2 = this.a.iterator();
            while (it2.hasNext()) {
                it2.next().onReceivedError(webView, webResourceRequest, webResourceError);
            }
        } catch (Exception e) {
            o0.b("CommonWebViewClient", e.getMessage());
        }
    }

    public WebResourceResponse shouldInterceptRequest(WebView webView, WebResourceRequest webResourceRequest) {
        WebResourceResponse webResourceResponse = null;
        try {
            Iterator<WebViewClient> it2 = this.a.iterator();
            while (it2.hasNext()) {
                webResourceResponse = it2.next().shouldInterceptRequest(webView, webResourceRequest);
            }
        } catch (Exception e) {
            o0.b("CommonWebViewClient", e.getMessage());
        }
        return webResourceResponse;
    }

    public boolean shouldOverrideUrlLoading(WebView webView, WebResourceRequest webResourceRequest) {
        boolean z = false;
        try {
            Iterator<WebViewClient> it2 = this.a.iterator();
            while (it2.hasNext()) {
                boolean shouldOverrideUrlLoading = it2.next().shouldOverrideUrlLoading(webView, webResourceRequest);
                if (shouldOverrideUrlLoading) {
                    z = shouldOverrideUrlLoading;
                }
            }
        } catch (Exception e) {
            o0.b("CommonWebViewClient", e.getMessage());
        }
        return z;
    }
}
