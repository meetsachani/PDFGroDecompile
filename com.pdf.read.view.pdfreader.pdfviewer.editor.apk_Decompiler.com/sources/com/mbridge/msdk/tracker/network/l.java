package com.mbridge.msdk.tracker.network;

import com.mbridge.msdk.tracker.network.toolbox.b;
import com.mbridge.msdk.tracker.network.toolbox.m;
import com.mbridge.msdk.tracker.network.toolbox.o;

public class l {

    /* renamed from: b  reason: collision with root package name */
    private static volatile l f6018b;
    private u a;

    private l() {
    }

    public static l a() {
        if (f6018b == null) {
            synchronized (l.class) {
                try {
                    if (f6018b == null) {
                        f6018b = new l();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f6018b;
    }

    public u b() {
        if (this.a == null) {
            u a2 = o.a(new b(new m()), (w) null, 10, new com.mbridge.msdk.tracker.network.toolbox.l());
            this.a = a2;
            a2.b();
        }
        return this.a;
    }
}
