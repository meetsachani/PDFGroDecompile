package com.apm.insight.runtime;

import android.os.Handler;
import android.os.HandlerThread;

public class m {
    private static volatile p a;

    /* renamed from: b  reason: collision with root package name */
    private static volatile Handler f3244b;

    public static p a() {
        if (a == null) {
            b();
        }
        return a;
    }

    private static HandlerThread b() {
        if (a == null) {
            synchronized (m.class) {
                try {
                    if (a == null) {
                        p pVar = new p("default_npth_thread");
                        a = pVar;
                        pVar.b();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return a.c();
    }
}
