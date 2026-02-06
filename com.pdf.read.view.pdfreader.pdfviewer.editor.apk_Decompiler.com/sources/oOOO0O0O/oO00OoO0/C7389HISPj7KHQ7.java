package oOOO0O0O.oO00Ooo0;

import java.io.FilterOutputStream;
import java.io.OutputStream;

/* renamed from: oOOO0O0O.oO00Ooo0.HISPj7KHQ7  reason: case insensitive filesystem */
public final class C7389HISPj7KHQ7 extends FilterOutputStream {
    public static final byte[] o0000OO = {10};
    public static final byte[] o0000OO0 = {13, 10};
    private boolean onNewLine = false;
    private long position = 0;

    public C7389HISPj7KHQ7(OutputStream outputStream) {
        super(outputStream);
    }

    public final long Wja3o2vx62() {
        return this.position;
    }

    public final void eyd3OXAZgV() {
        if (!this.onNewLine) {
            write(o0000OO);
            this.onNewLine = true;
        }
    }

    public final void write(int i) {
        this.onNewLine = false;
        this.out.write(i);
        this.position++;
    }

    public final void write(byte[] bArr, int i, int i2) {
        this.onNewLine = false;
        this.out.write(bArr, i, i2);
        this.position += (long) i2;
    }
}
