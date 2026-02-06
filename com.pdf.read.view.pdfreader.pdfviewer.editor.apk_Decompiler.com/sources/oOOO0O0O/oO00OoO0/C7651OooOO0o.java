package oOOO0O0O.oO00ooo0;

import oOOO0O0O.oO0oooOO.C8803OyIbF7L6XB;
import oOOO0O0O.oOo0000O.o00oOOo;

/* renamed from: oOOO0O0O.oO00ooo0.OooOO0o  reason: case insensitive filesystem */
public final class C7651OooOO0o implements o00oOOo {
    private final C8803OyIbF7L6XB buffer;
    private int readableBytes;
    private int writableBytes;

    public C7651OooOO0o(int i, C8803OyIbF7L6XB oyIbF7L6XB) {
        this.buffer = oyIbF7L6XB;
        this.writableBytes = i;
    }

    public final void BsUTWEAMAI(byte[] bArr, int i, int i2) {
        this.buffer.o000000(bArr, i, i2);
        this.writableBytes -= i2;
        this.readableBytes += i2;
    }

    public final void DxDJysLV5r(byte b2) {
        this.buffer.o00000o0(b2);
        this.writableBytes--;
        this.readableBytes++;
    }

    public final C8803OyIbF7L6XB HISPj7KHQ7() {
        return this.buffer;
    }

    public final int Wja3o2vx62() {
        return this.readableBytes;
    }

    public final int eyd3OXAZgV() {
        return this.writableBytes;
    }
}
