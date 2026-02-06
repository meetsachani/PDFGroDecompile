package oOOO0O0O.oO0oOOOo;

import java.io.OutputStream;

/* renamed from: oOOO0O0O.oO0oOOOo.DxDJysLV5r  reason: case insensitive filesystem */
public final class C8281DxDJysLV5r extends OutputStream {
    private final C8283R7N8DF4OVS writer;

    public C8281DxDJysLV5r(C8283R7N8DF4OVS r7n8df4ovs) {
        this.writer = r7n8df4ovs;
    }

    public final void write(byte[] bArr, int i, int i2) {
        ((C8284SJowARcXwM) this.writer).OooO0O0(bArr, i, i2);
    }

    public final void write(byte[] bArr) {
        C8284SJowARcXwM sJowARcXwM = (C8284SJowARcXwM) this.writer;
        sJowARcXwM.getClass();
        sJowARcXwM.OooO0O0(bArr, 0, bArr.length);
    }

    public final void write(int i) {
        ((C8284SJowARcXwM) this.writer).OyIbF7L6XB(i);
    }
}
