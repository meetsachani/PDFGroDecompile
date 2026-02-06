package oOOO0O0O.o0O0OO0O;

import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayDeque;
import java.util.Queue;

public final class BsUTWEAMAI extends InputStream {
    private static final Queue<BsUTWEAMAI> POOL = new ArrayDeque(0);
    private IOException exception;
    private InputStream wrapped;

    static {
        int i = OooO0o.HISPj7KHQ7;
    }

    /* JADX WARNING: type inference failed for: r1v3, types: [java.io.InputStream] */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static oOOO0O0O.o0O0OO0O.BsUTWEAMAI eyd3OXAZgV(com.bumptech.glide.load.resource.bitmap.HISPj7KHQ7 r2) {
        /*
            java.util.Queue<oOOO0O0O.o0O0OO0O.BsUTWEAMAI> r0 = POOL
            monitor-enter(r0)
            java.lang.Object r1 = r0.poll()     // Catch:{ all -> 0x0014 }
            oOOO0O0O.o0O0OO0O.BsUTWEAMAI r1 = (oOOO0O0O.o0O0OO0O.BsUTWEAMAI) r1     // Catch:{ all -> 0x0014 }
            monitor-exit(r0)     // Catch:{ all -> 0x0014 }
            if (r1 != 0) goto L_0x0011
            oOOO0O0O.o0O0OO0O.BsUTWEAMAI r1 = new oOOO0O0O.o0O0OO0O.BsUTWEAMAI
            r1.<init>()
        L_0x0011:
            r1.wrapped = r2
            return r1
        L_0x0014:
            r2 = move-exception
            monitor-exit(r0)     // Catch:{ all -> 0x0014 }
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o0O0OO0O.BsUTWEAMAI.eyd3OXAZgV(com.bumptech.glide.load.resource.bitmap.HISPj7KHQ7):oOOO0O0O.o0O0OO0O.BsUTWEAMAI");
    }

    public final IOException Wja3o2vx62() {
        return this.exception;
    }

    public final int available() {
        return this.wrapped.available();
    }

    public final void close() {
        this.wrapped.close();
    }

    public final void mark(int i) {
        this.wrapped.mark(i);
    }

    public final boolean markSupported() {
        return this.wrapped.markSupported();
    }

    public final int read() {
        try {
            return this.wrapped.read();
        } catch (IOException e) {
            this.exception = e;
            throw e;
        }
    }

    public final void release() {
        this.exception = null;
        this.wrapped = null;
        Queue<BsUTWEAMAI> queue = POOL;
        synchronized (queue) {
            queue.offer(this);
        }
    }

    public final synchronized void reset() {
        this.wrapped.reset();
    }

    public final long skip(long j) {
        try {
            return this.wrapped.skip(j);
        } catch (IOException e) {
            this.exception = e;
            throw e;
        }
    }

    public final int read(byte[] bArr) {
        try {
            return this.wrapped.read(bArr);
        } catch (IOException e) {
            this.exception = e;
            throw e;
        }
    }

    public final int read(byte[] bArr, int i, int i2) {
        try {
            return this.wrapped.read(bArr, i, i2);
        } catch (IOException e) {
            this.exception = e;
            throw e;
        }
    }
}
