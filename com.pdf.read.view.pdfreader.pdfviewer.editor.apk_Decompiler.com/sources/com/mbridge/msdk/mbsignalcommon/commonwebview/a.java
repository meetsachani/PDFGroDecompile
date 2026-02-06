package com.mbridge.msdk.mbsignalcommon.commonwebview;

import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Message;
import android.view.View;
import android.webkit.ConsoleMessage;
import android.webkit.GeolocationPermissions;
import android.webkit.JsPromptResult;
import android.webkit.JsResult;
import android.webkit.PermissionRequest;
import android.webkit.ValueCallback;
import android.webkit.WebChromeClient;
import android.webkit.WebStorage;
import android.webkit.WebView;
import com.mbridge.msdk.foundation.tools.o0;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;

public class a extends WebChromeClient {
    private CopyOnWriteArrayList<WebChromeClient> a = new CopyOnWriteArrayList<>();

    public void a(WebChromeClient webChromeClient) {
        this.a.add(webChromeClient);
    }

    public void b(WebChromeClient webChromeClient) {
        this.a.remove(webChromeClient);
    }

    public Bitmap getDefaultVideoPoster() {
        return super.getDefaultVideoPoster();
    }

    public View getVideoLoadingProgressView() {
        return super.getVideoLoadingProgressView();
    }

    public void getVisitedHistory(ValueCallback<String[]> valueCallback) {
        super.getVisitedHistory(valueCallback);
    }

    public void onCloseWindow(WebView webView) {
        Iterator<WebChromeClient> it2 = this.a.iterator();
        while (it2.hasNext()) {
            it2.next().onCloseWindow(webView);
        }
    }

    @Deprecated
    public void onConsoleMessage(String str, int i, String str2) {
        Iterator<WebChromeClient> it2 = this.a.iterator();
        while (it2.hasNext()) {
            it2.next().onConsoleMessage(str, i, str2);
        }
    }

    public boolean onCreateWindow(WebView webView, boolean z, boolean z2, Message message) {
        Iterator<WebChromeClient> it2 = this.a.iterator();
        boolean z3 = false;
        while (it2.hasNext()) {
            z3 = it2.next().onCreateWindow(webView, z, z2, message);
        }
        return z3;
    }

    @Deprecated
    public void onExceededDatabaseQuota(String str, String str2, long j, long j2, long j3, WebStorage.QuotaUpdater quotaUpdater) {
        Iterator<WebChromeClient> it2 = this.a.iterator();
        while (it2.hasNext()) {
            it2.next().onExceededDatabaseQuota(str, str2, j, j2, j3, quotaUpdater);
        }
    }

    public void onGeolocationPermissionsHidePrompt() {
        Iterator<WebChromeClient> it2 = this.a.iterator();
        while (it2.hasNext()) {
            it2.next().onGeolocationPermissionsHidePrompt();
        }
    }

    public void onGeolocationPermissionsShowPrompt(String str, GeolocationPermissions.Callback callback) {
        Iterator<WebChromeClient> it2 = this.a.iterator();
        while (it2.hasNext()) {
            it2.next().onGeolocationPermissionsShowPrompt(str, callback);
        }
    }

    public void onHideCustomView() {
        Iterator<WebChromeClient> it2 = this.a.iterator();
        while (it2.hasNext()) {
            it2.next().onHideCustomView();
        }
    }

    public boolean onJsAlert(WebView webView, String str, String str2, JsResult jsResult) {
        Iterator<WebChromeClient> it2 = this.a.iterator();
        boolean z = false;
        while (it2.hasNext()) {
            z = it2.next().onJsAlert(webView, str, str2, jsResult);
        }
        return z;
    }

    public boolean onJsBeforeUnload(WebView webView, String str, String str2, JsResult jsResult) {
        Iterator<WebChromeClient> it2 = this.a.iterator();
        boolean z = false;
        while (it2.hasNext()) {
            z = it2.next().onJsBeforeUnload(webView, str, str2, jsResult);
        }
        return z;
    }

