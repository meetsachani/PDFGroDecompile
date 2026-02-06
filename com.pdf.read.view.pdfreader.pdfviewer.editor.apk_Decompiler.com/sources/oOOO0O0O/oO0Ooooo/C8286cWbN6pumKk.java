package oOOO0O0O.oO0oOOOo;

import java.io.Closeable;
import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.util.BitSet;
import oOOO0O0O.o000ooo0.OooOOO0;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;

/* renamed from: oOOO0O0O.oO0oOOOo.cWbN6pumKk  reason: case insensitive filesystem */
public final class C8286cWbN6pumKk implements Closeable {
    private static final int ENLARGE_PAGE_COUNT = 16;
    private static final int INIT_UNRESTRICTED_MAINMEM_PAGECOUNT = 100000;
    private static final int PAGE_SIZE = 4096;
    private File file;
    private final BitSet freePages;
    private final int inMemoryMaxPageCount;
    private volatile byte[][] inMemoryPages;
    private final Object ioLock = new Object();
    private volatile boolean isClosed;
    private final boolean maxMainMemoryIsRestricted;
    private final int maxPageCount;
    private volatile int pageCount = 0;
    private RandomAccessFile raf;
    private final File scratchFileDirectory;
    private final boolean useScratchFile;

    public C8286cWbN6pumKk(C8282HISPj7KHQ7 hISPj7KHQ7) {
        BitSet bitSet = new BitSet();
        this.freePages = bitSet;
        this.isClosed = false;
        boolean z = true;
        boolean z2 = !hISPj7KHQ7.R7N8DF4OVS() || hISPj7KHQ7.DxDJysLV5r();
        this.maxMainMemoryIsRestricted = z2;
        z = (!z2 || !hISPj7KHQ7.cWbN6pumKk()) ? false : z;
        this.useScratchFile = z;
        File eyd3OXAZgV = z ? hISPj7KHQ7.eyd3OXAZgV() : null;
        this.scratchFileDirectory = eyd3OXAZgV;
        if (eyd3OXAZgV == null || eyd3OXAZgV.isDirectory()) {
            int i = Integer.MAX_VALUE;
            this.maxPageCount = hISPj7KHQ7.BsUTWEAMAI() ? (int) Math.min(2147483647L, hISPj7KHQ7.Wja3o2vx62() / 4096) : Integer.MAX_VALUE;
            if (!hISPj7KHQ7.R7N8DF4OVS()) {
                i = 0;
            } else if (hISPj7KHQ7.DxDJysLV5r()) {
                i = (int) Math.min(2147483647L, hISPj7KHQ7.HISPj7KHQ7() / 4096);
            }
            this.inMemoryMaxPageCount = i;
            this.inMemoryPages = new byte[(!z2 ? 100000 : i)][];
            bitSet.set(0, this.inMemoryPages.length);
            return;
        }
        throw new IOException("Scratch file directory does not exist: " + eyd3OXAZgV);
    }

