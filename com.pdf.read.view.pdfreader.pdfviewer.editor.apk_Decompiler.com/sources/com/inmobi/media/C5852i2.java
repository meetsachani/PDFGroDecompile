package com.inmobi.media;

import java.util.Map;
import java.util.Random;
import java.util.concurrent.atomic.AtomicBoolean;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: com.inmobi.media.i2  reason: case insensitive filesystem */
public final class C5852i2 {
    public final int a;

    /* renamed from: b  reason: collision with root package name */
    public final String f4511b;
    public final Map c;
    public final boolean d;
    public final boolean e;
    public int f;
    public long g;
    public final long h;
    public final AtomicBoolean i;

    public C5852i2(int i2, String str, Map map, boolean z, boolean z2, int i3, long j, long j2) {
        C8255OooO0o0.OooOOO0(str, "url");
        this.a = i2;
        this.f4511b = str;
        this.c = map;
        this.d = z;
        this.e = z2;
        this.f = i3;
        this.g = j;
        this.h = j2;
        this.i = new AtomicBoolean(false);
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C5852i2(String str, Map map, boolean z, boolean z2, int i2, int i3) {
        this(new Random().nextInt() & Integer.MAX_VALUE, str, (i3 & 4) != 0 ? null : map, z, z2, i2, System.currentTimeMillis(), System.currentTimeMillis());
    }
}
