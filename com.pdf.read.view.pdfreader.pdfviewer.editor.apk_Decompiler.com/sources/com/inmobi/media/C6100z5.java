package com.inmobi.media;

import android.content.Context;
import java.util.concurrent.ConcurrentHashMap;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: com.inmobi.media.z5  reason: case insensitive filesystem */
public abstract class C6100z5 {
    public static C5796e6 a;

    public static final C5796e6 a() {
        C5796e6 e6Var;
        if (a == null) {
            Context d = Kb.d();
            if (d != null) {
                ConcurrentHashMap concurrentHashMap = C5796e6.f4488b;
                e6Var = C5781d6.a(d, "CrashSession-store");
            } else {
                e6Var = null;
            }
            a = e6Var;
        }
        return a;
    }

    public static final long a(C5898l3 l3Var) {
        C8255OooO0o0.OooOOO0(l3Var, "crashType");
        C5796e6 a2 = a();
        if (a2 == null) {
            return 0;
        }
        String str = l3Var.f4525b;
        C8255OooO0o0.OooOOO0(str, "key");
        return a2.a.getLong(str, 0);
    }
}
