package oOOO0O0O.oOO0Oo00;

import java.math.BigInteger;
import java.security.SecureRandom;
import oOOO0O0O.o0Oo0Oo.C4651Wja3o2vx62;
import oOOO0O0O.oOO0OOo.C8980DxDJysLV5r;
import oOOO0O0O.oOO0OOo.C8981HISPj7KHQ7;
import oOOO0O0O.oOO0OOo.C8982OooO0Oo;
import oOOO0O0O.oOO0OOo.C8985OooO0oo;
import oOOO0O0O.oOO0OOo.OooO;
import oOOO0O0O.oOO0OOo.SJowARcXwM;
import oOOO0O0O.oOO0OOoO.C8991HISPj7KHQ7;
import oOOO0O0O.oOO0OoO0.eyd3OXAZgV;
import oOOO0O0O.oOOO00oo.C9200eyd3OXAZgV;

public final class HISPj7KHQ7 extends C8980DxDJysLV5r {
    /* access modifiers changed from: private */
    public static final C8982OooO0Oo[] SECP128R1_AFFINE_ZS = {new eyd3OXAZgV(C8981HISPj7KHQ7.Wja3o2vx62)};
    private static final int SECP128R1_DEFAULT_COORDS = 2;
    public static final BigInteger SJowARcXwM = eyd3OXAZgV.cWbN6pumKk;
    public final C8985OooO0oo cWbN6pumKk = new C8985OooO0oo(this, (C8982OooO0Oo) null, (C8982OooO0Oo) null, 3);

    public HISPj7KHQ7() {
        super(SJowARcXwM);
        this.Wja3o2vx62 = new eyd3OXAZgV(new BigInteger(1, C9200eyd3OXAZgV.eyd3OXAZgV("FFFFFFFDFFFFFFFFFFFFFFFFFFFFFFFC")));
        this.eyd3OXAZgV = new eyd3OXAZgV(new BigInteger(1, C9200eyd3OXAZgV.eyd3OXAZgV("E87579C11079F43DD824993C2CEE5ED3")));
        this.DxDJysLV5r = new BigInteger(1, C9200eyd3OXAZgV.eyd3OXAZgV("FFFFFFFE0000000075A30D1B9038A115"));
        this.BsUTWEAMAI = BigInteger.valueOf(1);
        this.R7N8DF4OVS = 2;
    }

    public final OooO DxDJysLV5r(C8982OooO0Oo oooO0Oo, C8982OooO0Oo oooO0Oo2) {
        return new C8985OooO0oo(this, oooO0Oo, oooO0Oo2, 3);
    }

    public final SJowARcXwM HISPj7KHQ7() {
        return new HISPj7KHQ7();
    }

    public final OooO OooO00o() {
        return this.cWbN6pumKk;
    }

    public final boolean OooO0o(int i) {
        return i == 2;
    }

    public final C8982OooO0Oo OooO0o0(SecureRandom secureRandom) {
        int[] iArr = new int[4];
        do {
            byte[] bArr = new byte[16];
            do {
                secureRandom.nextBytes(bArr);
                C4651Wja3o2vx62.Oooo0O0(bArr, iArr, 4);
            } while (oOOO0O0O.oOO0OoO0.SJowARcXwM.OooOO0o(iArr, Wja3o2vx62.HISPj7KHQ7, 4) == 0);
        } while (Wja3o2vx62.eyd3OXAZgV(iArr) != 0);
        return new eyd3OXAZgV(iArr);
    }

    public final int OyIbF7L6XB() {
        return SJowARcXwM.bitLength();
    }

    public final C8982OooO0Oo SJowARcXwM(BigInteger bigInteger) {
        return new eyd3OXAZgV(bigInteger);
    }

    public final oOOO0O0O.o00O00O.HISPj7KHQ7 Wja3o2vx62(OooO[] oooOArr, int i) {
        int[] iArr = new int[(i * 8)];
        int i2 = 0;
        for (int i3 = 0; i3 < i; i3++) {
            OooO oooO = oooOArr[i3];
            eyd3OXAZgV.Wja3o2vx62(((eyd3OXAZgV) oooO.Wja3o2vx62).R7N8DF4OVS, iArr, i2);
            eyd3OXAZgV.Wja3o2vx62(((eyd3OXAZgV) oooO.eyd3OXAZgV).R7N8DF4OVS, iArr, i2 + 4);
            i2 += 8;
        }
        return new C8991HISPj7KHQ7(this, i, iArr, 2);
    }
}
