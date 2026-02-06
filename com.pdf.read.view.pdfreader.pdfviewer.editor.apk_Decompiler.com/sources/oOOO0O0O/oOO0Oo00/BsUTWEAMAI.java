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
import oOOO0O0O.oOO0OoO0.DxDJysLV5r;
import oOOO0O0O.oOOO00oo.C9200eyd3OXAZgV;

public final class BsUTWEAMAI extends C8980DxDJysLV5r {
    /* access modifiers changed from: private */
    public static final C8982OooO0Oo[] SECP160R1_AFFINE_ZS = {new cWbN6pumKk(C8981HISPj7KHQ7.Wja3o2vx62)};
    private static final int SECP160R1_DEFAULT_COORDS = 2;
    public static final BigInteger SJowARcXwM = cWbN6pumKk.cWbN6pumKk;
    public final C8985OooO0oo cWbN6pumKk = new C8985OooO0oo(this, (C8982OooO0Oo) null, (C8982OooO0Oo) null, 5);

    public BsUTWEAMAI() {
        super(SJowARcXwM);
        this.Wja3o2vx62 = new cWbN6pumKk(new BigInteger(1, C9200eyd3OXAZgV.eyd3OXAZgV("FFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFF7FFFFFFC")));
        this.eyd3OXAZgV = new cWbN6pumKk(new BigInteger(1, C9200eyd3OXAZgV.eyd3OXAZgV("1C97BEFC54BD7A8B65ACF89F81D4D4ADC565FA45")));
        this.DxDJysLV5r = new BigInteger(1, C9200eyd3OXAZgV.eyd3OXAZgV("0100000000000000000001F4C8F927AED3CA752257"));
        this.BsUTWEAMAI = BigInteger.valueOf(1);
        this.R7N8DF4OVS = 2;
    }

    public final OooO DxDJysLV5r(C8982OooO0Oo oooO0Oo, C8982OooO0Oo oooO0Oo2) {
        return new C8985OooO0oo(this, oooO0Oo, oooO0Oo2, 5);
    }

    public final SJowARcXwM HISPj7KHQ7() {
        return new BsUTWEAMAI();
    }

    public final OooO OooO00o() {
        return this.cWbN6pumKk;
    }

    public final boolean OooO0o(int i) {
        return i == 2;
    }

    public final C8982OooO0Oo OooO0o0(SecureRandom secureRandom) {
        int[] iArr = new int[5];
        do {
            byte[] bArr = new byte[20];
            do {
                secureRandom.nextBytes(bArr);
                C4651Wja3o2vx62.Oooo0O0(bArr, iArr, 5);
            } while (oOOO0O0O.oOO0OoO0.SJowARcXwM.OooOO0o(iArr, R7N8DF4OVS.HISPj7KHQ7, 5) == 0);
        } while (R7N8DF4OVS.HISPj7KHQ7(iArr) != 0);
        return new cWbN6pumKk(iArr);
    }

    public final int OyIbF7L6XB() {
        return SJowARcXwM.bitLength();
    }

    public final C8982OooO0Oo SJowARcXwM(BigInteger bigInteger) {
        return new cWbN6pumKk(bigInteger);
    }

    public final HISPj7KHQ7 Wja3o2vx62(OooO[] oooOArr, int i) {
        int[] iArr = new int[(i * 10)];
        int i2 = 0;
        for (int i3 = 0; i3 < i; i3++) {
            OooO oooO = oooOArr[i3];
            DxDJysLV5r.eyd3OXAZgV(((cWbN6pumKk) oooO.Wja3o2vx62).R7N8DF4OVS, iArr, i2);
            DxDJysLV5r.eyd3OXAZgV(((cWbN6pumKk) oooO.eyd3OXAZgV).R7N8DF4OVS, iArr, i2 + 5);
            i2 += 10;
        }
        return new C8991HISPj7KHQ7(this, i, iArr, 4);
    }
}
