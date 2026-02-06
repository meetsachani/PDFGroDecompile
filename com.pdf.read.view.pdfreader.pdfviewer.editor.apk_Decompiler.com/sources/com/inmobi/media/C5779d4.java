package com.inmobi.media;

import oOOO0O0O.OoooOoo.C0810OooO0o;

/* renamed from: com.inmobi.media.d4  reason: case insensitive filesystem */
public final class C5779d4 {
    public final int a;

    /* renamed from: b  reason: collision with root package name */
    public final long f4479b;
    public final long c;
    public final long d;
    public final int e;
    public final int f;
    public final int g;
    public final int h;
    public final long i;
    public final long j;
    public String k;

    public C5779d4(int i2, long j2, long j3, long j4, int i3, int i4, int i5, int i6, long j5, long j6) {
        this.a = i2;
        this.f4479b = j2;
        this.c = j3;
        this.d = j4;
        this.e = i3;
        this.f = i4;
        this.g = i5;
        this.h = i6;
        this.i = j5;
        this.j = j6;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C5779d4)) {
            return false;
        }
        C5779d4 d4Var = (C5779d4) obj;
        return this.a == d4Var.a && this.f4479b == d4Var.f4479b && this.c == d4Var.c && this.d == d4Var.d && this.e == d4Var.e && this.f == d4Var.f && this.g == d4Var.g && this.h == d4Var.h && this.i == d4Var.i && this.j == d4Var.j;
    }

    public final int hashCode() {
        return Long.hashCode(this.j) + C0810OooO0o.DxDJysLV5r(C0810OooO0o.Wja3o2vx62(this.h, C0810OooO0o.Wja3o2vx62(this.g, C0810OooO0o.Wja3o2vx62(this.f, C0810OooO0o.Wja3o2vx62(this.e, C0810OooO0o.DxDJysLV5r(C0810OooO0o.DxDJysLV5r(C0810OooO0o.DxDJysLV5r(Integer.hashCode(this.a) * 31, 31, this.f4479b), 31, this.c), 31, this.d), 31), 31), 31), 31), 31, this.i);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("EventConfig(maxRetryCount=");
        sb.append(this.a);
        sb.append(", timeToLiveInSec=");
        sb.append(this.f4479b);
        sb.append(", processingInterval=");
        sb.append(this.c);
        sb.append(", ingestionLatencyInSec=");
        sb.append(this.d);
        sb.append(", minBatchSizeWifi=");
        sb.append(this.e);
        sb.append(", maxBatchSizeWifi=");
        sb.append(this.f);
        sb.append(", minBatchSizeMobile=");
        sb.append(this.g);
        sb.append(", maxBatchSizeMobile=");
        sb.append(this.h);
        sb.append(", retryIntervalWifi=");
        sb.append(this.i);
        sb.append(", retryIntervalMobile=");
        return C0810OooO0o.OooO(sb, this.j, ')');
    }
}
