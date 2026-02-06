package com.moloco.sdk.acm.db;

import java.util.List;
import oOOO0O0O.OoooOoo.C0810OooO0o;
import oOOO0O0O.o000ooo0.OooOOO0;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

public final class b {
    public final Long BsUTWEAMAI;
    public final c DxDJysLV5r;
    public final long HISPj7KHQ7;
    public final List R7N8DF4OVS;
    public final String Wja3o2vx62;
    public final long eyd3OXAZgV;

    public b(long j, String str, long j2, c cVar, Long l, List list) {
        C8255OooO0o0.OooOOO0(str, "name");
        C8255OooO0o0.OooOOO0(cVar, "eventType");
        C8255OooO0o0.OooOOO0(list, "tags");
        this.HISPj7KHQ7 = j;
        this.Wja3o2vx62 = str;
        this.eyd3OXAZgV = j2;
        this.DxDJysLV5r = cVar;
        this.BsUTWEAMAI = l;
        this.R7N8DF4OVS = list;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return this.HISPj7KHQ7 == bVar.HISPj7KHQ7 && C8255OooO0o0.OooO0o(this.Wja3o2vx62, bVar.Wja3o2vx62) && this.eyd3OXAZgV == bVar.eyd3OXAZgV && this.DxDJysLV5r == bVar.DxDJysLV5r && C8255OooO0o0.OooO0o(this.BsUTWEAMAI, bVar.BsUTWEAMAI) && C8255OooO0o0.OooO0o(this.R7N8DF4OVS, bVar.R7N8DF4OVS);
    }

    public final int hashCode() {
        int hashCode = (this.DxDJysLV5r.hashCode() + C0810OooO0o.DxDJysLV5r(OooOOO0.HISPj7KHQ7(Long.hashCode(this.HISPj7KHQ7) * 31, 31, this.Wja3o2vx62), 31, this.eyd3OXAZgV)) * 31;
        Long l = this.BsUTWEAMAI;
        return this.R7N8DF4OVS.hashCode() + ((hashCode + (l == null ? 0 : l.hashCode())) * 31);
    }

    public final String toString() {
        return "EventEntity(id=" + this.HISPj7KHQ7 + ", name=" + this.Wja3o2vx62 + ", timestamp=" + this.eyd3OXAZgV + ", eventType=" + this.DxDJysLV5r + ", data=" + this.BsUTWEAMAI + ", tags=" + this.R7N8DF4OVS + ')';
    }
}
