package com.inmobi.media;

import android.os.SystemClock;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Pair;
import kotlin.collections.HISPj7KHQ7;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: com.inmobi.media.fb  reason: case insensitive filesystem */
public final class C5816fb {
    public final C5756bb a;

    /* renamed from: b  reason: collision with root package name */
    public long f4494b;
    public int c;
    public int d;
    public final AtomicInteger e;
    public final AtomicBoolean f = new AtomicBoolean(false);

    public C5816fb(C5756bb bbVar) {
        C8255OooO0o0.OooOOO0(bbVar, "renderViewMetaData");
        this.a = bbVar;
        this.e = new AtomicInteger(bbVar.j.a);
    }

    public final Map a() {
        LinkedHashMap OyIbF7L6XB = HISPj7KHQ7.OyIbF7L6XB(new Pair("plType", String.valueOf(this.a.a.m())), new Pair("plId", String.valueOf(this.a.a.l())), new Pair("adType", String.valueOf(this.a.a.b())), new Pair("markupType", this.a.f4466b), new Pair("networkType", E3.q()), new Pair("retryCount", String.valueOf(this.a.d)), new Pair("creativeType", this.a.e), new Pair("adPosition", String.valueOf(this.a.h)), new Pair("isRewarded", String.valueOf(this.a.g)));
        if (this.a.c.length() > 0) {
            OyIbF7L6XB.put("metadataBlob", this.a.c);
        }
        return OyIbF7L6XB;
    }

    public final void b() {
        this.f4494b = SystemClock.elapsedRealtime();
        Map a2 = a();
        long j = this.a.i.a.c;
        ScheduledExecutorService scheduledExecutorService = Xc.a;
        a2.put("latency", Long.valueOf(SystemClock.elapsedRealtime() - j));
        a2.put("creativeId", this.a.f);
        C5862ic icVar = C5862ic.a;
        C5862ic.b("WebViewLoadCalled", a2, C5922mc.SDK);
    }
}
