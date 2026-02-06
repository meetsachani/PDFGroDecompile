package com.inmobi.media;

import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

public final class V {
    public final S0 a;

    /* renamed from: b  reason: collision with root package name */
    public final String f4428b;
    public final Boolean c;
    public final String d;
    public final byte e;

    public V(S0 s0, String str, Boolean bool, String str2, byte b2) {
        C8255OooO0o0.OooOOO0(s0, "adUnitTelemetry");
        this.a = s0;
        this.f4428b = str;
        this.c = bool;
        this.d = str2;
        this.e = b2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof V)) {
            return false;
        }
        V v = (V) obj;
        return C8255OooO0o0.OooO0o(this.a, v.a) && C8255OooO0o0.OooO0o(this.f4428b, v.f4428b) && C8255OooO0o0.OooO0o(this.c, v.c) && C8255OooO0o0.OooO0o(this.d, v.d) && this.e == v.e;
    }

    public final int hashCode() {
        int hashCode = this.a.hashCode() * 31;
        String str = this.f4428b;
        int i = 0;
        int hashCode2 = (hashCode + (str == null ? 0 : str.hashCode())) * 31;
        Boolean bool = this.c;
        int hashCode3 = (hashCode2 + (bool == null ? 0 : bool.hashCode())) * 31;
        String str2 = this.d;
        if (str2 != null) {
            i = str2.hashCode();
        }
        return Byte.hashCode(this.e) + ((hashCode3 + i) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("AdNotReadyMetadata(adUnitTelemetry=");
        sb.append(this.a);
        sb.append(", creativeType=");
        sb.append(this.f4428b);
        sb.append(", isRewarded=");
        sb.append(this.c);
        sb.append(", markupType=");
        sb.append(this.d);
        sb.append(", adState=");
        return C2371HISPj7KHQ7.OooO0Oo(sb, this.e, ')');
    }
}
