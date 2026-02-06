package oOOO0O0O.o0OOoO;

import com.inmobi.commons.core.configs.AdConfig;
import oOOO0O0O.o0OOo0oO.C4318OooO0oO;

/* renamed from: oOOO0O0O.o0OOoO.SJowARcXwM  reason: case insensitive filesystem */
public final class C4352SJowARcXwM {
    private static final int STATE_BEGIN_READING = 0;
    private static final int STATE_READ_CONTENTS = 1;
    private static final long[] VARINT_LENGTH_MASKS = {128, 64, 32, 16, 8, 4, 2, 1};
    private int length;
    private final byte[] scratch = new byte[8];
    private int state;

    public static long HISPj7KHQ7(byte[] bArr, int i, boolean z) {
        long j = ((long) bArr[0]) & 255;
        if (z) {
            j &= ~VARINT_LENGTH_MASKS[i - 1];
        }
        for (int i2 = 1; i2 < i; i2++) {
            j = (j << 8) | (((long) bArr[i2]) & 255);
        }
        return j;
    }

    public static int eyd3OXAZgV(int i) {
        int i2 = 0;
        while (true) {
            long[] jArr = VARINT_LENGTH_MASKS;
            if (i2 >= jArr.length) {
                return -1;
            }
            if ((jArr[i2] & ((long) i)) != 0) {
                return i2 + 1;
            }
            i2++;
        }
    }

    public final void BsUTWEAMAI() {
        this.state = 0;
        this.length = 0;
    }

    public final long DxDJysLV5r(C4318OooO0oO oooO0oO, boolean z, boolean z2, int i) {
        if (this.state == 0) {
            if (!oooO0oO.readFully(this.scratch, 0, 1, z)) {
                return -1;
            }
            int eyd3OXAZgV = eyd3OXAZgV(this.scratch[0] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED);
            this.length = eyd3OXAZgV;
            if (eyd3OXAZgV != -1) {
                this.state = 1;
            } else {
                throw new IllegalStateException("No valid varint length mask found");
            }
        }
        int i2 = this.length;
        if (i2 > i) {
            this.state = 0;
            return -2;
        }
        if (i2 != 1) {
            oooO0oO.readFully(this.scratch, 1, i2 - 1);
        }
        this.state = 0;
        return HISPj7KHQ7(this.scratch, this.length, z2);
    }

    public final int Wja3o2vx62() {
        return this.length;
    }
}
