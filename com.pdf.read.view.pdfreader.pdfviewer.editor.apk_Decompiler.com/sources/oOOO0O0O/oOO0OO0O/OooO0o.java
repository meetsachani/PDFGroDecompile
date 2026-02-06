package oOOO0O0O.oOO0oO0O;

import oOOO0O0O.oOO00Ooo.C8939OooO00o;
import oOOO0O0O.oOO00Ooo.C8940OooO0O0;

public final class OooO0o {
    private final byte[] I;
    private final C8939OooO00o digest;
    private int j;
    private final byte[] masterSeed;
    private int q;

    public OooO0o(byte[] bArr, byte[] bArr2, C8940OooO0O0 oooO0O0) {
        this.I = bArr;
        this.masterSeed = bArr2;
        this.digest = oooO0O0;
    }

    public final void HISPj7KHQ7(byte[] bArr, int i, boolean z) {
        if (bArr.length >= this.digest.DxDJysLV5r()) {
            C8939OooO00o oooO00o = this.digest;
            byte[] bArr2 = this.I;
            oooO00o.cWbN6pumKk(0, bArr2.length, bArr2);
            this.digest.Wja3o2vx62((byte) (this.q >>> 24));
            this.digest.Wja3o2vx62((byte) (this.q >>> 16));
            this.digest.Wja3o2vx62((byte) (this.q >>> 8));
            this.digest.Wja3o2vx62((byte) this.q);
            this.digest.Wja3o2vx62((byte) (this.j >>> 8));
            this.digest.Wja3o2vx62((byte) this.j);
            this.digest.Wja3o2vx62((byte) -1);
            C8939OooO00o oooO00o2 = this.digest;
            byte[] bArr3 = this.masterSeed;
            oooO00o2.cWbN6pumKk(0, bArr3.length, bArr3);
            this.digest.R7N8DF4OVS(i, bArr);
            if (z) {
                this.j++;
                return;
            }
            return;
        }
        throw new IllegalArgumentException("target length is less than digest size.");
    }

    public final void Wja3o2vx62(int i) {
        this.j = i;
    }

    public final void eyd3OXAZgV(int i) {
        this.q = i;
    }
}
