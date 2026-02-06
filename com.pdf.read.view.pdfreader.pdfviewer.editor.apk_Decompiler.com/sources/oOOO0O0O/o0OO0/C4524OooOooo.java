package oOOO0O0O.o0Oo0;

import com.mbridge.msdk.playercommon.exoplayer2.C;
import java.util.Map;
import oOOO0O0O.o0OOo0O.C4203o00000o0;
import oOOO0O0O.o0OOo0O.C4204o00000oO;
import oOOO0O0O.o0OOo0O.o0000Ooo;

/* renamed from: oOOO0O0O.o0Oo0.OooOooo  reason: case insensitive filesystem */
public final class C4524OooOooo extends C4508OooO0oO {
    private final long[] periodDurationsUs;
    private final long[] windowDurationsUs;

    public C4524OooOooo(C4204o00000oO o00000oo, Map map) {
        super(o00000oo);
        int OooO0oO = o00000oo.OooO0oO();
        this.windowDurationsUs = new long[o00000oo.OooO0oO()];
        o0000Ooo o0000ooo = new o0000Ooo();
        for (int i = 0; i < OooO0oO; i++) {
            this.windowDurationsUs[i] = o00000oo.OooO0o0(i, o0000ooo, 0).o0000oOo;
        }
        int OyIbF7L6XB = o00000oo.OyIbF7L6XB();
        this.periodDurationsUs = new long[OyIbF7L6XB];
        C4203o00000o0 o00000o0 = new C4203o00000o0();
        for (int i2 = 0; i2 < OyIbF7L6XB; i2++) {
            o00000oo.cWbN6pumKk(i2, o00000o0, true);
            Long l = (Long) map.get(o00000o0.o0000OO);
            l.getClass();
            long longValue = l.longValue();
            long[] jArr = this.periodDurationsUs;
            longValue = longValue == Long.MIN_VALUE ? o00000o0.o0000OOo : longValue;
            jArr[i2] = longValue;
            long j = o00000o0.o0000OOo;
            if (j != C.TIME_UNSET) {
                long[] jArr2 = this.windowDurationsUs;
                int i3 = o00000o0.o0000OOO;
                jArr2[i3] = jArr2[i3] - (j - longValue);
            }
        }
    }

    public final o0000Ooo OooO0o0(int i, o0000Ooo o0000ooo, long j) {
        long j2;
        super.OooO0o0(i, o0000ooo, j);
        long j3 = this.windowDurationsUs[i];
        o0000ooo.o0000oOo = j3;
        if (j3 != C.TIME_UNSET) {
            long j4 = o0000ooo.o0000oOO;
            if (j4 != C.TIME_UNSET) {
                j2 = Math.min(j4, j3);
                o0000ooo.o0000oOO = j2;
                return o0000ooo;
            }
        }
        j2 = o0000ooo.o0000oOO;
        o0000ooo.o0000oOO = j2;
        return o0000ooo;
    }

    public final C4203o00000o0 cWbN6pumKk(int i, C4203o00000o0 o00000o0, boolean z) {
        super.cWbN6pumKk(i, o00000o0, z);
        o00000o0.o0000OOo = this.periodDurationsUs[i];
        return o00000o0;
    }
}
