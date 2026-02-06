package com.inmobi.media;

import android.content.Context;
import java.util.concurrent.ConcurrentHashMap;

/* renamed from: com.inmobi.media.nc  reason: case insensitive filesystem */
public abstract class C5937nc {
    public static final C5796e6 a;

    /* renamed from: b  reason: collision with root package name */
    public static int f4544b = -1;
    public static Integer c;

    static {
        C5796e6 e6Var;
        Context d = Kb.d();
        if (d != null) {
            ConcurrentHashMap concurrentHashMap = C5796e6.f4488b;
            e6Var = C5781d6.a(d, "imtelemetrydboverflow");
        } else {
            e6Var = null;
        }
        a = e6Var;
    }

    public static int a() {
        if (f4544b == -1) {
            C5796e6 e6Var = a;
            int i = 0;
            if (e6Var != null) {
                i = e6Var.a.getInt("count", 0);
            }
            f4544b = i;
        }
        return f4544b;
    }
}
