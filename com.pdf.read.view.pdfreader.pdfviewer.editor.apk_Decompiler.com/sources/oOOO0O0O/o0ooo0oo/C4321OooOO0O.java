package oOOO0O0O.o0OOo0oO;

import java.util.Arrays;
import oOOO0O0O.o0Oo0Oo.C4643OooOoo0;

/* renamed from: oOOO0O0O.o0OOo0oO.OooOO0O  reason: case insensitive filesystem */
public abstract class C4321OooOO0O {
    private static final int SEEK_POINT_SIZE = 18;
    private static final int STREAM_MARKER = 1716281667;
    private static final int SYNC_CODE = 16382;

    public static C4324OooOOO0 HISPj7KHQ7(C4643OooOoo0 oooOoo0) {
        oooOoo0.OooOoo0(1);
        int OooOOoo = oooOoo0.OooOOoo();
        long BsUTWEAMAI = ((long) oooOoo0.BsUTWEAMAI()) + ((long) OooOOoo);
        int i = OooOOoo / 18;
        long[] jArr = new long[i];
        long[] jArr2 = new long[i];
        int i2 = 0;
        while (true) {
            if (i2 >= i) {
                break;
            }
            long OooOO0 = oooOoo0.OooOO0();
            if (OooOO0 == -1) {
                jArr = Arrays.copyOf(jArr, i2);
                jArr2 = Arrays.copyOf(jArr2, i2);
                break;
            }
            jArr[i2] = OooOO0;
            jArr2[i2] = oooOoo0.OooOO0();
            oooOoo0.OooOoo0(2);
            i2++;
        }
        oooOoo0.OooOoo0((int) (BsUTWEAMAI - ((long) oooOoo0.BsUTWEAMAI())));
        return new C4324OooOOO0(jArr, jArr2);
    }
}
