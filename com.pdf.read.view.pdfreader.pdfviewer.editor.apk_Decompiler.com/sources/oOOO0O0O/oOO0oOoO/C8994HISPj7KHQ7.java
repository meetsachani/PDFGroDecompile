package oOOO0O0O.oOO0OOoo;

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

/* renamed from: oOOO0O0O.oOO0OOoo.HISPj7KHQ7  reason: case insensitive filesystem */
public final class C8994HISPj7KHQ7 extends C8980DxDJysLV5r {
    public static final BigInteger SJowARcXwM = C8996eyd3OXAZgV.cWbN6pumKk;
    /* access modifiers changed from: private */
    public static final C8982OooO0Oo[] SM2P256V1_AFFINE_ZS = {new C8996eyd3OXAZgV(C8981HISPj7KHQ7.Wja3o2vx62)};
    private static final int SM2P256V1_DEFAULT_COORDS = 2;
    public final C8985OooO0oo cWbN6pumKk = new C8985OooO0oo(this, (C8982OooO0Oo) null, (C8982OooO0Oo) null, 2);

    public C8994HISPj7KHQ7() {
        super(SJowARcXwM);
        this.Wja3o2vx62 = new C8996eyd3OXAZgV(new BigInteger(1, C9200eyd3OXAZgV.eyd3OXAZgV("FFFFFFFEFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFF00000000FFFFFFFFFFFFFFFC")));
        this.eyd3OXAZgV = new C8996eyd3OXAZgV(new BigInteger(1, C9200eyd3OXAZgV.eyd3OXAZgV("28E9FA9E9D9F5E344D5A9E4BCF6509A7F39789F515AB8F92DDBCBD414D940E93")));
        this.DxDJysLV5r = new BigInteger(1, C9200eyd3OXAZgV.eyd3OXAZgV("FFFFFFFEFFFFFFFFFFFFFFFFFFFFFFFF7203DF6B21C6052B53BBF40939D54123"));
        this.BsUTWEAMAI = BigInteger.valueOf(1);
        this.R7N8DF4OVS = 2;
    }

    public final OooO DxDJysLV5r(C8982OooO0Oo oooO0Oo, C8982OooO0Oo oooO0Oo2) {
        return new C8985OooO0oo(this, oooO0Oo, oooO0Oo2, 2);
    }

    public final SJowARcXwM HISPj7KHQ7() {
        return new C8994HISPj7KHQ7();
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
            } while (oOOO0O0O.oOO0OoO0.SJowARcXwM.OooOO0o(iArr, C8995Wja3o2vx62.HISPj7KHQ7, 8) == 0);
        } while (C8995Wja3o2vx62.eyd3OXAZgV(iArr) != 0);
        return new C8996eyd3OXAZgV(iArr);
    }

    public final int OyIbF7L6XB() {
        return SJowARcXwM.bitLength();
    }

    public final C8982OooO0Oo SJowARcXwM(BigInteger bigInteger) {
        return new C8996eyd3OXAZgV(bigInteger);
    }

    public final HISPj7KHQ7 Wja3o2vx62(OooO[] oooOArr, int i) {
        int[] iArr = new int[(i * 16)];
        int i2 = 0;
        for (int i3 = 0; i3 < i; i3++) {
            OooO oooO = oooOArr[i3];
            cWbN6pumKk.BsUTWEAMAI(((C8996eyd3OXAZgV) oooO.Wja3o2vx62).R7N8DF4OVS, iArr, i2);
            cWbN6pumKk.BsUTWEAMAI(((C8996eyd3OXAZgV) oooO.eyd3OXAZgV).R7N8DF4OVS, iArr, i2 + 8);
            i2 += 16;
        }
        return new C8991HISPj7KHQ7(this, i, iArr, 1);
    }
}
