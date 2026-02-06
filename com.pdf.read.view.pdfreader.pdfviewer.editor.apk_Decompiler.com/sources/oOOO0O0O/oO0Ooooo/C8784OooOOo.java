package oOOO0O0O.oO0oooOO;

import java.io.RandomAccessFile;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;

/* renamed from: oOOO0O0O.oO0oooOO.OooOOo  reason: case insensitive filesystem */
public final class C8784OooOOo extends C8775OooO0oO {
    @NotNull
    private final RandomAccessFile randomAccessFile;

    public C8784OooOOo(boolean z, RandomAccessFile randomAccessFile2) {
        super(z);
        this.randomAccessFile = randomAccessFile2;
    }

    public final synchronized void OooO0O0() {
        this.randomAccessFile.close();
    }

    public final synchronized void OooO0oo() {
        this.randomAccessFile.getFD().sync();
    }

    /* JADX WARNING: Code restructure failed: missing block: B:14:0x0022, code lost:
        return r2;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final synchronized int OooOOO(long r2, byte[] r4, int r5, int r6) {
        /*
            r1 = this;
            monitor-enter(r1)
            java.lang.String r0 = "array"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r4, r0)     // Catch:{ all -> 0x001f }
            java.io.RandomAccessFile r0 = r1.randomAccessFile     // Catch:{ all -> 0x001f }
            r0.seek(r2)     // Catch:{ all -> 0x001f }
            r2 = 0
        L_0x000c:
            if (r2 >= r6) goto L_0x0021
            java.io.RandomAccessFile r3 = r1.randomAccessFile     // Catch:{ all -> 0x001f }
            int r0 = r6 - r2
            int r3 = r3.read(r4, r5, r0)     // Catch:{ all -> 0x001f }
            r0 = -1
            if (r3 != r0) goto L_0x001d
            if (r2 != 0) goto L_0x0021
            monitor-exit(r1)
            return r0
        L_0x001d:
            int r2 = r2 + r3
            goto L_0x000c
        L_0x001f:
            r2 = move-exception
            goto L_0x0023
        L_0x0021:
            monitor-exit(r1)
            return r2
        L_0x0023:
            monitor-exit(r1)
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.oO0oooOO.C8784OooOOo.OooOOO(long, byte[], int, int):int");
    }

    public final synchronized long OooOOOo() {
        return this.randomAccessFile.length();
    }

    public final synchronized void OooOOoo(long j, byte[] bArr, int i, int i2) {
        C8255OooO0o0.OooOOO0(bArr, "array");
        this.randomAccessFile.seek(j);
        this.randomAccessFile.write(bArr, i, i2);
    }
}
