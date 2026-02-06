package oOOO0O0O.o00O0OO0;

import com.mbridge.msdk.playercommon.exoplayer2.C;
import java.util.Map;
import oOOO0O0O.o00O000.C1894OoooO;
import oOOO0O0O.o00O000.C1897OoooO0O;
import oOOO0O0O.o00O000.C1898OoooOO0;

/* renamed from: oOOO0O0O.o00O0OO0.Oooo00o  reason: case insensitive filesystem */
public final class C2099Oooo00o extends C2082OooOO0o {
    private final long[] periodDurationsUs;
    private final long[] windowDurationsUs;

    public C2099Oooo00o(C1898OoooOO0 ooooOO0, Map map) {
        super(ooooOO0);
        int OooO0oO = ooooOO0.OooO0oO();
        this.windowDurationsUs = new long[ooooOO0.OooO0oO()];
        C1894OoooO ooooO = new C1894OoooO();
        for (int i = 0; i < OooO0oO; i++) {
            this.windowDurationsUs[i] = ooooOO0.OooO0o0(i, ooooO, 0).OooO0Oo;
        }
        int OyIbF7L6XB = ooooOO0.OyIbF7L6XB();
        this.periodDurationsUs = new long[OyIbF7L6XB];
        C1897OoooO0O ooooO0O = new C1897OoooO0O();
        for (int i2 = 0; i2 < OyIbF7L6XB; i2++) {
            ooooOO0.cWbN6pumKk(i2, ooooO0O, true);
            Long l = (Long) map.get(ooooO0O.Wja3o2vx62);
            l.getClass();
            long longValue = l.longValue();
            long[] jArr = this.periodDurationsUs;
            longValue = longValue == Long.MIN_VALUE ? ooooO0O.DxDJysLV5r : longValue;
            jArr[i2] = longValue;
            long j = ooooO0O.DxDJysLV5r;
            if (j != C.TIME_UNSET) {
                long[] jArr2 = this.windowDurationsUs;
                int i3 = ooooO0O.eyd3OXAZgV;
                jArr2[i3] = jArr2[i3] - (j - longValue);
            }
        }
    }

    public final C1894OoooO OooO0o0(int i, C1894OoooO ooooO, long j) {
        long j2;
        super.OooO0o0(i, ooooO, j);
        long j3 = this.windowDurationsUs[i];
        ooooO.OooO0Oo = j3;
        if (j3 != C.TIME_UNSET) {
            long j4 = ooooO.OooO0OO;
            if (j4 != C.TIME_UNSET) {
                j2 = Math.min(j4, j3);
                ooooO.OooO0OO = j2;
                return ooooO;
            }
        }
        j2 = ooooO.OooO0OO;
        ooooO.OooO0OO = j2;
        return ooooO;
    }

    public final C1897OoooO0O cWbN6pumKk(int i, C1897OoooO0O ooooO0O, boolean z) {
        super.cWbN6pumKk(i, ooooO0O, z);
        ooooO0O.DxDJysLV5r = this.periodDurationsUs[i];
        return ooooO0O;
    }
}
