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

/* renamed from: oOOO0O0O.oOO0Oo00.OooOo0o  reason: case insensitive filesystem */
public final class C9010OooOo0o extends C8980DxDJysLV5r {
    /* access modifiers changed from: private */
    public static final C8982OooO0Oo[] SECP521R1_AFFINE_ZS = {new C9012OooOoO0(C8981HISPj7KHQ7.Wja3o2vx62)};
    private static final int SECP521R1_DEFAULT_COORDS = 2;
    public static final BigInteger SJowARcXwM = C9012OooOoO0.cWbN6pumKk;
    public final C8985OooO0oo cWbN6pumKk = new C8985OooO0oo(this, (C8982OooO0Oo) null, (C8982OooO0Oo) null, 14);

    public C9010OooOo0o() {
        super(SJowARcXwM);
        this.Wja3o2vx62 = new C9012OooOoO0(new BigInteger(1, C9200eyd3OXAZgV.eyd3OXAZgV("01FFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFC")));
        this.eyd3OXAZgV = new C9012OooOoO0(new BigInteger(1, C9200eyd3OXAZgV.eyd3OXAZgV("0051953EB9618E1C9A1F929A21A0B68540EEA2DA725B99B315F3B8B489918EF109E156193951EC7E937B1652C0BD3BB1BF073573DF883D2C34F1EF451FD46B503F00")));
        this.DxDJysLV5r = new BigInteger(1, C9200eyd3OXAZgV.eyd3OXAZgV("01FFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFA51868783BF2F966B7FCC0148F709A5D03BB5C9B8899C47AEBB6FB71E91386409"));
        this.BsUTWEAMAI = BigInteger.valueOf(1);
        this.R7N8DF4OVS = 2;
    }

    public final OooO DxDJysLV5r(C8982OooO0Oo oooO0Oo, C8982OooO0Oo oooO0Oo2) {
        return new C8985OooO0oo(this, oooO0Oo, oooO0Oo2, 14);
    }

    public final SJowARcXwM HISPj7KHQ7() {
        return new C9010OooOo0o();
    }

    public final OooO OooO00o() {
        return this.cWbN6pumKk;
    }

    public final boolean OooO0o(int i) {
        return i == 2;
    }

    public final C8982OooO0Oo OooO0o0(SecureRandom secureRandom) {
        int[] iArr = new int[17];
        do {
            byte[] bArr = new byte[68];
            do {
                secureRandom.nextBytes(bArr);
                C4651Wja3o2vx62.Oooo0O0(bArr, iArr, 17);
                iArr[16] = iArr[16] & 511;
            } while (oOOO0O0O.oOO0OoO0.SJowARcXwM.OooOO0o(iArr, OooOo.HISPj7KHQ7, 17) == 0);
        } while (OooOo.DxDJysLV5r(iArr) != 0);
        return new C9012OooOoO0(iArr);
    }

    public final int OyIbF7L6XB() {
        return SJowARcXwM.bitLength();
    }

    public final C8982OooO0Oo SJowARcXwM(BigInteger bigInteger) {
        return new C9012OooOoO0(bigInteger);
    }

    public final HISPj7KHQ7 Wja3o2vx62(OooO[] oooOArr, int i) {
        int[] iArr = new int[(i * 34)];
        int i2 = 0;
        for (int i3 = 0; i3 < i; i3++) {
            OooO oooO = oooOArr[i3];
            System.arraycopy(((C9012OooOoO0) oooO.Wja3o2vx62).R7N8DF4OVS, 0, iArr, i2, 17);
            System.arraycopy(((C9012OooOoO0) oooO.eyd3OXAZgV).R7N8DF4OVS, 0, iArr, i2 + 17, 17);
            i2 += 34;
        }
        return new C8991HISPj7KHQ7(this, i, iArr, 13);
    }
}
