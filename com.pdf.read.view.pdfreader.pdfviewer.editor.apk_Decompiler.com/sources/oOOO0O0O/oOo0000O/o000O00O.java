package oOOO0O0O.oOo0000O;

import io.grpc.StatusRuntimeException;
import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;
import oOOO0O0O.oO00ooOo.C7622o0000oO;

public final class o000O00O extends FilterInputStream {
    private long count;
    private long mark = -1;
    private long maxCount;
    private final int maxMessageSize;
    private final o00O0OOO statsTraceCtx;

    public o000O00O(InputStream inputStream, int i, o00O0OOO o00o0ooo) {
        super(inputStream);
        this.maxMessageSize = i;
        this.statsTraceCtx = o00o0ooo;
    }

    public final void Wja3o2vx62() {
        long j = this.count;
        long j2 = this.maxCount;
        if (j > j2) {
            this.statsTraceCtx.R7N8DF4OVS(j - j2);
            this.maxCount = this.count;
        }
    }

    public final void eyd3OXAZgV() {
        if (this.count > ((long) this.maxMessageSize)) {
            C7622o0000oO o0000oo = C7622o0000oO.cWbN6pumKk;
            throw new StatusRuntimeException(o0000oo.OooO0OO("Decompressed gRPC message exceeds maximum size " + this.maxMessageSize));
        }
    }

    public final synchronized void mark(int i) {
        this.in.mark(i);
        this.mark = this.count;
    }

    public final int read() {
        int read = this.in.read();
        if (read != -1) {
            this.count++;
        }
        eyd3OXAZgV();
        Wja3o2vx62();
        return read;
    }

    public final synchronized void reset() {
        if (!this.in.markSupported()) {
            throw new IOException("Mark not supported");
        } else if (this.mark != -1) {
            this.in.reset();
            this.count = this.mark;
        } else {
            throw new IOException("Mark not set");
        }
    }

    public final long skip(long j) {
        long skip = this.in.skip(j);
        this.count += skip;
        eyd3OXAZgV();
        Wja3o2vx62();
        return skip;
    }

    public final int read(byte[] bArr, int i, int i2) {
        int read = this.in.read(bArr, i, i2);
        if (read != -1) {
            this.count += (long) read;
        }
        eyd3OXAZgV();
        Wja3o2vx62();
        return read;
    }
}
