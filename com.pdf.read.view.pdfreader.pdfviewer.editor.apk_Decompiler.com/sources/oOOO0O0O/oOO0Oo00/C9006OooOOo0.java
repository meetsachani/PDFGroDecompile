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
import oOOO0O0O.oOO0OoO0.cWbN6pumKk;
import oOOO0O0O.oOOO00oo.C9200eyd3OXAZgV;

/* renamed from: oOOO0O0O.oOO0Oo00.OooOOo0  reason: case insensitive filesystem */
public final class C9006OooOOo0 extends C8980DxDJysLV5r {
    /* access modifiers changed from: private */
    public static final C8982OooO0Oo[] SECP256R1_AFFINE_ZS = {new C9007OooOOoo(C8981HISPj7KHQ7.Wja3o2vx62)};
    private static final int SECP256R1_DEFAULT_COORDS = 2;
    public static final BigInteger SJowARcXwM = C9007OooOOoo.cWbN6pumKk;
    public final C8985OooO0oo cWbN6pumKk = new C8985OooO0oo(this, (C8982OooO0Oo) null, (C8982OooO0Oo) null, 12);

    public C9006OooOOo0() {
        super(SJowARcXwM);
        this.Wja3o2vx62 = new C9007OooOOoo(new BigInteger(1, C9200eyd3OXAZgV.eyd3OXAZgV("FFFFFFFF00000001000000000000000000000000FFFFFFFFFFFFFFFFFFFFFFFC")));
        this.eyd3OXAZgV = new C9007OooOOoo(new BigInteger(1, C9200eyd3OXAZgV.eyd3OXAZgV("5AC635D8AA3A93E7B3EBBD55769886BC651D06B0CC53B0F63BCE3C3E27D2604B")));
        this.DxDJysLV5r = new BigInteger(1, C9200eyd3OXAZgV.eyd3OXAZgV("FFFFFFFF00000000FFFFFFFFFFFFFFFFBCE6FAADA7179E84F3B9CAC2FC632551"));
        this.BsUTWEAMAI = BigInteger.valueOf(1);
        this.R7N8DF4OVS = 2;
    }

    public final OooO DxDJysLV5r(C8982OooO0Oo oooO0Oo, C8982OooO0Oo oooO0Oo2) {
        return new C8985OooO0oo(this, oooO0Oo, oooO0Oo2, 12);
    }

    public final SJowARcXwM HISPj7KHQ7() {
        return new C9006OooOOo0();
    }

    public final OooO OooO00o() {
        return this.cWbN6pumKk;
    }

    public final boolean OooO0o(int i) {
        return i == 2;
    }

    public final C8982OooO0Oo OooO0o0(SecureRandom secureRandom) {
        int[] iArr = new int[8];
        do {
            byte[] bArr = new byte[32];
            do {
                secureRandom.nextBytes(bArr);
                C4651Wja3o2vx62.Oooo0O0(bArr, iArr, 8);
            } while (oOOO0O0O.oOO0OoO0.SJowARcXwM.OooOO0o(iArr, C9005OooOOo.HISPj7KHQ7, 8) == 0);
        } while (C9005OooOOo.Wja3o2vx62(iArr) != 0);
        return new C9007OooOOoo(iArr);
    }

    public final int OyIbF7L6XB() {
        return SJowARcXwM.bitLength();
    }

    public final C8982OooO0Oo SJowARcXwM(BigInteger bigInteger) {
        return new C9007OooOOoo(bigInteger);
    }

    public final HISPj7KHQ7 Wja3o2vx62(OooO[] oooOArr, int i) {
        int[] iArr = new int[(i * 16)];
        int i2 = 0;
        for (int i3 = 0; i3 < i; i3++) {
            OooO oooO = oooOArr[i3];
            cWbN6pumKk.BsUTWEAMAI(((C9007OooOOoo) oooO.Wja3o2vx62).R7N8DF4OVS, iArr, i2);
            cWbN6pumKk.BsUTWEAMAI(((C9007OooOOoo) oooO.eyd3OXAZgV).R7N8DF4OVS, iArr, i2 + 8);
            i2 += 16;
        }
        return new C8991HISPj7KHQ7(this, i, iArr, 11);
    }
}
