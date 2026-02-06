package oOOO0O0O.oO00Oo;

import java.io.InputStream;

/* renamed from: oOOO0O0O.oO00Oo.DxDJysLV5r  reason: case insensitive filesystem */
public final class C7336DxDJysLV5r extends C7339Wja3o2vx62 {
    private InputStream is;
    private C7338R7N8DF4OVS ramc = new C7338R7N8DF4OVS();

    public C7336DxDJysLV5r(InputStream inputStream) {
        if (inputStream != null) {
            this.is = inputStream;
            return;
        }
        throw new IllegalArgumentException("stream == null!");
    }

    public final void close() {
        super.close();
        this.ramc.Wja3o2vx62();
    }

    public final int read() {
        this.o0000OOo = 0;
        if (this.o0000OO >= this.ramc.SJowARcXwM()) {
            int SJowARcXwM = (int) ((this.o0000OO - this.ramc.SJowARcXwM()) + 1);
            if (this.ramc.HISPj7KHQ7(this.is, SJowARcXwM) < SJowARcXwM) {
                return -1;
            }
        }
        int DxDJysLV5r = this.ramc.DxDJysLV5r(this.o0000OO);
        if (DxDJysLV5r >= 0) {
            this.o0000OO++;
        }
        return DxDJysLV5r;
    }

    public final int read(byte[] bArr, int i, int i2) {
        this.o0000OOo = 0;
        if (this.o0000OO >= this.ramc.SJowARcXwM()) {
            this.ramc.HISPj7KHQ7(this.is, (int) ((this.o0000OO - this.ramc.SJowARcXwM()) + ((long) i2)));
        }
        int BsUTWEAMAI = this.ramc.BsUTWEAMAI(this.o0000OO, bArr, i, i2);
        if (BsUTWEAMAI > 0) {
            this.o0000OO += (long) BsUTWEAMAI;
        }
        return BsUTWEAMAI;
    }
}
