package oOOO0O0O.oOO00o0;

import oOOO0O0O.o000ooo0.OooOOO0;
import oOOO0O0O.oOO00Ooo.C8937DxDJysLV5r;
import oOOO0O0O.oOO00Ooo.C8943OooO0o0;
import org.bouncycastle.crypto.CryptoServicePurpose;

public final class OooO0O0 extends C8953Wja3o2vx62 implements C8943OooO0o0 {
    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public OooO0O0(int i) {
        super(i, CryptoServicePurpose.ANY);
        if (i == 128 || i == 256) {
            return;
        }
        throw new IllegalArgumentException(OooOOO0.SJowARcXwM("'bitStrength' ", i, " not supported for SHAKE"));
    }

    public final int DxDJysLV5r() {
        return this.R7N8DF4OVS / 4;
    }

    public final int OooO0OO(int i, int i2, byte[] bArr) {
        if (!this.cWbN6pumKk) {
            SJowARcXwM(15, 4);
        }
        OooO0O0(((long) i2) * 8, bArr, i);
        reset();
        return i2;
    }

    public final C8937DxDJysLV5r OyIbF7L6XB() {
        return new OooO0OO(DxDJysLV5r() * 4, eyd3OXAZgV(), this.HISPj7KHQ7);
    }

    public final int R7N8DF4OVS(int i, byte[] bArr) {
        int i2 = this.R7N8DF4OVS / 4;
        OooO0OO(i, i2, bArr);
        return i2;
    }

    public final String eyd3OXAZgV() {
        return "SHAKE" + this.R7N8DF4OVS;
    }
}
