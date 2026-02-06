package oOOO0O0O.oOO0OOo;

import java.math.BigInteger;
import java.security.SecureRandom;
import java.util.Random;
import oOOO0O0O.oOOO00oO.C9195eyd3OXAZgV;

/* renamed from: oOOO0O0O.oOO0OOo.eyd3OXAZgV  reason: case insensitive filesystem */
public abstract class C8989eyd3OXAZgV extends SJowARcXwM {
    private BigInteger[] si;

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public C8989eyd3OXAZgV(int r6, int r7, int r8, int r9) {
        /*
            r5 = this;
            r0 = 1
            r1 = r8 | r9
            r2 = 2
            r3 = 3
            r4 = 0
            if (r1 != 0) goto L_0x0011
            int[] r8 = new int[r3]
            r8[r4] = r4
            r8[r0] = r7
            r8[r2] = r6
            goto L_0x0020
        L_0x0011:
            r1 = 5
            int[] r1 = new int[r1]
            r1[r4] = r4
            r1[r0] = r7
            r1[r2] = r8
            r1[r3] = r9
            r7 = 4
            r1[r7] = r6
            r8 = r1
        L_0x0020:
            oOOO0O0O.oOO0Oo.BsUTWEAMAI r6 = oOOO0O0O.oOO0Oo.C8998Wja3o2vx62.HISPj7KHQ7
            r6 = r8[r4]
            if (r6 != 0) goto L_0x004f
            r6 = r0
        L_0x0027:
            int r7 = r8.length
            if (r6 >= r7) goto L_0x003c
            r7 = r8[r6]
            int r9 = r6 + -1
            r9 = r8[r9]
            if (r7 <= r9) goto L_0x0034
            int r6 = r6 + r0
            goto L_0x0027
        L_0x0034:
            java.lang.IllegalArgumentException r6 = new java.lang.IllegalArgumentException
            java.lang.String r7 = "Polynomial exponents must be monotonically increasing"
            r6.<init>(r7)
            throw r6
        L_0x003c:
            oOOO0O0O.oOO0Oo.DxDJysLV5r r6 = new oOOO0O0O.oOO0Oo.DxDJysLV5r
            oOOO0O0O.oOO0Oo.BsUTWEAMAI r7 = oOOO0O0O.oOO0Oo.C8998Wja3o2vx62.HISPj7KHQ7
            oOOO0O0O.oOO0Oo.eyd3OXAZgV r9 = new oOOO0O0O.oOO0Oo.eyd3OXAZgV
            r9.<init>(r8)
            r6.<init>(r7, r9)
            r5.<init>(r6)
            r6 = 0
            r5.si = r6
            return
        L_0x004f:
            java.lang.IllegalArgumentException r6 = new java.lang.IllegalArgumentException
            java.lang.String r7 = "Irreducible polynomials in GF(2) must have constant term"
            r6.<init>(r7)
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.oOO0OOo.C8989eyd3OXAZgV.<init>(int, int, int, int):void");
    }

    public final C8982OooO0Oo OooO0o0(SecureRandom secureRandom) {
        BigInteger Wja3o2vx62;
        BigInteger Wja3o2vx622;
        int OyIbF7L6XB = OyIbF7L6XB();
        do {
            Wja3o2vx62 = C9195eyd3OXAZgV.Wja3o2vx62(OyIbF7L6XB, secureRandom);
        } while (Wja3o2vx62.signum() <= 0);
        C8982OooO0Oo SJowARcXwM = SJowARcXwM(Wja3o2vx62);
        do {
            Wja3o2vx622 = C9195eyd3OXAZgV.Wja3o2vx62(OyIbF7L6XB, secureRandom);
        } while (Wja3o2vx622.signum() <= 0);
        return SJowARcXwM.OooO00o(SJowARcXwM(Wja3o2vx622));
    }

    public final C8982OooO0Oo OooO0oo(C8982OooO0Oo oooO0Oo) {
        C8982OooO0Oo oooO0Oo2;
        OyIbF7L6XB oyIbF7L6XB = (OyIbF7L6XB) oooO0Oo;
        boolean OooOOO0 = oyIbF7L6XB.OooOOO0();
        if (OooOOO0 && oyIbF7L6XB.OooOOO() != 0) {
            return null;
        }
        int OyIbF7L6XB = OyIbF7L6XB();
        if ((OyIbF7L6XB & 1) != 0) {
            C8982OooO0Oo OooOO0o = oyIbF7L6XB.OooOO0o();
            if (OooOOO0 || OooOO0o.OooO0o().HISPj7KHQ7(OooOO0o).HISPj7KHQ7(oooO0Oo).OyIbF7L6XB()) {
                return OooOO0o;
            }
            return null;
        } else if (oooO0Oo.OyIbF7L6XB()) {
            return oooO0Oo;
        } else {
            C8982OooO0Oo SJowARcXwM = SJowARcXwM(C8981HISPj7KHQ7.HISPj7KHQ7);
            Random random = new Random();
            do {
                C8982OooO0Oo SJowARcXwM2 = SJowARcXwM(new BigInteger(OyIbF7L6XB, random));
                C8982OooO0Oo oooO0Oo3 = oooO0Oo;
                oooO0Oo2 = SJowARcXwM;
                for (int i = 1; i < OyIbF7L6XB; i++) {
                    C8982OooO0Oo OooO0o = oooO0Oo3.OooO0o();
                    oooO0Oo2 = oooO0Oo2.OooO0o().HISPj7KHQ7(OooO0o.OooO00o(SJowARcXwM2));
                    oooO0Oo3 = OooO0o.HISPj7KHQ7(oooO0Oo);
                }
                if (!oooO0Oo3.OyIbF7L6XB()) {
                    return null;
                }
            } while (oooO0Oo2.OooO0o().HISPj7KHQ7(oooO0Oo2).OyIbF7L6XB());
            return oooO0Oo2;
        }
    }

    public final OooO R7N8DF4OVS(int i, BigInteger bigInteger) {
        C8982OooO0Oo oooO0Oo;
        C8982OooO0Oo SJowARcXwM = SJowARcXwM(bigInteger);
        if (SJowARcXwM.OyIbF7L6XB()) {
            oooO0Oo = this.eyd3OXAZgV.OooO0o0();
        } else {
            C8982OooO0Oo OooO0oo = OooO0oo(SJowARcXwM.OooO0o().cWbN6pumKk().OooO00o(this.eyd3OXAZgV).HISPj7KHQ7(this.Wja3o2vx62).HISPj7KHQ7(SJowARcXwM));
            if (OooO0oo != null) {
                boolean OooOO0 = OooO0oo.OooOO0();
                boolean z = true;
                if (i != 1) {
                    z = false;
                }
                if (OooOO0 != z) {
                    OooO0oo = OooO0oo.Wja3o2vx62();
                }
                int i2 = this.R7N8DF4OVS;
                oooO0Oo = (i2 == 5 || i2 == 6) ? OooO0oo.HISPj7KHQ7(SJowARcXwM) : OooO0oo.OooO00o(SJowARcXwM);
            } else {
                oooO0Oo = null;
            }
        }
        if (oooO0Oo != null) {
            return DxDJysLV5r(SJowARcXwM, oooO0Oo);
        }
        throw new IllegalArgumentException("Invalid point compression");
    }

    public final OooO eyd3OXAZgV(BigInteger bigInteger, BigInteger bigInteger2) {
        C8982OooO0Oo SJowARcXwM = SJowARcXwM(bigInteger);
        C8982OooO0Oo SJowARcXwM2 = SJowARcXwM(bigInteger2);
        int i = this.R7N8DF4OVS;
        if (i == 5 || i == 6) {
            if (!SJowARcXwM.OyIbF7L6XB()) {
                SJowARcXwM2 = SJowARcXwM2.DxDJysLV5r(SJowARcXwM).HISPj7KHQ7(SJowARcXwM);
            } else if (!SJowARcXwM2.OooO0o().equals(this.eyd3OXAZgV)) {
                throw new IllegalArgumentException();
            }
        }
        return DxDJysLV5r(SJowARcXwM, SJowARcXwM2);
    }
}
