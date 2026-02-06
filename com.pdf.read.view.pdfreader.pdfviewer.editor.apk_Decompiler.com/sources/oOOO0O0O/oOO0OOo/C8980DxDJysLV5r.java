package oOOO0O0O.oOO0OOo;

import java.math.BigInteger;
import java.security.SecureRandom;
import oOOO0O0O.oOOO00oO.C9195eyd3OXAZgV;

/* renamed from: oOOO0O0O.oOO0OOo.DxDJysLV5r  reason: case insensitive filesystem */
public abstract class C8980DxDJysLV5r extends SJowARcXwM {
    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public C8980DxDJysLV5r(java.math.BigInteger r4) {
        /*
            r3 = this;
            oOOO0O0O.oOO0Oo.BsUTWEAMAI r0 = oOOO0O0O.oOO0Oo.C8998Wja3o2vx62.HISPj7KHQ7
            int r0 = r4.bitLength()
            int r1 = r4.signum()
            if (r1 <= 0) goto L_0x002b
            r1 = 2
            if (r0 < r1) goto L_0x002b
            r2 = 3
            if (r0 >= r2) goto L_0x0021
            int r0 = oOOO0O0O.oOOO00oO.C9195eyd3OXAZgV.BsUTWEAMAI(r4)
            if (r0 == r1) goto L_0x001e
            if (r0 == r2) goto L_0x001b
            goto L_0x0021
        L_0x001b:
            oOOO0O0O.oOO0Oo.BsUTWEAMAI r4 = oOOO0O0O.oOO0Oo.C8998Wja3o2vx62.Wja3o2vx62
            goto L_0x0027
        L_0x001e:
            oOOO0O0O.oOO0Oo.BsUTWEAMAI r4 = oOOO0O0O.oOO0Oo.C8998Wja3o2vx62.HISPj7KHQ7
            goto L_0x0027
        L_0x0021:
            oOOO0O0O.oOO0Oo.BsUTWEAMAI r0 = new oOOO0O0O.oOO0Oo.BsUTWEAMAI
            r0.<init>(r4)
            r4 = r0
        L_0x0027:
            r3.<init>(r4)
            return
        L_0x002b:
            java.lang.IllegalArgumentException r4 = new java.lang.IllegalArgumentException
            java.lang.String r0 = "'characteristic' must be >= 2"
            r4.<init>(r0)
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.oOO0OOo.C8980DxDJysLV5r.<init>(java.math.BigInteger):void");
    }

    public C8982OooO0Oo OooO0o0(SecureRandom secureRandom) {
        BigInteger Wja3o2vx62;
        BigInteger Wja3o2vx622 = this.HISPj7KHQ7.Wja3o2vx62();
        while (true) {
            Wja3o2vx62 = C9195eyd3OXAZgV.Wja3o2vx62(Wja3o2vx622.bitLength(), secureRandom);
            if (Wja3o2vx62.signum() > 0 && Wja3o2vx62.compareTo(Wja3o2vx622) < 0) {
                break;
            }
        }
        C8982OooO0Oo SJowARcXwM = SJowARcXwM(Wja3o2vx62);
        while (true) {
            BigInteger Wja3o2vx623 = C9195eyd3OXAZgV.Wja3o2vx62(Wja3o2vx622.bitLength(), secureRandom);
            if (Wja3o2vx623.signum() > 0 && Wja3o2vx623.compareTo(Wja3o2vx622) < 0) {
                return SJowARcXwM.OooO00o(SJowARcXwM(Wja3o2vx623));
            }
        }
    }

    public final OooO R7N8DF4OVS(int i, BigInteger bigInteger) {
        C8982OooO0Oo SJowARcXwM = SJowARcXwM(bigInteger);
        C8982OooO0Oo OooO0o0 = SJowARcXwM.OooO0o().HISPj7KHQ7(this.Wja3o2vx62).OooO00o(SJowARcXwM).HISPj7KHQ7(this.eyd3OXAZgV).OooO0o0();
        if (OooO0o0 != null) {
            boolean OooOO0 = OooO0o0.OooOO0();
            boolean z = true;
            if (i != 1) {
                z = false;
            }
            if (OooOO0 != z) {
                OooO0o0 = OooO0o0.OooO0Oo();
            }
            return DxDJysLV5r(SJowARcXwM, OooO0o0);
        }
        throw new IllegalArgumentException("Invalid point compression");
    }
}
