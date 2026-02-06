package oOOO0O0O.oOO0Oo00;

import java.math.BigInteger;
import oOOO0O0O.o00O00O.HISPj7KHQ7;
import oOOO0O0O.o0OoooOo.C5505OooOOO0;
import oOOO0O0O.oOO0OOo.C8981HISPj7KHQ7;
import oOOO0O0O.oOO0OOo.C8982OooO0Oo;
import oOOO0O0O.oOO0OOo.C8989eyd3OXAZgV;
import oOOO0O0O.oOO0OOo.OooO;
import oOOO0O0O.oOO0OOo.SJowARcXwM;
import oOOO0O0O.oOOO00oo.C9200eyd3OXAZgV;

public final class o0OoOo0 extends C8989eyd3OXAZgV {
    public static final C9042Oooooo OyIbF7L6XB;
    /* access modifiers changed from: private */
    public static final C8982OooO0Oo[] SECT571R1_AFFINE_ZS = {new C9042Oooooo(C8981HISPj7KHQ7.Wja3o2vx62)};
    private static final int SECT571R1_DEFAULT_COORDS = 6;
    public static final C9042Oooooo SJowARcXwM;
    public final C9014OooOoo cWbN6pumKk = new C9014OooOoo(this, (C8982OooO0Oo) null, (C8982OooO0Oo) null, 17);

    static {
        C9042Oooooo oooooo = new C9042Oooooo(new BigInteger(1, C9200eyd3OXAZgV.eyd3OXAZgV("02F40E7E2221F295DE297117B7F3D62F5C6A97FFCB8CEFF1CD6BA8CE4A9A18AD84FFABBD8EFA59332BE7AD6756A66E294AFD185A78FF12AA520E4DE739BACA0C7FFEFF7F2955727A")));
        SJowARcXwM = oooooo;
        OyIbF7L6XB = (C9042Oooooo) oooooo.OooO0o0();
    }

    public o0OoOo0() {
        super(571, 2, 5, 10);
        this.Wja3o2vx62 = new C9042Oooooo(BigInteger.valueOf(1));
        this.eyd3OXAZgV = SJowARcXwM;
        this.DxDJysLV5r = new BigInteger(1, C9200eyd3OXAZgV.eyd3OXAZgV("03FFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFE661CE18FF55987308059B186823851EC7DD9CA1161DE93D5174D66E8382E9BB2FE84E47"));
        this.BsUTWEAMAI = BigInteger.valueOf(2);
        this.R7N8DF4OVS = 6;
    }

    public final OooO DxDJysLV5r(C8982OooO0Oo oooO0Oo, C8982OooO0Oo oooO0Oo2) {
        return new C9014OooOoo(this, oooO0Oo, oooO0Oo2, 17);
    }

    public final SJowARcXwM HISPj7KHQ7() {
        return new o0OoOo0();
    }

    public final OooO OooO00o() {
        return this.cWbN6pumKk;
    }

    public final boolean OooO0o(int i) {
        return i == 6;
    }

    public final int OyIbF7L6XB() {
        return 571;
    }

    public final C8982OooO0Oo SJowARcXwM(BigInteger bigInteger) {
        return new C9042Oooooo(bigInteger);
    }

    public final HISPj7KHQ7 Wja3o2vx62(OooO[] oooOArr, int i) {
        long[] jArr = new long[(i * 18)];
        int i2 = 0;
        for (int i3 = 0; i3 < i; i3++) {
            OooO oooO = oooOArr[i3];
            C5505OooOOO0.Ooooo0o(i2, ((C9042Oooooo) oooO.Wja3o2vx62).R7N8DF4OVS, jArr);
            C5505OooOOO0.Ooooo0o(i2 + 9, ((C9042Oooooo) oooO.eyd3OXAZgV).R7N8DF4OVS, jArr);
            i2 += 18;
        }
        return new C9044OoooooO(this, i, jArr, 1);
    }
}
