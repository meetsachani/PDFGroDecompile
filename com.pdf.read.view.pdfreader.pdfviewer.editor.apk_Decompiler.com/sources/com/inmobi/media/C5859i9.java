package com.inmobi.media;

import com.ironsource.mediationsdk.utils.IronSourceConstants;
import oOOO0O0O.o000ooo0.OooOOO0;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: com.inmobi.media.i9  reason: case insensitive filesystem */
public final class C5859i9 {
    public final C5764c4 a;

    /* renamed from: b  reason: collision with root package name */
    public final String f4512b;

    public C5859i9(C5764c4 c4Var, String str) {
        C8255OooO0o0.OooOOO0(c4Var, IronSourceConstants.EVENTS_ERROR_CODE);
        this.a = c4Var;
        this.f4512b = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C5859i9)) {
            return false;
        }
        C5859i9 i9Var = (C5859i9) obj;
        return this.a == i9Var.a && C8255OooO0o0.OooO0o(this.f4512b, i9Var.f4512b);
    }

    public final int hashCode() {
        int hashCode = this.a.hashCode() * 31;
        String str = this.f4512b;
        return hashCode + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("NetworkError(errorCode=");
        sb.append(this.a);
        sb.append(", errorMessage=");
        return OooOOO0.OooO0OO(sb, this.f4512b, ')');
    }
}
