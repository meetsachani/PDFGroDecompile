package oOOO0O0O.oOOO0;

import java.io.InputStream;
import java.io.OutputStream;

/* renamed from: oOOO0O0O.oOOO0.Wja3o2vx62  reason: case insensitive filesystem */
public final class C9186Wja3o2vx62 extends InputStream {
    private final InputStream input;
    private final OutputStream output;

    public final int available() {
        return this.input.available();
    }

    public final void close() {
        this.input.close();
        this.output.close();
    }

    public final int read() {
        int read = this.input.read();
        if (read >= 0) {
            this.output.write(read);
        }
        return read;
    }

    public final int read(byte[] bArr) {
        return read(bArr, 0, bArr.length);
    }

    public final int read(byte[] bArr, int i, int i2) {
        int read = this.input.read(bArr, i, i2);
        if (read > 0) {
            this.output.write(bArr, i, read);
        }
        return read;
    }
}
