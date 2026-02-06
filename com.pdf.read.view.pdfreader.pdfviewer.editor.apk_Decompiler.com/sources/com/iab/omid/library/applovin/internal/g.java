package com.iab.omid.library.applovin.internal;

import android.content.Context;

public class g {

    /* renamed from: b  reason: collision with root package name */
    private static g f4168b = new g();
    private Context a;

    private g() {
    }

    public static g b() {
        return f4168b;
    }

    public Context a() {
        return this.a;
    }

    public void a(Context context) {
        this.a = context != null ? context.getApplicationContext() : null;
    }
}
