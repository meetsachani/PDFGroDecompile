package oOOO0O0O.oOO0OOo;

import java.math.BigInteger;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;
import oOOO0O0O.oOOO00oO.C9194Wja3o2vx62;

public final class cWbN6pumKk extends C8980DxDJysLV5r {
    private static final int FP_DEFAULT_COORDS = 4;
    private static final Set<BigInteger> knownQs = Collections.synchronizedSet(new HashSet());
    private static final C9194Wja3o2vx62 validatedQs = new C9194Wja3o2vx62();
    public C8985OooO0oo OyIbF7L6XB;
    public BigInteger SJowARcXwM;
    public BigInteger cWbN6pumKk;

    /* JADX WARNING: Removed duplicated region for block: B:139:0x01f6  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public cWbN6pumKk(java.math.BigInteger r9, java.math.BigInteger r10, java.math.BigInteger r11, java.math.BigInteger r12, java.math.BigInteger r13, boolean r14) {
        /*
            r8 = this;
            r8.<init>(r9)
            r0 = 4
            if (r14 == 0) goto L_0x000f
            r8.cWbN6pumKk = r9
            java.util.Set<java.math.BigInteger> r14 = knownQs
            r14.add(r9)
            goto L_0x020c
        L_0x000f:
            java.util.Set<java.math.BigInteger> r14 = knownQs
            boolean r14 = r14.contains(r9)
            if (r14 != 0) goto L_0x01f9
            oOOO0O0O.oOOO00oO.Wja3o2vx62 r14 = validatedQs
            boolean r1 = r14.Wja3o2vx62(r9)
            if (r1 == 0) goto L_0x0021
            goto L_0x01f9
        L_0x0021:
            java.lang.String r1 = "org.bouncycastle.ec.fp_max_size"
            java.lang.String r1 = oOOO0O0O.oOOO00oO.cWbN6pumKk.HISPj7KHQ7(r1)
            if (r1 == 0) goto L_0x002e
            int r1 = java.lang.Integer.parseInt(r1)
            goto L_0x0030
        L_0x002e:
            r1 = 1042(0x412, float:1.46E-42)
        L_0x0030:
            java.lang.String r2 = "org.bouncycastle.ec.fp_certainty"
            java.lang.String r2 = oOOO0O0O.oOOO00oO.cWbN6pumKk.HISPj7KHQ7(r2)
            r3 = 100
            if (r2 == 0) goto L_0x003f
            int r2 = java.lang.Integer.parseInt(r2)
            goto L_0x0040
        L_0x003f:
            r2 = r3
        L_0x0040:
            int r4 = r9.bitLength()
            if (r1 < r4) goto L_0x0204
            oOOO0O0O.oOO0OOOo.C8979Wja3o2vx62.HISPj7KHQ7(r9)
            r1 = 223092870(0xd4c2086, float:6.29015E-31)
            long r5 = (long) r1
            java.math.BigInteger r1 = java.math.BigInteger.valueOf(r5)
            java.math.BigInteger r1 = r9.mod(r1)
            int r1 = r1.intValue()
            int r5 = r1 % 2
            if (r5 == 0) goto L_0x01fc
            int r5 = r1 % 3
            if (r5 == 0) goto L_0x01fc
            int r5 = r1 % 5
            if (r5 == 0) goto L_0x01fc
            int r5 = r1 % 7
            if (r5 == 0) goto L_0x01fc
            int r5 = r1 % 11
            if (r5 == 0) goto L_0x01fc
            int r5 = r1 % 13
            if (r5 == 0) goto L_0x01fc
            int r5 = r1 % 17
            if (r5 == 0) goto L_0x01fc
            int r5 = r1 % 19
            if (r5 == 0) goto L_0x01fc
            int r1 = r1 % 23
            if (r1 == 0) goto L_0x01fc
            r1 = 58642669(0x37ed0ed, float:7.4883726E-37)
            long r5 = (long) r1
            java.math.BigInteger r1 = java.math.BigInteger.valueOf(r5)
            java.math.BigInteger r1 = r9.mod(r1)
            int r1 = r1.intValue()
            int r5 = r1 % 29
            if (r5 == 0) goto L_0x01fc
            int r5 = r1 % 31
            if (r5 == 0) goto L_0x01fc
            int r5 = r1 % 37
            if (r5 == 0) goto L_0x01fc
            int r5 = r1 % 41
            if (r5 == 0) goto L_0x01fc
            int r1 = r1 % 43
            if (r1 == 0) goto L_0x01fc
            r1 = 600662303(0x23cd611f, float:2.2267277E-17)
            long r5 = (long) r1
            java.math.BigInteger r1 = java.math.BigInteger.valueOf(r5)
            java.math.BigInteger r1 = r9.mod(r1)
            int r1 = r1.intValue()
            int r5 = r1 % 47
            if (r5 == 0) goto L_0x01fc
            int r5 = r1 % 53
            if (r5 == 0) goto L_0x01fc
            int r5 = r1 % 59
            if (r5 == 0) goto L_0x01fc
            int r5 = r1 % 61
            if (r5 == 0) goto L_0x01fc
            int r1 = r1 % 67
            if (r1 == 0) goto L_0x01fc
            r1 = 33984931(0x20691a3, float:9.886561E-38)
            long r5 = (long) r1
            java.math.BigInteger r1 = java.math.BigInteger.valueOf(r5)
            java.math.BigInteger r1 = r9.mod(r1)
            int r1 = r1.intValue()
            int r5 = r1 % 71
            if (r5 == 0) goto L_0x01fc
            int r5 = r1 % 73
            if (r5 == 0) goto L_0x01fc
            int r5 = r1 % 79
            if (r5 == 0) goto L_0x01fc
            int r1 = r1 % 83
            if (r1 == 0) goto L_0x01fc
            r1 = 89809099(0x55a60cb, float:1.0268089E-35)
            long r5 = (long) r1
            java.math.BigInteger r1 = java.math.BigInteger.valueOf(r5)
            java.math.BigInteger r1 = r9.mod(r1)
            int r1 = r1.intValue()
            int r5 = r1 % 89
            if (r5 == 0) goto L_0x01fc
            int r5 = r1 % 97
            if (r5 == 0) goto L_0x01fc
            int r5 = r1 % 101
            if (r5 == 0) goto L_0x01fc
            int r1 = r1 % 103
            if (r1 == 0) goto L_0x01fc
            r1 = 167375713(0x9f9f361, float:6.0173442E-33)
            long r5 = (long) r1
            java.math.BigInteger r1 = java.math.BigInteger.valueOf(r5)
            java.math.BigInteger r1 = r9.mod(r1)
            int r1 = r1.intValue()
            int r5 = r1 % 107
            if (r5 == 0) goto L_0x01fc
            int r5 = r1 % 109
            if (r5 == 0) goto L_0x01fc
            int r5 = r1 % 113
            if (r5 == 0) goto L_0x01fc
            int r1 = r1 % 127
            if (r1 == 0) goto L_0x01fc
            r1 = 371700317(0x1627b25d, float:1.3546434E-25)
            long r5 = (long) r1
            java.math.BigInteger r1 = java.math.BigInteger.valueOf(r5)
            java.math.BigInteger r1 = r9.mod(r1)
            int r1 = r1.intValue()
            int r5 = r1 % 131
            if (r5 == 0) goto L_0x01fc
            int r5 = r1 % 137
            if (r5 == 0) goto L_0x01fc
            int r5 = r1 % 139
            if (r5 == 0) goto L_0x01fc
            int r1 = r1 % 149
            if (r1 == 0) goto L_0x01fc
            r1 = 645328247(0x2676ed77, float:8.567022E-16)
            long r5 = (long) r1
            java.math.BigInteger r1 = java.math.BigInteger.valueOf(r5)
            java.math.BigInteger r1 = r9.mod(r1)
            int r1 = r1.intValue()
            int r5 = r1 % 151
            if (r5 == 0) goto L_0x01fc
            int r5 = r1 % 157
            if (r5 == 0) goto L_0x01fc
            int r5 = r1 % 163
            if (r5 == 0) goto L_0x01fc
            int r1 = r1 % 167
            if (r1 == 0) goto L_0x01fc
            r1 = 1070560157(0x3fcf739d, float:1.6207157)
            long r5 = (long) r1
            java.math.BigInteger r1 = java.math.BigInteger.valueOf(r5)
            java.math.BigInteger r1 = r9.mod(r1)
            int r1 = r1.intValue()
            int r5 = r1 % 173
            if (r5 == 0) goto L_0x01fc
            int r5 = r1 % 179
            if (r5 == 0) goto L_0x01fc
            int r5 = r1 % 181
            if (r5 == 0) goto L_0x01fc
            int r1 = r1 % 191
            if (r1 == 0) goto L_0x01fc
            r1 = 1596463769(0x5f281a99, float:1.2113162E19)
            long r5 = (long) r1
            java.math.BigInteger r1 = java.math.BigInteger.valueOf(r5)
            java.math.BigInteger r1 = r9.mod(r1)
            int r1 = r1.intValue()
            int r5 = r1 % 193
            if (r5 == 0) goto L_0x01fc
            int r5 = r1 % 197
            if (r5 == 0) goto L_0x01fc
            int r5 = r1 % 199
            if (r5 == 0) goto L_0x01fc
            int r1 = r1 % 211
            if (r1 == 0) goto L_0x01fc
            java.security.SecureRandom r1 = oOOO0O0O.oOO00Ooo.C8944OyIbF7L6XB.Wja3o2vx62()
            r5 = 1536(0x600, float:2.152E-42)
            if (r4 < r5) goto L_0x01bd
            if (r2 > r3) goto L_0x01b1
            r2 = 3
            goto L_0x01f0
        L_0x01b1:
            r3 = 128(0x80, float:1.794E-43)
            if (r2 > r3) goto L_0x01b7
        L_0x01b5:
            r2 = r0
            goto L_0x01f0
        L_0x01b7:
            int r2 = r2 + -127
            int r2 = r2 / 2
            int r2 = r2 + r0
            goto L_0x01f0
        L_0x01bd:
            r5 = 1024(0x400, float:1.435E-42)
            r6 = 5
            if (r4 < r5) goto L_0x01d1
            if (r2 > r3) goto L_0x01c5
            goto L_0x01b5
        L_0x01c5:
            r3 = 112(0x70, float:1.57E-43)
            if (r2 > r3) goto L_0x01cb
        L_0x01c9:
            r2 = r6
            goto L_0x01f0
        L_0x01cb:
            int r2 = r2 + -111
            int r2 = r2 / 2
            int r2 = r2 + r6
            goto L_0x01f0
        L_0x01d1:
            r5 = 512(0x200, float:7.175E-43)
            r7 = 80
            if (r4 < r5) goto L_0x01e5
            if (r2 > r7) goto L_0x01da
            goto L_0x01c9
        L_0x01da:
            r4 = 7
            if (r2 > r3) goto L_0x01df
            r2 = r4
            goto L_0x01f0
        L_0x01df:
            int r2 = r2 + -99
            int r2 = r2 / 2
            int r2 = r2 + r4
            goto L_0x01f0
        L_0x01e5:
            r3 = 40
            if (r2 > r7) goto L_0x01eb
            r2 = r3
            goto L_0x01f0
        L_0x01eb:
            int r2 = r2 + -79
            int r2 = r2 / 2
            int r2 = r2 + r3
        L_0x01f0:
            boolean r1 = oOOO0O0O.oOO0OOOo.C8979Wja3o2vx62.eyd3OXAZgV(r9, r1, r2)
            if (r1 == 0) goto L_0x01fc
            r14.HISPj7KHQ7(r9)
        L_0x01f9:
            r8.cWbN6pumKk = r9
            goto L_0x020c
        L_0x01fc:
            java.lang.IllegalArgumentException r9 = new java.lang.IllegalArgumentException
            java.lang.String r10 = "Fp q value not prime"
            r9.<init>(r10)
            throw r9
        L_0x0204:
            java.lang.IllegalArgumentException r9 = new java.lang.IllegalArgumentException
            java.lang.String r10 = "Fp q value out of range"
            r9.<init>(r10)
            throw r9
        L_0x020c:
            int r14 = r9.bitLength()
            r1 = 96
            r2 = 0
            if (r14 < r1) goto L_0x0230
            int r1 = r14 + -64
            java.math.BigInteger r1 = r9.shiftRight(r1)
            long r3 = r1.longValue()
            r5 = -1
            int r1 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r1 != 0) goto L_0x0230
            java.math.BigInteger r1 = oOOO0O0O.oOO0OOo.C8981HISPj7KHQ7.Wja3o2vx62
            java.math.BigInteger r14 = r1.shiftLeft(r14)
            java.math.BigInteger r9 = r14.subtract(r9)
            goto L_0x0231
        L_0x0230:
            r9 = r2
        L_0x0231:
            r8.SJowARcXwM = r9
            oOOO0O0O.oOO0OOo.OooO0oo r9 = new oOOO0O0O.oOO0OOo.OooO0oo
            r14 = 0
            r9.<init>(r8, r2, r2, r14)
            r8.OyIbF7L6XB = r9
            oOOO0O0O.oOO0OOo.OooO0Oo r9 = r8.SJowARcXwM(r10)
            r8.Wja3o2vx62 = r9
            oOOO0O0O.oOO0OOo.OooO0Oo r9 = r8.SJowARcXwM(r11)
            r8.eyd3OXAZgV = r9
            r8.DxDJysLV5r = r12
            r8.BsUTWEAMAI = r13
            r8.R7N8DF4OVS = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.oOO0OOo.cWbN6pumKk.<init>(java.math.BigInteger, java.math.BigInteger, java.math.BigInteger, java.math.BigInteger, java.math.BigInteger, boolean):void");
    }

    public final OooO DxDJysLV5r(C8982OooO0Oo oooO0Oo, C8982OooO0Oo oooO0Oo2) {
        return new C8985OooO0oo(this, oooO0Oo, oooO0Oo2, 0);
    }

    /* JADX WARNING: type inference failed for: r0v0, types: [oOOO0O0O.oOO0OOo.cWbN6pumKk, oOOO0O0O.oOO0OOo.DxDJysLV5r, oOOO0O0O.oOO0OOo.SJowARcXwM] */
    public final SJowARcXwM HISPj7KHQ7() {
        C8982OooO0Oo oooO0Oo = this.Wja3o2vx62;
        C8982OooO0Oo oooO0Oo2 = this.eyd3OXAZgV;
        BigInteger bigInteger = this.DxDJysLV5r;
        BigInteger bigInteger2 = this.BsUTWEAMAI;
        BigInteger bigInteger3 = this.cWbN6pumKk;
        ? dxDJysLV5r = new C8980DxDJysLV5r(bigInteger3);
        dxDJysLV5r.cWbN6pumKk = bigInteger3;
        dxDJysLV5r.SJowARcXwM = this.SJowARcXwM;
        dxDJysLV5r.OyIbF7L6XB = new C8985OooO0oo(dxDJysLV5r, (C8982OooO0Oo) null, (C8982OooO0Oo) null, 0);
        dxDJysLV5r.Wja3o2vx62 = oooO0Oo;
        dxDJysLV5r.eyd3OXAZgV = oooO0Oo2;
        dxDJysLV5r.DxDJysLV5r = bigInteger;
        dxDJysLV5r.BsUTWEAMAI = bigInteger2;
        dxDJysLV5r.R7N8DF4OVS = 4;
        return dxDJysLV5r;
    }

