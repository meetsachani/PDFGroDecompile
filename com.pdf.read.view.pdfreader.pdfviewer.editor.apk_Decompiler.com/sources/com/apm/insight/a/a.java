package com.apm.insight.a;

import com.apm.insight.CrashType;
import com.apm.insight.ICrashCallback;
import com.apm.insight.b.i;
import com.apm.insight.runtime.m;

public class a implements ICrashCallback {
    private static volatile a d;
    private volatile String a;

    /* renamed from: b  reason: collision with root package name */
    private volatile i.a f3152b;
    private volatile i.a c;
    private volatile boolean e = false;

    private a() {
    }

    public static a a() {
        if (d == null) {
            synchronized (a.class) {
                try {
                    if (d == null) {
                        d = new a();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return d;
    }

    public void onCrash(CrashType crashType, String str, Thread thread) {
        crashType.equals(CrashType.NATIVE);
    }

    public final void a(String str, i.a aVar, i.a aVar2) {
        this.a = str;
        this.f3152b = aVar;
        this.c = aVar2;
        if (!this.e) {
            this.e = true;
            m.a().a((Runnable) new Runnable() {
                public final void run() {
                }
            });
        }
    }
}
