package oOOO0O0O.o0ooo0oo;

import com.inmobi.ads.controllers.PublisherCallbacks;

/* renamed from: oOOO0O0O.o0ooo0oo.HISPj7KHQ7  reason: case insensitive filesystem */
public abstract class C6835HISPj7KHQ7 {
    private static final byte EQUAL = -3;
    private static final byte INVALID = -1;
    private static final byte WHITESPACE = -2;
    private static byte[] ascii = new byte[255];
    private static byte[] base64 = {65, 66, 67, 68, 69, 70, 71, 72, 73, 74, 75, 76, 77, 78, 79, 80, 81, 82, 83, 84, 85, 86, 87, 88, 89, 90, 97, 98, 99, 100, 101, 102, 103, 104, 105, 106, 107, 108, 109, 110, 111, 112, 113, 114, 115, 116, 117, 118, 119, 120, 121, 122, 48, 49, 50, 51, 52, 53, 54, 55, 56, 57, 43, 47};

    static {
        int i = 0;
        for (int i2 = 0; i2 < 255; i2++) {
            ascii[i2] = -1;
        }
        while (true) {
            byte[] bArr = base64;
            if (i < bArr.length) {
                ascii[bArr[i]] = (byte) i;
                i++;
            } else {
                byte[] bArr2 = ascii;
                bArr2[9] = WHITESPACE;
                bArr2[10] = WHITESPACE;
                bArr2[13] = WHITESPACE;
                bArr2[32] = WHITESPACE;
                bArr2[61] = EQUAL;
                return;
            }
        }
    }

    public static final byte[] HISPj7KHQ7(byte[] bArr) {
        byte[] bArr2 = new byte[(((bArr.length + 2) / 3) * 4)];
        int i = 0;
        int i2 = 0;
        while (true) {
            int i3 = i + 3;
            if (i3 > bArr.length) {
                break;
            }
            byte b2 = (bArr[i + 2] & 255) | ((bArr[i + 1] & 255) << 8) | ((bArr[i] & 255) << 16);
            byte[] bArr3 = base64;
            bArr2[i2] = bArr3[(b2 & PublisherCallbacks.NORMAL_FLOW) >> 18];
            bArr2[i2 + 1] = bArr3[(b2 & PublisherCallbacks.NORMAL_FLOW) >> 12];
            int i4 = i2 + 3;
            bArr2[i2 + 2] = bArr3[(b2 & 4032) >> 6];
            i2 += 4;
            bArr2[i4] = bArr3[b2 & 63];
            i = i3;
        }
        if (bArr.length - i == 2) {
            int i5 = ((bArr[i + 1] & 255) << 8) | ((bArr[i] & 255) << 16);
            byte[] bArr4 = base64;
            bArr2[i2] = bArr4[(i5 & 16515072) >> 18];
            bArr2[i2 + 1] = bArr4[(i5 & 258048) >> 12];
            bArr2[i2 + 2] = bArr4[(i5 & 4032) >> 6];
            bArr2[i2 + 3] = 61;
        } else if (bArr.length - i == 1) {
            int i6 = (bArr[i] & 255) << 16;
            byte[] bArr5 = base64;
            bArr2[i2] = bArr5[(i6 & 16515072) >> 18];
            bArr2[i2 + 1] = bArr5[(i6 & 258048) >> 12];
            bArr2[i2 + 2] = 61;
            bArr2[i2 + 3] = 61;
        }
        return bArr2;
    }
}
