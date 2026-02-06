package com.bytedance.sdk.component.Is;

import android.content.Context;
import android.os.Looper;
import android.text.TextUtils;
import android.util.Base64;
import android.webkit.JavascriptInterface;
import android.webkit.ValueCallback;
import android.webkit.WebView;
import oOOO0O0O.o000ooo0.OooOOO0;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;

public class DaZ extends Is {
    static final /* synthetic */ boolean nO = true;
    protected String Da;
    protected WebView VH;

    public void EM() {
        this.VH.removeJavascriptInterface(this.Da);
    }

    public void Eq() {
        if (nO || this.VH != null) {
            this.VH.addJavascriptInterface(this, this.Da);
            return;
        }
        throw new AssertionError();
    }

    public Context Is(nO nOVar) {
        Context context = nOVar.eV;
        if (context != null) {
            return context;
        }
        WebView webView = nOVar.Is;
        if (webView != null) {
            return webView.getContext();
        }
        throw new IllegalStateException("WebView cannot be null!");
    }

    @JavascriptInterface
    public void invokeMethod(String str) {
        super.invokeMethod(str);
    }

    public void vDE(nO nOVar) {
        this.VH = nOVar.Is;
        this.Da = nOVar.Eq;
        if (!nOVar.Bm) {
            Eq();
        }
    }

    public String Is() {
        return this.VH.getUrl();
    }

    public void vDE() {
        super.vDE();
        EM();
    }

    public void Is(String str, YWK ywk) {
        if (ywk == null || TextUtils.isEmpty(ywk.Da)) {
            super.Is(str, ywk);
            return;
        }
        String str2 = ywk.Da;
        String encodeToString = Base64.encodeToString(str2.getBytes(), 2);
        Is(str, C2371HISPj7KHQ7.OooO0oO(OooOOO0.OooO0oo("javascript:(function(){   const iframe = document.querySelector(atob('", Base64.encodeToString(("iframe[src=\"" + str2 + "\"").getBytes(), 2), "'));   if (iframe && iframe.contentWindow) {        iframe.contentWindow.postMessage(", str, ", atob('"), encodeToString, "'));   }})()"));
    }

    public void Is(String str) {
        Is(str, OooOOO0.OooO0Oo(new StringBuilder("javascript:"), this.Da, "._handleMessageFromToutiao(", str, ")"));
    }

    private void Is(String str, final String str2) {
        if (!this.rJU && !TextUtils.isEmpty(str2)) {
            AnonymousClass1 r2 = new Runnable() {
                public void run() {
                    if (!DaZ.this.rJU) {
                        try {
                            DaZ.this.VH.evaluateJavascript(str2, (ValueCallback) null);
                        } catch (Throwable unused) {
                        }
                    }
                }
            };
            if (Looper.myLooper() != Looper.getMainLooper()) {
                this.EM.post(r2);
            } else {
                r2.run();
            }
        }
    }
}
