package com.mbridge.msdk.mbsignalcommon.windvane;

import android.content.Context;

public abstract class g {
    /* access modifiers changed from: protected */
    public Context a;

    /* renamed from: b  reason: collision with root package name */
    protected Object f5753b;
    protected WindVaneWebView c;

    public void initialize(Context context, WindVaneWebView windVaneWebView) {
        this.a = context;
        this.c = windVaneWebView;
    }

    public void initialize(Object obj, WindVaneWebView windVaneWebView) {
        this.f5753b = obj;
        this.c = windVaneWebView;
    }
}
