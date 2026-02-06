package oOOO0O0O.oOOO00oo;

import com.inmobi.commons.core.configs.AdConfig;
import java.io.ByteArrayOutputStream;
import java.io.IOException;

/* renamed from: oOOO0O0O.oOOO00oo.DxDJysLV5r  reason: case insensitive filesystem */
public final class C9197DxDJysLV5r implements C9199Wja3o2vx62 {
    public final byte[] HISPj7KHQ7 = {48, 49, 50, 51, 52, 53, 54, 55, 56, 57, 97, 98, 99, 100, 101, 102};
    public final byte[] Wja3o2vx62 = new byte[128];

    public C9197DxDJysLV5r() {
        byte[] bArr;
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
                bArr[65] = bArr[97];
                bArr[66] = bArr[98];
                bArr[67] = bArr[99];
                bArr[68] = bArr[100];
                bArr[69] = bArr[101];
                bArr[70] = bArr[102];
                return;
            }
        }
    }

    public static boolean BsUTWEAMAI(char c) {
        return c == 10 || c == 13 || c == 9 || c == ' ';
    }

    public final byte[] DxDJysLV5r(int i, int i2, String str) {
        if (str == null) {
            throw new NullPointerException("'str' cannot be null");
        } else if (i < 0 || i2 < 0 || i > str.length() - i2) {
            throw new IndexOutOfBoundsException("invalid offset and/or length specified");
        } else if ((i2 & 1) == 0) {
            int i3 = i2 >>> 1;
            byte[] bArr = new byte[i3];
            int i4 = 0;
            while (i4 < i3) {
                char charAt = str.charAt(i);
                byte[] bArr2 = this.Wja3o2vx62;
                i += 2;
                byte b2 = bArr2[str.charAt(i + 1)] | (bArr2[charAt] << 4);
                if (b2 >= 0) {
                    bArr[i4] = (byte) b2;
                    i4++;
                } else {
                    throw new IOException("invalid characters encountered in Hex string");
                }
            }
            return bArr;
        } else {
            throw new IOException("a hexadecimal encoding must have an even number of characters");
        }
    }

    public final int HISPj7KHQ7(byte[] bArr, int i, int i2, ByteArrayOutputStream byteArrayOutputStream) {
        if (i2 < 0) {
            return 0;
        }
        byte[] bArr2 = new byte[72];
        int i3 = i2;
        while (i3 > 0) {
            int min = Math.min(36, i3);
            int i4 = i + min;
            int i5 = 0;
            while (i < i4) {
                int i6 = i + 1;
                byte b2 = bArr[i];
                int i7 = i5 + 1;
                byte[] bArr3 = this.HISPj7KHQ7;
                bArr2[i5] = bArr3[(b2 & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) >>> 4];
                i5 += 2;
                bArr2[i7] = bArr3[b2 & 15];
                i = i6;
            }
            byteArrayOutputStream.write(bArr2, 0, i5);
            i3 -= min;
            i = i4;
        }
        return i2 * 2;
    }

    public final int Wja3o2vx62(int i) {
        return i * 2;
    }

    public final void eyd3OXAZgV(String str, ByteArrayOutputStream byteArrayOutputStream) {
        byte[] bArr = new byte[36];
        int length = str.length();
        while (length > 0 && BsUTWEAMAI(str.charAt(length - 1))) {
            length--;
        }
        int i = 0;
        int i2 = 0;
        while (i < length) {
            while (i < length && BsUTWEAMAI(str.charAt(i))) {
                i++;
            }
            int i3 = i + 1;
            char charAt = str.charAt(i);
            byte[] bArr2 = this.Wja3o2vx62;
            byte b2 = bArr2[charAt];
            while (i3 < length && BsUTWEAMAI(str.charAt(i3))) {
                i3++;
            }
            int i4 = i3 + 1;
            byte b3 = bArr2[str.charAt(i3)];
            if ((b2 | b3) >= 0) {
                int i5 = i2 + 1;
                bArr[i2] = (byte) ((b2 << 4) | b3);
                if (i5 == 36) {
                    byteArrayOutputStream.write(bArr);
                    i2 = 0;
                } else {
                    i2 = i5;
                }
                i = i4;
            } else {
                throw new IOException("invalid characters encountered in Hex string");
            }
        }
        if (i2 > 0) {
            byteArrayOutputStream.write(bArr, 0, i2);
        }
    }
}
