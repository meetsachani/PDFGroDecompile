package com.inmobi.media;

import oOOO0O0O.OoooOoo.C0810OooO0o;

public final class B3 {
    public final long a;

    /* renamed from: b  reason: collision with root package name */
    public final long f4333b;
    public final long c;

    public B3(long j, long j2, long j3) {
        this.a = j;
        this.f4333b = j2;
        this.c = j3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof B3)) {
            return false;
        }
        B3 b3 = (B3) obj;
        return this.a == b3.a && this.f4333b == b3.f4333b && this.c == b3.c;
    }

    public final int hashCode() {
        return Long.hashCode(this.c) + C0810OooO0o.DxDJysLV5r(Long.hashCode(this.a) * 31, 31, this.f4333b);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("DeviceMemoryInfo(maxHeapSize=");
        sb.append(this.a);
        sb.append(", freeHeapSize=");
        sb.append(this.f4333b);
        sb.append(", currentHeapSize=");
        return C0810OooO0o.OooO(sb, this.c, ')');
    }
}
