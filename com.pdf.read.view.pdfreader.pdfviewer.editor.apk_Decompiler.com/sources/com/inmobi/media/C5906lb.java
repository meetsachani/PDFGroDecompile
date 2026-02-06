package com.inmobi.media;

import oOOO0O0O.OoooOoo.C0810OooO0o;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;

/* renamed from: com.inmobi.media.lb  reason: case insensitive filesystem */
public final class C5906lb {
    public final int a;

    /* renamed from: b  reason: collision with root package name */
    public final int f4528b;

    public C5906lb(int i, int i2) {
        this.a = i;
        this.f4528b = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C5906lb)) {
            return false;
        }
        C5906lb lbVar = (C5906lb) obj;
        return this.a == lbVar.a && this.f4528b == lbVar.f4528b && Double.compare(1.0d, 1.0d) == 0;
    }

    public final int hashCode() {
        return Double.hashCode(1.0d) + C0810OooO0o.Wja3o2vx62(this.f4528b, Integer.hashCode(this.a) * 31, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("RetryPolicy(maxNoOfRetries=");
        sb.append(this.a);
        sb.append(", delayInMillis=");
        return C2371HISPj7KHQ7.OooO0o0(sb, this.f4528b, ", delayFactor=1.0)");
    }
}
