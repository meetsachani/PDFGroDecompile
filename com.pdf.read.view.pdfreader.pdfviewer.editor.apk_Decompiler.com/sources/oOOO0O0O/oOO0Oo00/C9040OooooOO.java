package oOOO0O0O.oOO0Oo00;

import java.math.BigInteger;
import oOOO0O0O.o00O00O.HISPj7KHQ7;
import oOOO0O0O.o0Oo0Oo.C4651Wja3o2vx62;
import oOOO0O0O.oOO0OOo.C8981HISPj7KHQ7;
import oOOO0O0O.oOO0OOo.C8982OooO0Oo;
import oOOO0O0O.oOO0OOo.C8989eyd3OXAZgV;
import oOOO0O0O.oOO0OOo.OooO;
import oOOO0O0O.oOO0OOo.SJowARcXwM;
import oOOO0O0O.oOO0OOoO.C8991HISPj7KHQ7;
import oOOO0O0O.oOOO00oo.C9200eyd3OXAZgV;

/* renamed from: oOOO0O0O.oOO0Oo00.OooooOO  reason: case insensitive filesystem */
public final class C9040OooooOO extends C8989eyd3OXAZgV {
    /* access modifiers changed from: private */
    public static final C8982OooO0Oo[] SECT409K1_AFFINE_ZS = {new C9039OooooO0(C8981HISPj7KHQ7.Wja3o2vx62)};
    private static final int SECT409K1_DEFAULT_COORDS = 6;
    public final C9014OooOoo cWbN6pumKk = new C9014OooOoo(this, (C8982OooO0Oo) null, (C8982OooO0Oo) null, 14);

    public C9040OooooOO() {
        super(409, 87, 0, 0);
        this.Wja3o2vx62 = new C9039OooooO0(BigInteger.valueOf(0));
        this.eyd3OXAZgV = new C9039OooooO0(BigInteger.valueOf(1));
        this.DxDJysLV5r = new BigInteger(1, C9200eyd3OXAZgV.eyd3OXAZgV("7FFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFE5F83B2D4EA20400EC4557D5ED3E3E7CA5B4B5C83B8E01E5FCF"));
        this.BsUTWEAMAI = BigInteger.valueOf(4);
        this.R7N8DF4OVS = 6;
    }

    public final OooO DxDJysLV5r(C8982OooO0Oo oooO0Oo, C8982OooO0Oo oooO0Oo2) {
        return new C9014OooOoo(this, oooO0Oo, oooO0Oo2, 14);
    }

    public final SJowARcXwM HISPj7KHQ7() {
        return new C9040OooooOO();
    }

    public final OooO OooO00o() {
        return this.cWbN6pumKk;
    }

    public final boolean OooO0o(int i) {
        return i == 6;
    }

    public final int OyIbF7L6XB() {
        return 409;
    }

    public final C8982OooO0Oo SJowARcXwM(BigInteger bigInteger) {
        return new C9039OooooO0(bigInteger);
    }

    public final HISPj7KHQ7 Wja3o2vx62(OooO[] oooOArr, int i) {
        long[] jArr = new long[(i * 14)];
        int i2 = 0;
        for (int i3 = 0; i3 < i; i3++) {
            OooO oooO = oooOArr[i3];
            C4651Wja3o2vx62.OooOOOo(i2, ((C9039OooooO0) oooO.Wja3o2vx62).R7N8DF4OVS, jArr);
            C4651Wja3o2vx62.OooOOOo(i2 + 7, ((C9039OooooO0) oooO.eyd3OXAZgV).R7N8DF4OVS, jArr);
            i2 += 14;
        }
        return new C8991HISPj7KHQ7(this, i, jArr, 28);
    }
}
