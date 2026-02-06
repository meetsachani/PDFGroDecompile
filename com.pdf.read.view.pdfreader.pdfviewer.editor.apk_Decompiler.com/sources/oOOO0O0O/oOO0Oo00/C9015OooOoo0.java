package oOOO0O0O.oOO0Oo00;

import java.math.BigInteger;
import oOOO0O0O.o00O00O.HISPj7KHQ7;
import oOOO0O0O.oOO0OOo.C8981HISPj7KHQ7;
import oOOO0O0O.oOO0OOo.C8982OooO0Oo;
import oOOO0O0O.oOO0OOo.C8989eyd3OXAZgV;
import oOOO0O0O.oOO0OOo.OooO;
import oOOO0O0O.oOO0OOo.SJowARcXwM;
import oOOO0O0O.oOO0OOoO.C8991HISPj7KHQ7;
import oOOO0O0O.oOO0OoO0.eyd3OXAZgV;
import oOOO0O0O.oOOO00oo.C9200eyd3OXAZgV;

/* renamed from: oOOO0O0O.oOO0Oo00.OooOoo0  reason: case insensitive filesystem */
public final class C9015OooOoo0 extends C8989eyd3OXAZgV {
    /* access modifiers changed from: private */
    public static final C8982OooO0Oo[] SECT113R1_AFFINE_ZS = {new C9013OooOoOO(C8981HISPj7KHQ7.Wja3o2vx62)};
    private static final int SECT113R1_DEFAULT_COORDS = 6;
    public final C9014OooOoo cWbN6pumKk = new C9014OooOoo(this, (C8982OooO0Oo) null, (C8982OooO0Oo) null, 0);

    public C9015OooOoo0() {
        super(113, 9, 0, 0);
        this.Wja3o2vx62 = new C9013OooOoOO(new BigInteger(1, C9200eyd3OXAZgV.eyd3OXAZgV("003088250CA6E7C7FE649CE85820F7")));
        this.eyd3OXAZgV = new C9013OooOoOO(new BigInteger(1, C9200eyd3OXAZgV.eyd3OXAZgV("00E8BEE4D3E2260744188BE0E9C723")));
        this.DxDJysLV5r = new BigInteger(1, C9200eyd3OXAZgV.eyd3OXAZgV("0100000000000000D9CCEC8A39E56F"));
        this.BsUTWEAMAI = BigInteger.valueOf(2);
        this.R7N8DF4OVS = 6;
    }

    public final OooO DxDJysLV5r(C8982OooO0Oo oooO0Oo, C8982OooO0Oo oooO0Oo2) {
        return new C9014OooOoo(this, oooO0Oo, oooO0Oo2, 0);
    }

    public final SJowARcXwM HISPj7KHQ7() {
        return new C9015OooOoo0();
    }

    public final OooO OooO00o() {
        return this.cWbN6pumKk;
    }

    public final boolean OooO0o(int i) {
        return i == 6;
    }

    public final int OyIbF7L6XB() {
        return 113;
    }

    public final C8982OooO0Oo SJowARcXwM(BigInteger bigInteger) {
        return new C9013OooOoOO(bigInteger);
    }

    public final HISPj7KHQ7 Wja3o2vx62(OooO[] oooOArr, int i) {
        long[] jArr = new long[(i * 4)];
        int i2 = 0;
        for (int i3 = 0; i3 < i; i3++) {
            OooO oooO = oooOArr[i3];
            eyd3OXAZgV.eyd3OXAZgV(i2, ((C9013OooOoOO) oooO.Wja3o2vx62).R7N8DF4OVS, jArr);
            eyd3OXAZgV.eyd3OXAZgV(i2 + 2, ((C9013OooOoOO) oooO.eyd3OXAZgV).R7N8DF4OVS, jArr);
            i2 += 4;
        }
        return new C8991HISPj7KHQ7(this, i, jArr, 14);
    }
}
