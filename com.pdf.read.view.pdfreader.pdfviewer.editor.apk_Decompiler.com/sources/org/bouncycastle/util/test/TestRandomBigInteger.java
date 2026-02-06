package org.bouncycastle.util.test;

import oOOO0O0O.oOOO0O0o.eyd3OXAZgV;

public class TestRandomBigInteger extends FixedSecureRandom {
    public TestRandomBigInteger(int i, byte[] bArr) {
        super(new eyd3OXAZgV[]{new eyd3OXAZgV(FixedSecureRandom.expandToBitLength(i, bArr))});
    }

    public TestRandomBigInteger(String str) {
        this(str, 10);
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public TestRandomBigInteger(java.lang.String r5, int r6) {
        /*
            r4 = this;
            r0 = 1
            r1 = 0
            oOOO0O0O.oOOO0O0o.HISPj7KHQ7 r2 = new oOOO0O0O.oOOO0O0o.HISPj7KHQ7
            java.math.BigInteger r3 = new java.math.BigInteger
            r3.<init>(r5, r6)
            java.math.BigInteger r5 = oOOO0O0O.oOOO00oO.C9195eyd3OXAZgV.HISPj7KHQ7
            byte[] r5 = r3.toByteArray()
            byte r6 = r5[r1]
            if (r6 != 0) goto L_0x001e
            int r6 = r5.length
            if (r6 == r0) goto L_0x001e
            int r6 = r5.length
            int r6 = r6 - r0
            byte[] r3 = new byte[r6]
            java.lang.System.arraycopy(r5, r0, r3, r1, r6)
            r5 = r3
        L_0x001e:
            r2.<init>(r5)
            oOOO0O0O.oOOO0O0o.eyd3OXAZgV[] r5 = new oOOO0O0O.oOOO0O0o.eyd3OXAZgV[r0]
            r5[r1] = r2
            r4.<init>((oOOO0O0O.oOOO0O0o.eyd3OXAZgV[]) r5)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.util.test.TestRandomBigInteger.<init>(java.lang.String, int):void");
    }

    public TestRandomBigInteger(byte[] bArr) {
        super(new eyd3OXAZgV[]{new eyd3OXAZgV(bArr)});
    }
}
