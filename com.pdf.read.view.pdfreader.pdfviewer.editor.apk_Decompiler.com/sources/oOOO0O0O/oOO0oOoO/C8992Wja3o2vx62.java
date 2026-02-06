package oOOO0O0O.oOO0OOoO;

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
import oOOO0O0O.oOO0OoO0.cWbN6pumKk;
import oOOO0O0O.oOOO00oo.C9200eyd3OXAZgV;

/* renamed from: oOOO0O0O.oOO0OOoO.Wja3o2vx62  reason: case insensitive filesystem */
public final class C8992Wja3o2vx62 extends C8980DxDJysLV5r {
    /* access modifiers changed from: private */
    public static final C8982OooO0Oo[] CURVE25519_AFFINE_ZS;
    private static final int CURVE25519_DEFAULT_COORDS = 4;
    private static final BigInteger C_a;
    private static final BigInteger C_b = new BigInteger(1, C9200eyd3OXAZgV.eyd3OXAZgV("7B425ED097B425ED097B425ED097B425ED097B425ED097B4260B5E9C7710C864"));
    public static final BigInteger SJowARcXwM = C8990DxDJysLV5r.cWbN6pumKk;
    public final C8985OooO0oo cWbN6pumKk = new C8985OooO0oo(this, (C8982OooO0Oo) null, (C8982OooO0Oo) null, 1);

    static {
        BigInteger bigInteger = new BigInteger(1, C9200eyd3OXAZgV.eyd3OXAZgV("2AAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAA984914A144"));
        C_a = bigInteger;
        CURVE25519_AFFINE_ZS = new C8982OooO0Oo[]{new C8990DxDJysLV5r(C8981HISPj7KHQ7.Wja3o2vx62), new C8990DxDJysLV5r(bigInteger)};
    }

    public C8992Wja3o2vx62() {
        super(SJowARcXwM);
        this.Wja3o2vx62 = new C8990DxDJysLV5r(C_a);
        this.eyd3OXAZgV = new C8990DxDJysLV5r(C_b);
        this.DxDJysLV5r = new BigInteger(1, C9200eyd3OXAZgV.eyd3OXAZgV("1000000000000000000000000000000014DEF9DEA2F79CD65812631A5CF5D3ED"));
        this.BsUTWEAMAI = BigInteger.valueOf(8);
        this.R7N8DF4OVS = 4;
    }

    public final OooO DxDJysLV5r(C8982OooO0Oo oooO0Oo, C8982OooO0Oo oooO0Oo2) {
        return new C8985OooO0oo(this, oooO0Oo, oooO0Oo2, 1);
    }

    public final SJowARcXwM HISPj7KHQ7() {
        return new C8992Wja3o2vx62();
    }

    public final OooO OooO00o() {
        return this.cWbN6pumKk;
    }

    public final boolean OooO0o(int i) {
        return i == 4;
    }

    public final C8982OooO0Oo OooO0o0(SecureRandom secureRandom) {
        int[] iArr = new int[8];
        do {
            byte[] bArr = new byte[32];
            do {
                secureRandom.nextBytes(bArr);
                C4651Wja3o2vx62.Oooo0O0(bArr, iArr, 8);
                iArr[7] = iArr[7] & Integer.MAX_VALUE;
            } while (oOOO0O0O.oOO0OoO0.SJowARcXwM.OooOO0o(iArr, C8993eyd3OXAZgV.HISPj7KHQ7, 8) == 0);
        } while (C8993eyd3OXAZgV.HISPj7KHQ7(iArr) != 0);
        return new C8990DxDJysLV5r(iArr);
    }

    public final int OyIbF7L6XB() {
        return SJowARcXwM.bitLength();
    }

    public final C8982OooO0Oo SJowARcXwM(BigInteger bigInteger) {
        return new C8990DxDJysLV5r(bigInteger);
    }

    public final HISPj7KHQ7 Wja3o2vx62(OooO[] oooOArr, int i) {
        int[] iArr = new int[(i * 16)];
        int i2 = 0;
        for (int i3 = 0; i3 < i; i3++) {
            OooO oooO = oooOArr[i3];
            cWbN6pumKk.BsUTWEAMAI(((C8990DxDJysLV5r) oooO.Wja3o2vx62).R7N8DF4OVS, iArr, i2);
            cWbN6pumKk.BsUTWEAMAI(((C8990DxDJysLV5r) oooO.eyd3OXAZgV).R7N8DF4OVS, iArr, i2 + 8);
            i2 += 16;
        }
        return new C8991HISPj7KHQ7(this, i, iArr, 0);
    }
}
