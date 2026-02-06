package oOOO0O0O.o0ooO0OO;

import com.itextpdf.text.pdf.MemoryLimitsAwareException;
import java.io.ByteArrayOutputStream;

/* renamed from: oOOO0O0O.o0ooO0OO.Oooo0OO  reason: case insensitive filesystem */
public final class C6731Oooo0OO extends ByteArrayOutputStream {
    private static final int DEFAULT_MAX_STREAM_SIZE = 2147483639;
    private int maxStreamSize = DEFAULT_MAX_STREAM_SIZE;

    public final void Wja3o2vx62(int i) {
        this.maxStreamSize = i;
    }

    public final synchronized void write(byte[] bArr, int i, int i2) {
        if (i >= 0) {
            try {
                if (i <= bArr.length && i2 >= 0 && (i + i2) - bArr.length <= 0) {
                    int i3 = this.count + i2;
                    if (i3 >= 0) {
                        int i4 = this.maxStreamSize;
                        if (i3 <= i4) {
                            byte[] bArr2 = this.buf;
                            int length = bArr2.length << 1;
                            if (length - i3 >= 0) {
                                i3 = length;
                            }
                            if (i3 >= 0) {
                                if (i3 - i4 > 0) {
                                    byte[] bArr3 = new byte[i4];
                                    System.arraycopy(bArr2, 0, bArr3, 0, Math.min(bArr2.length, i4));
                                    this.buf = bArr3;
                                }
                                super.write(bArr, i, i2);
                            } else {
                                throw new MemoryLimitsAwareException(MemoryLimitsAwareException.DuringDecompressionSingleStreamOccupiedMoreThanMaxIntegerValue);
                            }
                        } else {
                            throw new MemoryLimitsAwareException(MemoryLimitsAwareException.DuringDecompressionSingleStreamOccupiedMoreMemoryThanAllowed);
                        }
                    } else {
                        throw new MemoryLimitsAwareException(MemoryLimitsAwareException.DuringDecompressionSingleStreamOccupiedMoreThanMaxIntegerValue);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        throw new IndexOutOfBoundsException();
    }
}
