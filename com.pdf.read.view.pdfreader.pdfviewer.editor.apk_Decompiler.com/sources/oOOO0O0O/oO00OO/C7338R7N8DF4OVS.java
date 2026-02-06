package oOOO0O0O.oO00Oo;

import com.inmobi.commons.core.configs.AdConfig;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.ArrayList;

/* renamed from: oOOO0O0O.oO00Oo.R7N8DF4OVS  reason: case insensitive filesystem */
public final class C7338R7N8DF4OVS {
    private static final int BLOCK_MASK = 511;
    private static final int BLOCK_SHIFT = 9;
    private static final int BLOCK_SIZE = 512;
    private ArrayList<byte[]> blocks = new ArrayList<>();
    private int firstUndisposed = 0;
    private long length;

    public final int BsUTWEAMAI(long j, byte[] bArr, int i, int i2) {
        if (i2 > bArr.length - i || i2 < 0 || i < 0) {
            throw new IndexOutOfBoundsException();
        } else if (i2 == 0) {
            return 0;
        } else {
            long j2 = this.length;
            if (j >= j2) {
                return -1;
            }
            if (((long) i2) + j > j2) {
                i2 = (int) (j2 - j);
            }
            int i3 = (int) (j & 511);
            int min = Math.min(i2, 512 - i3);
            System.arraycopy(this.blocks.get((int) (j >> 9)), i3, bArr, i, min);
            return min;
        }
    }

    public final int DxDJysLV5r(long j) {
        if (j >= this.length) {
            return -1;
        }
        return this.blocks.get((int) (j >> 9))[(int) (j & 511)] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
    }

    public final int HISPj7KHQ7(InputStream inputStream, int i) {
        if (i <= 0) {
            return 0;
        }
        long j = this.length;
        cWbN6pumKk((((long) i) + j) - 1);
        int i2 = (int) (j >> 9);
        int i3 = (int) (j & 511);
        int i4 = 0;
        while (i > 0) {
            byte[] bArr = this.blocks.get(i2);
            int min = Math.min(512 - i3, i);
            i -= min;
            i4 += min;
            while (min > 0) {
                int read = inputStream.read(bArr, i3, min);
                if (read < 0) {
                    this.length -= (long) (i - i4);
                    return i4;
                }
                min -= read;
                i3 += read;
            }
            i2++;
            i3 = 0;
        }
        return i4;
    }

    public final void OooO00o(long j, byte[] bArr, int i, int i2) {
        if (i2 > bArr.length - i || i2 < 0 || i < 0) {
            throw new IndexOutOfBoundsException();
        } else if (i2 != 0) {
            long j2 = (((long) i2) + j) - 1;
            if (j2 >= this.length) {
                cWbN6pumKk(j2);
            }
            while (i2 > 0) {
                int i3 = (int) (511 & j);
                int min = Math.min(512 - i3, i2);
                System.arraycopy(bArr, i, this.blocks.get((int) (j >> 9)), i3, min);
                j += (long) min;
                i2 -= min;
                i += min;
            }
        }
    }

    public final void OyIbF7L6XB(int i, long j) {
        if (j >= this.length) {
            cWbN6pumKk(j);
        }
        this.blocks.get((int) (j >> 9))[(int) (j & 511)] = (byte) i;
    }

    public final void R7N8DF4OVS(OutputStream outputStream, int i, long j) {
        if (((long) i) + j <= this.length) {
            int i2 = (int) (j >> 9);
            int i3 = (int) (j & 511);
            if (i2 >= this.firstUndisposed) {
                while (i > 0) {
                    int min = Math.min(512 - i3, i);
                    outputStream.write(this.blocks.get(i2), i3, min);
                    i2++;
                    i -= min;
                    i3 = 0;
                }
                return;
            }
            throw new IndexOutOfBoundsException("The requested data are already disposed");
        }
        throw new IndexOutOfBoundsException("Argument out of cache");
    }

    public final long SJowARcXwM() {
        return this.length;
    }

    public final void Wja3o2vx62() {
        this.blocks.clear();
        this.length = 0;
    }

    public final void cWbN6pumKk(long j) {
        int size = (((int) (j >> 9)) - this.blocks.size()) + 1;
        for (int i = 0; i < size; i++) {
            this.blocks.add(new byte[512]);
        }
        this.length = j + 1;
    }

    public final void eyd3OXAZgV(long j) {
        int i = (int) (j >> 9);
        int i2 = this.firstUndisposed;
        if (i > i2) {
            while (i2 < i) {
                this.blocks.set(i2, (Object) null);
                i2++;
            }
            this.firstUndisposed = i;
        }
    }
}
