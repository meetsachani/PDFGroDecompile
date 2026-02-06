package oOOO0O0O.oOOO00oo;

import com.ironsource.mediationsdk.logger.IronSourceError;

/* renamed from: oOOO0O0O.oOOO00oo.BsUTWEAMAI  reason: case insensitive filesystem */
public abstract class C9196BsUTWEAMAI {
    private static final byte C_CR1 = 1;
    private static final byte C_CR2 = 2;
    private static final byte C_CR3 = 3;
    private static final byte C_ILL = 0;
    private static final byte C_L2A = 4;
    private static final byte C_L3A = 5;
    private static final byte C_L3B = 6;
    private static final byte C_L3C = 7;
    private static final byte C_L4A = 8;
    private static final byte C_L4B = 9;
    private static final byte C_L4C = 10;
    private static final byte S_CS1 = 0;
    private static final byte S_CS2 = 16;
    private static final byte S_CS3 = 32;
    private static final byte S_END = -1;
    private static final byte S_ERR = -2;
    private static final byte S_P3A = 48;
    private static final byte S_P3B = 64;
    private static final byte S_P4A = 80;
    private static final byte S_P4B = 96;
    private static final short[] firstUnitTable = new short[128];
    private static final byte[] transitionTable;

    static {
        byte[] bArr = new byte[112];
        transitionTable = bArr;
        byte[] bArr2 = new byte[128];
        HISPj7KHQ7(bArr2, 0, 15, (byte) 1);
        HISPj7KHQ7(bArr2, 16, 31, C_CR2);
        HISPj7KHQ7(bArr2, 32, 63, C_CR3);
        HISPj7KHQ7(bArr2, 64, 65, (byte) 0);
        HISPj7KHQ7(bArr2, 66, 95, C_L2A);
        HISPj7KHQ7(bArr2, 96, 96, C_L3A);
        HISPj7KHQ7(bArr2, 97, 108, C_L3B);
        HISPj7KHQ7(bArr2, 109, 109, C_L3C);
        HISPj7KHQ7(bArr2, 110, 111, C_L3B);
        HISPj7KHQ7(bArr2, 112, 112, C_L4A);
        HISPj7KHQ7(bArr2, 113, 115, C_L4B);
        HISPj7KHQ7(bArr2, 116, 116, C_L4C);
        HISPj7KHQ7(bArr2, 117, 127, (byte) 0);
        HISPj7KHQ7(bArr, 0, bArr.length - 1, S_ERR);
        HISPj7KHQ7(bArr, 8, 11, (byte) -1);
        HISPj7KHQ7(bArr, 24, 27, (byte) 0);
        HISPj7KHQ7(bArr, 40, 43, S_CS2);
        HISPj7KHQ7(bArr, 58, 59, (byte) 0);
        HISPj7KHQ7(bArr, 72, 73, (byte) 0);
        HISPj7KHQ7(bArr, 89, 91, S_CS2);
        HISPj7KHQ7(bArr, 104, 104, S_CS2);
        byte[] bArr3 = {0, 0, 0, 0, 31, 15, 15, 15, C_L3C, C_L3C, C_L3C};
        byte[] bArr4 = {S_ERR, S_ERR, S_ERR, S_ERR, 0, S_P3A, S_CS2, S_P3B, S_P4A, S_CS3, S_P4B};
        for (int i = 0; i < 128; i++) {
            byte b2 = bArr2[i];
            firstUnitTable[i] = (short) (bArr4[b2] | ((bArr3[b2] & i) << C_L4A));
        }
    }

    public static void HISPj7KHQ7(byte[] bArr, int i, int i2, byte b2) {
        while (i <= i2) {
            bArr[i] = b2;
            i++;
        }
    }

    public static int Wja3o2vx62(byte[] bArr, char[] cArr) {
        int length = bArr.length;
        int i = 0;
        int i2 = 0;
        loop0:
        while (i < length) {
            int i3 = i + 1;
            byte b2 = bArr[i];
            if (b2 < 0) {
                short s = firstUnitTable[b2 & Byte.MAX_VALUE];
                int i4 = s >>> 8;
                byte b3 = (byte) s;
                while (true) {
                    if (b3 >= 0) {
                        if (i3 >= bArr.length) {
                            break loop0;
                        }
                        int i5 = i3 + 1;
                        byte b4 = bArr[i3];
                        i4 = (i4 << 6) | (b4 & 63);
                        b3 = transitionTable[b3 + ((b4 & 255) >>> C_L2A)];
                        i3 = i5;
                    } else if (b3 != -2) {
                        if (i4 <= 65535) {
                            if (i2 < cArr.length) {
                                cArr[i2] = (char) i4;
                                i2++;
                            }
                        } else if (i2 < cArr.length - 1) {
                            int i6 = i2 + 1;
                            cArr[i2] = (char) ((i4 >>> 10) + 55232);
                            i2 += 2;
                            cArr[i6] = (char) ((i4 & IronSourceError.ERROR_RV_SHOW_CALLED_WRONG_STATE) | 56320);
                        }
                        i = i3;
                    }
                }
            } else if (i2 < cArr.length) {
                cArr[i2] = (char) b2;
                i = i3;
                i2++;
            }
            return -1;
        }
        return i2;
    }
}
