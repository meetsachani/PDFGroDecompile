package oOOO0O0O.o0Oo0;

import com.google.android.exoplayer2.source.ClippingMediaSource$IllegalClippingException;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import oOOO0O0O.o0OOo0O.C4203o00000o0;
import oOOO0O0O.o0OOo0O.C4204o00000oO;
import oOOO0O0O.o0OOo0O.o0000Ooo;
import oOOO0O0O.o0Oo0Oo.C4650Oooo0o0;
import oOOO0O0O.o0ooO0O0.C4869Wja3o2vx62;

public final class BsUTWEAMAI extends C4508OooO0oO {
    private final long durationUs;
    private final long endUs;
    private final boolean isDynamic;
    private final long startUs;

    public BsUTWEAMAI(C4204o00000oO o00000oo, long j, long j2) {
        super(o00000oo);
        boolean z = false;
        if (o00000oo.OyIbF7L6XB() == 1) {
            o0000Ooo OooO0o0 = o00000oo.OooO0o0(0, new o0000Ooo(), 0);
            long max = Math.max(0, j);
            if (OooO0o0.o0000oO0 || max == 0 || OooO0o0.o0000o0) {
                long max2 = j2 == Long.MIN_VALUE ? OooO0o0.o0000oOo : Math.max(0, j2);
                long j3 = OooO0o0.o0000oOo;
                if (j3 != C.TIME_UNSET) {
                    max2 = max2 > j3 ? j3 : max2;
                    if (max > max2) {
                        throw new ClippingMediaSource$IllegalClippingException(2);
                    }
                }
                this.startUs = max;
                this.endUs = max2;
                int i = (max2 > C.TIME_UNSET ? 1 : (max2 == C.TIME_UNSET ? 0 : -1));
                this.durationUs = i == 0 ? -9223372036854775807L : max2 - max;
                if (OooO0o0.o0000o0O && (i == 0 || (j3 != C.TIME_UNSET && max2 == j3))) {
                    z = true;
                }
                this.isDynamic = z;
                return;
            }
            throw new ClippingMediaSource$IllegalClippingException(1);
        }
        throw new ClippingMediaSource$IllegalClippingException(0);
    }

    public final o0000Ooo OooO0o0(int i, o0000Ooo o0000ooo, long j) {
        this.o0000OO.OooO0o0(0, o0000ooo, 0);
        long j2 = o0000ooo.o000;
        long j3 = this.startUs;
        o0000ooo.o000 = j2 + j3;
        o0000ooo.o0000oOo = this.durationUs;
        o0000ooo.o0000o0O = this.isDynamic;
        long j4 = o0000ooo.o0000oOO;
        if (j4 != C.TIME_UNSET) {
            long max = Math.max(j4, j3);
            o0000ooo.o0000oOO = max;
            long j5 = this.endUs;
            if (j5 != C.TIME_UNSET) {
                max = Math.min(max, j5);
            }
            o0000ooo.o0000oOO = max - this.startUs;
        }
        long OooOoOO = C4650Oooo0o0.OooOoOO(this.startUs);
        long j6 = o0000ooo.o0000Oo0;
        if (j6 != C.TIME_UNSET) {
            o0000ooo.o0000Oo0 = j6 + OooOoOO;
        }
        long j7 = o0000ooo.o0000Oo;
        if (j7 != C.TIME_UNSET) {
            o0000ooo.o0000Oo = j7 + OooOoOO;
        }
        return o0000ooo;
    }

    public final C4203o00000o0 cWbN6pumKk(int i, C4203o00000o0 o00000o0, boolean z) {
        this.o0000OO.cWbN6pumKk(0, o00000o0, z);
        long j = o00000o0.o0000Oo0 - this.startUs;
        long j2 = this.durationUs;
        o00000o0.OooO0oO(o00000o0.o0000OO0, o00000o0.o0000OO, 0, j2 == C.TIME_UNSET ? -9223372036854775807L : j2 - j, j, C4869Wja3o2vx62.o0000Oo, false);
        return o00000o0;
    }
}
