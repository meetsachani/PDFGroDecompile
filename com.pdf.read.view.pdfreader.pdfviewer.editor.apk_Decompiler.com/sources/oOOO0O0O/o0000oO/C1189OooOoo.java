package oOOO0O0O.o0000OO;

import oOOO0O0O.o00O00O.HISPj7KHQ7;

/* renamed from: oOOO0O0O.o0000OO.OooOoo  reason: case insensitive filesystem */
public abstract class C1189OooOoo {
    public static final /* synthetic */ int HISPj7KHQ7 = 0;
    private static final long Unspecified = HISPj7KHQ7.cWbN6pumKk(Float.NaN, Float.NaN);

    public static final float HISPj7KHQ7(long j) {
        if (j != Unspecified) {
            return Float.intBitsToFloat((int) (j >> 32));
        }
        throw new IllegalStateException("ScaleFactor is unspecified".toString());
    }

    public static final float Wja3o2vx62(long j) {
        if (j != Unspecified) {
            return Float.intBitsToFloat((int) (j & 4294967295L));
        }
        throw new IllegalStateException("ScaleFactor is unspecified".toString());
    }
}
