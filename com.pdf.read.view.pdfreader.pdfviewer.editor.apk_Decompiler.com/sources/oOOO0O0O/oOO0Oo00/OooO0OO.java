package oOOO0O0O.oOO0Oo00;

import oOOO0O0O.oOO0OoO0.BsUTWEAMAI;
import oOOO0O0O.oOO0OoO0.SJowARcXwM;

public abstract class OooO0OO {
    public static final int[] HISPj7KHQ7 = {-4553, -2, -1, -1, -1, -1};
    private static final int P5 = -1;
    private static final int[] PExt = {20729809, 9106, 1, 0, 0, 0, -9106, -3, -1, -1, -1, -1};
    private static final int PExt11 = -1;
    private static final int[] PExtInv = {-20729809, -9107, -2, -1, -1, -1, 9105, 2};
    private static final int PInv33 = 4553;

    /* JADX WARNING: Code restructure failed: missing block: B:5:0x003d, code lost:
        if (r12 == 0) goto L_0x003f;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static void BsUTWEAMAI(int r12, int[] r13) {
        /*
            r0 = 6
            r1 = 4553(0x11c9, float:6.38E-42)
            if (r12 == 0) goto L_0x003f
            long r2 = (long) r1
            r4 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r2 = r2 & r4
            long r6 = (long) r12
            long r6 = r6 & r4
            long r2 = r2 * r6
            r12 = 0
            r8 = r13[r12]
            long r8 = (long) r8
            long r8 = r8 & r4
            long r2 = r2 + r8
            int r8 = (int) r2
            r13[r12] = r8
            r8 = 32
            long r2 = r2 >>> r8
            r9 = 1
            r10 = r13[r9]
            long r10 = (long) r10
            long r10 = r10 & r4
            long r6 = r6 + r10
            long r6 = r6 + r2
            int r2 = (int) r6
            r13[r9] = r2
            long r2 = r6 >>> r8
            r6 = 2
            r7 = r13[r6]
            long r9 = (long) r7
            long r4 = r4 & r9
            long r2 = r2 + r4
            int r4 = (int) r2
            r13[r6] = r4
            long r2 = r2 >>> r8
            r4 = 0
            int r2 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r2 != 0) goto L_0x0038
            goto L_0x003d
        L_0x0038:
            r12 = 3
            int r12 = oOOO0O0O.oOO0OoO0.SJowARcXwM.OooO(r0, r12, r13)
        L_0x003d:
            if (r12 != 0) goto L_0x004d
        L_0x003f:
            r12 = 5
            r12 = r13[r12]
            r2 = -1
            if (r12 != r2) goto L_0x0050
            int[] r12 = HISPj7KHQ7
            boolean r12 = oOOO0O0O.oOO0OoO0.BsUTWEAMAI.OooO0O0(r13, r12)
            if (r12 == 0) goto L_0x0050
        L_0x004d:
            oOOO0O0O.oOO0OoO0.SJowARcXwM.Wja3o2vx62(r0, r1, r13)
        L_0x0050:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.oOO0Oo00.OooO0OO.BsUTWEAMAI(int, int[]):void");
    }

    public static void DxDJysLV5r(int[] iArr, int[] iArr2) {
        int[] iArr3 = iArr2;
        long j = ((long) PInv33) & 4294967295L;
        long j2 = ((long) iArr[6]) & 4294967295L;
        long j3 = (j * j2) + (((long) iArr[0]) & 4294967295L);
        int i = (int) j3;
        iArr3[0] = i;
        long j4 = ((long) iArr[7]) & 4294967295L;
        long j5 = (j * j4) + j2 + (((long) iArr[1]) & 4294967295L) + (j3 >>> 32);
        int i2 = (int) j5;
        iArr3[1] = i2;
        long j6 = ((long) iArr[8]) & 4294967295L;
        long j7 = (j * j6) + j4 + (((long) iArr[2]) & 4294967295L) + (j5 >>> 32);
        int i3 = (int) j7;
        iArr3[2] = i3;
        long j8 = ((long) iArr[9]) & 4294967295L;
        long j9 = (j * j8) + j6 + (((long) iArr[3]) & 4294967295L) + (j7 >>> 32);
        int i4 = (int) j9;
        iArr3[3] = i4;
        long j10 = ((long) iArr[10]) & 4294967295L;
        long j11 = (j * j10) + j8 + (((long) iArr[4]) & 4294967295L) + (j9 >>> 32);
        iArr3[4] = (int) j11;
        long j12 = ((long) iArr[11]) & 4294967295L;
        long j13 = j;
        long j14 = (j * j12) + j10 + (((long) iArr[5]) & 4294967295L) + (j11 >>> 32);
        iArr3[5] = (int) j14;
        long j15 = (j14 >>> 32) + j12;
        long j16 = j15 & 4294967295L;
        long j17 = (j13 * j16) + (((long) i) & 4294967295L);
        iArr3[0] = (int) j17;
        long j18 = j15 >>> 32;
        long j19 = (j13 * j18) + j16 + (((long) i2) & 4294967295L) + (j17 >>> 32);
        iArr3[1] = (int) j19;
        long j20 = j18 + (((long) i3) & 4294967295L) + (j19 >>> 32);
        iArr3[2] = (int) j20;
        long j21 = (j20 >>> 32) + (((long) i4) & 4294967295L);
        iArr3[3] = (int) j21;
        if (((j21 >>> 32) == 0 ? 0 : SJowARcXwM.OooO(6, 4, iArr3)) != 0 || (iArr3[5] == -1 && BsUTWEAMAI.OooO0O0(iArr3, HISPj7KHQ7))) {
            SJowARcXwM.Wja3o2vx62(6, PInv33, iArr3);
        }
    }

    public static int HISPj7KHQ7(int[] iArr) {
        int i = 0;
        for (int i2 = 0; i2 < 6; i2++) {
            i |= iArr[i2];
        }
        return (((i >>> 1) | (i & 1)) - 1) >> 31;
    }

    public static void R7N8DF4OVS(int[] iArr, int[] iArr2) {
        int[] iArr3 = new int[12];
        BsUTWEAMAI.OooO(iArr, iArr3);
        DxDJysLV5r(iArr3, iArr2);
    }

    public static void SJowARcXwM(int[] iArr, int[] iArr2, int[] iArr3) {
        if (BsUTWEAMAI.OooOO0(iArr, iArr2, iArr3) != 0) {
            SJowARcXwM.OooOOo0(6, PInv33, iArr3);
        }
    }

    public static void Wja3o2vx62(int[] iArr, int[] iArr2, int[] iArr3) {
        int[] iArr4 = new int[12];
        BsUTWEAMAI.OooO0oO(iArr, iArr2, iArr4);
        DxDJysLV5r(iArr4, iArr3);
    }

    public static void cWbN6pumKk(int[] iArr, int[] iArr2, int i) {
        int[] iArr3 = new int[12];
        BsUTWEAMAI.OooO(iArr, iArr3);
        while (true) {
            DxDJysLV5r(iArr3, iArr2);
            i--;
            if (i > 0) {
                BsUTWEAMAI.OooO(iArr2, iArr3);
            } else {
                return;
            }
        }
    }

    public static void eyd3OXAZgV(int[] iArr, int[] iArr2, int[] iArr3) {
        if (BsUTWEAMAI.OooO0oo(iArr, iArr2, iArr3) != 0 || (iArr3[11] == -1 && SJowARcXwM.OooO0o0(iArr3, PExt, 12))) {
            int[] iArr4 = PExtInv;
            if (SJowARcXwM.BsUTWEAMAI(iArr4, iArr3, iArr4.length) != 0) {
                SJowARcXwM.OooO0oo(12, iArr4.length, iArr3);
            }
        }
    }
}
