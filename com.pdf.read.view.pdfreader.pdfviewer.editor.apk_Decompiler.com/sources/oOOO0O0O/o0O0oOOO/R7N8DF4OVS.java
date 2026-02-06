package oOOO0O0O.o0O0oOOO;

import java.io.Closeable;
import java.io.FileInputStream;
import java.io.InputStream;
import java.nio.charset.Charset;

public final class R7N8DF4OVS implements Closeable {
    private final InputStream a;
    /* access modifiers changed from: private */

    /* renamed from: b  reason: collision with root package name */
    public final Charset f4128b;
    private byte[] c;
    private int d;
    private int e;

    public R7N8DF4OVS(FileInputStream fileInputStream) {
        Charset charset = cWbN6pumKk.HISPj7KHQ7;
        if (charset == null) {
            throw null;
        } else if (charset.equals(charset)) {
            this.a = fileInputStream;
            this.f4128b = charset;
            this.c = new byte[8192];
        } else {
            throw new IllegalArgumentException("Unsupported encoding");
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:22:0x003b, code lost:
        if (r2[r4] == 13) goto L_0x003f;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:41:?, code lost:
        r3 = r8.d;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:42:0x008b, code lost:
        if (r2 == r3) goto L_0x0092;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:43:0x008d, code lost:
        r1.write(r6, r3, r2 - r3);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:44:0x0092, code lost:
        r8.d = r2 + 1;
        r1 = r1.toString();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:46:0x009b, code lost:
        return r1;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.String Wja3o2vx62() {
        /*
            r8 = this;
            java.io.InputStream r0 = r8.a
            monitor-enter(r0)
            byte[] r1 = r8.c     // Catch:{ all -> 0x0051 }
            if (r1 == 0) goto L_0x00a5
            int r2 = r8.d     // Catch:{ all -> 0x0051 }
            int r3 = r8.e     // Catch:{ all -> 0x0051 }
            r4 = 0
            r5 = -1
            if (r2 < r3) goto L_0x0023
            java.io.InputStream r2 = r8.a     // Catch:{ all -> 0x0051 }
            int r3 = r1.length     // Catch:{ all -> 0x0051 }
            int r1 = r2.read(r1, r4, r3)     // Catch:{ all -> 0x0051 }
            if (r1 == r5) goto L_0x001d
            r8.d = r4     // Catch:{ all -> 0x0051 }
            r8.e = r1     // Catch:{ all -> 0x0051 }
            goto L_0x0023
        L_0x001d:
            java.io.EOFException r1 = new java.io.EOFException     // Catch:{ all -> 0x0051 }
            r1.<init>()     // Catch:{ all -> 0x0051 }
            throw r1     // Catch:{ all -> 0x0051 }
        L_0x0023:
            int r1 = r8.d     // Catch:{ all -> 0x0051 }
        L_0x0025:
            int r2 = r8.e     // Catch:{ all -> 0x0051 }
            r3 = 10
            if (r1 == r2) goto L_0x0056
            byte[] r2 = r8.c     // Catch:{ all -> 0x0051 }
            byte r6 = r2[r1]
            if (r6 != r3) goto L_0x0053
            int r3 = r8.d     // Catch:{ all -> 0x0051 }
            if (r1 == r3) goto L_0x003e
            int r4 = r1 + -1
            byte r5 = r2[r4]
            r6 = 13
            if (r5 != r6) goto L_0x003e
            goto L_0x003f
        L_0x003e:
            r4 = r1
        L_0x003f:
            java.lang.String r5 = new java.lang.String     // Catch:{ all -> 0x0051 }
            int r4 = r4 - r3
            java.nio.charset.Charset r6 = r8.f4128b     // Catch:{ all -> 0x0051 }
            java.lang.String r6 = r6.name()     // Catch:{ all -> 0x0051 }
            r5.<init>(r2, r3, r4, r6)     // Catch:{ all -> 0x0051 }
            int r1 = r1 + 1
            r8.d = r1     // Catch:{ all -> 0x0051 }
            monitor-exit(r0)     // Catch:{ all -> 0x0051 }
            return r5
        L_0x0051:
            r1 = move-exception
            goto L_0x00ad
        L_0x0053:
            int r1 = r1 + 1
            goto L_0x0025
        L_0x0056:
            oOOO0O0O.o0O00.R7N8DF4OVS r1 = new oOOO0O0O.o0O00.R7N8DF4OVS     // Catch:{ all -> 0x0051 }
            int r2 = r8.e     // Catch:{ all -> 0x0051 }
            int r6 = r8.d     // Catch:{ all -> 0x0051 }
            int r2 = r2 - r6
            int r2 = r2 + 80
            r6 = 1
            r1.<init>(r8, r2, r6)     // Catch:{ all -> 0x0051 }
        L_0x0063:
            byte[] r2 = r8.c     // Catch:{ all -> 0x0051 }
            int r6 = r8.d     // Catch:{ all -> 0x0051 }
            int r7 = r8.e     // Catch:{ all -> 0x0051 }
            int r7 = r7 - r6
            r1.write(r2, r6, r7)     // Catch:{ all -> 0x0051 }
            r8.e = r5     // Catch:{ all -> 0x0051 }
            java.io.InputStream r2 = r8.a     // Catch:{ all -> 0x0051 }
            byte[] r6 = r8.c     // Catch:{ all -> 0x0051 }
            int r7 = r6.length     // Catch:{ all -> 0x0051 }
            int r2 = r2.read(r6, r4, r7)     // Catch:{ all -> 0x0051 }
            if (r2 == r5) goto L_0x009f
            r8.d = r4     // Catch:{ all -> 0x0051 }
            r8.e = r2     // Catch:{ all -> 0x0051 }
            r2 = r4
        L_0x007f:
            int r6 = r8.e     // Catch:{ all -> 0x0051 }
            if (r2 == r6) goto L_0x0063
            byte[] r6 = r8.c     // Catch:{ all -> 0x0051 }
            byte r7 = r6[r2]
            if (r7 != r3) goto L_0x009c
            int r3 = r8.d     // Catch:{ all -> 0x0051 }
            if (r2 == r3) goto L_0x0092
            int r4 = r2 - r3
            r1.write(r6, r3, r4)     // Catch:{ all -> 0x0051 }
        L_0x0092:
            int r2 = r2 + 1
            r8.d = r2     // Catch:{ all -> 0x0051 }
            java.lang.String r1 = r1.toString()     // Catch:{ all -> 0x0051 }
            monitor-exit(r0)     // Catch:{ all -> 0x0051 }
            return r1
        L_0x009c:
            int r2 = r2 + 1
            goto L_0x007f
        L_0x009f:
            java.io.EOFException r1 = new java.io.EOFException     // Catch:{ all -> 0x0051 }
            r1.<init>()     // Catch:{ all -> 0x0051 }
            throw r1     // Catch:{ all -> 0x0051 }
        L_0x00a5:
            java.io.IOException r1 = new java.io.IOException     // Catch:{ all -> 0x0051 }
            java.lang.String r2 = "LineReader is closed"
            r1.<init>(r2)     // Catch:{ all -> 0x0051 }
            throw r1     // Catch:{ all -> 0x0051 }
        L_0x00ad:
            monitor-exit(r0)     // Catch:{ all -> 0x0051 }
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o0O0oOOO.R7N8DF4OVS.Wja3o2vx62():java.lang.String");
    }

    public final void close() {
        synchronized (this.a) {
            try {
                if (this.c != null) {
                    this.c = null;
                    this.a.close();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
