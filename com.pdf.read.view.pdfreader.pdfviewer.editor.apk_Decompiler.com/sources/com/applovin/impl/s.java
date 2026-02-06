package com.applovin.impl;

import android.content.Intent;
import android.webkit.ConsoleMessage;
import android.webkit.JsResult;
import android.webkit.WebChromeClient;
import android.webkit.WebView;
import com.applovin.impl.adview.a;
import com.applovin.impl.sdk.AppLovinBroadcastManager;
import com.applovin.impl.sdk.ad.AppLovinAdImpl;
import com.applovin.impl.sdk.ad.b;
import com.applovin.impl.sdk.k;
import com.applovin.impl.sdk.o;
import java.util.Map;

public class s extends WebChromeClient {
    private final k a;

    /* renamed from: b  reason: collision with root package name */
    private final o f3466b;
    private final a c;

    public s(a aVar, k kVar) {
        this.a = kVar;
        this.f3466b = kVar.O();
        this.c = aVar;
    }

    private void a(String str, ConsoleMessage consoleMessage) {
        b g = this.c.g();
        if (g != null) {
            String str2 = consoleMessage.messageLevel() + ": " + consoleMessage.sourceId() + ": " + consoleMessage.lineNumber();
            String concat = str == null ? "AdWebView" : "AdWebView:".concat(str);
            Map a2 = a2.a((AppLovinAdImpl) g);
            a2.putAll(a2.a(g));
            a2.put("source", concat);
            a2.put("top_main_method", str2);
            a2.put("error_message", consoleMessage.message());
            this.a.E().d(y1.D0, a2);
        }
    }

    public boolean onConsoleMessage(ConsoleMessage consoleMessage) {
        String str = consoleMessage.messageLevel() + ": " + consoleMessage.sourceId() + ": " + consoleMessage.lineNumber() + ": " + consoleMessage.message();
        if (o.a()) {
            this.f3466b.a("AdWebView", str);
        }
        if (consoleMessage.messageLevel() != ConsoleMessage.MessageLevel.ERROR) {
            return true;
        }
        String message = consoleMessage.message();
        if (message.contains("al_onPoststitialShow")) {
            AppLovinBroadcastManager.sendBroadcast(new Intent("com.applovin.al_onPoststitialShow_evaluation_error"), (Map<String, Object>) null);
            a("onPoststitialShowEvaluationError", consoleMessage);
        } else if (message.contains("SyntaxError")) {
            a((String) null, consoleMessage);
        }
        return true;
    }

    public boolean onJsAlert(WebView webView, String str, String str2, JsResult jsResult) {
        if (!o.a()) {
            return true;
        }
        o oVar = this.f3466b;
        oVar.k("AdWebView", "Alert attempted: " + str2);
        return true;
    }

    public boolean onJsBeforeUnload(WebView webView, String str, String str2, JsResult jsResult) {
        if (!o.a()) {
            return true;
        }
        o oVar = this.f3466b;
        oVar.k("AdWebView", "JS onBeforeUnload attempted: " + str2);
        return true;
    }

    public boolean onJsConfirm(WebView webView, String str, String str2, JsResult jsResult) {
        if (!o.a()) {
            return true;
        }
        o oVar = this.f3466b;
        oVar.k("AdWebView", "JS confirm attempted: " + str2);
        return true;
    }

    public void onProgressChanged(WebView webView, int i) {
        a aVar;
        if (i == 100 && (aVar = this.c) != null) {
            aVar.c(webView);
        }
    }

    public void onConsoleMessage(String str, int i, String str2) {
        if (o.a()) {
            o oVar = this.f3466b;
            oVar.k("AdWebView", "console.log[" + i + "] :" + str);
        }
    }
}
