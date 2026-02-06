package com.squareup.picasso;

import java.io.BufferedInputStream;
import java.io.IOException;
import java.io.InputStream;

final class n extends InputStream {
    private final InputStream a;

    /* renamed from: b  reason: collision with root package name */
    private long f6869b;
    private long c;
    private long d;
    private long e;

    public n(InputStream inputStream) {
        this(inputStream, 4096);
    }

    private void b(long j) {
        try {
            long j2 = this.c;
            long j3 = this.f6869b;
            if (j2 >= j3 || j3 > this.d) {
                this.c = j3;
                this.a.mark((int) (j - j3));
            } else {
                this.a.reset();
                this.a.mark((int) (j - this.c));
                a(this.c, this.f6869b);
            }
            this.d = j;
        } catch (IOException e2) {
            throw new IllegalStateException("Unable to mark: " + e2);
        }
    }

    public long a(int i) {
        long j = this.f6869b + ((long) i);
        if (this.d < j) {
            b(j);
        }
        return this.f6869b;
    }

    public int available() throws IOException {
        return this.a.available();
    }

    public void close() throws IOException {
        this.a.close();
    }

    public void mark(int i) {
        this.e = a(i);
    }

    public boolean markSupported() {
        return this.a.markSupported();
    }

    public int read() throws IOException {
        int read = this.a.read();
        if (read != -1) {
            this.f6869b++;
        }
        return read;
    }

    public void reset() throws IOException {
        a(this.e);
    }

    public long skip(long j) throws IOException {
        long skip = this.a.skip(j);
        this.f6869b += skip;
        return skip;
    }

    public n(InputStream inputStream, int i) {
        this.e = -1;
        this.a = !inputStream.markSupported() ? new BufferedInputStream(inputStream, i) : inputStream;
    }

    public void a(long j) throws IOException {
        if (this.f6869b > this.d || j < this.c) {
            throw new IOException("Cannot reset");
        }
        this.a.reset();
        a(this.c, j);
        this.f6869b = j;
    }

    public int read(byte[] bArr) throws IOException {
        int read = this.a.read(bArr);
        if (read != -1) {
            this.f6869b += (long) read;
        }
        return read;
    }

    private void a(long j, long j2) throws IOException {
        while (j < j2) {
            long skip = this.a.skip(j2 - j);
            if (skip == 0) {
                if (read() != -1) {
                    skip = 1;
                } else {
                    return;
                }
            }
            j += skip;
        }
    }

    public int read(byte[] bArr, int i, int i2) throws IOException {
        int read = this.a.read(bArr, i, i2);
        if (read != -1) {
            this.f6869b += (long) read;
        }
        return read;
    }
}
