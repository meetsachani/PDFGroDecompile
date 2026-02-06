package com.inmobi.media;

import com.ironsource.vc;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: com.inmobi.media.z6  reason: case insensitive filesystem */
public final class C6101z6 {
    public final String a;

    /* renamed from: b  reason: collision with root package name */
    public final long f4597b;
    public final int c;
    public final long d;
    public final boolean e;
    public final int f;

    public C6101z6(String str, long j, int i, long j2, boolean z, int i2) {
        C8255OooO0o0.OooOOO0(str, vc.c.f5292b);
        this.a = str;
        this.f4597b = j;
        this.c = i;
        this.d = j2;
        this.e = z;
        this.f = i2;
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C6101z6(String str, long j, int i, long j2, boolean z, int i2, int i3) {
        this(str, j, (i3 & 4) != 0 ? 0 : i, (i3 & 8) != 0 ? 0 : j2, (i3 & 16) != 0 ? false : z, (i3 & 32) != 0 ? 0 : i2);
    }
}
