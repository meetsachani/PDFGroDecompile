package oOOO0O0O.oOO0Oo00;

import java.math.BigInteger;
import oOOO0O0O.o00O00O.HISPj7KHQ7;
import oOOO0O0O.oOO0OOo.C8981HISPj7KHQ7;
import oOOO0O0O.oOO0OOo.C8982OooO0Oo;
import oOOO0O0O.oOO0OOo.C8989eyd3OXAZgV;
import oOOO0O0O.oOO0OOo.OooO;
import oOOO0O0O.oOO0OOo.SJowARcXwM;
import oOOO0O0O.oOO0OOoO.C8991HISPj7KHQ7;
import oOOO0O0O.oOO0OoO0.cWbN6pumKk;
import oOOO0O0O.oOOO00oo.C9200eyd3OXAZgV;

/* renamed from: oOOO0O0O.oOO0Oo00.OoooO  reason: case insensitive filesystem */
public final class C9027OoooO extends C8989eyd3OXAZgV {
    /* access modifiers changed from: private */
    public static final C8982OooO0Oo[] SECT233K1_AFFINE_ZS = {new C9030OoooO0O(C8981HISPj7KHQ7.Wja3o2vx62)};
    private static final int SECT233K1_DEFAULT_COORDS = 6;
    public final C9014OooOoo cWbN6pumKk = new C9014OooOoo(this, (C8982OooO0Oo) null, (C8982OooO0Oo) null, 9);

    public C9027OoooO() {
        super(233, 74, 0, 0);
        this.Wja3o2vx62 = new C9030OoooO0O(BigInteger.valueOf(0));
        this.eyd3OXAZgV = new C9030OoooO0O(BigInteger.valueOf(1));
        this.DxDJysLV5r = new BigInteger(1, C9200eyd3OXAZgV.eyd3OXAZgV("8000000000000000000000000000069D5BB915BCD46EFB1AD5F173ABDF"));
        this.BsUTWEAMAI = BigInteger.valueOf(4);
        this.R7N8DF4OVS = 6;
    }

    public final OooO DxDJysLV5r(C8982OooO0Oo oooO0Oo, C8982OooO0Oo oooO0Oo2) {
        return new C9014OooOoo(this, oooO0Oo, oooO0Oo2, 9);
    }

    public final SJowARcXwM HISPj7KHQ7() {
        return new C9027OoooO();
    }

    public final OooO OooO00o() {
        return this.cWbN6pumKk;
    }

    public final boolean OooO0o(int i) {
        return i == 6;
    }

    public final int OyIbF7L6XB() {
        return 233;
    }

    public final C8982OooO0Oo SJowARcXwM(BigInteger bigInteger) {
        return new C9030OoooO0O(bigInteger);
    }

    public final HISPj7KHQ7 Wja3o2vx62(OooO[] oooOArr, int i) {
        long[] jArr = new long[(i * 8)];
        int i2 = 0;
        for (int i3 = 0; i3 < i; i3++) {
            OooO oooO = oooOArr[i3];
            cWbN6pumKk.R7N8DF4OVS(i2, ((C9030OoooO0O) oooO.Wja3o2vx62).R7N8DF4OVS, jArr);
            cWbN6pumKk.R7N8DF4OVS(i2 + 4, ((C9030OoooO0O) oooO.eyd3OXAZgV).R7N8DF4OVS, jArr);
            i2 += 8;
        }
        return new C8991HISPj7KHQ7(this, i, jArr, 23);
    }
}
