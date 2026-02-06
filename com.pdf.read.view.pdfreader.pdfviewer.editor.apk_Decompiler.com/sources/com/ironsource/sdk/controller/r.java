package com.ironsource.sdk.controller;

import android.webkit.JavascriptInterface;

class r {
    private s a;

    /* renamed from: b  reason: collision with root package name */
    private boolean f5183b = false;

    public r(s sVar) {
        this.a = sVar;
    }

    @JavascriptInterface
    public String getTokenForMessaging() {
        if (this.f5183b) {
            return "";
        }
        this.f5183b = true;
        return this.a.b();
    }
}
