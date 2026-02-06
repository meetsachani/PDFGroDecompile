package com.ironsource;

import android.content.Context;

public class za {
    private static za h;
    private String a;

    /* renamed from: b  reason: collision with root package name */
    private String f5375b;
    private String c;
    private String d;
    private int e;
    private String f;
    private final vf g;

    private za(Context context) {
        vf f2 = on.U().f();
        this.g = f2;
        this.a = f2.g();
        this.f5375b = f2.e();
        this.c = f2.m();
        this.d = f2.p();
        this.e = f2.l();
        this.f = f2.j(context);
    }

    public static za b(Context context) {
        if (h == null) {
            h = new za(context);
        }
        return h;
    }

    public static void g() {
        h = null;
    }

    public float a(Context context) {
        return this.g.m(context);
    }

    public String c() {
        return this.f5375b;
    }

    public String d() {
        return this.a;
    }

    public String e() {
        return this.c;
    }

    public String f() {
        return this.d;
    }

    public int a() {
        return this.e;
    }

    public String b() {
        return this.f;
    }
}
