package oOOO0O0O.oOO0oO0O;

import oOOO0O0O.oO0oOO0O.C8253OooO0Oo;
import oOOO0O0O.oOO00Ooo.C8940OooO0O0;
import org.bouncycastle.pqc.crypto.lms.HISPj7KHQ7;
import org.bouncycastle.pqc.crypto.lms.Wja3o2vx62;

public final class BsUTWEAMAI {
    private final byte[] I;
    private final byte[] masterSecret;
    private final HISPj7KHQ7 parameter;
    private final int q;

    public BsUTWEAMAI(HISPj7KHQ7 hISPj7KHQ7, byte[] bArr, int i, byte[] bArr2) {
        this.parameter = hISPj7KHQ7;
        this.I = bArr;
        this.q = i;
        this.masterSecret = bArr2;
    }

    public final SJowARcXwM BsUTWEAMAI(Wja3o2vx62 wja3o2vx62, byte[][] bArr) {
        byte[] bArr2 = new byte[32];
        OooO0o HISPj7KHQ7 = HISPj7KHQ7();
        HISPj7KHQ7.Wja3o2vx62(-3);
        HISPj7KHQ7.HISPj7KHQ7(bArr2, 0, false);
        C8940OooO0O0 HISPj7KHQ72 = C9104Wja3o2vx62.HISPj7KHQ7(this.parameter.Wja3o2vx62());
        byte[] bArr3 = this.I;
        HISPj7KHQ72.cWbN6pumKk(0, bArr3.length, bArr3);
        C8253OooO0Oo.Oooo0oO(this.q, HISPj7KHQ72);
        HISPj7KHQ72.Wja3o2vx62((byte) 16777089);
        HISPj7KHQ72.Wja3o2vx62((byte) -32383);
        HISPj7KHQ72.cWbN6pumKk(0, 32, bArr2);
        return new SJowARcXwM(this, wja3o2vx62, HISPj7KHQ72, bArr2, bArr);
    }

    public final int DxDJysLV5r() {
        return this.q;
    }

    public final OooO0o HISPj7KHQ7() {
        OooO0o oooO0o = new OooO0o(this.I, this.masterSecret, C9104Wja3o2vx62.HISPj7KHQ7(this.parameter.Wja3o2vx62()));
        oooO0o.eyd3OXAZgV(this.q);
        return oooO0o;
    }

    public final byte[] Wja3o2vx62() {
        return this.I;
    }

    public final HISPj7KHQ7 eyd3OXAZgV() {
        return this.parameter;
    }
}
