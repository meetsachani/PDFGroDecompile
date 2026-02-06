package oOOO0O0O.o0OOo0oO;

import com.inmobi.commons.core.configs.AdConfig;
import oOOO0O0O.o0O000oo.C3607eyd3OXAZgV;

/* renamed from: oOOO0O0O.o0OOo0oO.OooOoOO  reason: case insensitive filesystem */
public final class C4337OooOoOO {
    private int bitOffset;
    private final int byteLimit;
    private int byteOffset;
    private final byte[] data;

    public C4337OooOoOO(byte[] bArr) {
        this.data = bArr;
        this.byteLimit = bArr.length;
    }

    public final void DxDJysLV5r(int i) {
        int i2;
        int i3 = i / 8;
        int i4 = this.byteOffset + i3;
        this.byteOffset = i4;
        int i5 = (i - (i3 * 8)) + this.bitOffset;
        this.bitOffset = i5;
        boolean z = true;
        if (i5 > 7) {
            this.byteOffset = i4 + 1;
            this.bitOffset = i5 - 8;
        }
        int i6 = this.byteOffset;
        if (i6 < 0 || (i6 >= (i2 = this.byteLimit) && !(i6 == i2 && this.bitOffset == 0))) {
            z = false;
        }
        C3607eyd3OXAZgV.OooO0Oo(z);
    }

    public final int HISPj7KHQ7() {
        return (this.byteOffset * 8) + this.bitOffset;
    }

    public final boolean Wja3o2vx62() {
        boolean z = (((this.data[this.byteOffset] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) >> this.bitOffset) & 1) == 1;
        DxDJysLV5r(1);
        return z;
    }

    public final int eyd3OXAZgV(int i) {
        int i2 = this.byteOffset;
        int min = Math.min(i, 8 - this.bitOffset);
        int i3 = i2 + 1;
        int i4 = ((this.data[i2] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) >> this.bitOffset) & (255 >> (8 - min));
        while (min < i) {
            i4 |= (this.data[i3] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << min;
            min += 8;
            i3++;
        }
        int i5 = i4 & (-1 >>> (32 - i));
        DxDJysLV5r(i);
        return i5;
    }
}
