package oOOO0O0O.o0o00oo0;

import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;

/* renamed from: oOOO0O0O.o0o00oo0.HISPj7KHQ7  reason: case insensitive filesystem */
public final class C6112HISPj7KHQ7 extends FilterInputStream {
    private int limit;

    public C6112HISPj7KHQ7(InputStream inputStream, int i) {
        super(inputStream);
        this.limit = i;
    }

    public int available() throws IOException {
        return Math.min(super.available(), this.limit);
    }

    public int read() throws IOException {
        if (this.limit <= 0) {
            return -1;
        }
        int read = super.read();
        if (read >= 0) {
            this.limit--;
        }
        return read;
    }

    public long skip(long j) throws IOException {
        int skip = (int) super.skip(Math.min(j, (long) this.limit));
        if (skip >= 0) {
            this.limit -= skip;
        }
        return (long) skip;
    }

    public int read(byte[] bArr, int i, int i2) throws IOException {
        int i3 = this.limit;
        if (i3 <= 0) {
            return -1;
        }
        int read = super.read(bArr, i, Math.min(i2, i3));
        if (read >= 0) {
            this.limit -= read;
        }
        return read;
    }
}
