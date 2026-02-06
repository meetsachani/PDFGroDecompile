package oOOO0O0O.o00O0OOO;

import com.google.common.collect.ImmutableList;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import java.util.ArrayList;
import oOOO0O0O.o00OO0o.C2274eyd3OXAZgV;
import oOOO0O0O.oOOoOoOO.C9591OooOO0o;

public final class DxDJysLV5r implements HISPj7KHQ7 {
    private final ArrayList<C2274eyd3OXAZgV> cuesWithTimingList = new ArrayList<>();

    public final void BsUTWEAMAI(long j) {
        int R7N8DF4OVS = R7N8DF4OVS(j);
        if (R7N8DF4OVS > 0) {
            this.cuesWithTimingList.subList(0, R7N8DF4OVS).clear();
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:14:0x002d  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean DxDJysLV5r(oOOO0O0O.o00OO0o.C2274eyd3OXAZgV r10, long r11) {
        /*
            r9 = this;
            long r0 = r10.Wja3o2vx62
            r2 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            int r4 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            r5 = 0
            r6 = 1
            if (r4 == 0) goto L_0x000f
            r4 = r6
            goto L_0x0010
        L_0x000f:
            r4 = r5
        L_0x0010:
            oOOO0O0O.oO0oOO0O.C8253OooO0Oo.OooO0oo(r4)
            int r4 = (r0 > r11 ? 1 : (r0 == r11 ? 0 : -1))
            if (r4 > 0) goto L_0x0023
            long r7 = r10.DxDJysLV5r
            int r2 = (r7 > r2 ? 1 : (r7 == r2 ? 0 : -1))
            if (r2 == 0) goto L_0x0021
            int r2 = (r11 > r7 ? 1 : (r11 == r7 ? 0 : -1))
            if (r2 >= 0) goto L_0x0023
        L_0x0021:
            r2 = r6
            goto L_0x0024
        L_0x0023:
            r2 = r5
        L_0x0024:
            java.util.ArrayList<oOOO0O0O.o00OO0o.eyd3OXAZgV> r3 = r9.cuesWithTimingList
            int r3 = r3.size()
            int r3 = r3 - r6
        L_0x002b:
            if (r3 < 0) goto L_0x0054
            java.util.ArrayList<oOOO0O0O.o00OO0o.eyd3OXAZgV> r4 = r9.cuesWithTimingList
            java.lang.Object r4 = r4.get(r3)
            oOOO0O0O.o00OO0o.eyd3OXAZgV r4 = (oOOO0O0O.o00OO0o.C2274eyd3OXAZgV) r4
            long r7 = r4.Wja3o2vx62
            int r4 = (r0 > r7 ? 1 : (r0 == r7 ? 0 : -1))
            if (r4 < 0) goto L_0x0042
            java.util.ArrayList<oOOO0O0O.o00OO0o.eyd3OXAZgV> r11 = r9.cuesWithTimingList
            int r3 = r3 + r6
            r11.add(r3, r10)
            return r2
        L_0x0042:
            java.util.ArrayList<oOOO0O0O.o00OO0o.eyd3OXAZgV> r4 = r9.cuesWithTimingList
            java.lang.Object r4 = r4.get(r3)
            oOOO0O0O.o00OO0o.eyd3OXAZgV r4 = (oOOO0O0O.o00OO0o.C2274eyd3OXAZgV) r4
            long r7 = r4.Wja3o2vx62
            int r4 = (r7 > r11 ? 1 : (r7 == r11 ? 0 : -1))
            if (r4 > 0) goto L_0x0051
            r2 = r5
        L_0x0051:
            int r3 = r3 + -1
            goto L_0x002b
        L_0x0054:
            java.util.ArrayList<oOOO0O0O.o00OO0o.eyd3OXAZgV> r11 = r9.cuesWithTimingList
            r11.add(r5, r10)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o00O0OOO.DxDJysLV5r.DxDJysLV5r(oOOO0O0O.o00OO0o.eyd3OXAZgV, long):boolean");
    }

    public final ImmutableList HISPj7KHQ7(long j) {
        int R7N8DF4OVS = R7N8DF4OVS(j);
        if (R7N8DF4OVS == 0) {
            return ImmutableList.of();
        }
        C2274eyd3OXAZgV eyd3oxazgv = this.cuesWithTimingList.get(R7N8DF4OVS - 1);
        long j2 = eyd3oxazgv.DxDJysLV5r;
        return (j2 == C.TIME_UNSET || j < j2) ? eyd3oxazgv.HISPj7KHQ7 : ImmutableList.of();
    }

    public final int R7N8DF4OVS(long j) {
        for (int i = 0; i < this.cuesWithTimingList.size(); i++) {
            if (j < this.cuesWithTimingList.get(i).Wja3o2vx62) {
                return i;
            }
        }
        return this.cuesWithTimingList.size();
    }

    public final long Wja3o2vx62(long j) {
        if (this.cuesWithTimingList.isEmpty() || j < this.cuesWithTimingList.get(0).Wja3o2vx62) {
            return C.TIME_UNSET;
        }
        for (int i = 1; i < this.cuesWithTimingList.size(); i++) {
            long j2 = this.cuesWithTimingList.get(i).Wja3o2vx62;
            int i2 = (j > j2 ? 1 : (j == j2 ? 0 : -1));
            if (i2 == 0) {
                return j2;
            }
            if (i2 < 0) {
                C2274eyd3OXAZgV eyd3oxazgv = this.cuesWithTimingList.get(i - 1);
                long j3 = eyd3oxazgv.DxDJysLV5r;
                return (j3 == C.TIME_UNSET || j3 > j) ? eyd3oxazgv.Wja3o2vx62 : j3;
            }
        }
        C2274eyd3OXAZgV eyd3oxazgv2 = (C2274eyd3OXAZgV) C9591OooOO0o.OooOOOo(this.cuesWithTimingList);
        long j4 = eyd3oxazgv2.DxDJysLV5r;
        return (j4 == C.TIME_UNSET || j < j4) ? eyd3oxazgv2.Wja3o2vx62 : j4;
    }

    public final void clear() {
        this.cuesWithTimingList.clear();
    }

    public final long eyd3OXAZgV(long j) {
        if (this.cuesWithTimingList.isEmpty()) {
            return Long.MIN_VALUE;
        }
        if (j < this.cuesWithTimingList.get(0).Wja3o2vx62) {
            return this.cuesWithTimingList.get(0).Wja3o2vx62;
        }
        for (int i = 1; i < this.cuesWithTimingList.size(); i++) {
            C2274eyd3OXAZgV eyd3oxazgv = this.cuesWithTimingList.get(i);
            if (j < eyd3oxazgv.Wja3o2vx62) {
                long j2 = this.cuesWithTimingList.get(i - 1).DxDJysLV5r;
                int i2 = (j2 > C.TIME_UNSET ? 1 : (j2 == C.TIME_UNSET ? 0 : -1));
                long j3 = eyd3oxazgv.Wja3o2vx62;
                return (i2 == 0 || j2 <= j || j2 >= j3) ? j3 : j2;
            }
        }
        long j4 = ((C2274eyd3OXAZgV) C9591OooOO0o.OooOOOo(this.cuesWithTimingList)).DxDJysLV5r;
        if (j4 == C.TIME_UNSET || j >= j4) {
            return Long.MIN_VALUE;
        }
        return j4;
    }
}