    public final OooO OooO00o() {
        return this.OyIbF7L6XB;
    }

    public final OooO OooO0O0(OooO oooO) {
        int i;
        if (this == oooO.HISPj7KHQ7 || this.R7N8DF4OVS != 2 || oooO.OooO0OO() || ((i = oooO.HISPj7KHQ7.R7N8DF4OVS) != 2 && i != 3 && i != 4)) {
            return super.OooO0O0(oooO);
        }
        return new C8985OooO0oo(this, SJowARcXwM(oooO.Wja3o2vx62.OooOO0O()), SJowARcXwM(oooO.eyd3OXAZgV.OooOO0O()), new C8982OooO0Oo[]{SJowARcXwM(oooO.DxDJysLV5r[0].OooOO0O())}, 0);
    }

    public final boolean OooO0o(int i) {
        return i == 0 || i == 1 || i == 2 || i == 4;
    }

    public final int OyIbF7L6XB() {
        return this.cWbN6pumKk.bitLength();
    }

    public final C8982OooO0Oo SJowARcXwM(BigInteger bigInteger) {
        if (bigInteger != null && bigInteger.signum() >= 0) {
            BigInteger bigInteger2 = this.cWbN6pumKk;
            if (bigInteger.compareTo(bigInteger2) < 0) {
                return new OooO0OO(bigInteger2, this.SJowARcXwM, bigInteger);
            }
        }
        throw new IllegalArgumentException("x value invalid for Fp field element");
    }
}
