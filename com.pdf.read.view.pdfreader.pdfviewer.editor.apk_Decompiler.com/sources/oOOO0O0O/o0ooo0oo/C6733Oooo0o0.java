package oOOO0O0O.o0ooO0OO;

import java.io.OutputStream;

/* renamed from: oOOO0O0O.o0ooO0OO.Oooo0o0  reason: case insensitive filesystem */
public final class C6733Oooo0o0 extends OutputStream {
    public long o0000OO = 0;
    public final OutputStream o0000OO0;

    public C6733Oooo0o0(OutputStream outputStream) {
        this.o0000OO0 = outputStream;
    }

    public final void close() {
        this.o0000OO0.close();
    }

    public final void flush() {
        this.o0000OO0.flush();
    }

    public final void write(byte[] bArr) {
        this.o0000OO += (long) bArr.length;
        this.o0000OO0.write(bArr);
    }

    public final void write(int i) {
        this.o0000OO++;
        this.o0000OO0.write(i);
    }

    public final void write(byte[] bArr, int i, int i2) {
        this.o0000OO += (long) i2;
        this.o0000OO0.write(bArr, i, i2);
    }
}
