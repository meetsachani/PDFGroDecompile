package com.tom_roush.pdfbox.io;

import com.inmobi.commons.core.configs.AdConfig;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.io.EOFException;
import java.io.File;
import java.io.InputStream;
import java.io.RandomAccessFile;
import java.util.Map;
import oOOO0O0O.oO0oOOOo.C8280BsUTWEAMAI;

public final class HISPj7KHQ7 extends InputStream implements C8280BsUTWEAMAI {
    private static final String TMP_FILE_PREFIX = "tmpPDFBox";
    private byte[] curPage = new byte[this.pageSize];
    private long curPageOffset = -1;
    private final long fileLength;
    private long fileOffset = 0;
    private boolean isClosed;
    /* access modifiers changed from: private */
    public byte[] lastRemovedCachePage = null;
    /* access modifiers changed from: private */
    public int maxCachedPages = 1000;
    private int offsetWithinPage = 0;
    private final Map<Long, byte[]> pageCache = new RandomAccessBufferedFileInputStream$1(this, this.maxCachedPages, 0.75f, true);
    private long pageOffsetMask = -4096;
    private int pageSize = 4096;
    private int pageSizeShift = 12;
    private final RandomAccessFile raFile;
    private File tempFile;

    public HISPj7KHQ7(File file) {
        this.raFile = new RandomAccessFile(file, CampaignEx.JSON_KEY_AD_R);
        this.fileLength = file.length();
        seek(0);
    }

    public final byte[] BsUTWEAMAI(int i) {
        byte[] bArr = new byte[i];
        int i2 = 0;
        do {
            int read = read(bArr, i2, i - i2);
            if (read >= 0) {
                i2 += read;
            } else {
                throw new EOFException();
            }
        } while (i2 < i);
        return bArr;
    }

    public final boolean R7N8DF4OVS() {
        return peek() == -1;
    }

    public final int available() {
        return (int) Math.min(this.fileLength - this.fileOffset, 2147483647L);
    }

    public final void close() {
        this.raFile.close();
        File file = this.tempFile;
        if (file != null) {
            file.delete();
        }
        this.pageCache.clear();
        this.isClosed = true;
    }

    public final long getPosition() {
        return this.fileOffset;
    }

    public final long length() {
        return this.fileLength;
    }

    public final void o00Ooo(int i) {
        seek(this.fileOffset - ((long) i));
    }

    public final int peek() {
        int read = read();
        if (read != -1) {
            o00Ooo(1);
        }
        return read;
    }

    public final int read() {
        long j = this.fileOffset;
        if (j >= this.fileLength) {
            return -1;
        }
        if (this.offsetWithinPage == this.pageSize) {
            seek(j);
        }
        this.fileOffset++;
        byte[] bArr = this.curPage;
        int i = this.offsetWithinPage;
        this.offsetWithinPage = i + 1;
        return bArr[i] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
    }

    public final void seek(long j) {
        int read;
        long j2 = this.pageOffsetMask & j;
        if (j2 != this.curPageOffset) {
            byte[] bArr = this.pageCache.get(Long.valueOf(j2));
            if (bArr == null) {
                this.raFile.seek(j2);
                bArr = this.lastRemovedCachePage;
                if (bArr != null) {
                    this.lastRemovedCachePage = null;
                } else {
                    bArr = new byte[this.pageSize];
                }
                int i = 0;
                while (true) {
                    int i2 = this.pageSize;
                    if (i >= i2 || (read = this.raFile.read(bArr, i, i2 - i)) < 0) {
                        this.pageCache.put(Long.valueOf(j2), bArr);
                    } else {
                        i += read;
                    }
                }
                this.pageCache.put(Long.valueOf(j2), bArr);
            }
            this.curPageOffset = j2;
            this.curPage = bArr;
        }
        this.offsetWithinPage = (int) (j - this.curPageOffset);
        this.fileOffset = j;
    }

    public final long skip(long j) {
        long j2 = this.fileLength;
        long j3 = this.fileOffset;
        if (j2 - j3 < j) {
            j = j2 - j3;
        }
        int i = this.pageSize;
        if (j < ((long) i)) {
            int i2 = this.offsetWithinPage;
            if (((long) i2) + j <= ((long) i)) {
                this.offsetWithinPage = (int) (((long) i2) + j);
                this.fileOffset = j3 + j;
                return j;
            }
        }
        seek(j3 + j);
        return j;
    }

    public final int read(byte[] bArr) {
        return read(bArr, 0, bArr.length);
    }

    public final int read(byte[] bArr, int i, int i2) {
        long j = this.fileOffset;
        if (j >= this.fileLength) {
            return -1;
        }
        if (this.offsetWithinPage == this.pageSize) {
            seek(j);
        }
        int min = Math.min(this.pageSize - this.offsetWithinPage, i2);
        long j2 = this.fileLength;
        long j3 = this.fileOffset;
        if (j2 - j3 < ((long) this.pageSize)) {
            min = Math.min(min, (int) (j2 - j3));
        }
        System.arraycopy(this.curPage, this.offsetWithinPage, bArr, i, min);
        this.offsetWithinPage += min;
        this.fileOffset += (long) min;
        return min;
    }
}
