package com.inmobi.media;

import android.os.SystemClock;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.Objects;
import java.util.concurrent.CountDownLatch;
import kotlin.Pair;
import kotlin.collections.HISPj7KHQ7;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: com.inmobi.media.o1  reason: case insensitive filesystem */
public final class C5941o1 implements InvocationHandler {
    public final CountDownLatch a;

    /* renamed from: b  reason: collision with root package name */
    public final String f4546b;
    public final long c;
    public final String d;

    public C5941o1(CountDownLatch countDownLatch, String str, long j, String str2) {
        C8255OooO0o0.OooOOO0(countDownLatch, "countDownLatch");
        C8255OooO0o0.OooOOO0(str, "remoteUrl");
        C8255OooO0o0.OooOOO0(str2, "assetAdType");
        this.a = countDownLatch;
        this.f4546b = str;
        this.c = j;
        this.d = str2;
    }

    public final Object invoke(Object obj, Method method, Object[] objArr) {
        C8255OooO0o0.OooOOO0(obj, "proxy");
        C8255OooO0o0.OooOOO0(objArr, "args");
        C5984r1 r1Var = C5984r1.a;
        Objects.toString(method);
        if (method == null) {
            return null;
        }
        if ("onSuccess".equalsIgnoreCase(method.getName())) {
            HashMap cWbN6pumKk = HISPj7KHQ7.cWbN6pumKk(new Pair("latency", Long.valueOf(SystemClock.elapsedRealtime() - this.c)), new Pair("size", 0), new Pair("assetType", "image"), new Pair("networkType", E3.q()), new Pair("adType", this.d));
            C5862ic icVar = C5862ic.a;
            C5862ic.b("AssetDownloaded", cWbN6pumKk, C5922mc.SDK);
            C5984r1.a.d(this.f4546b);
            this.a.countDown();
            return null;
        } else if (!"onError".equalsIgnoreCase(method.getName())) {
            return null;
        } else {
            C5984r1.a.c(this.f4546b);
            this.a.countDown();
            return null;
        }
    }
}
