package com.inmobi.media;

import oOOO0O0O.o000ooo0.OooOOO0;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

public final class N2 {
    public final byte a;

    /* renamed from: b  reason: collision with root package name */
    public final String f4389b;

    public N2(byte b2, String str) {
        this.a = b2;
        this.f4389b = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof N2)) {
            return false;
        }
        N2 n2 = (N2) obj;
        return this.a == n2.a && C8255OooO0o0.OooO0o(this.f4389b, n2.f4389b);
    }

    public final int hashCode() {
        int hashCode = Byte.hashCode(this.a) * 31;
        String str = this.f4389b;
        return hashCode + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ConfigError(errorCode=");
        sb.append(this.a);
        sb.append(", errorMessage=");
        return OooOOO0.OooO0OO(sb, this.f4389b, ')');
    }
}
