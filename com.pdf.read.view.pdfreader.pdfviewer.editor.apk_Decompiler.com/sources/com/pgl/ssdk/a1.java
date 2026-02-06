package com.pgl.ssdk;

import android.os.HandlerThread;
import com.pgl.ssdk.e1;

public class a1 {
    private final d1<b1> a;

    /* renamed from: b  reason: collision with root package name */
    private e1 f6818b;

    public static class b {
        /* access modifiers changed from: private */
        public static final a1 a = new a1();
    }

    public static a1 a() {
        return b.a;
    }

    public e1 b() {
        if (this.f6818b == null) {
            synchronized (a1.class) {
                try {
                    if (this.f6818b == null) {
                        this.f6818b = a("ssdk_net_handler");
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return this.f6818b;
    }

    public e1 c() {
        if (this.f6818b == null) {
            synchronized (a1.class) {
                try {
                    if (this.f6818b == null) {
                        this.f6818b = a("ssdk_handler");
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return this.f6818b;
    }

    private a1() {
        this.a = d1.a(2);
    }

    public e1 a(String str) {
        return b((e1.a) null, str);
    }

    private b1 a(e1.a aVar, String str) {
        try {
            HandlerThread handlerThread = new HandlerThread(str);
            handlerThread.start();
            return new b1(handlerThread, aVar);
        } catch (Throwable unused) {
            return null;
        }
    }

    public e1 b(e1.a aVar, String str) {
        b1 a2 = this.a.a();
        if (a2 == null) {
            return a(aVar, str);
        }
        a2.a(aVar);
        a2.a(str);
        return a2;
    }
}
