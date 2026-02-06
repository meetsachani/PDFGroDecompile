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
import oOOO0O0O.oOO0OoO0.BsUTWEAMAI;
import oOOO0O0O.oOOO00oo.C9200eyd3OXAZgV;

public final class OooO0O0 extends C8980DxDJysLV5r {
    /* access modifiers changed from: private */
    public static final C8982OooO0Oo[] SECP192K1_AFFINE_ZS = {new C8999OooO0Oo(C8981HISPj7KHQ7.Wja3o2vx62)};
    private static final int SECP192K1_DEFAULT_COORDS = 2;
    public static final BigInteger SJowARcXwM = C8999OooO0Oo.cWbN6pumKk;
    public final C8985OooO0oo cWbN6pumKk = new C8985OooO0oo(this, (C8982OooO0Oo) null, (C8982OooO0Oo) null, 7);

    public OooO0O0() {
        super(SJowARcXwM);
        this.Wja3o2vx62 = new C8999OooO0Oo(C8981HISPj7KHQ7.HISPj7KHQ7);
        this.eyd3OXAZgV = new C8999OooO0Oo(BigInteger.valueOf(3));
        this.DxDJysLV5r = new BigInteger(1, C9200eyd3OXAZgV.eyd3OXAZgV("FFFFFFFFFFFFFFFFFFFFFFFE26F2FC170F69466A74DEFD8D"));
        this.BsUTWEAMAI = BigInteger.valueOf(1);
        this.R7N8DF4OVS = 2;
    }

    public final OooO DxDJysLV5r(C8982OooO0Oo oooO0Oo, C8982OooO0Oo oooO0Oo2) {
        return new C8985OooO0oo(this, oooO0Oo, oooO0Oo2, 7);
    }

    public final SJowARcXwM HISPj7KHQ7() {
        return new OooO0O0();
    }

    public final OooO OooO00o() {
        return this.cWbN6pumKk;
    }

    public final boolean OooO0o(int i) {
        return i == 2;
    }

    public final C8982OooO0Oo OooO0o0(SecureRandom secureRandom) {
        int[] iArr = new int[6];
        do {
            byte[] bArr = new byte[24];
            do {
                secureRandom.nextBytes(bArr);
                C4651Wja3o2vx62.Oooo0O0(bArr, iArr, 6);
            } while (oOOO0O0O.oOO0OoO0.SJowARcXwM.OooOO0o(iArr, OooO0OO.HISPj7KHQ7, 6) == 0);
        } while (OooO0OO.HISPj7KHQ7(iArr) != 0);
        return new C8999OooO0Oo(iArr);
    }

    public final int OyIbF7L6XB() {
        return SJowARcXwM.bitLength();
    }

    public final C8982OooO0Oo SJowARcXwM(BigInteger bigInteger) {
        return new C8999OooO0Oo(bigInteger);
    }

    public final HISPj7KHQ7 Wja3o2vx62(OooO[] oooOArr, int i) {
        int[] iArr = new int[(i * 12)];
        int i2 = 0;
        for (int i3 = 0; i3 < i; i3++) {
            OooO oooO = oooOArr[i3];
            BsUTWEAMAI.BsUTWEAMAI(((C8999OooO0Oo) oooO.Wja3o2vx62).R7N8DF4OVS, iArr, i2);
            BsUTWEAMAI.BsUTWEAMAI(((C8999OooO0Oo) oooO.eyd3OXAZgV).R7N8DF4OVS, iArr, i2 + 6);
            i2 += 12;
        }
        return new C8991HISPj7KHQ7(this, i, iArr, 6);
    }
}
