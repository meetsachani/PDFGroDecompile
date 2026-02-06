package com.inmobi.media;

import kotlin.HISPj7KHQ7;
import oOOO0O0O.oO0oO00o.C8218SJowARcXwM;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: com.inmobi.media.n5  reason: case insensitive filesystem */
public abstract class C5930n5 {
    public static final C8218SJowARcXwM a;

    /* renamed from: b  reason: collision with root package name */
    public static String f4542b;
    public static final String c = "n5";

    static {
        C8218SJowARcXwM Wja3o2vx62 = HISPj7KHQ7.Wja3o2vx62(C5915m5.a);
        a = Wja3o2vx62;
        C5796e6 e6Var = (C5796e6) Wja3o2vx62.getValue();
        String str = null;
        if (e6Var != null) {
            str = e6Var.a.getString("cip", (String) null);
        }
        f4542b = str;
    }

    public static void a() {
        f4542b = null;
        C5796e6 e6Var = (C5796e6) a.getValue();
        if (e6Var != null) {
            e6Var.a("cip");
        }
        C8255OooO0o0.OooOO0(c);
    }
}
