package oOOO0O0O.oOO0oO0O;

import oOOO0O0O.oOO00Ooo.C8939OooO00o;
import oOOO0O0O.oOO00Ooo.C8940OooO0O0;
import org.bouncycastle.pqc.crypto.lms.Wja3o2vx62;

public final class SJowARcXwM implements C8939OooO00o {
    private final byte[] C;
    private volatile C8939OooO00o digest;
    private final BsUTWEAMAI key;
    private final byte[][] path;
    private final R7N8DF4OVS publicKey;
    private final Wja3o2vx62 sigParams;
    private final Object signature = null;
    private C9103OooO0o0[] signedPubKeys;

    public SJowARcXwM(BsUTWEAMAI bsUTWEAMAI, Wja3o2vx62 wja3o2vx62, C8940OooO0O0 oooO0O0, byte[] bArr, byte[][] bArr2) {
        this.key = bsUTWEAMAI;
        this.sigParams = wja3o2vx62;
        this.digest = oooO0O0;
        this.C = bArr;
        this.path = bArr2;
    }

    public final byte[][] BsUTWEAMAI() {
        return this.path;
    }

    public final int DxDJysLV5r() {
        return this.digest.DxDJysLV5r();
    }

    public final byte[] HISPj7KHQ7() {
        return this.C;
    }

    public final Wja3o2vx62 OooO00o() {
        return this.sigParams;
    }

    public final byte[] OyIbF7L6XB() {
        byte[] bArr = new byte[34];
        this.digest.R7N8DF4OVS(0, bArr);
        this.digest = null;
        return bArr;
    }

    public final int R7N8DF4OVS(int i, byte[] bArr) {
        return this.digest.R7N8DF4OVS(i, bArr);
    }

    public final BsUTWEAMAI SJowARcXwM() {
        return this.key;
    }

    public final void Wja3o2vx62(byte b2) {
        this.digest.Wja3o2vx62(b2);
    }

    public final void cWbN6pumKk(int i, int i2, byte[] bArr) {
        this.digest.cWbN6pumKk(i, i2, bArr);
    }

    public final String eyd3OXAZgV() {
        return this.digest.eyd3OXAZgV();
    }

    public final void reset() {
        this.digest.reset();
    }
}
