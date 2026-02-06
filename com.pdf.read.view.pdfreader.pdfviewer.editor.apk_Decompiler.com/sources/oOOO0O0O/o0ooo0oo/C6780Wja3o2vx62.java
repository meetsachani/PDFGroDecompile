package oOOO0O0O.o0ooO0Oo;

import java.io.OutputStream;

/* renamed from: oOOO0O0O.o0ooO0Oo.Wja3o2vx62  reason: case insensitive filesystem */
public final class C6780Wja3o2vx62 {
    public boolean BsUTWEAMAI;
    public int DxDJysLV5r;
    public OutputStream HISPj7KHQ7;
    public byte[] Wja3o2vx62;
    public int eyd3OXAZgV;

    public final void HISPj7KHQ7(int i, int i2) {
        do {
            int i3 = this.eyd3OXAZgV;
            boolean z = this.BsUTWEAMAI;
            byte[] bArr = this.Wja3o2vx62;
            if ((i3 == 254 && this.DxDJysLV5r == 0) || i3 > 254) {
                OutputStream outputStream = this.HISPj7KHQ7;
                if (z) {
                    outputStream.write(255);
                }
                outputStream.write(bArr, 0, 255);
                bArr[0] = 0;
                this.eyd3OXAZgV = 0;
                this.DxDJysLV5r = 8;
            }
            int i4 = this.DxDJysLV5r;
            if (i2 <= i4) {
                if (z) {
                    int i5 = this.eyd3OXAZgV;
                    bArr[i5] = (byte) (((i & ((1 << i2) - 1)) << (8 - i4)) | bArr[i5]);
                    this.DxDJysLV5r = i4 - i2;
                } else {
                    int i6 = this.eyd3OXAZgV;
                    bArr[i6] = (byte) (((i & ((1 << i2) - 1)) << (i4 - i2)) | bArr[i6]);
                    this.DxDJysLV5r = i4 - i2;
                }
                i2 = 0;
                continue;
            } else if (z) {
                int i7 = this.eyd3OXAZgV;
                bArr[i7] = (byte) (bArr[i7] | ((((1 << i4) - 1) & i) << (8 - i4)));
                i >>= i4;
                i2 -= i4;
                int i8 = i7 + 1;
                this.eyd3OXAZgV = i8;
                bArr[i8] = 0;
                this.DxDJysLV5r = 8;
                continue;
            } else {
                int i9 = this.eyd3OXAZgV;
                bArr[i9] = (byte) (((i >>> (i2 - i4)) & ((1 << i4) - 1)) | bArr[i9]);
                i2 -= i4;
                int i10 = i9 + 1;
                this.eyd3OXAZgV = i10;
                bArr[i10] = 0;
                this.DxDJysLV5r = 8;
                continue;
            }
        } while (i2 != 0);
    }
}
