package com.bumptech.glide.load.resource.bitmap;

import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;
import oOOO0O0O.o0O00OOO.OooO0O0;
import oOOO0O0O.o0O00OOO.Wja3o2vx62;

public final class HISPj7KHQ7 extends FilterInputStream {
    private volatile byte[] buf;
    private final Wja3o2vx62 byteArrayPool;
    private int count;
    private int marklimit;
    private int markpos = -1;
    private int pos;

    public HISPj7KHQ7(InputStream inputStream, Wja3o2vx62 wja3o2vx62) {
        super(inputStream);
        this.byteArrayPool = wja3o2vx62;
        this.buf = (byte[]) ((OooO0O0) wja3o2vx62).eyd3OXAZgV(byte[].class, 65536);
    }

    public static void DxDJysLV5r() {
        throw new IOException("BufferedInputStream is closed");
    }

    public final int Wja3o2vx62(InputStream inputStream, byte[] bArr) {
        int i;
        int i2 = this.markpos;
        if (i2 == -1 || this.pos - i2 >= (i = this.marklimit)) {
            int read = inputStream.read(bArr);
            if (read > 0) {
                this.markpos = -1;
                this.pos = 0;
                this.count = read;
            }
            return read;
        }
        if (i2 == 0 && i > bArr.length && this.count == bArr.length) {
            int length = bArr.length * 2;
            if (length <= i) {
                i = length;
            }
            byte[] bArr2 = (byte[]) ((OooO0O0) this.byteArrayPool).eyd3OXAZgV(byte[].class, i);
            System.arraycopy(bArr, 0, bArr2, 0, bArr.length);
            this.buf = bArr2;
            ((OooO0O0) this.byteArrayPool).SJowARcXwM(bArr);
            bArr = bArr2;
        } else if (i2 > 0) {
            System.arraycopy(bArr, i2, bArr, 0, bArr.length - i2);
        }
        int i3 = this.pos - this.markpos;
        this.pos = i3;
        this.markpos = 0;
        this.count = 0;
        int read2 = inputStream.read(bArr, i3, bArr.length - i3);
        int i4 = this.pos;
        if (read2 > 0) {
            i4 += read2;
        }
        this.count = i4;
        return read2;
    }

    public final synchronized int available() {
        InputStream inputStream;
        inputStream = this.in;
        if (this.buf == null || inputStream == null) {
            DxDJysLV5r();
            throw null;
        }
        return (this.count - this.pos) + inputStream.available();
    }

    public final void close() {
        if (this.buf != null) {
            ((OooO0O0) this.byteArrayPool).SJowARcXwM(this.buf);
            this.buf = null;
        }
        InputStream inputStream = this.in;
        this.in = null;
        if (inputStream != null) {
            inputStream.close();
        }
    }

    public final synchronized void eyd3OXAZgV() {
        this.marklimit = this.buf.length;
    }

    public final synchronized void mark(int i) {
        this.marklimit = Math.max(this.marklimit, i);
        this.markpos = this.pos;
    }

    public final boolean markSupported() {
        return true;
    }

