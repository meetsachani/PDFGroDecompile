package oOOO0O0O.ooOOoOOo;

import com.moloco.sdk.internal.publisher.C6887OooO0oo;
import java.util.Arrays;

/* renamed from: oOOO0O0O.ooOOoOOo.BsUTWEAMAI  reason: case insensitive filesystem */
public final class C9977BsUTWEAMAI {
    public long HISPj7KHQ7;
    public final long[] Wja3o2vx62;

    /* JADX WARNING: Can't fix incorrect switch cases order */
    /* JADX WARNING: Code restructure failed: missing block: B:20:0x0055, code lost:
        if (r1 > 0) goto L_0x0061;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:21:0x0058, code lost:
        if (r13 > 0) goto L_0x0061;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:22:0x005b, code lost:
        if (r13 < 0) goto L_0x0061;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:25:0x0061, code lost:
        if (r14 == false) goto L_0x0065;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:26:0x0063, code lost:
        r3 = r3 + ((long) r13);
     */
    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public C9977BsUTWEAMAI(long r13) {
        /*
            r12 = this;
            java.math.RoundingMode r0 = java.math.RoundingMode.CEILING
            r0.getClass()
            r1 = 64
            long r3 = r13 / r1
            long r5 = r1 * r3
            long r5 = r13 - r5
            r7 = 0
            int r9 = (r5 > r7 ? 1 : (r5 == r7 ? 0 : -1))
            if (r9 != 0) goto L_0x0014
            goto L_0x0065
        L_0x0014:
            long r13 = r13 ^ r1
            r10 = 63
            long r13 = r13 >> r10
            int r13 = (int) r13
            r14 = 1
            r13 = r13 | r14
            int[] r10 = oOOO0O0O.oO0oOOO0.C8276HISPj7KHQ7.HISPj7KHQ7
            int r11 = r0.ordinal()
            r10 = r10[r11]
            r11 = 0
            switch(r10) {
                case 1: goto L_0x005e;
                case 2: goto L_0x0060;
                case 3: goto L_0x005b;
                case 4: goto L_0x0061;
                case 5: goto L_0x0058;
                case 6: goto L_0x002d;
                case 7: goto L_0x002d;
                case 8: goto L_0x002d;
                default: goto L_0x0027;
            }
        L_0x0027:
            java.lang.AssertionError r13 = new java.lang.AssertionError
            r13.<init>()
            throw r13
        L_0x002d:
            long r5 = java.lang.Math.abs(r5)
            long r1 = java.lang.Math.abs(r1)
            long r1 = r1 - r5
            long r5 = r5 - r1
            int r1 = (r5 > r7 ? 1 : (r5 == r7 ? 0 : -1))
            if (r1 != 0) goto L_0x0055
            java.math.RoundingMode r1 = java.math.RoundingMode.HALF_UP
            if (r0 != r1) goto L_0x0041
            r1 = r14
            goto L_0x0042
        L_0x0041:
            r1 = r11
        L_0x0042:
            java.math.RoundingMode r2 = java.math.RoundingMode.HALF_EVEN
            if (r0 != r2) goto L_0x0048
            r0 = r14
            goto L_0x0049
        L_0x0048:
            r0 = r11
        L_0x0049:
            r5 = 1
            long r5 = r5 & r3
            int r2 = (r5 > r7 ? 1 : (r5 == r7 ? 0 : -1))
            if (r2 == 0) goto L_0x0051
            goto L_0x0052
        L_0x0051:
            r14 = r11
        L_0x0052:
            r14 = r14 & r0
            r14 = r14 | r1
            goto L_0x0061
        L_0x0055:
            if (r1 <= 0) goto L_0x0060
            goto L_0x0061
        L_0x0058:
            if (r13 <= 0) goto L_0x0060
            goto L_0x0061
        L_0x005b:
            if (r13 >= 0) goto L_0x0060
            goto L_0x0061
        L_0x005e:
            if (r9 != 0) goto L_0x0087
        L_0x0060:
            r14 = r11
        L_0x0061:
            if (r14 == 0) goto L_0x0065
            long r13 = (long) r13
            long r3 = r3 + r13
        L_0x0065:
            int r13 = oOOO0O0O.oO00OOoO.C7318Wja3o2vx62.HISPj7KHQ7
            int r13 = (int) r3
            long r0 = (long) r13
            int r14 = (r0 > r3 ? 1 : (r0 == r3 ? 0 : -1))
            if (r14 != 0) goto L_0x0073
            long[] r13 = new long[r13]
            r12.<init>((long[]) r13)
            return
        L_0x0073:
            java.lang.StringBuilder r13 = new java.lang.StringBuilder
            java.lang.String r14 = "Out of range: "
            r13.<init>(r14)
            r13.append(r3)
            java.lang.IllegalArgumentException r14 = new java.lang.IllegalArgumentException
            java.lang.String r13 = r13.toString()
            r14.<init>(r13)
            throw r14
        L_0x0087:
            java.lang.ArithmeticException r13 = new java.lang.ArithmeticException
            java.lang.String r14 = "mode was UNNECESSARY, but rounding was necessary"
            r13.<init>(r14)
            throw r13
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.ooOOoOOo.C9977BsUTWEAMAI.<init>(long):void");
    }

    public final boolean HISPj7KHQ7(long j) {
        return ((1 << ((int) j)) & this.Wja3o2vx62[(int) (j >>> 6)]) != 0;
    }

    public final boolean Wja3o2vx62(long j) {
        if (HISPj7KHQ7(j)) {
            return false;
        }
        int i = (int) (j >>> 6);
        long[] jArr = this.Wja3o2vx62;
        jArr[i] = (1 << ((int) j)) | jArr[i];
        this.HISPj7KHQ7++;
        return true;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C9977BsUTWEAMAI) {
            return Arrays.equals(this.Wja3o2vx62, ((C9977BsUTWEAMAI) obj).Wja3o2vx62);
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(this.Wja3o2vx62);
    }

    public C9977BsUTWEAMAI(long[] jArr) {
        C6887OooO0oo.OooOO0(jArr.length > 0, "data length is zero!");
        this.Wja3o2vx62 = jArr;
        long j = 0;
        for (long bitCount : jArr) {
            j += (long) Long.bitCount(bitCount);
        }
        this.HISPj7KHQ7 = j;
    }
}
