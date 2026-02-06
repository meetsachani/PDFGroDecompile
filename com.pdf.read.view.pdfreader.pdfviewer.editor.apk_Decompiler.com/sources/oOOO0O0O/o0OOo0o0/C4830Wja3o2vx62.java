package oOOO0O0O.o0oOo0O0;

import java.io.FileInputStream;
import java.io.FilterInputStream;
import java.io.IOException;

/* renamed from: oOOO0O0O.o0oOo0O0.Wja3o2vx62  reason: case insensitive filesystem */
public final class C4830Wja3o2vx62 extends FilterInputStream {
    private long a;

    public C4830Wja3o2vx62(FileInputStream fileInputStream, long j) {
        super(fileInputStream);
        if (j >= 0) {
            this.a = j;
            return;
        }
        throw new IllegalArgumentException("limit must be non-negative");
    }

    public final int available() {
        return (int) Math.min((long) this.in.available(), this.a);
    }

    public final boolean markSupported() {
        return false;
    }

    public final int read() {
        if (this.a == 0) {
            return -1;
        }
        int read = this.in.read();
        if (read != -1) {
            this.a--;
        }
        return read;
    }

    public final void reset() {
        synchronized (this) {
            throw new IOException("mark not supported");
        }
    }

    public final long skip(long j) {
        long skip = this.in.skip(Math.min(j, this.a));
        this.a -= skip;
        return skip;
    }

    public final int read(byte[] bArr, int i, int i2) {
        long j = this.a;
        if (j == 0) {
            return -1;
        }
        int read = this.in.read(bArr, i, (int) Math.min((long) i2, j));
        if (read != -1) {
            this.a -= (long) read;
        }
        return read;
    }
}
