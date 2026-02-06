package oOOO0O0O.oOO0Oo00;

import java.math.BigInteger;
import java.security.SecureRandom;
import oOOO0O0O.o00O00O.HISPj7KHQ7;
import oOOO0O0O.o0Oo0Oo.C4651Wja3o2vx62;
import oOOO0O0O.oOO0OOo.C8980DxDJysLV5r;
import oOOO0O0O.oOO0OOo.C8981HISPj7KHQ7;
import oOOO0O0O.oOO0OOo.C8982OooO0Oo;
import oOOO0O0O.oOO0OOo.C8985OooO0oo;
import oOOO0O0O.oOO0OOo.OooO;
import oOOO0O0O.oOO0OOo.SJowARcXwM;
import oOOO0O0O.oOO0OOoO.C8991HISPj7KHQ7;
import oOOO0O0O.oOO0OoO0.R7N8DF4OVS;
import oOOO0O0O.oOOO00oo.C9200eyd3OXAZgV;

public final class OooOO0O extends C8980DxDJysLV5r {
    /* access modifiers changed from: private */
    public static final C8982OooO0Oo[] SECP224R1_AFFINE_ZS = {new OooOOO0(C8981HISPj7KHQ7.Wja3o2vx62)};
    private static final int SECP224R1_DEFAULT_COORDS = 2;
    public static final BigInteger SJowARcXwM = OooOOO0.cWbN6pumKk;
    public final C8985OooO0oo cWbN6pumKk = new C8985OooO0oo(this, (C8982OooO0Oo) null, (C8982OooO0Oo) null, 10);

    public OooOO0O() {
        super(SJowARcXwM);
        this.Wja3o2vx62 = new OooOOO0(new BigInteger(1, C9200eyd3OXAZgV.eyd3OXAZgV("FFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFEFFFFFFFFFFFFFFFFFFFFFFFE")));
        this.eyd3OXAZgV = new OooOOO0(new BigInteger(1, C9200eyd3OXAZgV.eyd3OXAZgV("B4050A850C04B3ABF54132565044B0B7D7BFD8BA270B39432355FFB4")));
        this.DxDJysLV5r = new BigInteger(1, C9200eyd3OXAZgV.eyd3OXAZgV("FFFFFFFFFFFFFFFFFFFFFFFFFFFF16A2E0B8F03E13DD29455C5C2A3D"));
        this.BsUTWEAMAI = BigInteger.valueOf(1);
        this.R7N8DF4OVS = 2;
    }

    public final OooO DxDJysLV5r(C8982OooO0Oo oooO0Oo, C8982OooO0Oo oooO0Oo2) {
        return new C8985OooO0oo(this, oooO0Oo, oooO0Oo2, 10);
    }

    public final SJowARcXwM HISPj7KHQ7() {
        return new OooOO0O();
    }

    public final OooO OooO00o() {
        return this.cWbN6pumKk;
    }

    public final boolean OooO0o(int i) {
        return i == 2;
    }

    public final C8982OooO0Oo OooO0o0(SecureRandom secureRandom) {
        int[] iArr = new int[7];
        do {
            byte[] bArr = new byte[28];
            do {
                secureRandom.nextBytes(bArr);
                C4651Wja3o2vx62.Oooo0O0(bArr, iArr, 7);
            } while (oOOO0O0O.oOO0OoO0.SJowARcXwM.OooOO0o(iArr, C9003OooOO0o.HISPj7KHQ7, 7) == 0);
        } while (C9003OooOO0o.eyd3OXAZgV(iArr) != 0);
        return new OooOOO0(iArr);
    }

    public final int OyIbF7L6XB() {
        return SJowARcXwM.bitLength();
    }

    public final C8982OooO0Oo SJowARcXwM(BigInteger bigInteger) {
        return new OooOOO0(bigInteger);
    }

    public final HISPj7KHQ7 Wja3o2vx62(OooO[] oooOArr, int i) {
        int[] iArr = new int[(i * 14)];
        int i2 = 0;
        for (int i3 = 0; i3 < i; i3++) {
            OooO oooO = oooOArr[i3];
            R7N8DF4OVS.DxDJysLV5r(((OooOOO0) oooO.Wja3o2vx62).R7N8DF4OVS, iArr, i2);
            R7N8DF4OVS.DxDJysLV5r(((OooOOO0) oooO.eyd3OXAZgV).R7N8DF4OVS, iArr, i2 + 7);
            i2 += 14;
        }
        return new C8991HISPj7KHQ7(this, i, iArr, 9);
    }
}
