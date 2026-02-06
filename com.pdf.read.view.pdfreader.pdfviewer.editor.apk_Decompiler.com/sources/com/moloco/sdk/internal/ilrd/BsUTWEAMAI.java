package com.moloco.sdk.internal.ilrd;

import oOOO0O0O.OoooOoo.C0810OooO0o;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oo0o0.C8599DxDJysLV5r;
import oOOO0O0O.oO0ooO00.C8691OoooOoO;
import org.jetbrains.annotations.NotNull;

@C8599DxDJysLV5r
public final class BsUTWEAMAI {
    @NotNull
    public static final a$c$b Companion = new Object();
    public final long DxDJysLV5r;
    public final String HISPj7KHQ7;
    public final eyd3OXAZgV Wja3o2vx62;
    public final boolean eyd3OXAZgV;

    public BsUTWEAMAI(int i, String str, eyd3OXAZgV eyd3oxazgv, boolean z, long j) {
        if (15 == (i & 15)) {
            this.HISPj7KHQ7 = str;
            this.Wja3o2vx62 = eyd3oxazgv;
            this.eyd3OXAZgV = z;
            this.DxDJysLV5r = j;
            return;
        }
        C8691OoooOoO.BsUTWEAMAI(i, 15, DxDJysLV5r.Wja3o2vx62);
        throw null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof BsUTWEAMAI)) {
            return false;
        }
        BsUTWEAMAI bsUTWEAMAI = (BsUTWEAMAI) obj;
        return C8255OooO0o0.OooO0o(this.HISPj7KHQ7, bsUTWEAMAI.HISPj7KHQ7) && C8255OooO0o0.OooO0o(this.Wja3o2vx62, bsUTWEAMAI.Wja3o2vx62) && this.eyd3OXAZgV == bsUTWEAMAI.eyd3OXAZgV && this.DxDJysLV5r == bsUTWEAMAI.DxDJysLV5r;
    }

    public final int hashCode() {
        int hashCode = (this.Wja3o2vx62.hashCode() + (this.HISPj7KHQ7.hashCode() * 31)) * 31;
        boolean z = this.eyd3OXAZgV;
        if (z) {
            z = true;
        }
        return Long.hashCode(this.DxDJysLV5r) + ((hashCode + (z ? 1 : 0)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("SessionData(sessionId=");
        sb.append(this.HISPj7KHQ7);
        sb.append(", impressionCounts=");
        sb.append(this.Wja3o2vx62);
        sb.append(", isExpired=");
        sb.append(this.eyd3OXAZgV);
        sb.append(", sessionStartTs=");
        return C0810OooO0o.OooO(sb, this.DxDJysLV5r, ')');
    }

    public BsUTWEAMAI(String str, eyd3OXAZgV eyd3oxazgv, boolean z, long j) {
        C8255OooO0o0.OooOOO0(str, "sessionId");
        this.HISPj7KHQ7 = str;
        this.Wja3o2vx62 = eyd3oxazgv;
        this.eyd3OXAZgV = z;
        this.DxDJysLV5r = j;
    }
}
