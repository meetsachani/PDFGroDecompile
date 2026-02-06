package oOOO0O0O.o0ooo0oo;

import java.io.OutputStream;

/* renamed from: oOOO0O0O.o0ooo0oo.eyd3OXAZgV  reason: case insensitive filesystem */
public final class C6848eyd3OXAZgV extends OutputStream {
    private int bytesWritten = 0;
    private final OutputStream out;

    public C6848eyd3OXAZgV(OutputStream outputStream) {
        this.out = outputStream;
    }

    public final int Wja3o2vx62() {
        return this.bytesWritten;
    }

    public final void write(byte[] bArr, int i, int i2) {
        this.out.write(bArr, i, i2);
        this.bytesWritten += i2;
    }

    public final void write(byte[] bArr) {
        this.out.write(bArr);
        this.bytesWritten += bArr.length;
    }

    public final void write(int i) {
        this.out.write(i);
        this.bytesWritten++;
    }
}
