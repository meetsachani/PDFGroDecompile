package oOOO0O0O.ooooOOo0;

import java.math.BigInteger;

/* renamed from: oOOO0O0O.ooooOOo0.BsUTWEAMAI  reason: case insensitive filesystem */
public final class C10030BsUTWEAMAI extends C10060Wja3o2vx62 {
    private static final BigInteger ONE = BigInteger.valueOf(1);
    private static final BigInteger TWO = BigInteger.valueOf(2);
    private BigInteger y;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    /* JADX WARNING: Code restructure failed: missing block: B:40:0x00a0, code lost:
        if (1 == (oOOO0O0O.oOO0OoO0.SJowARcXwM.OooOO0(r1, r15) ? 1 - (r4 & 2) : r0)) goto L_0x00c6;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:48:0x00c4, code lost:
        if (ONE.equals(r14.modPow(r15, r1)) != false) goto L_0x00c6;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public C10030BsUTWEAMAI(java.math.BigInteger r14, oOOO0O0O.ooooOOo0.C10062eyd3OXAZgV r15) {
        /*
            r13 = this;
            r0 = 0
            r13.<init>(r0, r15)
            if (r14 == 0) goto L_0x00d9
            java.math.BigInteger r1 = r15.BsUTWEAMAI()
            java.math.BigInteger r2 = TWO
            int r3 = r14.compareTo(r2)
            if (r3 < 0) goto L_0x00d1
            java.math.BigInteger r2 = r1.subtract(r2)
            int r2 = r14.compareTo(r2)
            if (r2 > 0) goto L_0x00d1
            java.math.BigInteger r15 = r15.R7N8DF4OVS()
            if (r15 != 0) goto L_0x0024
            goto L_0x00c6
        L_0x0024:
            boolean r2 = r1.testBit(r0)
            if (r2 == 0) goto L_0x00ba
            int r2 = r1.bitLength()
            r3 = 1
            int r2 = r2 - r3
            int r4 = r15.bitLength()
            if (r2 != r4) goto L_0x00ba
            java.math.BigInteger r2 = r1.shiftRight(r3)
            boolean r2 = r2.equals(r15)
            if (r2 == 0) goto L_0x00ba
            int r15 = r1.bitLength()
            int[] r2 = oOOO0O0O.oOO0OoO0.SJowARcXwM.OooO0O0(r15, r14)
            int[] r15 = oOOO0O0O.oOO0OoO0.SJowARcXwM.OooO0O0(r15, r1)
            int r1 = r15.length
            r4 = r0
        L_0x004e:
            r5 = r2[r0]
            r6 = -1
            if (r5 != 0) goto L_0x005e
            r7 = r0
            r5 = r1
        L_0x0055:
            int r5 = r5 + r6
            if (r5 < 0) goto L_0x004e
            r8 = r2[r5]
            r2[r5] = r7
            r7 = r8
            goto L_0x0055
        L_0x005e:
            int r5 = java.lang.Integer.numberOfTrailingZeros(r5)
            if (r5 <= 0) goto L_0x007d
            r8 = r0
            r7 = r1
        L_0x0066:
            int r7 = r7 + r6
            if (r7 < 0) goto L_0x0074
            r9 = r2[r7]
            int r10 = r9 >>> r5
            int r11 = -r5
            int r8 = r8 << r11
            r8 = r8 | r10
            r2[r7] = r8
            r8 = r9
            goto L_0x0066
        L_0x0074:
            r7 = r15[r0]
            int r8 = r7 >>> 1
            r7 = r7 ^ r8
            int r5 = r5 << 1
            r5 = r5 & r7
            r4 = r4 ^ r5
        L_0x007d:
            int r5 = r1 + -1
        L_0x007f:
            if (r5 < 0) goto L_0x0093
            r7 = r2[r5]
            r8 = -2147483648(0xffffffff80000000, float:-0.0)
            r7 = r7 ^ r8
            r9 = r15[r5]
            r8 = r8 ^ r9
            if (r7 >= r8) goto L_0x008c
            goto L_0x0094
        L_0x008c:
            if (r7 <= r8) goto L_0x0090
            r6 = r3
            goto L_0x0094
        L_0x0090:
            int r5 = r5 + -1
            goto L_0x007f
        L_0x0093:
            r6 = r0
        L_0x0094:
            if (r6 != 0) goto L_0x00a3
            boolean r15 = oOOO0O0O.oOO0OoO0.SJowARcXwM.OooOO0(r1, r15)
            if (r15 == 0) goto L_0x00a0
            r15 = r4 & 2
            int r0 = 1 - r15
        L_0x00a0:
            if (r3 != r0) goto L_0x00c9
            goto L_0x00c6
        L_0x00a3:
            if (r6 >= 0) goto L_0x00ae
            r5 = r2[r0]
            r6 = r15[r0]
            r5 = r5 & r6
            r4 = r4 ^ r5
            r12 = r2
            r2 = r15
            r15 = r12
        L_0x00ae:
            int r5 = r1 + -1
            r6 = r2[r5]
            if (r6 != 0) goto L_0x00b6
            r1 = r5
            goto L_0x00ae
        L_0x00b6:
            oOOO0O0O.oOO0OoO0.SJowARcXwM.OooOOOo(r1, r2, r15, r2)
            goto L_0x004e
        L_0x00ba:
            java.math.BigInteger r0 = ONE
            java.math.BigInteger r15 = r14.modPow(r15, r1)
            boolean r15 = r0.equals(r15)
            if (r15 == 0) goto L_0x00c9
        L_0x00c6:
            r13.y = r14
            return
        L_0x00c9:
            java.lang.IllegalArgumentException r14 = new java.lang.IllegalArgumentException
            java.lang.String r15 = "Y value does not appear to be in correct group"
            r14.<init>(r15)
            throw r14
        L_0x00d1:
            java.lang.IllegalArgumentException r14 = new java.lang.IllegalArgumentException
            java.lang.String r15 = "invalid DH public key"
            r14.<init>(r15)
            throw r14
        L_0x00d9:
            java.lang.NullPointerException r14 = new java.lang.NullPointerException
            java.lang.String r15 = "y value cannot be null"
            r14.<init>(r15)
            throw r14
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.ooooOOo0.C10030BsUTWEAMAI.<init>(java.math.BigInteger, oOOO0O0O.ooooOOo0.eyd3OXAZgV):void");
    }

    public final BigInteger Wja3o2vx62() {
        return this.y;
    }

    public final boolean equals(Object obj) {
        return (obj instanceof C10030BsUTWEAMAI) && ((C10030BsUTWEAMAI) obj).y.equals(this.y) && super.equals(obj);
    }

    public final int hashCode() {
        return this.y.hashCode() ^ super.hashCode();
    }
}
