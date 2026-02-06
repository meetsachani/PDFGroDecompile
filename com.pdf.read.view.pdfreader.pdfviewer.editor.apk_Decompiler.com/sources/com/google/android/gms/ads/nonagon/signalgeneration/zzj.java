package com.google.android.gms.ads.nonagon.signalgeneration;

import android.graphics.Bitmap;
import android.net.http.SslError;
import android.os.Message;
import android.view.KeyEvent;
import android.webkit.ClientCertRequest;
import android.webkit.HttpAuthHandler;
import android.webkit.RenderProcessGoneDetail;
import android.webkit.SafeBrowsingResponse;
import android.webkit.SslErrorHandler;
import android.webkit.ValueCallback;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import androidx.annotation.Nullable;
import com.google.android.gms.ads.internal.client.zzbd;
import com.google.android.gms.ads.internal.zzv;
import com.google.android.gms.internal.ads.zzbde;
import com.google.android.gms.internal.ads.zzbfj;
import com.google.android.gms.internal.ads.zzbla;
import com.google.android.gms.internal.ads.zzgdy;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.Executor;

public final class zzj extends zzbla {
    private final WebView zza;
    private final zzf zzb;
    private final Executor zzc;
    @Nullable
    private WebViewClient zzd;

    public zzj(WebView webView, zzf zzf, zzgdy zzgdy) {
        this.zza = webView;
        this.zzb = zzf;
        this.zzc = zzgdy;
    }

    public static void zza(zzj zzj) {
        try {
            zzv.zzr();
            WebViewClient webViewClient = zzj.zza.getWebViewClient();
            if (webViewClient != zzj) {
                if (webViewClient != null) {
                    zzj.zzd = webViewClient;
                }
                zzj.zza.setWebViewClient(zzj);
                zzj.zzc();
            }
        } catch (IllegalStateException unused) {
        }
    }

    private final void zzc() {
        this.zza.evaluateJavascript(String.format(Locale.getDefault(), (String) zzbd.zzc().zzb(zzbde.zzkj), new Object[]{this.zzb.zza()}), (ValueCallback) null);
    }

    private final boolean zzd() {
        if (!((Boolean) zzbfj.zza.zze()).booleanValue()) {
            return false;
        }
        Map<Thread, StackTraceElement[]> allStackTraces = Thread.getAllStackTraces();
        if (allStackTraces == null || !allStackTraces.containsKey(Thread.currentThread())) {
            return true;
        }
        boolean z = false;
        boolean z2 = false;
        for (StackTraceElement className : allStackTraces.get(Thread.currentThread())) {
            if (className.getClassName().contains(zzj.class.getName())) {
                if (z && z2) {
                    return true;
                }
                z = true;
            } else if (z) {
                z2 = true;
            }
        }
        return false;
    }

    public final void doUpdateVisitedHistory(WebView webView, String str, boolean z) {
        if (!zzd()) {
            super.doUpdateVisitedHistory(webView, str, z);
        }
    }

    @Nullable
    public final WebViewClient getDelegate() {
        return this.zzd;
    }

    public final void onFormResubmission(WebView webView, Message message, Message message2) {
        if (!zzd()) {
            super.onFormResubmission(webView, message, message2);
        }
    }

    public final void onLoadResource(WebView webView, String str) {
        if (!zzd()) {
            super.onLoadResource(webView, str);
        }
    }

    public final void onPageCommitVisible(WebView webView, String str) {
        if (!zzd()) {
            super.onPageCommitVisible(webView, str);
        }
    }

    public final void onPageFinished(WebView webView, String str) {
        if (!zzd()) {
            zzc();
            super.onPageFinished(webView, str);
        }
    }

    public final void onPageStarted(WebView webView, String str, Bitmap bitmap) {
        if (!zzd()) {
            zzc();
            super.onPageStarted(webView, str, bitmap);
        }
    }

