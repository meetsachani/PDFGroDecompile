package com.facebook.internal;

import java.io.InputStream;
import java.io.OutputStream;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;

public final class OooO0O0 extends InputStream {
    @NotNull
    private final InputStream input;
    @NotNull
    private final OutputStream output;

    public OooO0O0(InputStream inputStream, OutputStream outputStream) {
        C8255OooO0o0.OooOOO0(inputStream, "input");
        C8255OooO0o0.OooOOO0(outputStream, "output");
        this.input = inputStream;
        this.output = outputStream;
    }

    public final int available() {
        return this.input.available();
    }

    public final void close() {
        try {
            this.input.close();
        } finally {
            this.output.close();
        }
    }

    public final void mark(int i) {
        throw new UnsupportedOperationException();
    }

    public final boolean markSupported() {
        return false;
    }

    public final int read(byte[] bArr) {
        C8255OooO0o0.OooOOO0(bArr, "buffer");
        int read = this.input.read(bArr);
        if (read > 0) {
            this.output.write(bArr, 0, read);
        }
        return read;
    }

    public final synchronized void reset() {
        throw new UnsupportedOperationException();
    }

    public final long skip(long j) {
        int read;
        byte[] bArr = new byte[1024];
        long j2 = 0;
        while (j2 < j && (read = read(bArr, 0, (int) Math.min(j - j2, (long) 1024))) >= 0) {
            j2 += (long) read;
        }
        return j2;
    }

    public final int read() {
        int read = this.input.read();
        if (read >= 0) {
            this.output.write(read);
        }
        return read;
    }

    public final int read(byte[] bArr, int i, int i2) {
        C8255OooO0o0.OooOOO0(bArr, "buffer");
        int read = this.input.read(bArr, i, i2);
        if (read > 0) {
            this.output.write(bArr, i, read);
        }
        return read;
    }
}
