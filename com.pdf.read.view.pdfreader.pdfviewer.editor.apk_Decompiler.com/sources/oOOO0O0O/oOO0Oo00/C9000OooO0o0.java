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

/* renamed from: oOOO0O0O.oOO0Oo00.OooO0o0  reason: case insensitive filesystem */
public final class C9000OooO0o0 extends C8980DxDJysLV5r {
    /* access modifiers changed from: private */
    public static final C8982OooO0Oo[] SECP192R1_AFFINE_ZS = {new C9001OooO0oO(C8981HISPj7KHQ7.Wja3o2vx62)};
    private static final int SECP192R1_DEFAULT_COORDS = 2;
    public static final BigInteger SJowARcXwM = C9001OooO0oO.cWbN6pumKk;
    public final C8985OooO0oo cWbN6pumKk = new C8985OooO0oo(this, (C8982OooO0Oo) null, (C8982OooO0Oo) null, 8);

    public C9000OooO0o0() {
        super(SJowARcXwM);
        this.Wja3o2vx62 = new C9001OooO0oO(new BigInteger(1, C9200eyd3OXAZgV.eyd3OXAZgV("FFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFEFFFFFFFFFFFFFFFC")));
        this.eyd3OXAZgV = new C9001OooO0oO(new BigInteger(1, C9200eyd3OXAZgV.eyd3OXAZgV("64210519E59C80E70FA7E9AB72243049FEB8DEECC146B9B1")));
        this.DxDJysLV5r = new BigInteger(1, C9200eyd3OXAZgV.eyd3OXAZgV("FFFFFFFFFFFFFFFFFFFFFFFF99DEF836146BC9B1B4D22831"));
        this.BsUTWEAMAI = BigInteger.valueOf(1);
        this.R7N8DF4OVS = 2;
    }

    public final OooO DxDJysLV5r(C8982OooO0Oo oooO0Oo, C8982OooO0Oo oooO0Oo2) {
        return new C8985OooO0oo(this, oooO0Oo, oooO0Oo2, 8);
    }

    public final SJowARcXwM HISPj7KHQ7() {
        return new C9000OooO0o0();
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
            } while (oOOO0O0O.oOO0OoO0.SJowARcXwM.OooOO0o(iArr, OooO0o.HISPj7KHQ7, 6) == 0);
        } while (OooO0o.Wja3o2vx62(iArr) != 0);
        return new C9001OooO0oO(iArr);
    }

    public final int OyIbF7L6XB() {
        return SJowARcXwM.bitLength();
    }

    public final C8982OooO0Oo SJowARcXwM(BigInteger bigInteger) {
        return new C9001OooO0oO(bigInteger);
    }

    public final HISPj7KHQ7 Wja3o2vx62(OooO[] oooOArr, int i) {
        int[] iArr = new int[(i * 12)];
        int i2 = 0;
        for (int i3 = 0; i3 < i; i3++) {
            OooO oooO = oooOArr[i3];
            BsUTWEAMAI.BsUTWEAMAI(((C9001OooO0oO) oooO.Wja3o2vx62).R7N8DF4OVS, iArr, i2);
            BsUTWEAMAI.BsUTWEAMAI(((C9001OooO0oO) oooO.eyd3OXAZgV).R7N8DF4OVS, iArr, i2 + 6);
            i2 += 12;
        }
        return new C8991HISPj7KHQ7(this, i, iArr, 7);
    }
}
