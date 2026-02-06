package oOOO0O0O.oOO0oOoO;

import com.inmobi.commons.core.configs.AdConfig;
import java.io.ByteArrayOutputStream;
import oOOO0O0O.oOOO00oo.C9199Wja3o2vx62;

/* renamed from: oOOO0O0O.oOO0oOoO.Wja3o2vx62  reason: case insensitive filesystem */
public final class C9147Wja3o2vx62 implements C9199Wja3o2vx62 {
    public final byte[] HISPj7KHQ7;
    public final byte[] Wja3o2vx62;

    public C9147Wja3o2vx62() {
        byte[] bArr;
        this.HISPj7KHQ7 = new byte[]{65, 66, 67, 68, 69, 70, 71, 72, 73, 74, 75, 76, 77, 78, 79, 80, 81, 82, 83, 84, 85, 86, 87, 88, 89, 90, 97, 98, 99, 100, 101, 102, 103, 104, 105, 106, 107, 108, 109, 110, 111, 112, 113, 114, 115, 116, 117, 118, 119, 120, 121, 122, 48, 49, 50, 51, 52, 53, 54, 55, 56, 57, 43, 47};
        this.Wja3o2vx62 = new byte[128];
        int i = 0;
        int i2 = 0;
        while (true) {
            bArr = this.Wja3o2vx62;
            if (i2 >= bArr.length) {
                break;
            }
            bArr[i2] = -1;
            i2++;
        }
        while (true) {
            byte[] bArr2 = this.HISPj7KHQ7;
            if (i < bArr2.length) {
                bArr[bArr2[i]] = (byte) i;
                i++;
            } else {
                return;
            }
        }
    }

    public int HISPj7KHQ7(byte[] bArr, int i, int i2, ByteArrayOutputStream byteArrayOutputStream) {
        byte[] bArr2;
        if (i2 < 0) {
            return 0;
        }
        byte[] bArr3 = new byte[72];
        int i3 = i2;
        int i4 = 0;
        while (i3 > 0) {
            int min = Math.min(54, i3);
            int i5 = i4 + min;
            int i6 = i5 - 2;
            int i7 = 0;
            int i8 = i4;
            while (true) {
                bArr2 = this.HISPj7KHQ7;
                if (i8 >= i6) {
                    break;
                }
                byte b2 = bArr[i8];
                int i9 = i8 + 2;
                byte b3 = bArr[i8 + 1] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
                i8 += 3;
                byte b4 = bArr[i9];
                byte b5 = b4 & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
                bArr3[i7] = bArr2[(b2 >>> 2) & 63];
                bArr3[i7 + 1] = bArr2[((b2 << 4) | (b3 >>> 4)) & 63];
                int i10 = i7 + 3;
                bArr3[i7 + 2] = bArr2[((b3 << 2) | (b5 >>> 6)) & 63];
                i7 += 4;
                bArr3[i10] = bArr2[b4 & 63];
            }
            int i11 = min - (i8 - i4);
            if (i11 == 1) {
                byte b6 = bArr[i8] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
                bArr3[i7] = bArr2[(b6 >>> 2) & 63];
                bArr3[i7 + 1] = bArr2[(b6 << 4) & 63];
                int i12 = i7 + 3;
                bArr3[i7 + 2] = 61;
                i7 += 4;
                bArr3[i12] = 61;
            } else if (i11 == 2) {
                byte b7 = bArr[i8] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
                byte b8 = bArr[i8 + 1] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
                bArr3[i7] = bArr2[(b7 >>> 2) & 63];
                bArr3[i7 + 1] = bArr2[((b7 << 4) | (b8 >>> 4)) & 63];
                int i13 = i7 + 3;
                bArr3[i7 + 2] = bArr2[(b8 << 2) & 63];
                i7 += 4;
                bArr3[i13] = 61;
            }
            byteArrayOutputStream.write(bArr3, 0, i7);
            i3 -= min;
            i4 = i5;
        }
        return ((i2 + 2) / 3) * 4;
    }

    public int Wja3o2vx62(int i) {
        return ((i + 2) / 3) * 4;
    }

    public C9147Wja3o2vx62(byte[] bArr, byte[] bArr2) {
        this.HISPj7KHQ7 = bArr;
        this.Wja3o2vx62 = bArr2;
    }
}
