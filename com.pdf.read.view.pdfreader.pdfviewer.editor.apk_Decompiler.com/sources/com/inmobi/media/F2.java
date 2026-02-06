package com.inmobi.media;

import oOOO0O0O.o000ooo0.OooOOO0;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

public final class F2 {
    public final String a;

    /* renamed from: b  reason: collision with root package name */
    public final String f4350b;

    public F2(String str, String str2) {
        C8255OooO0o0.OooOOO0(str, "url");
        C8255OooO0o0.OooOOO0(str2, "accountId");
        this.a = str;
        this.f4350b = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof F2)) {
            return false;
        }
        F2 f2 = (F2) obj;
        return C8255OooO0o0.OooO0o(this.a, f2.a) && C8255OooO0o0.OooO0o(this.f4350b, f2.f4350b);
    }

    public final int hashCode() {
        return this.f4350b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ConfigIdentifier(url=");
        sb.append(this.a);
        sb.append(", accountId=");
        return OooOOO0.OooO0OO(sb, this.f4350b, ')');
    }
}
