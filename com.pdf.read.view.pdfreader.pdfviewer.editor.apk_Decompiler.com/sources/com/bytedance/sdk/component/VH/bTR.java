package com.bytedance.sdk.component.VH;

import android.graphics.Bitmap;
import android.net.http.SslError;
import android.webkit.RenderProcessGoneDetail;
import android.webkit.SslErrorHandler;
import android.webkit.WebBackForwardList;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import com.bytedance.sdk.component.VH.Is;
import java.util.List;

public class bTR extends WebViewClient {
    private final List<String> Eq;
    private final WebViewClient Is;
    private final Is.C0047Is vDE;

    public bTR(Is.C0047Is is, WebViewClient webViewClient, List<String> list) {
        this.vDE = is;
        this.Is = webViewClient;
        this.Eq = list;
    }

    private int Is(WebView webView) {
        try {
            WebBackForwardList copyBackForwardList = webView.copyBackForwardList();
            if (copyBackForwardList != null) {
                return copyBackForwardList.getCurrentIndex() + 1;
            }
            return -1;
        } catch (Throwable unused) {
            return -1;
        }
    }

    public void onPageFinished(WebView webView, String str) {
        this.Is.onPageFinished(webView, str);
    }

    public void onPageStarted(WebView webView, String str, Bitmap bitmap) {
        Is.C0047Is is = this.vDE;
        if (is != null) {
            is.Is(Is(webView));
        }
        this.Is.onPageStarted(webView, str, bitmap);
    }

    public void onReceivedError(WebView webView, WebResourceRequest webResourceRequest, WebResourceError webResourceError) {
        this.Is.onReceivedError(webView, webResourceRequest, webResourceError);
    }

    public void onReceivedHttpError(WebView webView, WebResourceRequest webResourceRequest, WebResourceResponse webResourceResponse) {
        this.Is.onReceivedHttpError(webView, webResourceRequest, webResourceResponse);
    }

    public void onReceivedSslError(WebView webView, SslErrorHandler sslErrorHandler, SslError sslError) {
        this.Is.onReceivedSslError(webView, sslErrorHandler, sslError);
    }

    public boolean onRenderProcessGone(WebView webView, RenderProcessGoneDetail renderProcessGoneDetail) {
        return this.Is.onRenderProcessGone(webView, renderProcessGoneDetail);
    }

    public WebResourceResponse shouldInterceptRequest(WebView webView, String str) {
        return this.Is.shouldInterceptRequest(webView, str);
    }

    public boolean shouldOverrideUrlLoading(WebView webView, String str) {
        Is.C0047Is is = this.vDE;
        if (is != null) {
            is.Is();
        }
        return this.Is.shouldOverrideUrlLoading(webView, str);
    }

    public void onReceivedError(WebView webView, int i, String str, String str2) {
        this.Is.onReceivedError(webView, i, str, str2);
    }

    public WebResourceResponse shouldInterceptRequest(WebView webView, WebResourceRequest webResourceRequest) {
        Is.C0047Is is;
        if (vDE.Is(this.Eq, webResourceRequest.getUrl().toString()) && (is = this.vDE) != null) {
            is.Is();
        }
        return this.Is.shouldInterceptRequest(webView, webResourceRequest);
    }
}