    public final void onReceivedClientCertRequest(WebView webView, ClientCertRequest clientCertRequest) {
        if (!zzd()) {
            super.onReceivedClientCertRequest(webView, clientCertRequest);
        }
    }

    public final void onReceivedError(WebView webView, int i, String str, String str2) {
        if (!zzd()) {
            super.onReceivedError(webView, i, str, str2);
        }
    }

    public final void onReceivedHttpAuthRequest(WebView webView, HttpAuthHandler httpAuthHandler, String str, String str2) {
        if (!zzd()) {
            super.onReceivedHttpAuthRequest(webView, httpAuthHandler, str, str2);
        }
    }

    public final void onReceivedHttpError(WebView webView, WebResourceRequest webResourceRequest, WebResourceResponse webResourceResponse) {
        if (!zzd()) {
            super.onReceivedHttpError(webView, webResourceRequest, webResourceResponse);
        }
    }

    public final void onReceivedLoginRequest(WebView webView, String str, @Nullable String str2, String str3) {
        if (!zzd()) {
            super.onReceivedLoginRequest(webView, str, str2, str3);
        }
    }

    public final void onReceivedSslError(WebView webView, SslErrorHandler sslErrorHandler, SslError sslError) {
        if (!zzd()) {
            super.onReceivedSslError(webView, sslErrorHandler, sslError);
        }
    }

    public final boolean onRenderProcessGone(WebView webView, RenderProcessGoneDetail renderProcessGoneDetail) {
        if (zzd()) {
            return false;
        }
        return super.onRenderProcessGone(webView, renderProcessGoneDetail);
    }

    public final void onSafeBrowsingHit(WebView webView, WebResourceRequest webResourceRequest, int i, SafeBrowsingResponse safeBrowsingResponse) {
        if (!zzd()) {
            super.onSafeBrowsingHit(webView, webResourceRequest, i, safeBrowsingResponse);
        }
    }

    public final void onScaleChanged(WebView webView, float f, float f2) {
        if (!zzd()) {
            super.onScaleChanged(webView, f, f2);
        }
    }

    public final void onTooManyRedirects(WebView webView, Message message, Message message2) {
        if (!zzd()) {
            super.onTooManyRedirects(webView, message, message2);
        }
    }

    public final void onUnhandledKeyEvent(WebView webView, KeyEvent keyEvent) {
        if (!zzd()) {
            super.onUnhandledKeyEvent(webView, keyEvent);
        }
    }

    @Nullable
    public final WebResourceResponse shouldInterceptRequest(WebView webView, WebResourceRequest webResourceRequest) {
        if (zzd()) {
            return null;
        }
        return super.shouldInterceptRequest(webView, webResourceRequest);
    }

    public final boolean shouldOverrideKeyEvent(WebView webView, KeyEvent keyEvent) {
        if (zzd()) {
            return false;
        }
        return super.shouldOverrideKeyEvent(webView, keyEvent);
    }

    public final boolean shouldOverrideUrlLoading(WebView webView, WebResourceRequest webResourceRequest) {
        if (zzd()) {
            return false;
        }
        return super.shouldOverrideUrlLoading(webView, webResourceRequest);
    }

    public final void zzb() {
        this.zzc.execute(new zzh(this));
    }

    public final void onReceivedError(WebView webView, WebResourceRequest webResourceRequest, WebResourceError webResourceError) {
        if (!zzd()) {
            super.onReceivedError(webView, webResourceRequest, webResourceError);
        }
    }

    @Nullable
    public final WebResourceResponse shouldInterceptRequest(WebView webView, String str) {
        if (zzd()) {
            return null;
        }
        return super.shouldInterceptRequest(webView, str);
    }

    public final boolean shouldOverrideUrlLoading(WebView webView, String str) {
        if (zzd()) {
            return false;
        }
        return super.shouldOverrideUrlLoading(webView, str);
    }
}
