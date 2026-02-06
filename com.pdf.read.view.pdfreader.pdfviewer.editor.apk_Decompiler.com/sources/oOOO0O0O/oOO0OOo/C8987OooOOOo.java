package oOOO0O0O.oOO0OOo;

import com.vungle.ads.internal.protos.Sdk$SDKError;
import java.math.BigInteger;
import oOOO0O0O.o00O000.Oooo000;

/* renamed from: oOOO0O0O.oOO0OOo.OooOOOo  reason: case insensitive filesystem */
public abstract class C8987OooOOOo {
    private static final int[] DEFAULT_WINDOW_SIZE_CUTOFFS = {13, 41, Sdk$SDKError.Reason.TPAT_ERROR_VALUE, 337, 897, 2305};
    private static final byte[] EMPTY_BYTES = new byte[0];
    private static final int[] EMPTY_INTS = new int[0];
    private static final OooO[] EMPTY_POINTS = new OooO[0];
    private static final int MAX_WIDTH = 16;

    public static void HISPj7KHQ7(OooO oooO) {
        SJowARcXwM sJowARcXwM = oooO.HISPj7KHQ7;
        if (sJowARcXwM != null) {
            BigInteger bigInteger = sJowARcXwM.DxDJysLV5r;
            int OyIbF7L6XB = bigInteger == null ? sJowARcXwM.OyIbF7L6XB() + 1 : bigInteger.bitLength();
            int[] iArr = DEFAULT_WINDOW_SIZE_CUTOFFS;
            int i = 0;
            while (i < iArr.length && OyIbF7L6XB >= iArr[i]) {
                i++;
            }
            sJowARcXwM.OooO0Oo(oooO, "bc_wnaf", new Oooo000(Math.min(16, Math.max(2, Math.min(16, i + 2)) + 3)));
        }
    }
}