    /* JADX WARNING: Unknown top exception splitter block from list: {B:12:0x001b=Splitter:B:12:0x001b, B:28:0x003b=Splitter:B:28:0x003b} */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final synchronized int read() {
        /*
            r6 = this;
            monitor-enter(r6)
            byte[] r0 = r6.buf     // Catch:{ all -> 0x0019 }
            java.io.InputStream r1 = r6.in     // Catch:{ all -> 0x0019 }
            r2 = 0
            if (r0 == 0) goto L_0x003b
            if (r1 == 0) goto L_0x003b
            int r3 = r6.pos     // Catch:{ all -> 0x0019 }
            int r4 = r6.count     // Catch:{ all -> 0x0019 }
            r5 = -1
            if (r3 < r4) goto L_0x001b
            int r1 = r6.Wja3o2vx62(r1, r0)     // Catch:{ all -> 0x0019 }
            if (r1 != r5) goto L_0x001b
            monitor-exit(r6)
            return r5
        L_0x0019:
            r0 = move-exception
            goto L_0x003f
        L_0x001b:
            byte[] r1 = r6.buf     // Catch:{ all -> 0x0019 }
            if (r0 == r1) goto L_0x0028
            byte[] r0 = r6.buf     // Catch:{ all -> 0x0019 }
            if (r0 == 0) goto L_0x0024
            goto L_0x0028
        L_0x0024:
            DxDJysLV5r()     // Catch:{ all -> 0x0019 }
            throw r2     // Catch:{ all -> 0x0019 }
        L_0x0028:
            int r1 = r6.count     // Catch:{ all -> 0x0019 }
            int r2 = r6.pos     // Catch:{ all -> 0x0019 }
            int r1 = r1 - r2
            if (r1 <= 0) goto L_0x0039
            int r1 = r2 + 1
            r6.pos = r1     // Catch:{ all -> 0x0019 }
            byte r0 = r0[r2]     // Catch:{ all -> 0x0019 }
            r0 = r0 & 255(0xff, float:3.57E-43)
            monitor-exit(r6)
            return r0
        L_0x0039:
            monitor-exit(r6)
            return r5
        L_0x003b:
            DxDJysLV5r()     // Catch:{ all -> 0x0019 }
            throw r2     // Catch:{ all -> 0x0019 }
        L_0x003f:
            monitor-exit(r6)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.load.resource.bitmap.HISPj7KHQ7.read():int");
    }

    public final synchronized void release() {
        if (this.buf != null) {
            ((OooO0O0) this.byteArrayPool).SJowARcXwM(this.buf);
            this.buf = null;
        }
    }

    public final synchronized void reset() {
        if (this.buf != null) {
            int i = this.markpos;
            if (-1 != i) {
                this.pos = i;
            } else {
                throw new RecyclableBufferedInputStream$InvalidMarkException("Mark has been invalidated, pos: " + this.pos + " markLimit: " + this.marklimit);
            }
        } else {
            throw new IOException("Stream is closed");
        }
    }

    public final synchronized long skip(long j) {
        if (j < 1) {
            return 0;
        }
        byte[] bArr = this.buf;
        if (bArr != null) {
            InputStream inputStream = this.in;
            if (inputStream != null) {
                int i = this.count;
                int i2 = this.pos;
                if (((long) (i - i2)) >= j) {
                    this.pos = (int) (((long) i2) + j);
                    return j;
                }
                long j2 = ((long) i) - ((long) i2);
                this.pos = i;
                if (this.markpos == -1 || j > ((long) this.marklimit)) {
                    long skip = inputStream.skip(j - j2);
                    if (skip > 0) {
                        this.markpos = -1;
                    }
                    return j2 + skip;
                } else if (Wja3o2vx62(inputStream, bArr) == -1) {
                    return j2;
                } else {
                    int i3 = this.count;
                    int i4 = this.pos;
                    if (((long) (i3 - i4)) >= j - j2) {
                        this.pos = (int) ((((long) i4) + j) - j2);
                        return j;
                    }
                    long j3 = (j2 + ((long) i3)) - ((long) i4);
                    this.pos = i3;
                    return j3;
                }
            } else {
                DxDJysLV5r();
                throw null;
            }
        } else {
            DxDJysLV5r();
            throw null;
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:23:0x0031, code lost:
        return r4;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:35:0x0047, code lost:
        return r5;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:42:0x0054, code lost:
        return r5;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final synchronized int read(byte[] r7, int r8, int r9) {
        /*
            r6 = this;
            monitor-enter(r6)
            byte[] r0 = r6.buf     // Catch:{ all -> 0x002e }
            r1 = 0
            if (r0 == 0) goto L_0x0086
            if (r9 != 0) goto L_0x000b
            monitor-exit(r6)
            r7 = 0
            return r7
        L_0x000b:
            java.io.InputStream r2 = r6.in     // Catch:{ all -> 0x002e }
            if (r2 == 0) goto L_0x0082
            int r3 = r6.pos     // Catch:{ all -> 0x002e }
            int r4 = r6.count     // Catch:{ all -> 0x002e }
            if (r3 >= r4) goto L_0x0032
            int r4 = r4 - r3
            if (r4 < r9) goto L_0x0019
            r4 = r9
        L_0x0019:
            java.lang.System.arraycopy(r0, r3, r7, r8, r4)     // Catch:{ all -> 0x002e }
            int r3 = r6.pos     // Catch:{ all -> 0x002e }
            int r3 = r3 + r4
            r6.pos = r3     // Catch:{ all -> 0x002e }
            if (r4 == r9) goto L_0x0030
            int r3 = r2.available()     // Catch:{ all -> 0x002e }
            if (r3 != 0) goto L_0x002a
            goto L_0x0030
        L_0x002a:
            int r8 = r8 + r4
            int r3 = r9 - r4
            goto L_0x0033
        L_0x002e:
            r7 = move-exception
            goto L_0x008a
        L_0x0030:
            monitor-exit(r6)
            return r4
        L_0x0032:
            r3 = r9
        L_0x0033:
            int r4 = r6.markpos     // Catch:{ all -> 0x002e }
            r5 = -1
            if (r4 != r5) goto L_0x0048
            int r4 = r0.length     // Catch:{ all -> 0x002e }
            if (r3 < r4) goto L_0x0048
            int r4 = r2.read(r7, r8, r3)     // Catch:{ all -> 0x002e }
            if (r4 != r5) goto L_0x0072
            if (r3 != r9) goto L_0x0044
            goto L_0x0046
        L_0x0044:
            int r5 = r9 - r3
        L_0x0046:
            monitor-exit(r6)
            return r5
        L_0x0048:
            int r4 = r6.Wja3o2vx62(r2, r0)     // Catch:{ all -> 0x002e }
            if (r4 != r5) goto L_0x0055
            if (r3 != r9) goto L_0x0051
            goto L_0x0053
        L_0x0051:
            int r5 = r9 - r3
        L_0x0053:
            monitor-exit(r6)
            return r5
        L_0x0055:
            byte[] r4 = r6.buf     // Catch:{ all -> 0x002e }
            if (r0 == r4) goto L_0x0062
            byte[] r0 = r6.buf     // Catch:{ all -> 0x002e }
            if (r0 == 0) goto L_0x005e
            goto L_0x0062
        L_0x005e:
            DxDJysLV5r()     // Catch:{ all -> 0x002e }
            throw r1     // Catch:{ all -> 0x002e }
        L_0x0062:
            int r4 = r6.count     // Catch:{ all -> 0x002e }
            int r5 = r6.pos     // Catch:{ all -> 0x002e }
            int r4 = r4 - r5
            if (r4 < r3) goto L_0x006a
            r4 = r3
        L_0x006a:
            java.lang.System.arraycopy(r0, r5, r7, r8, r4)     // Catch:{ all -> 0x002e }
            int r5 = r6.pos     // Catch:{ all -> 0x002e }
            int r5 = r5 + r4
            r6.pos = r5     // Catch:{ all -> 0x002e }
        L_0x0072:
            int r3 = r3 - r4
            if (r3 != 0) goto L_0x0077
            monitor-exit(r6)
            return r9
        L_0x0077:
            int r5 = r2.available()     // Catch:{ all -> 0x002e }
            if (r5 != 0) goto L_0x0080
            int r9 = r9 - r3
            monitor-exit(r6)
            return r9
        L_0x0080:
            int r8 = r8 + r4
            goto L_0x0033
        L_0x0082:
            DxDJysLV5r()     // Catch:{ all -> 0x002e }
            throw r1     // Catch:{ all -> 0x002e }
        L_0x0086:
            DxDJysLV5r()     // Catch:{ all -> 0x002e }
            throw r1     // Catch:{ all -> 0x002e }
        L_0x008a:
            monitor-exit(r6)
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.load.resource.bitmap.HISPj7KHQ7.read(byte[], int, int):int");
    }
}
