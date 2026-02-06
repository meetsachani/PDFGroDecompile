package oOOO0O0O.o00O00O;

import com.inmobi.commons.core.configs.AdConfig;
import oOOO0O0O.oO0oOO0O.C8253OooO0Oo;

public final class OooOOOO {
    public byte[] HISPj7KHQ7;
    private int bitOffset;
    private int byteLimit;
    private int byteOffset;

    public OooOOOO() {
        this.HISPj7KHQ7 = C1919OooOo0o.R7N8DF4OVS;
    }

    public final int BsUTWEAMAI() {
        return (this.byteOffset * 8) + this.bitOffset;
    }

    public final int DxDJysLV5r() {
        C8253OooO0Oo.OooOOO0(this.bitOffset == 0);
        return this.byteOffset;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:2:0x0004, code lost:
        r1 = r2.byteLimit;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void HISPj7KHQ7() {
        /*
            r2 = this;
            int r0 = r2.byteOffset
            if (r0 < 0) goto L_0x0010
            int r1 = r2.byteLimit
            if (r0 < r1) goto L_0x000e
            if (r0 != r1) goto L_0x0010
            int r0 = r2.bitOffset
            if (r0 != 0) goto L_0x0010
        L_0x000e:
            r0 = 1
            goto L_0x0011
        L_0x0010:
            r0 = 0
        L_0x0011:
            oOOO0O0O.oO0oOO0O.C8253OooO0Oo.OooOOO0(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o00O00O.OooOOOO.HISPj7KHQ7():void");
    }

    public final long OooO00o(int i) {
        if (i <= 32) {
            int SJowARcXwM = SJowARcXwM(i);
            int i2 = C1919OooOo0o.HISPj7KHQ7;
            return 4294967295L & ((long) SJowARcXwM);
        }
        int SJowARcXwM2 = SJowARcXwM(i - 32);
        int SJowARcXwM3 = SJowARcXwM(32);
        int i3 = C1919OooOo0o.HISPj7KHQ7;
        return (4294967295L & ((long) SJowARcXwM3)) | ((((long) SJowARcXwM2) & 4294967295L) << 32);
    }

    public final void OooO0O0(int i, byte[] bArr) {
        C8253OooO0Oo.OooOOO0(this.bitOffset == 0);
        System.arraycopy(this.HISPj7KHQ7, this.byteOffset, bArr, 0, i);
        this.byteOffset += i;
        HISPj7KHQ7();
    }

    public final void OooO0OO(C1913OooOOOo oooOOOo) {
        OooO0Oo(oooOOOo.DxDJysLV5r(), oooOOOo.R7N8DF4OVS());
        OooO0o0(oooOOOo.BsUTWEAMAI() * 8);
    }

    public final void OooO0Oo(byte[] bArr, int i) {
        this.HISPj7KHQ7 = bArr;
        this.byteOffset = 0;
        this.bitOffset = 0;
        this.byteLimit = i;
    }

    public final void OooO0o() {
        int i = this.bitOffset + 1;
        this.bitOffset = i;
        if (i == 8) {
            this.bitOffset = 0;
            this.byteOffset++;
        }
        HISPj7KHQ7();
    }

    public final void OooO0o0(int i) {
        int i2 = i / 8;
        this.byteOffset = i2;
        this.bitOffset = i - (i2 * 8);
        HISPj7KHQ7();
    }

    public final void OooO0oO(int i) {
        int i2 = i / 8;
        int i3 = this.byteOffset + i2;
        this.byteOffset = i3;
        int i4 = (i - (i2 * 8)) + this.bitOffset;
        this.bitOffset = i4;
        if (i4 > 7) {
            this.byteOffset = i3 + 1;
            this.bitOffset = i4 - 8;
        }
        HISPj7KHQ7();
    }

    public final void OooO0oo(int i) {
        C8253OooO0Oo.OooOOO0(this.bitOffset == 0);
        this.byteOffset += i;
        HISPj7KHQ7();
    }

    public final void OyIbF7L6XB(int i, byte[] bArr) {
        int i2 = i >> 3;
        for (int i3 = 0; i3 < i2; i3++) {
            byte[] bArr2 = this.HISPj7KHQ7;
            int i4 = this.byteOffset;
            int i5 = i4 + 1;
            this.byteOffset = i5;
            byte b2 = bArr2[i4];
            int i6 = this.bitOffset;
            byte b3 = (byte) (b2 << i6);
            bArr[i3] = b3;
            bArr[i3] = (byte) (((255 & bArr2[i5]) >> (8 - i6)) | b3);
        }
        int i7 = i & 7;
        if (i7 != 0) {
            byte b4 = (byte) (bArr[i2] & (255 >> i7));
            bArr[i2] = b4;
            int i8 = this.bitOffset;
            if (i8 + i7 > 8) {
                byte[] bArr3 = this.HISPj7KHQ7;
                int i9 = this.byteOffset;
                this.byteOffset = i9 + 1;
                bArr[i2] = (byte) (b4 | ((bArr3[i9] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << i8));
                this.bitOffset = i8 - 8;
            }
            int i10 = this.bitOffset + i7;
            this.bitOffset = i10;
            byte[] bArr4 = this.HISPj7KHQ7;
            int i11 = this.byteOffset;
            bArr[i2] = (byte) (((byte) (((255 & bArr4[i11]) >> (8 - i10)) << (8 - i7))) | bArr[i2]);
            if (i10 == 8) {
                this.bitOffset = 0;
                this.byteOffset = i11 + 1;
            }
            HISPj7KHQ7();
        }
    }

    public final void R7N8DF4OVS(int i) {
        int i2 = i & 16383;
        int min = Math.min(8 - this.bitOffset, 14);
        int i3 = this.bitOffset;
        int i4 = (8 - i3) - min;
        byte[] bArr = this.HISPj7KHQ7;
        int i5 = this.byteOffset;
        byte b2 = (byte) (((65280 >> i3) | ((1 << i4) - 1)) & bArr[i5]);
        bArr[i5] = b2;
        int i6 = 14 - min;
        bArr[i5] = (byte) (b2 | ((i2 >>> i6) << i4));
        int i7 = i5 + 1;
        while (i6 > 8) {
            this.HISPj7KHQ7[i7] = (byte) (i2 >>> (i6 - 8));
            i6 -= 8;
            i7++;
        }
        int i8 = 8 - i6;
        byte[] bArr2 = this.HISPj7KHQ7;
        byte b3 = (byte) (bArr2[i7] & ((1 << i8) - 1));
        bArr2[i7] = b3;
        bArr2[i7] = (byte) (((i2 & ((1 << i6) - 1)) << i8) | b3);
        OooO0oO(14);
        HISPj7KHQ7();
    }

    public final int SJowARcXwM(int i) {
        int i2;
        if (i == 0) {
            return 0;
        }
        this.bitOffset += i;
        int i3 = 0;
        while (true) {
            i2 = this.bitOffset;
            if (i2 <= 8) {
                break;
            }
            int i4 = i2 - 8;
            this.bitOffset = i4;
            byte[] bArr = this.HISPj7KHQ7;
            int i5 = this.byteOffset;
            this.byteOffset = i5 + 1;
            i3 |= (bArr[i5] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << i4;
        }
        byte[] bArr2 = this.HISPj7KHQ7;
        int i6 = this.byteOffset;
        int i7 = (-1 >>> (32 - i)) & (i3 | ((bArr2[i6] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) >> (8 - i2)));
        if (i2 == 8) {
            this.bitOffset = 0;
            this.byteOffset = i6 + 1;
        }
        HISPj7KHQ7();
        return i7;
    }

    public final int Wja3o2vx62() {
        return ((this.byteLimit - this.byteOffset) * 8) - this.bitOffset;
    }

    public final boolean cWbN6pumKk() {
        boolean z = (this.HISPj7KHQ7[this.byteOffset] & (128 >> this.bitOffset)) != 0;
        OooO0o();
        return z;
    }

    public final void eyd3OXAZgV() {
        if (this.bitOffset != 0) {
            this.bitOffset = 0;
            this.byteOffset++;
            HISPj7KHQ7();
        }
    }

    public OooOOOO(byte[] bArr, int i) {
        this.HISPj7KHQ7 = bArr;
        this.byteLimit = i;
    }
}
