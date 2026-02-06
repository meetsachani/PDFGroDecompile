package com.bytedance.sdk.openadsdk.core.widget.Is;

import android.net.Uri;
import android.text.TextUtils;
import android.view.View;
import android.webkit.ConsoleMessage;
import android.webkit.WebChromeClient;
import android.webkit.WebView;
import androidx.annotation.NonNull;
import com.bytedance.sdk.openadsdk.EM.PLq;
import com.bytedance.sdk.openadsdk.core.Bm;
import com.bytedance.sdk.openadsdk.core.vW;
import com.bytedance.sdk.openadsdk.utils.Dv;

public class EM extends WebChromeClient {
    private static final String Is = "WebChromeClient";
    private com.bytedance.sdk.openadsdk.common.EM EM;
    private PLq Eq;
    /* access modifiers changed from: private */
    public final vW vDE;

    public EM(vW vWVar) {
        this.vDE = vWVar;
    }

    public void onConsoleMessage(String str, int i, String str2) {
        if (!TextUtils.isEmpty(str)) {
            Is(str);
        }
        super.onConsoleMessage(str, i, str2);
    }

    public void onProgressChanged(WebView webView, int i) {
        super.onProgressChanged(webView, i);
        PLq pLq = this.Eq;
        if (pLq != null) {
            pLq.Is(webView, i);
        }
        com.bytedance.sdk.openadsdk.common.EM em = this.EM;
        if (em != null) {
            em.Is(webView, i);
        }
    }

    public void onShowCustomView(View view, WebChromeClient.CustomViewCallback customViewCallback) {
        super.onShowCustomView(view, customViewCallback);
    }

    private boolean Is(@NonNull final String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        try {
            if (str.regionMatches(true, 0, "bytedance:", 0, 10)) {
                Bm.Eq().post(new Runnable() {
                    public void run() {
                        Dv.Is(Uri.parse(str), EM.this.vDE);
                    }
                });
                return true;
            }
        } catch (Exception unused) {
        }
        return false;
    }

    public EM(vW vWVar, PLq pLq, com.bytedance.sdk.openadsdk.common.EM em) {
        this(vWVar, pLq);
        this.EM = em;
    }

    public boolean onConsoleMessage(ConsoleMessage consoleMessage) {
        if (consoleMessage == null || TextUtils.isEmpty(consoleMessage.message()) || !Is(consoleMessage.message())) {
            return super.onConsoleMessage(consoleMessage);
        }
        return true;
    }

    public EM(vW vWVar, PLq pLq) {
        this.vDE = vWVar;
        this.Eq = pLq;
    }
}
