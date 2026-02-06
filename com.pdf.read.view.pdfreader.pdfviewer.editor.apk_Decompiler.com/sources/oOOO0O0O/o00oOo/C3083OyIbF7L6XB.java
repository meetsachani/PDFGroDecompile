package oOOO0O0O.o00oOO;

import java.io.InputStream;

/* renamed from: oOOO0O0O.o00oOO.OyIbF7L6XB  reason: case insensitive filesystem */
public final class C3083OyIbF7L6XB extends InputStream {
    private int availableBytes = 1073741824;
    private final InputStream delegate;

    public C3083OyIbF7L6XB(InputStream inputStream) {
        this.delegate = inputStream;
    }

    public final int available() {
        return this.availableBytes;
    }

    public final void close() {
        this.delegate.close();
    }

    public final int read() {
        int read = this.delegate.read();
        if (read == -1) {
            this.availableBytes = 0;
        }
        return read;
    }

    public final long skip(long j) {
        return this.delegate.skip(j);
    }

    public final int read(byte[] bArr) {
        int read = this.delegate.read(bArr);
        if (read == -1) {
            this.availableBytes = 0;
        }
        return read;
    }

    public final int read(byte[] bArr, int i, int i2) {
        int read = this.delegate.read(bArr, i, i2);
        if (read == -1) {
            this.availableBytes = 0;
        }
        return read;
    }
}
