package com.moloco.sdk.internal.services.bidtoken.providers;

import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

public final class OooO {
    public final Boolean HISPj7KHQ7;
    public final Long Wja3o2vx62;
    public final Long eyd3OXAZgV;

    public OooO(Long l, Long l2, Boolean bool) {
        this.HISPj7KHQ7 = bool;
        this.Wja3o2vx62 = l;
        this.eyd3OXAZgV = l2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof OooO)) {
            return false;
        }
        OooO oooO = (OooO) obj;
        return C8255OooO0o0.OooO0o(this.HISPj7KHQ7, oooO.HISPj7KHQ7) && C8255OooO0o0.OooO0o(this.Wja3o2vx62, oooO.Wja3o2vx62) && C8255OooO0o0.OooO0o(this.eyd3OXAZgV, oooO.eyd3OXAZgV);
    }

    public final int hashCode() {
        int i = 0;
        Boolean bool = this.HISPj7KHQ7;
        int hashCode = (bool == null ? 0 : bool.hashCode()) * 31;
        Long l = this.Wja3o2vx62;
        int hashCode2 = (hashCode + (l == null ? 0 : l.hashCode())) * 31;
        Long l2 = this.eyd3OXAZgV;
        if (l2 != null) {
            i = l2.hashCode();
        }
        return hashCode2 + i;
    }

    public final String toString() {
        return "MemoryInfoSignal(lowMemory=" + this.HISPj7KHQ7 + ", threshold=" + this.Wja3o2vx62 + ", totalMem=" + this.eyd3OXAZgV + ')';
    }
}
