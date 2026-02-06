package oOOO0O0O.oOO0Oo00;

import com.vungle.ads.internal.protos.Sdk$SDKError;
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

/* renamed from: oOOO0O0O.oOO0Oo00.Oooo00o  reason: case insensitive filesystem */
public final class C9020Oooo00o extends C8989eyd3OXAZgV {
    /* access modifiers changed from: private */
    public static final C8982OooO0Oo[] SECT131R2_AFFINE_ZS = {new Oooo000(C8981HISPj7KHQ7.Wja3o2vx62)};
    private static final int SECT131R2_DEFAULT_COORDS = 6;
    public final C9014OooOoo cWbN6pumKk = new C9014OooOoo(this, (C8982OooO0Oo) null, (C8982OooO0Oo) null, 3);

    public C9020Oooo00o() {
        super(Sdk$SDKError.Reason.MRAID_JS_WRITE_FAILED_VALUE, 2, 3, 8);
        this.Wja3o2vx62 = new Oooo000(new BigInteger(1, C9200eyd3OXAZgV.eyd3OXAZgV("03E5A88919D7CAFCBF415F07C2176573B2")));
        this.eyd3OXAZgV = new Oooo000(new BigInteger(1, C9200eyd3OXAZgV.eyd3OXAZgV("04B8266A46C55657AC734CE38F018F2192")));
        this.DxDJysLV5r = new BigInteger(1, C9200eyd3OXAZgV.eyd3OXAZgV("0400000000000000016954A233049BA98F"));
        this.BsUTWEAMAI = BigInteger.valueOf(2);
        this.R7N8DF4OVS = 6;
    }

    public final OooO DxDJysLV5r(C8982OooO0Oo oooO0Oo, C8982OooO0Oo oooO0Oo2) {
        return new C9014OooOoo(this, oooO0Oo, oooO0Oo2, 3);
    }

    public final SJowARcXwM HISPj7KHQ7() {
        return new C9020Oooo00o();
    }

    public final OooO OooO00o() {
        return this.cWbN6pumKk;
    }

    public final boolean OooO0o(int i) {
        return i == 6;
    }

    public final int OyIbF7L6XB() {
        return Sdk$SDKError.Reason.MRAID_JS_WRITE_FAILED_VALUE;
    }

    public final C8982OooO0Oo SJowARcXwM(BigInteger bigInteger) {
        return new Oooo000(bigInteger);
    }

    public final HISPj7KHQ7 Wja3o2vx62(OooO[] oooOArr, int i) {
        long[] jArr = new long[(i * 6)];
        int i2 = 0;
        for (int i3 = 0; i3 < i; i3++) {
            OooO oooO = oooOArr[i3];
            BsUTWEAMAI.R7N8DF4OVS(i2, ((Oooo000) oooO.Wja3o2vx62).R7N8DF4OVS, jArr);
            BsUTWEAMAI.R7N8DF4OVS(i2 + 3, ((Oooo000) oooO.eyd3OXAZgV).R7N8DF4OVS, jArr);
            i2 += 6;
        }
        return new C8991HISPj7KHQ7(this, i, jArr, 17);
    }
}
