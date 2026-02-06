package oOOO0O0O.oOO00o0;

import oOOO0O0O.o000ooo0.OooOOO0;
import org.bouncycastle.crypto.CryptoServicePurpose;

public final class OyIbF7L6XB extends C8953Wja3o2vx62 {
    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public OyIbF7L6XB(int i) {
        super(i, CryptoServicePurpose.ANY);
        if (i == 224 || i == 256 || i == 384 || i == 512) {
            return;
        }
        throw new IllegalArgumentException(OooOOO0.SJowARcXwM("'bitLength' ", i, " not supported for SHA-3"));
    }

    public final int R7N8DF4OVS(int i, byte[] bArr) {
        SJowARcXwM(2, 2);
        OooO0O0((long) this.R7N8DF4OVS, bArr, i);
        reset();
        return DxDJysLV5r();
    }

    public final String eyd3OXAZgV() {
        return "SHA3-" + this.R7N8DF4OVS;
    }
}