    public final int DxDJysLV5r() {
        int nextSetBit;
        synchronized (this.freePages) {
            try {
                nextSetBit = this.freePages.nextSetBit(0);
                if (nextSetBit < 0) {
                    eyd3OXAZgV();
                    nextSetBit = this.freePages.nextSetBit(0);
                    if (nextSetBit < 0) {
                        throw new IOException("Maximum allowed scratch file memory exceeded.");
                    }
                }
                this.freePages.clear(nextSetBit);
                if (nextSetBit >= this.pageCount) {
                    this.pageCount = nextSetBit + 1;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return nextSetBit;
    }

    public final byte[] OooO0O0(int i) {
        byte[] bArr;
        if (i < 0 || i >= this.pageCount) {
            Wja3o2vx62();
            StringBuilder OooOO0 = C2371HISPj7KHQ7.OooOO0(i, "Page index out of range: ", ". Max value: ");
            OooOO0.append(this.pageCount - 1);
            throw new IOException(OooOO0.toString());
        } else if (i < this.inMemoryMaxPageCount) {
            byte[] bArr2 = this.inMemoryPages[i];
            if (bArr2 != null) {
                return bArr2;
            }
            Wja3o2vx62();
            throw new IOException(OooOOO0.SJowARcXwM("Requested page with index ", i, " was not written before."));
        } else {
            synchronized (this.ioLock) {
                try {
                    RandomAccessFile randomAccessFile = this.raf;
                    if (randomAccessFile != null) {
                        bArr = new byte[4096];
                        randomAccessFile.seek((((long) i) - ((long) this.inMemoryMaxPageCount)) * 4096);
                        this.raf.readFully(bArr);
                    } else {
                        Wja3o2vx62();
                        throw new IOException("Missing scratch file to read page with index " + i + " from.");
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            return bArr;
        }
    }

    public final void OooO0oo(int i, byte[] bArr) {
        if (i < 0 || i >= this.pageCount) {
            Wja3o2vx62();
            StringBuilder OooOO0 = C2371HISPj7KHQ7.OooOO0(i, "Page index out of range: ", ". Max value: ");
            OooOO0.append(this.pageCount - 1);
            throw new IOException(OooOO0.toString());
        } else if (bArr.length != 4096) {
            throw new IOException(C2371HISPj7KHQ7.OooO0o0(new StringBuilder("Wrong page size to write: "), bArr.length, ". Expected: 4096"));
        } else if (i < this.inMemoryMaxPageCount) {
            if (this.maxMainMemoryIsRestricted) {
                this.inMemoryPages[i] = bArr;
            } else {
                synchronized (this.ioLock) {
                    this.inMemoryPages[i] = bArr;
                }
            }
            Wja3o2vx62();
        } else {
            synchronized (this.ioLock) {
                Wja3o2vx62();
                this.raf.seek((((long) i) - ((long) this.inMemoryMaxPageCount)) * 4096);
                this.raf.write(bArr);
            }
        }
    }

    public final void OyIbF7L6XB(int i, int[] iArr) {
        synchronized (this.freePages) {
            int i2 = 0;
            while (i2 < i) {
                try {
                    int i3 = iArr[i2];
                    if (i3 >= 0 && i3 < this.pageCount && !this.freePages.get(i3)) {
                        this.freePages.set(i3);
                        if (i3 < this.inMemoryMaxPageCount) {
                            this.inMemoryPages[i3] = null;
                        }
                    }
                    i2++;
                } finally {
                }
            }
        }
    }

    public final void Wja3o2vx62() {
        if (this.isClosed) {
            throw new IOException("Scratch file already closed");
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:25:0x0047, code lost:
        r0 = r4.freePages;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:26:0x0049, code lost:
        monitor-enter(r0);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:28:?, code lost:
        r4.freePages.clear();
        r4.pageCount = 0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:29:0x0052, code lost:
        monitor-exit(r0);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:30:0x0053, code lost:
        if (r2 != null) goto L_0x0056;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:31:0x0055, code lost:
        return;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:32:0x0056, code lost:
        throw r2;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void close() {
        /*
            r4 = this;
            java.lang.String r0 = "Error deleting scratch file: "
            java.lang.Object r1 = r4.ioLock
            monitor-enter(r1)
            boolean r2 = r4.isClosed     // Catch:{ all -> 0x000b }
            if (r2 == 0) goto L_0x000d
            monitor-exit(r1)     // Catch:{ all -> 0x000b }
            return
        L_0x000b:
            r0 = move-exception
            goto L_0x005a
        L_0x000d:
            r2 = 1
            r4.isClosed = r2     // Catch:{ all -> 0x000b }
            java.io.RandomAccessFile r2 = r4.raf     // Catch:{ all -> 0x000b }
            if (r2 == 0) goto L_0x001a
            r2.close()     // Catch:{ IOException -> 0x0018 }
            goto L_0x001a
        L_0x0018:
            r2 = move-exception
            goto L_0x001b
        L_0x001a:
            r2 = 0
        L_0x001b:
            java.io.File r3 = r4.file     // Catch:{ all -> 0x000b }
            if (r3 == 0) goto L_0x0046
            boolean r3 = r3.delete()     // Catch:{ all -> 0x000b }
            if (r3 != 0) goto L_0x0046
            java.io.File r3 = r4.file     // Catch:{ all -> 0x000b }
            boolean r3 = r3.exists()     // Catch:{ all -> 0x000b }
            if (r3 == 0) goto L_0x0046
            if (r2 != 0) goto L_0x0046
            java.io.IOException r2 = new java.io.IOException     // Catch:{ all -> 0x000b }
            java.lang.StringBuilder r3 = new java.lang.StringBuilder     // Catch:{ all -> 0x000b }
            r3.<init>(r0)     // Catch:{ all -> 0x000b }
            java.io.File r0 = r4.file     // Catch:{ all -> 0x000b }
            java.lang.String r0 = r0.getAbsolutePath()     // Catch:{ all -> 0x000b }
            r3.append(r0)     // Catch:{ all -> 0x000b }
            java.lang.String r0 = r3.toString()     // Catch:{ all -> 0x000b }
            r2.<init>(r0)     // Catch:{ all -> 0x000b }
        L_0x0046:
            monitor-exit(r1)     // Catch:{ all -> 0x000b }
            java.util.BitSet r0 = r4.freePages
            monitor-enter(r0)
            java.util.BitSet r1 = r4.freePages     // Catch:{ all -> 0x0057 }
            r1.clear()     // Catch:{ all -> 0x0057 }
            r1 = 0
            r4.pageCount = r1     // Catch:{ all -> 0x0057 }
            monitor-exit(r0)     // Catch:{ all -> 0x0057 }
            if (r2 != 0) goto L_0x0056
            return
        L_0x0056:
            throw r2
        L_0x0057:
            r1 = move-exception
            monitor-exit(r0)     // Catch:{ all -> 0x0057 }
            throw r1
        L_0x005a:
            monitor-exit(r1)     // Catch:{ all -> 0x000b }
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.oO0oOOOo.C8286cWbN6pumKk.close():void");
    }

    /* JADX WARNING: Code restructure failed: missing block: B:44:0x01a1, code lost:
        return;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void eyd3OXAZgV() {
        /*
            r15 = this;
            java.lang.String r0 = "fileLen after2:  "
            java.lang.String r1 = "fileLen after1: "
            java.lang.String r2 = "fileLen before: "
            java.lang.String r3 = "file: "
            java.lang.String r4 = "Expected scratch file size of "
            java.lang.String r5 = "Error deleting scratch file: "
            java.lang.Object r6 = r15.ioLock
            monitor-enter(r6)
            r15.Wja3o2vx62()     // Catch:{ all -> 0x001a }
            int r7 = r15.pageCount     // Catch:{ all -> 0x001a }
            int r8 = r15.maxPageCount     // Catch:{ all -> 0x001a }
            if (r7 < r8) goto L_0x001d
            monitor-exit(r6)     // Catch:{ all -> 0x001a }
            return
        L_0x001a:
            r0 = move-exception
            goto L_0x01a2
        L_0x001d:
            boolean r7 = r15.useScratchFile     // Catch:{ all -> 0x001a }
            r8 = 0
            if (r7 == 0) goto L_0x017d
            java.io.RandomAccessFile r7 = r15.raf     // Catch:{ all -> 0x001a }
            if (r7 != 0) goto L_0x005f
            java.lang.String r7 = "PDFBox"
            java.lang.String r9 = ".tmp"
            java.io.File r10 = r15.scratchFileDirectory     // Catch:{ all -> 0x001a }
            java.io.File r7 = java.io.File.createTempFile(r7, r9, r10)     // Catch:{ all -> 0x001a }
            r15.file = r7     // Catch:{ all -> 0x001a }
            java.io.RandomAccessFile r7 = new java.io.RandomAccessFile     // Catch:{ IOException -> 0x003e }
            java.io.File r9 = r15.file     // Catch:{ IOException -> 0x003e }
            java.lang.String r10 = "rw"
            r7.<init>(r9, r10)     // Catch:{ IOException -> 0x003e }
            r15.raf = r7     // Catch:{ IOException -> 0x003e }
            goto L_0x005f
        L_0x003e:
            r0 = move-exception
            java.io.File r1 = r15.file     // Catch:{ all -> 0x001a }
            boolean r1 = r1.delete()     // Catch:{ all -> 0x001a }
            if (r1 != 0) goto L_0x005e
            java.lang.String r1 = "PdfBox-Android"
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch:{ all -> 0x001a }
            r2.<init>(r5)     // Catch:{ all -> 0x001a }
            java.io.File r3 = r15.file     // Catch:{ all -> 0x001a }
            java.lang.String r3 = r3.getAbsolutePath()     // Catch:{ all -> 0x001a }
            r2.append(r3)     // Catch:{ all -> 0x001a }
            java.lang.String r2 = r2.toString()     // Catch:{ all -> 0x001a }
            android.util.Log.w(r1, r2)     // Catch:{ all -> 0x001a }
        L_0x005e:
            throw r0     // Catch:{ all -> 0x001a }
        L_0x005f:
            java.io.RandomAccessFile r5 = r15.raf     // Catch:{ all -> 0x001a }
            long r9 = r5.length()     // Catch:{ all -> 0x001a }
            int r5 = r15.pageCount     // Catch:{ all -> 0x001a }
            long r11 = (long) r5     // Catch:{ all -> 0x001a }
            int r5 = r15.inMemoryMaxPageCount     // Catch:{ all -> 0x001a }
            long r13 = (long) r5     // Catch:{ all -> 0x001a }
            long r11 = r11 - r13
            r13 = 4096(0x1000, double:2.0237E-320)
            long r11 = r11 * r13
            int r5 = (r11 > r9 ? 1 : (r11 == r9 ? 0 : -1))
            if (r5 != 0) goto L_0x0159
            int r4 = r15.pageCount     // Catch:{ all -> 0x001a }
            int r4 = r4 + 16
            int r5 = r15.pageCount     // Catch:{ all -> 0x001a }
            if (r4 <= r5) goto L_0x01a0
            boolean r4 = oOOO0O0O.oO00OoO0.C7345HISPj7KHQ7.HISPj7KHQ7()     // Catch:{ all -> 0x001a }
            if (r4 == 0) goto L_0x00c1
            java.lang.String r4 = "PdfBox-Android"
            java.lang.StringBuilder r5 = new java.lang.StringBuilder     // Catch:{ all -> 0x001a }
            r5.<init>(r3)     // Catch:{ all -> 0x001a }
            java.io.File r3 = r15.file     // Catch:{ all -> 0x001a }
            r5.append(r3)     // Catch:{ all -> 0x001a }
            java.lang.String r3 = r5.toString()     // Catch:{ all -> 0x001a }
            android.util.Log.d(r4, r3)     // Catch:{ all -> 0x001a }
            java.lang.String r3 = "PdfBox-Android"
            java.lang.StringBuilder r4 = new java.lang.StringBuilder     // Catch:{ all -> 0x001a }
            r4.<init>(r2)     // Catch:{ all -> 0x001a }
            r4.append(r9)     // Catch:{ all -> 0x001a }
            java.lang.String r2 = ", raf length: "
            r4.append(r2)     // Catch:{ all -> 0x001a }
            java.io.RandomAccessFile r2 = r15.raf     // Catch:{ all -> 0x001a }
            long r11 = r2.length()     // Catch:{ all -> 0x001a }
            r4.append(r11)     // Catch:{ all -> 0x001a }
            java.lang.String r2 = ", file length: "
            r4.append(r2)     // Catch:{ all -> 0x001a }
            java.io.File r2 = r15.file     // Catch:{ all -> 0x001a }
            long r11 = r2.length()     // Catch:{ all -> 0x001a }
            r4.append(r11)     // Catch:{ all -> 0x001a }
            java.lang.String r2 = r4.toString()     // Catch:{ all -> 0x001a }
            android.util.Log.d(r3, r2)     // Catch:{ all -> 0x001a }
        L_0x00c1:
            r2 = 65536(0x10000, double:3.2379E-319)
            long r2 = r2 + r9
            java.io.RandomAccessFile r4 = r15.raf     // Catch:{ all -> 0x001a }
            r4.setLength(r2)     // Catch:{ all -> 0x001a }
            boolean r4 = oOOO0O0O.oO00OoO0.C7345HISPj7KHQ7.HISPj7KHQ7()     // Catch:{ all -> 0x001a }
            if (r4 == 0) goto L_0x00fd
            java.lang.String r4 = "PdfBox-Android"
            java.lang.StringBuilder r5 = new java.lang.StringBuilder     // Catch:{ all -> 0x001a }
            r5.<init>(r1)     // Catch:{ all -> 0x001a }
            r5.append(r2)     // Catch:{ all -> 0x001a }
            java.lang.String r1 = ", raf length: "
            r5.append(r1)     // Catch:{ all -> 0x001a }
            java.io.RandomAccessFile r1 = r15.raf     // Catch:{ all -> 0x001a }
            long r11 = r1.length()     // Catch:{ all -> 0x001a }
            r5.append(r11)     // Catch:{ all -> 0x001a }
            java.lang.String r1 = ", file length: "
            r5.append(r1)     // Catch:{ all -> 0x001a }
            java.io.File r1 = r15.file     // Catch:{ all -> 0x001a }
            long r11 = r1.length()     // Catch:{ all -> 0x001a }
            r5.append(r11)     // Catch:{ all -> 0x001a }
            java.lang.String r1 = r5.toString()     // Catch:{ all -> 0x001a }
            android.util.Log.d(r4, r1)     // Catch:{ all -> 0x001a }
        L_0x00fd:
            java.io.RandomAccessFile r1 = r15.raf     // Catch:{ all -> 0x001a }
            long r4 = r1.length()     // Catch:{ all -> 0x001a }
            int r1 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r1 == 0) goto L_0x014d
            java.io.RandomAccessFile r1 = r15.raf     // Catch:{ all -> 0x001a }
            long r4 = r1.getFilePointer()     // Catch:{ all -> 0x001a }
            java.io.RandomAccessFile r1 = r15.raf     // Catch:{ all -> 0x001a }
            r11 = 65535(0xffff, double:3.23786E-319)
            long r9 = r9 + r11
            r1.seek(r9)     // Catch:{ all -> 0x001a }
            java.io.RandomAccessFile r1 = r15.raf     // Catch:{ all -> 0x001a }
            r1.write(r8)     // Catch:{ all -> 0x001a }
            java.io.RandomAccessFile r1 = r15.raf     // Catch:{ all -> 0x001a }
            r1.seek(r4)     // Catch:{ all -> 0x001a }
            java.lang.String r1 = "PdfBox-Android"
            java.lang.StringBuilder r4 = new java.lang.StringBuilder     // Catch:{ all -> 0x001a }
            r4.<init>(r0)     // Catch:{ all -> 0x001a }
            r4.append(r2)     // Catch:{ all -> 0x001a }
            java.lang.String r0 = ", raf length: "
            r4.append(r0)     // Catch:{ all -> 0x001a }
            java.io.RandomAccessFile r0 = r15.raf     // Catch:{ all -> 0x001a }
            long r2 = r0.length()     // Catch:{ all -> 0x001a }
            r4.append(r2)     // Catch:{ all -> 0x001a }
            java.lang.String r0 = ", file length: "
            r4.append(r0)     // Catch:{ all -> 0x001a }
            java.io.File r0 = r15.file     // Catch:{ all -> 0x001a }
            long r2 = r0.length()     // Catch:{ all -> 0x001a }
            r4.append(r2)     // Catch:{ all -> 0x001a }
            java.lang.String r0 = r4.toString()     // Catch:{ all -> 0x001a }
            android.util.Log.d(r1, r0)     // Catch:{ all -> 0x001a }
        L_0x014d:
            java.util.BitSet r0 = r15.freePages     // Catch:{ all -> 0x001a }
            int r1 = r15.pageCount     // Catch:{ all -> 0x001a }
            int r2 = r15.pageCount     // Catch:{ all -> 0x001a }
            int r2 = r2 + 16
            r0.set(r1, r2)     // Catch:{ all -> 0x001a }
            goto L_0x01a0
        L_0x0159:
            java.io.IOException r0 = new java.io.IOException     // Catch:{ all -> 0x001a }
            java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch:{ all -> 0x001a }
            r1.<init>(r4)     // Catch:{ all -> 0x001a }
            r1.append(r11)     // Catch:{ all -> 0x001a }
            java.lang.String r2 = " but found "
            r1.append(r2)     // Catch:{ all -> 0x001a }
            r1.append(r9)     // Catch:{ all -> 0x001a }
            java.lang.String r2 = " in file "
            r1.append(r2)     // Catch:{ all -> 0x001a }
            java.io.File r2 = r15.file     // Catch:{ all -> 0x001a }
            r1.append(r2)     // Catch:{ all -> 0x001a }
            java.lang.String r1 = r1.toString()     // Catch:{ all -> 0x001a }
            r0.<init>(r1)     // Catch:{ all -> 0x001a }
            throw r0     // Catch:{ all -> 0x001a }
        L_0x017d:
            boolean r0 = r15.maxMainMemoryIsRestricted     // Catch:{ all -> 0x001a }
            if (r0 != 0) goto L_0x01a0
            byte[][] r0 = r15.inMemoryPages     // Catch:{ all -> 0x001a }
            int r0 = r0.length     // Catch:{ all -> 0x001a }
            long r1 = (long) r0     // Catch:{ all -> 0x001a }
            r3 = 2
            long r1 = r1 * r3
            r3 = 2147483647(0x7fffffff, double:1.060997895E-314)
            long r1 = java.lang.Math.min(r1, r3)     // Catch:{ all -> 0x001a }
            int r1 = (int) r1     // Catch:{ all -> 0x001a }
            if (r1 <= r0) goto L_0x01a0
            byte[][] r2 = new byte[r1][]     // Catch:{ all -> 0x001a }
            byte[][] r3 = r15.inMemoryPages     // Catch:{ all -> 0x001a }
            java.lang.System.arraycopy(r3, r8, r2, r8, r0)     // Catch:{ all -> 0x001a }
            r15.inMemoryPages = r2     // Catch:{ all -> 0x001a }
            java.util.BitSet r2 = r15.freePages     // Catch:{ all -> 0x001a }
            r2.set(r0, r1)     // Catch:{ all -> 0x001a }
        L_0x01a0:
            monitor-exit(r6)     // Catch:{ all -> 0x001a }
            return
        L_0x01a2:
            monitor-exit(r6)     // Catch:{ all -> 0x001a }
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.oO0oOOOo.C8286cWbN6pumKk.eyd3OXAZgV():void");
    }
}
