package oOOO0O0O.o00O0OoO;

import java.util.Arrays;
import oOOO0O0O.o00O00O.C1913OooOOOo;

/* renamed from: oOOO0O0O.o00O0OoO.OooOo0  reason: case insensitive filesystem */
public abstract class C2189OooOo0 {
    private static final int SEEK_POINT_SIZE = 18;
    private static final int STREAM_MARKER = 1716281667;
    private static final int SYNC_CODE = 16382;

    public static C2191OooOo0o HISPj7KHQ7(C1913OooOOOo oooOOOo) {
        oooOOOo.OooOooo(1);
        int OooOo0 = oooOOOo.OooOo0();
        long BsUTWEAMAI = ((long) oooOOOo.BsUTWEAMAI()) + ((long) OooOo0);
        int i = OooOo0 / 18;
        long[] jArr = new long[i];
        long[] jArr2 = new long[i];
        int i2 = 0;
        while (true) {
            if (i2 >= i) {
                break;
            }
            long OooOO0o = oooOOOo.OooOO0o();
            if (OooOO0o == -1) {
                jArr = Arrays.copyOf(jArr, i2);
                jArr2 = Arrays.copyOf(jArr2, i2);
                break;
            }
            jArr[i2] = OooOO0o;
            jArr2[i2] = oooOOOo.OooOO0o();
            oooOOOo.OooOooo(2);
            i2++;
        }
        oooOOOo.OooOooo((int) (BsUTWEAMAI - ((long) oooOOOo.BsUTWEAMAI())));
        return new C2191OooOo0o(jArr, jArr2);
    }
}
