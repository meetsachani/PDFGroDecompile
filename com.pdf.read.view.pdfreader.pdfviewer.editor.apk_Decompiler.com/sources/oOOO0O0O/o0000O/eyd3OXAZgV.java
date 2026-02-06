package oOOO0O0O.o0000O;

import oOOO0O0O.OoooOoo.C0810OooO0o;

public final class eyd3OXAZgV {
    private final long point;
    private final long time;

    public eyd3OXAZgV(long j, long j2) {
        this.point = j;
        this.time = j2;
    }

    public final long HISPj7KHQ7() {
        return this.point;
    }

    public final long Wja3o2vx62() {
        return this.time;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof eyd3OXAZgV)) {
            return false;
        }
        eyd3OXAZgV eyd3oxazgv = (eyd3OXAZgV) obj;
        return oOOO0O0O.o00000OO.eyd3OXAZgV.DxDJysLV5r(this.point, eyd3oxazgv.point) && this.time == eyd3oxazgv.time;
    }

    public final int hashCode() {
        long j = this.point;
        int i = oOOO0O0O.o00000OO.eyd3OXAZgV.HISPj7KHQ7;
        return Long.hashCode(this.time) + (Long.hashCode(j) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("PointAtTime(point=");
        sb.append(oOOO0O0O.o00000OO.eyd3OXAZgV.OooO0O0(this.point));
        sb.append(", time=");
        return C0810OooO0o.OooO(sb, this.time, ')');
    }
}
