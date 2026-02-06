package oOOO0O0O.oOO0Oo00;

import java.math.BigInteger;
import oOOO0O0O.o00O00O.HISPj7KHQ7;
import oOOO0O0O.oOO0OOo.C8981HISPj7KHQ7;
import oOOO0O0O.oOO0OOo.C8982OooO0Oo;
import oOOO0O0O.oOO0OOo.C8989eyd3OXAZgV;
import oOOO0O0O.oOO0OOo.OooO;
import oOOO0O0O.oOO0OOo.SJowARcXwM;
import oOOO0O0O.oOO0OOoO.C8991HISPj7KHQ7;
import oOOO0O0O.oOO0OoO0.BsUTWEAMAI;
import oOOO0O0O.oOOO00oo.C9200eyd3OXAZgV;

/* renamed from: oOOO0O0O.oOO0Oo00.Oooo0o  reason: case insensitive filesystem */
public final class C9023Oooo0o extends C8989eyd3OXAZgV {
    /* access modifiers changed from: private */
    public static final C8982OooO0Oo[] SECT163R2_AFFINE_ZS = {new C9021Oooo0O0(C8981HISPj7KHQ7.Wja3o2vx62)};
    private static final int SECT163R2_DEFAULT_COORDS = 6;
    public final C9014OooOoo cWbN6pumKk = new C9014OooOoo(this, (C8982OooO0Oo) null, (C8982OooO0Oo) null, 6);

    public C9023Oooo0o() {
        super(163, 3, 6, 7);
        this.Wja3o2vx62 = new C9021Oooo0O0(BigInteger.valueOf(1));
        this.eyd3OXAZgV = new C9021Oooo0O0(new BigInteger(1, C9200eyd3OXAZgV.eyd3OXAZgV("020A601907B8C953CA1481EB10512F78744A3205FD")));
        this.DxDJysLV5r = new BigInteger(1, C9200eyd3OXAZgV.eyd3OXAZgV("040000000000000000000292FE77E70C12A4234C33"));
        this.BsUTWEAMAI = BigInteger.valueOf(2);
        this.R7N8DF4OVS = 6;
    }

    public final OooO DxDJysLV5r(C8982OooO0Oo oooO0Oo, C8982OooO0Oo oooO0Oo2) {
        return new C9014OooOoo(this, oooO0Oo, oooO0Oo2, 6);
    }

    public final SJowARcXwM HISPj7KHQ7() {
        return new C9023Oooo0o();
    }

    public final OooO OooO00o() {
        return this.cWbN6pumKk;
    }

    public final boolean OooO0o(int i) {
        return i == 6;
    }

    public final int OyIbF7L6XB() {
        return 163;
    }

    public final C8982OooO0Oo SJowARcXwM(BigInteger bigInteger) {
        return new C9021Oooo0O0(bigInteger);
    }

    public final HISPj7KHQ7 Wja3o2vx62(OooO[] oooOArr, int i) {
        long[] jArr = new long[(i * 6)];
        int i2 = 0;
        for (int i3 = 0; i3 < i; i3++) {
            OooO oooO = oooOArr[i3];
            BsUTWEAMAI.R7N8DF4OVS(i2, ((C9021Oooo0O0) oooO.Wja3o2vx62).R7N8DF4OVS, jArr);
            BsUTWEAMAI.R7N8DF4OVS(i2 + 3, ((C9021Oooo0O0) oooO.eyd3OXAZgV).R7N8DF4OVS, jArr);
            i2 += 6;
        }
        return new C8991HISPj7KHQ7(this, i, jArr, 20);
    }
}
