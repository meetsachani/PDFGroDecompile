package com.applovin.impl;

import android.content.Context;

public class c4 {
    private final String a;

    /* renamed from: b  reason: collision with root package name */
    private final String f3289b;
    private final boolean c;

    public c4(String str, String str2, Context context) {
        this.a = str.replace("android.permission.", "");
        this.f3289b = str2;
        this.c = k0.a(str, context);
    }

    public String a() {
        return this.f3289b;
    }

    public String b() {
        return this.a;
    }

    public boolean c() {
        return this.c;
    }
}
