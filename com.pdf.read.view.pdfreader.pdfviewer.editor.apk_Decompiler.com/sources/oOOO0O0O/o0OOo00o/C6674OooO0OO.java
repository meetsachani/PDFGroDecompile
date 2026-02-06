package oOOO0O0O.o0ooO00o;

import java.io.RandomAccessFile;

/* renamed from: oOOO0O0O.o0ooO00o.OooO0OO  reason: case insensitive filesystem */
public final class C6674OooO0OO implements C6675OooO0Oo {
    private final long length;
    private final RandomAccessFile raf;

    public C6674OooO0OO(RandomAccessFile randomAccessFile) {
        this.raf = randomAccessFile;
        this.length = randomAccessFile.length();
    }

    public final int HISPj7KHQ7(long j, byte[] bArr, int i, int i2) {
        if (j > this.length) {
            return -1;
        }
        this.raf.seek(j);
        return this.raf.read(bArr, i, i2);
    }

    public final int Wja3o2vx62(long j) {
        if (j > this.raf.length()) {
            return -1;
        }
        this.raf.seek(j);
        return this.raf.read();
    }

    public final void close() {
        this.raf.close();
    }

    public final long length() {
        return this.length;
    }
}
