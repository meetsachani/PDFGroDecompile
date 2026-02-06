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
import oOOO0O0O.oOOO00oo.C9200eyd3OXAZgV;

public final class OooOo00 extends C8980DxDJysLV5r {
    /* access modifiers changed from: private */
    public static final C8982OooO0Oo[] SECP384R1_AFFINE_ZS = {new C9009OooOo0O(C8981HISPj7KHQ7.Wja3o2vx62)};
    private static final int SECP384R1_DEFAULT_COORDS = 2;
    public static final BigInteger SJowARcXwM = C9009OooOo0O.cWbN6pumKk;
    public final C8985OooO0oo cWbN6pumKk = new C8985OooO0oo(this, (C8982OooO0Oo) null, (C8982OooO0Oo) null, 13);

    public OooOo00() {
        super(SJowARcXwM);
        this.Wja3o2vx62 = new C9009OooOo0O(new BigInteger(1, C9200eyd3OXAZgV.eyd3OXAZgV("FFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFEFFFFFFFF0000000000000000FFFFFFFC")));
        this.eyd3OXAZgV = new C9009OooOo0O(new BigInteger(1, C9200eyd3OXAZgV.eyd3OXAZgV("B3312FA7E23EE7E4988E056BE3F82D19181D9C6EFE8141120314088F5013875AC656398D8A2ED19D2A85C8EDD3EC2AEF")));
        this.DxDJysLV5r = new BigInteger(1, C9200eyd3OXAZgV.eyd3OXAZgV("FFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFC7634D81F4372DDF581A0DB248B0A77AECEC196ACCC52973"));
        this.BsUTWEAMAI = BigInteger.valueOf(1);
        this.R7N8DF4OVS = 2;
    }

    public final OooO DxDJysLV5r(C8982OooO0Oo oooO0Oo, C8982OooO0Oo oooO0Oo2) {
        return new C8985OooO0oo(this, oooO0Oo, oooO0Oo2, 13);
    }

    public final SJowARcXwM HISPj7KHQ7() {
        return new OooOo00();
    }

    public final OooO OooO00o() {
        return this.cWbN6pumKk;
    }

    public final boolean OooO0o(int i) {
        return i == 2;
    }

    public final C8982OooO0Oo OooO0o0(SecureRandom secureRandom) {
        int[] iArr = new int[12];
        do {
            byte[] bArr = new byte[48];
            do {
                secureRandom.nextBytes(bArr);
                C4651Wja3o2vx62.Oooo0O0(bArr, iArr, 12);
            } while (oOOO0O0O.oOO0OoO0.SJowARcXwM.OooOO0o(iArr, C9008OooOo0.HISPj7KHQ7, 12) == 0);
        } while (C9008OooOo0.eyd3OXAZgV(iArr) != 0);
        return new C9009OooOo0O(iArr);
    }

    public final int OyIbF7L6XB() {
        return SJowARcXwM.bitLength();
    }

    public final C8982OooO0Oo SJowARcXwM(BigInteger bigInteger) {
        return new C9009OooOo0O(bigInteger);
    }

    public final HISPj7KHQ7 Wja3o2vx62(OooO[] oooOArr, int i) {
        int[] iArr = new int[(i * 24)];
        int i2 = 0;
        for (int i3 = 0; i3 < i; i3++) {
            OooO oooO = oooOArr[i3];
            System.arraycopy(((C9009OooOo0O) oooO.Wja3o2vx62).R7N8DF4OVS, 0, iArr, i2, 12);
            System.arraycopy(((C9009OooOo0O) oooO.eyd3OXAZgV).R7N8DF4OVS, 0, iArr, i2 + 12, 12);
            i2 += 24;
        }
        return new C8991HISPj7KHQ7(this, i, iArr, 12);
    }
}
