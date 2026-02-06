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

/* renamed from: oOOO0O0O.oOO0Oo00.Oooo  reason: case insensitive filesystem */
public final class C9018Oooo extends C8989eyd3OXAZgV {
    /* access modifiers changed from: private */
    public static final C8982OooO0Oo[] SECT193R1_AFFINE_ZS = {new C9026Oooo0oo(C8981HISPj7KHQ7.Wja3o2vx62)};
    private static final int SECT193R1_DEFAULT_COORDS = 6;
    public final C9014OooOoo cWbN6pumKk = new C9014OooOoo(this, (C8982OooO0Oo) null, (C8982OooO0Oo) null, 7);

    public C9018Oooo() {
        super(193, 15, 0, 0);
        this.Wja3o2vx62 = new C9026Oooo0oo(new BigInteger(1, C9200eyd3OXAZgV.eyd3OXAZgV("0017858FEB7A98975169E171F77B4087DE098AC8A911DF7B01")));
        this.eyd3OXAZgV = new C9026Oooo0oo(new BigInteger(1, C9200eyd3OXAZgV.eyd3OXAZgV("00FDFB49BFE6C3A89FACADAA7A1E5BBC7CC1C2E5D831478814")));
        this.DxDJysLV5r = new BigInteger(1, C9200eyd3OXAZgV.eyd3OXAZgV("01000000000000000000000000C7F34A778F443ACC920EBA49"));
        this.BsUTWEAMAI = BigInteger.valueOf(2);
        this.R7N8DF4OVS = 6;
    }

    public final OooO DxDJysLV5r(C8982OooO0Oo oooO0Oo, C8982OooO0Oo oooO0Oo2) {
        return new C9014OooOoo(this, oooO0Oo, oooO0Oo2, 7);
    }

    public final SJowARcXwM HISPj7KHQ7() {
        return new C9018Oooo();
    }

    public final OooO OooO00o() {
        return this.cWbN6pumKk;
    }

    public final boolean OooO0o(int i) {
        return i == 6;
    }

    public final int OyIbF7L6XB() {
        return 193;
    }

    public final C8982OooO0Oo SJowARcXwM(BigInteger bigInteger) {
        return new C9026Oooo0oo(bigInteger);
    }

    public final HISPj7KHQ7 Wja3o2vx62(OooO[] oooOArr, int i) {
        long[] jArr = new long[(i * 8)];
        int i2 = 0;
        for (int i3 = 0; i3 < i; i3++) {
            OooO oooO = oooOArr[i3];
            cWbN6pumKk.R7N8DF4OVS(i2, ((C9026Oooo0oo) oooO.Wja3o2vx62).R7N8DF4OVS, jArr);
            cWbN6pumKk.R7N8DF4OVS(i2 + 4, ((C9026Oooo0oo) oooO.eyd3OXAZgV).R7N8DF4OVS, jArr);
            i2 += 8;
        }
        return new C8991HISPj7KHQ7(this, i, jArr, 21);
    }
}
