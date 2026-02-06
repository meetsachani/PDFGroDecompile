package com.mbridge.msdk.tracker;

import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.tools.o0;
import java.util.concurrent.atomic.AtomicLong;

class g implements l {
    private final c a;

    /* renamed from: b  reason: collision with root package name */
    private final s f6006b;
    private final AtomicLong c = new AtomicLong(0);
    private final long[] d = new long[2];

    public g(c cVar, s sVar) {
        this.a = cVar;
        this.f6006b = sVar;
    }

    public void a(e eVar) {
        try {
            long incrementAndGet = this.c.incrementAndGet();
            this.d[0] = System.currentTimeMillis();
            this.d[1] = incrementAndGet;
        } catch (Exception e) {
            if (MBridgeConstans.DEBUG) {
                o0.b("TrackManager", "notice error", e);
            }
        }
    }

    public void b(e eVar) {
        try {
            i iVar = new i(eVar);
            iVar.a(1);
            iVar.b(0);
            iVar.a(System.currentTimeMillis() + eVar.f());
            this.a.a(iVar);
            this.f6006b.k();
            this.f6006b.e();
            this.f6006b.a(eVar);
        } catch (Exception e) {
            if (MBridgeConstans.DEBUG) {
                o0.b("TrackManager", "process error", e);
            }
        }
    }

    public long[] a() {
        long[] jArr = this.d;
        return jArr.length == 0 ? new long[]{0, 0} : jArr;
    }
}
