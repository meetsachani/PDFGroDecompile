package com.applovin.impl;

import com.applovin.impl.r5;
import com.applovin.impl.sdk.k;
import java.util.concurrent.TimeUnit;
import oOOO0O0O.o00ooOO.C3407Wja3o2vx62;

public abstract class e2 {
    private static boolean a;

    /* access modifiers changed from: private */
    public static /* synthetic */ void a(k kVar) {
        if (!a) {
            kVar.E().a(y1.w0, "no_ads_loaded");
        }
    }

    public static void b(k kVar) {
        Long l = (Long) kVar.a(g3.K7);
        if (l.longValue() > 0) {
            kVar.q0().a((w4) new f6(kVar, true, "submitIntegrationErrorReport", new C3407Wja3o2vx62(1, kVar)), r5.b.OTHER, TimeUnit.SECONDS.toMillis(l.longValue()));
        }
    }

    public static void a() {
        a = true;
    }
}
