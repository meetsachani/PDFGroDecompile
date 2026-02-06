package oOOO0O0O.oOO0Oo00;

import java.math.BigInteger;
import oOOO0O0O.o00O00O.HISPj7KHQ7;
import oOOO0O0O.o0O000oo.C3607eyd3OXAZgV;
import oOOO0O0O.oOO0OOo.C8981HISPj7KHQ7;
import oOOO0O0O.oOO0OOo.C8982OooO0Oo;
import oOOO0O0O.oOO0OOo.C8989eyd3OXAZgV;
import oOOO0O0O.oOO0OOo.OooO;
import oOOO0O0O.oOO0OOo.SJowARcXwM;
import oOOO0O0O.oOO0OOoO.C8991HISPj7KHQ7;
import oOOO0O0O.oOOO00oo.C9200eyd3OXAZgV;

/* renamed from: oOOO0O0O.oOO0Oo00.Ooooo00  reason: case insensitive filesystem */
public final class C9037Ooooo00 extends C8989eyd3OXAZgV {
    /* access modifiers changed from: private */
    public static final C8982OooO0Oo[] SECT283R1_AFFINE_ZS = {new C9035OoooOoO(C8981HISPj7KHQ7.Wja3o2vx62)};
    private static final int SECT283R1_DEFAULT_COORDS = 6;
    public final C9014OooOoo cWbN6pumKk = new C9014OooOoo(this, (C8982OooO0Oo) null, (C8982OooO0Oo) null, 13);

    public C9037Ooooo00() {
        super(283, 5, 7, 12);
        this.Wja3o2vx62 = new C9035OoooOoO(BigInteger.valueOf(1));
        this.eyd3OXAZgV = new C9035OoooOoO(new BigInteger(1, C9200eyd3OXAZgV.eyd3OXAZgV("027B680AC8B8596DA5A4AF8A19A0303FCA97FD7645309FA2A581485AF6263E313B79A2F5")));
        this.DxDJysLV5r = new BigInteger(1, C9200eyd3OXAZgV.eyd3OXAZgV("03FFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFEF90399660FC938A90165B042A7CEFADB307"));
        this.BsUTWEAMAI = BigInteger.valueOf(2);
        this.R7N8DF4OVS = 6;
    }

    public final OooO DxDJysLV5r(C8982OooO0Oo oooO0Oo, C8982OooO0Oo oooO0Oo2) {
        return new C9014OooOoo(this, oooO0Oo, oooO0Oo2, 13);
    }

    public final SJowARcXwM HISPj7KHQ7() {
        return new C9037Ooooo00();
    }

    public final OooO OooO00o() {
        return this.cWbN6pumKk;
    }

    public final boolean OooO0o(int i) {
        return i == 6;
    }

    public final int OyIbF7L6XB() {
        return 283;
    }

    public final C8982OooO0Oo SJowARcXwM(BigInteger bigInteger) {
        return new C9035OoooOoO(bigInteger);
    }

    public final HISPj7KHQ7 Wja3o2vx62(OooO[] oooOArr, int i) {
        long[] jArr = new long[(i * 10)];
        int i2 = 0;
        for (int i3 = 0; i3 < i; i3++) {
            OooO oooO = oooOArr[i3];
            C3607eyd3OXAZgV.OooOOo0(i2, ((C9035OoooOoO) oooO.Wja3o2vx62).R7N8DF4OVS, jArr);
            C3607eyd3OXAZgV.OooOOo0(i2 + 5, ((C9035OoooOoO) oooO.eyd3OXAZgV).R7N8DF4OVS, jArr);
            i2 += 10;
        }
        return new C8991HISPj7KHQ7(this, i, jArr, 27);
    }
}
