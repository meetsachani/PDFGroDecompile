package oOOO0O0O.oO0oOOOo;

import android.util.Log;
import com.inmobi.commons.core.configs.AdConfig;
import java.io.EOFException;
import java.io.IOException;
import oOOO0O0O.o000ooo0.OooOOO0;
import oOOO0O0O.oO00OoO0.C7345HISPj7KHQ7;

/* renamed from: oOOO0O0O.oO0oOOOo.SJowARcXwM  reason: case insensitive filesystem */
public final class C8284SJowARcXwM implements C8285Wja3o2vx62 {
    private byte[] currentPage;
    private boolean currentPageContentChanged = false;
    private long currentPageOffset;
    private int currentPagePositionInPageIndexes;
    private int pageCount = 0;
    private C8286cWbN6pumKk pageHandler;
    private int[] pageIndexes = new int[16];
    private final int pageSize;
    private int positionInPage;
    private long size = 0;

    public C8284SJowARcXwM(C8286cWbN6pumKk cwbn6pumkk) {
        cwbn6pumkk.Wja3o2vx62();
        this.pageHandler = cwbn6pumkk;
        this.pageSize = 4096;
        Wja3o2vx62();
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

    public final boolean DxDJysLV5r(boolean z) {
        if (this.positionInPage >= this.pageSize) {
            if (this.currentPageContentChanged) {
                this.pageHandler.OooO0oo(this.pageIndexes[this.currentPagePositionInPageIndexes], this.currentPage);
                this.currentPageContentChanged = false;
            }
            int i = this.currentPagePositionInPageIndexes + 1;
            if (i < this.pageCount) {
                C8286cWbN6pumKk cwbn6pumkk = this.pageHandler;
                int[] iArr = this.pageIndexes;
                this.currentPagePositionInPageIndexes = i;
                this.currentPage = cwbn6pumkk.OooO0O0(iArr[i]);
                this.currentPageOffset = ((long) this.currentPagePositionInPageIndexes) * ((long) this.pageSize);
                this.positionInPage = 0;
            } else if (!z) {
                return false;
            } else {
                Wja3o2vx62();
            }
        }
        return true;
    }

    public final void OooO0O0(byte[] bArr, int i, int i2) {
        eyd3OXAZgV();
        while (i2 > 0) {
            DxDJysLV5r(true);
            int min = Math.min(i2, this.pageSize - this.positionInPage);
            System.arraycopy(bArr, i, this.currentPage, this.positionInPage, min);
            this.positionInPage += min;
            this.currentPageContentChanged = true;
            i += min;
            i2 -= min;
        }
        long j = this.currentPageOffset;
        int i3 = this.positionInPage;
        if (((long) i3) + j > this.size) {
            this.size = j + ((long) i3);
        }
    }

    public final void OyIbF7L6XB(int i) {
        eyd3OXAZgV();
        DxDJysLV5r(true);
        byte[] bArr = this.currentPage;
        int i2 = this.positionInPage;
        int i3 = i2 + 1;
        this.positionInPage = i3;
        bArr[i2] = (byte) i;
        this.currentPageContentChanged = true;
        long j = this.currentPageOffset + ((long) i3);
        if (j > this.size) {
            this.size = j;
        }
    }

    public final boolean R7N8DF4OVS() {
        eyd3OXAZgV();
        return this.currentPageOffset + ((long) this.positionInPage) >= this.size;
    }

    public final void Wja3o2vx62() {
        int i = this.pageCount;
        int i2 = i + 1;
        int[] iArr = this.pageIndexes;
        if (i2 >= iArr.length) {
            int length = iArr.length * 2;
            if (length < iArr.length) {
                if (iArr.length != Integer.MAX_VALUE) {
                    length = Integer.MAX_VALUE;
                } else {
                    throw new IOException("Maximum buffer size reached.");
                }
            }
            int[] iArr2 = new int[length];
            System.arraycopy(iArr, 0, iArr2, 0, i);
            this.pageIndexes = iArr2;
        }
        int DxDJysLV5r = this.pageHandler.DxDJysLV5r();
        int[] iArr3 = this.pageIndexes;
        int i3 = this.pageCount;
        iArr3[i3] = DxDJysLV5r;
        this.currentPagePositionInPageIndexes = i3;
        int i4 = this.pageSize;
        this.currentPageOffset = ((long) i3) * ((long) i4);
        this.pageCount = i3 + 1;
        this.currentPage = new byte[i4];
        this.positionInPage = 0;
    }

    public final void close() {
        C8286cWbN6pumKk cwbn6pumkk = this.pageHandler;
        if (cwbn6pumkk != null) {
            cwbn6pumkk.OyIbF7L6XB(this.pageCount, this.pageIndexes);
            this.pageHandler = null;
            this.pageIndexes = null;
            this.currentPage = null;
            this.currentPageOffset = 0;
            this.currentPagePositionInPageIndexes = -1;
            this.positionInPage = 0;
            this.size = 0;
        }
    }

    public final void eyd3OXAZgV() {
        C8286cWbN6pumKk cwbn6pumkk = this.pageHandler;
        if (cwbn6pumkk != null) {
            cwbn6pumkk.Wja3o2vx62();
            return;
        }
        throw new IOException("Buffer already closed");
    }

    public final void finalize() {
        try {
            if (this.pageHandler != null && C7345HISPj7KHQ7.HISPj7KHQ7()) {
                Log.d("PdfBox-Android", "ScratchFileBuffer not closed!");
            }
            close();
            super.finalize();
        } catch (Throwable th) {
            super.finalize();
            throw th;
        }
    }

    public final long getPosition() {
        eyd3OXAZgV();
        return this.currentPageOffset + ((long) this.positionInPage);
    }

    public final boolean isClosed() {
        return this.pageHandler == null;
    }

    public final long length() {
        return this.size;
    }

    public final void o00Ooo(int i) {
        seek((this.currentPageOffset + ((long) this.positionInPage)) - ((long) i));
    }

    public final int peek() {
        byte b2;
        eyd3OXAZgV();
        if (this.currentPageOffset + ((long) this.positionInPage) >= this.size) {
            b2 = -1;
        } else if (DxDJysLV5r(false)) {
            byte[] bArr = this.currentPage;
            int i = this.positionInPage;
            this.positionInPage = i + 1;
            b2 = bArr[i] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
        } else {
            throw new IOException("Unexpectedly no bytes available for read in buffer.");
        }
        if (b2 != -1) {
            o00Ooo(1);
        }
        return b2;
    }

    public final int read() {
        eyd3OXAZgV();
        if (this.currentPageOffset + ((long) this.positionInPage) >= this.size) {
            return -1;
        }
        if (DxDJysLV5r(false)) {
            byte[] bArr = this.currentPage;
            int i = this.positionInPage;
            this.positionInPage = i + 1;
            return bArr[i] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
        }
        throw new IOException("Unexpectedly no bytes available for read in buffer.");
    }

    public final void seek(long j) {
        eyd3OXAZgV();
        if (j > this.size) {
            throw new EOFException();
        } else if (j >= 0) {
            long j2 = this.currentPageOffset;
            if (j < j2 || j > ((long) this.pageSize) + j2) {
                if (this.currentPageContentChanged) {
                    this.pageHandler.OooO0oo(this.pageIndexes[this.currentPagePositionInPageIndexes], this.currentPage);
                    this.currentPageContentChanged = false;
                }
                int i = this.pageSize;
                int i2 = (int) (j / ((long) i));
                if (j % ((long) i) == 0 && j == this.size) {
                    i2--;
                }
                this.currentPage = this.pageHandler.OooO0O0(this.pageIndexes[i2]);
                this.currentPagePositionInPageIndexes = i2;
                long j3 = ((long) i2) * ((long) this.pageSize);
                this.currentPageOffset = j3;
                this.positionInPage = (int) (j - j3);
                return;
            }
            this.positionInPage = (int) (j - j2);
        } else {
            throw new IOException(OooOOO0.BsUTWEAMAI(j, "Negative seek offset: "));
        }
    }

    public final int read(byte[] bArr) {
        return read(bArr, 0, bArr.length);
    }

    public final int read(byte[] bArr, int i, int i2) {
        eyd3OXAZgV();
        long j = this.currentPageOffset;
        int i3 = this.positionInPage;
        long j2 = this.size;
        if (((long) i3) + j >= j2) {
            return -1;
        }
        int min = (int) Math.min((long) i2, j2 - (j + ((long) i3)));
        int i4 = 0;
        while (min > 0) {
            if (DxDJysLV5r(false)) {
                int min2 = Math.min(min, this.pageSize - this.positionInPage);
                System.arraycopy(this.currentPage, this.positionInPage, bArr, i, min2);
                this.positionInPage += min2;
                i4 += min2;
                i += min2;
                min -= min2;
            } else {
                throw new IOException("Unexpectedly no bytes available for read in buffer.");
            }
        }
        return i4;
    }
}
