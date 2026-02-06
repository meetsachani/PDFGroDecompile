package oOOO0O0O.oOo0000O;

import java.io.InputStream;
import oOOO0O0O.o0OoooOo.C5505OooOOO0;
import oOOO0O0O.oO00ooOo.C7598OoooOOo;

/* renamed from: oOOO0O0O.oOo0000O.o000o00o  reason: case insensitive filesystem */
public final class C9691o000o00o extends InputStream implements C7598OoooOOo {
    private C9690o000o00O buffer;

    public C9691o000o00o(C9690o000o00O o000o00o) {
        C5505OooOOO0.OoooO0O(o000o00o, "buffer");
        this.buffer = o000o00o;
    }

    public final int available() {
        return this.buffer.OooO0OO();
    }

    public final void close() {
        this.buffer.close();
    }

    public final void mark(int i) {
        this.buffer.o0ooOoO();
    }

    public final boolean markSupported() {
        return this.buffer.markSupported();
    }

    public final int read() {
        if (this.buffer.OooO0OO() == 0) {
            return -1;
        }
        return this.buffer.readUnsignedByte();
    }

    public final void reset() {
        this.buffer.reset();
    }

    public final long skip(long j) {
        int min = (int) Math.min((long) this.buffer.OooO0OO(), j);
        this.buffer.skipBytes(min);
        return (long) min;
    }

    public final int read(byte[] bArr, int i, int i2) {
        if (this.buffer.OooO0OO() == 0) {
            return -1;
        }
        int min = Math.min(this.buffer.OooO0OO(), i2);
        this.buffer.o00oO0O(bArr, i, min);
        return min;
    }
}
