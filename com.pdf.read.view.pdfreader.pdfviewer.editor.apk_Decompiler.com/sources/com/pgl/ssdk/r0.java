package com.pgl.ssdk;

import android.os.Handler;

public class r0 {
    public static Handler a() {
        return a1.a().b();
    }

    public static Handler b() {
        return a1.a().c();
    }

    public static void a(Runnable runnable) {
        Handler a;
        if (runnable != null && (a = a()) != null) {
            a.post(runnable);
        }
    }

    public static void b(Runnable runnable) {
        Handler b2;
        if (runnable != null && (b2 = b()) != null) {
            b2.post(runnable);
        }
    }
}
