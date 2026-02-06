package com.inmobi.media;

import oOOO0O0O.o000ooo0.OooOOO0;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: com.inmobi.media.p6  reason: case insensitive filesystem */
public final class C5961p6 {
    public final boolean a;

    /* renamed from: b  reason: collision with root package name */
    public final String f4553b;
    public final boolean c;
    public final boolean d;

    public C5961p6(boolean z, String str, boolean z2, boolean z3) {
        C8255OooO0o0.OooOOO0(str, "landingScheme");
        this.a = z;
        this.f4553b = str;
        this.c = z2;
        this.d = z3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C5961p6)) {
            return false;
        }
        C5961p6 p6Var = (C5961p6) obj;
        return this.a == p6Var.a && C8255OooO0o0.OooO0o(this.f4553b, p6Var.f4553b) && this.c == p6Var.c && this.d == p6Var.d;
    }

    public final int hashCode() {
        boolean z = this.a;
        boolean z2 = true;
        if (z) {
            z = true;
        }
        int HISPj7KHQ7 = OooOOO0.HISPj7KHQ7((z ? 1 : 0) * true, 31, this.f4553b);
        boolean z3 = this.c;
        if (z3) {
            z3 = true;
        }
        int i = (HISPj7KHQ7 + (z3 ? 1 : 0)) * 31;
        boolean z4 = this.d;
        if (!z4) {
            z2 = z4;
        }
        return i + (z2 ? 1 : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("LandingPageState(isInAppBrowser=");
        sb.append(this.a);
        sb.append(", landingScheme=");
        sb.append(this.f4553b);
        sb.append(", isCCTEnabled=");
        sb.append(this.c);
        sb.append(", isPartialTabsEnabled=");
        return C2371HISPj7KHQ7.OooO0oo(sb, this.d, ')');
    }
}
