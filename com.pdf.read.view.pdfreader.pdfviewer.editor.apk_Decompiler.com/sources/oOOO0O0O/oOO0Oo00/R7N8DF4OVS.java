package oOOO0O0O.oOO0Oo00;

import oOOO0O0O.oOO0OoO0.DxDJysLV5r;
import oOOO0O0O.oOO0OoO0.SJowARcXwM;

public abstract class R7N8DF4OVS {
    public static final int[] HISPj7KHQ7 = {Integer.MAX_VALUE, -1, -1, -1, -1};
    private static final long M = 4294967295L;
    private static final int P4 = -1;
    private static final int[] PExt = {1, 1073741825, 0, 0, 0, -2, -2, -1, -1, -1};
    private static final int PExt9 = -1;
    private static final int[] PExtInv = {-1, -1073741826, -1, -1, -1, 1, 1};
    private static final int PInv = -2147483647;

    /* JADX WARNING: Code restructure failed: missing block: B:5:0x0033, code lost:
        if (r10 == 0) goto L_0x0035;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static void BsUTWEAMAI(int r10, int[] r11) {
        /*
            r0 = 5
            r1 = -2147483647(0xffffffff80000001, float:-1.4E-45)
            if (r10 == 0) goto L_0x0035
            long r2 = (long) r1
            r4 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r2 = r2 & r4
            long r6 = (long) r10
            long r6 = r6 & r4
            long r6 = r6 * r2
            r10 = 0
            r2 = r11[r10]
            long r2 = (long) r2
            long r2 = r2 & r4
            long r6 = r6 + r2
            int r2 = (int) r6
            r11[r10] = r2
            r2 = 32
            long r6 = r6 >>> r2
            r3 = 1
            r8 = r11[r3]
            long r8 = (long) r8
            long r4 = r4 & r8
            long r6 = r6 + r4
            int r4 = (int) r6
            r11[r3] = r4
            long r2 = r6 >>> r2
            r4 = 0
            int r2 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r2 != 0) goto L_0x002e
            goto L_0x0033
        L_0x002e:
            r10 = 2
            int r10 = oOOO0O0O.oOO0OoO0.SJowARcXwM.OooO(r0, r10, r11)
        L_0x0033:
            if (r10 != 0) goto L_0x0043
        L_0x0035:
            r10 = 4
            r10 = r11[r10]
            r2 = -1
            if (r10 != r2) goto L_0x0046
            int[] r10 = HISPj7KHQ7
            boolean r10 = oOOO0O0O.oOO0OoO0.DxDJysLV5r.cWbN6pumKk(r11, r10)
            if (r10 == 0) goto L_0x0046
        L_0x0043:
            oOOO0O0O.oOO0OoO0.SJowARcXwM.cWbN6pumKk(r0, r1, r11)
        L_0x0046:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.oOO0Oo00.R7N8DF4OVS.BsUTWEAMAI(int, int[]):void");
    }

    public static void DxDJysLV5r(int[] iArr, int[] iArr2) {
        int[] iArr3 = iArr2;
        long j = ((long) iArr[5]) & M;
        long j2 = ((long) iArr[6]) & M;
        long j3 = ((long) iArr[7]) & M;
        long j4 = ((long) iArr[8]) & M;
        long j5 = ((long) iArr[9]) & M;
        long j6 = (((long) iArr[0]) & M) + j + (j << 31);
        iArr3[0] = (int) j6;
        long j7 = (((long) iArr[1]) & M) + j2 + (j2 << 31) + (j6 >>> 32);
        iArr3[1] = (int) j7;
        long j8 = (((long) iArr[2]) & M) + j3 + (j3 << 31) + (j7 >>> 32);
        iArr3[2] = (int) j8;
        long j9 = (((long) iArr[3]) & M) + j4 + (j4 << 31) + (j8 >>> 32);
        iArr3[3] = (int) j9;
        long j10 = (M & ((long) iArr[4])) + j5 + (j5 << 31) + (j9 >>> 32);
        iArr3[4] = (int) j10;
        BsUTWEAMAI((int) (j10 >>> 32), iArr3);
    }

    public static int HISPj7KHQ7(int[] iArr) {
        int i = 0;
        for (int i2 = 0; i2 < 5; i2++) {
            i |= iArr[i2];
        }
        return (((i >>> 1) | (i & 1)) - 1) >> 31;
    }

    public static void R7N8DF4OVS(int[] iArr, int[] iArr2) {
        int[] iArr3 = new int[10];
        DxDJysLV5r.OooO0OO(iArr, iArr3);
        DxDJysLV5r(iArr3, iArr2);
    }

    public static void SJowARcXwM(int[] iArr, int[] iArr2, int[] iArr3) {
        if (DxDJysLV5r.OooO0Oo(iArr, iArr2, iArr3) != 0) {
            long j = (((long) iArr3[0]) & M) - (M & ((long) PInv));
            iArr3[0] = (int) j;
            if ((j >> 32) != 0) {
                SJowARcXwM.OyIbF7L6XB(5, 1, iArr3);
            }
        }
    }

    public static void Wja3o2vx62(int[] iArr, int[] iArr2, int[] iArr3) {
        int[] iArr4 = new int[10];
        DxDJysLV5r.OooO00o(iArr, iArr2, iArr4);
        DxDJysLV5r(iArr4, iArr3);
    }

    public static void cWbN6pumKk(int[] iArr, int[] iArr2, int i) {
        int[] iArr3 = new int[10];
        DxDJysLV5r.OooO0OO(iArr, iArr3);
        while (true) {
            DxDJysLV5r(iArr3, iArr2);
            i--;
            if (i > 0) {
                DxDJysLV5r.OooO0OO(iArr2, iArr3);
            } else {
                return;
            }
        }
    }

    public static void eyd3OXAZgV(int[] iArr, int[] iArr2, int[] iArr3) {
        if (DxDJysLV5r.OooO0O0(iArr, iArr2, iArr3) != 0 || (iArr3[9] == -1 && SJowARcXwM.OooO0o0(iArr3, PExt, 10))) {
            int[] iArr4 = PExtInv;
            if (SJowARcXwM.BsUTWEAMAI(iArr4, iArr3, iArr4.length) != 0) {
                SJowARcXwM.OooO0oo(10, iArr4.length, iArr3);
            }
        }
    }
}