    public boolean onJsConfirm(WebView webView, String str, String str2, JsResult jsResult) {
        Iterator<WebChromeClient> it2 = this.a.iterator();
        boolean z = false;
        while (it2.hasNext()) {
            z = it2.next().onJsConfirm(webView, str, str2, jsResult);
        }
        return z;
    }

    public boolean onJsPrompt(WebView webView, String str, String str2, String str3, JsPromptResult jsPromptResult) {
        Iterator<WebChromeClient> it2 = this.a.iterator();
        boolean z = false;
        while (it2.hasNext()) {
            z = it2.next().onJsPrompt(webView, str, str2, str3, jsPromptResult);
        }
        return z;
    }

    @Deprecated
    public boolean onJsTimeout() {
        Iterator<WebChromeClient> it2 = this.a.iterator();
        boolean z = false;
        while (it2.hasNext()) {
            z = it2.next().onJsTimeout();
        }
        return z;
    }

    public void onPermissionRequest(PermissionRequest permissionRequest) {
        try {
            Iterator<WebChromeClient> it2 = this.a.iterator();
            while (it2.hasNext()) {
                it2.next().onPermissionRequest(permissionRequest);
            }
        } catch (Exception e) {
            o0.b("CommonWebChromeClient", e.getMessage());
        }
    }

    public void onPermissionRequestCanceled(PermissionRequest permissionRequest) {
        try {
            Iterator<WebChromeClient> it2 = this.a.iterator();
            while (it2.hasNext()) {
                it2.next().onPermissionRequestCanceled(permissionRequest);
            }
        } catch (Exception e) {
            o0.b("CommonWebChromeClient", e.getMessage());
        }
    }

    public void onProgressChanged(WebView webView, int i) {
        Iterator<WebChromeClient> it2 = this.a.iterator();
        while (it2.hasNext()) {
            it2.next().onProgressChanged(webView, i);
        }
    }

    public void onReceivedIcon(WebView webView, Bitmap bitmap) {
        Iterator<WebChromeClient> it2 = this.a.iterator();
        while (it2.hasNext()) {
            it2.next().onReceivedIcon(webView, bitmap);
        }
    }

    public void onReceivedTitle(WebView webView, String str) {
        Iterator<WebChromeClient> it2 = this.a.iterator();
        while (it2.hasNext()) {
            it2.next().onReceivedTitle(webView, str);
        }
    }

    public void onReceivedTouchIconUrl(WebView webView, String str, boolean z) {
        Iterator<WebChromeClient> it2 = this.a.iterator();
        while (it2.hasNext()) {
            it2.next().onReceivedTouchIconUrl(webView, str, z);
        }
    }

    public void onRequestFocus(WebView webView) {
        Iterator<WebChromeClient> it2 = this.a.iterator();
        while (it2.hasNext()) {
            it2.next().onRequestFocus(webView);
        }
    }

    public void onShowCustomView(View view, WebChromeClient.CustomViewCallback customViewCallback) {
        Iterator<WebChromeClient> it2 = this.a.iterator();
        while (it2.hasNext()) {
            it2.next().onShowCustomView(view, customViewCallback);
        }
    }

    public boolean onShowFileChooser(WebView webView, ValueCallback<Uri[]> valueCallback, WebChromeClient.FileChooserParams fileChooserParams) {
        boolean z = false;
        try {
            Iterator<WebChromeClient> it2 = this.a.iterator();
            while (it2.hasNext()) {
                z = it2.next().onShowFileChooser(webView, valueCallback, fileChooserParams);
            }
        } catch (Exception e) {
            o0.b("CommonWebChromeClient", e.getMessage());
        }
        return z;
    }

    public boolean onConsoleMessage(ConsoleMessage consoleMessage) {
        Iterator<WebChromeClient> it2 = this.a.iterator();
        boolean z = false;
        while (it2.hasNext()) {
            z = it2.next().onConsoleMessage(consoleMessage);
        }
        return z;
    }

    @Deprecated
    public void onShowCustomView(View view, int i, WebChromeClient.CustomViewCallback customViewCallback) {
        Iterator<WebChromeClient> it2 = this.a.iterator();
        while (it2.hasNext()) {
            it2.next().onShowCustomView(view, i, customViewCallback);
        }
    }
}
