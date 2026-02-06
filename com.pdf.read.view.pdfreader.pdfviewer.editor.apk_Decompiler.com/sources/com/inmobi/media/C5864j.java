package com.inmobi.media;

import java.io.File;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: com.inmobi.media.j  reason: case insensitive filesystem */
public final class C5864j {
    public static final /* synthetic */ int m = 0;
    public final int a;

    /* renamed from: b  reason: collision with root package name */
    public final String f4515b;
    public final String c;
    public int d;
    public long e;
    public final long f;
    public final long g;
    public final long h;
    public boolean i;
    public String j;
    public long k;
    public byte l;

    public C5864j(int i2, String str, String str2, int i3, long j2, long j3, long j4, long j5) {
        C8255OooO0o0.OooOOO0(str, "url");
        this.a = i2;
        this.f4515b = str;
        this.c = str2;
        this.d = i3;
        this.e = j2;
        this.f = j3;
        this.g = j4;
        this.h = j5;
    }

    public final void a(byte b2) {
        this.l = b2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C5864j)) {
            return false;
        }
        return C8255OooO0o0.OooO0o(this.f4515b, ((C5864j) obj).f4515b);
    }

    public final int hashCode() {
        return this.f4515b.hashCode();
    }

    public final String toString() {
        return C2371HISPj7KHQ7.OooO0oO(new StringBuilder("AdAsset{url='"), this.f4515b, "'}");
    }

    public final boolean a() {
        return C6083y2.a(this.c) && new File(this.c).exists();
    }
}
