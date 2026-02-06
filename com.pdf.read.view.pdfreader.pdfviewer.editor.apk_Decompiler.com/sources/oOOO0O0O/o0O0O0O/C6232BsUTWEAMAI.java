package oOOO0O0O.o0o0O0O;

import java.util.Arrays;

/* renamed from: oOOO0O0O.o0o0O0O.BsUTWEAMAI  reason: case insensitive filesystem */
public abstract class C6232BsUTWEAMAI {
    private static final char MACRO_05 = 'ì';
    private static final String MACRO_05_HEADER = "[)>\u001e05\u001d";
    private static final char MACRO_06 = 'í';
    private static final String MACRO_06_HEADER = "[)>\u001e06\u001d";
    private static final String MACRO_TRAILER = "\u001e\u0004";
    private static final char PAD = '';

    public static boolean BsUTWEAMAI(char c) {
        if (c == 13 || c == '*' || c == '>' || c == ' ') {
            return true;
        }
        if (c < '0' || c > '9') {
            return c >= 'A' && c <= 'Z';
        }
        return true;
    }

    public static boolean DxDJysLV5r(char c) {
        return c >= 128 && c <= 255;
    }

    public static int HISPj7KHQ7(float[] fArr, int[] iArr, byte[] bArr) {
        Arrays.fill(bArr, (byte) 0);
        int i = Integer.MAX_VALUE;
        for (int i2 = 0; i2 < 6; i2++) {
            int ceil = (int) Math.ceil((double) fArr[i2]);
            iArr[i2] = ceil;
            if (i > ceil) {
                Arrays.fill(bArr, (byte) 0);
                i = ceil;
            }
            if (i == ceil) {
                bArr[i2] = (byte) (bArr[i2] + 1);
            }
        }
        return i;
    }

    public static int R7N8DF4OVS(int i, int i2, String str) {
        float[] fArr;
        int i3;
        int i4 = i;
        String str2 = str;
        if (i4 >= str.length()) {
            return i2;
        }
        int i5 = 0;
        int i6 = 6;
        float f = 2.0f;
        float f2 = 1.0f;
        if (i2 == 0) {
            fArr = new float[]{0.0f, 1.0f, 1.0f, 1.0f, 1.0f, 1.25f};
        } else {
            fArr = new float[]{1.0f, 2.0f, 2.0f, 2.0f, 2.0f, 2.25f};
            fArr[i2] = 0.0f;
        }
        int i7 = 0;
        while (true) {
            int i8 = i4 + i7;
            if (i8 == str.length()) {
                byte[] bArr = new byte[i6];
                int[] iArr = new int[i6];
                int HISPj7KHQ7 = HISPj7KHQ7(fArr, iArr, bArr);
                int i9 = i5;
                int i10 = i9;
                while (i9 < i6) {
                    i10 += bArr[i9];
                    i9++;
                }
                if (iArr[i5] == HISPj7KHQ7) {
                    return i5;
                }
                if (i10 == 1 && bArr[5] > 0) {
                    return 5;
                }
                if (i10 == 1 && bArr[4] > 0) {
                    return 4;
                }
                if (i10 != 1 || bArr[2] <= 0) {
                    return (i10 != 1 || bArr[3] <= 0) ? 1 : 3;
                }
                return 2;
            }
            char charAt = str2.charAt(i8);
            i7++;
            if (eyd3OXAZgV(charAt)) {
                fArr[i5] = fArr[i5] + 0.5f;
            } else if (DxDJysLV5r(charAt)) {
                float ceil = (float) Math.ceil((double) fArr[i5]);
                fArr[i5] = ceil;
                fArr[i5] = ceil + f;
            } else {
                float ceil2 = (float) Math.ceil((double) fArr[i5]);
                fArr[i5] = ceil2;
                fArr[i5] = ceil2 + f2;
            }
            if (charAt == ' ' || ((charAt >= '0' && charAt <= '9') || (charAt >= 'A' && charAt <= 'Z'))) {
                fArr[1] = fArr[1] + 0.6666667f;
            } else if (DxDJysLV5r(charAt)) {
                fArr[1] = fArr[1] + 2.6666667f;
            } else {
                fArr[1] = fArr[1] + 1.3333334f;
            }
            if (charAt == ' ' || ((charAt >= '0' && charAt <= '9') || (charAt >= 'a' && charAt <= 'z'))) {
                fArr[2] = fArr[2] + 0.6666667f;
            } else if (DxDJysLV5r(charAt)) {
                fArr[2] = fArr[2] + 2.6666667f;
            } else {
                fArr[2] = fArr[2] + 1.3333334f;
            }
            if (BsUTWEAMAI(charAt)) {
                fArr[3] = fArr[3] + 0.6666667f;
            } else if (DxDJysLV5r(charAt)) {
                fArr[3] = fArr[3] + 4.3333335f;
            } else {
                fArr[3] = fArr[3] + 3.3333333f;
            }
            if (charAt >= ' ' && charAt <= '^') {
                fArr[4] = fArr[4] + 0.75f;
            } else if (DxDJysLV5r(charAt)) {
                fArr[4] = fArr[4] + 4.25f;
            } else {
                fArr[4] = fArr[4] + 3.25f;
            }
            fArr[5] = fArr[5] + 1.0f;
            if (i7 >= 4) {
                int[] iArr2 = new int[6];
                byte[] bArr2 = new byte[6];
                HISPj7KHQ7(fArr, iArr2, bArr2);
                int i11 = 0;
                for (int i12 = 0; i12 < 6; i12++) {
                    i11 += bArr2[i12];
                }
                i3 = 0;
                int i13 = iArr2[0];
                int i14 = iArr2[5];
                if (i13 >= i14 || i13 >= iArr2[1] || i13 >= iArr2[2] || i13 >= iArr2[3] || i13 >= iArr2[4]) {
                    if (i14 < i13) {
                        break;
                    }
                    byte b2 = bArr2[1];
                    byte b3 = bArr2[2];
                    byte b4 = bArr2[3];
                    byte b5 = bArr2[4];
                    if (b2 + b3 + b4 + b5 == 0) {
                        break;
                    } else if (i11 == 1 && b5 > 0) {
                        return 4;
                    } else {
                        if (i11 == 1 && b3 > 0) {
                            return 2;
                        }
                        if (i11 == 1 && b4 > 0) {
                            return 3;
                        }
                        int i15 = iArr2[1];
                        int i16 = i15 + 1;
                        if (i16 < i13 && i16 < i14 && i16 < iArr2[4] && i16 < iArr2[2]) {
                            int i17 = iArr2[3];
                            if (i15 < i17) {
                                return 1;
                            }
                            if (i15 == i17) {
                                int i18 = i4 + i7 + 1;
                                while (i18 < str.length()) {
                                    char charAt2 = str2.charAt(i18);
                                    if (charAt2 != 13 && charAt2 != '*' && charAt2 != '>') {
                                        if (!BsUTWEAMAI(charAt2)) {
                                            break;
                                        }
                                        i18++;
                                    } else {
                                        return 3;
                                    }
                                }
                                return 1;
                            }
                        }
                    }
                } else {
                    return 0;
                }
            } else {
                i3 = 0;
            }
            i5 = i3;
            i6 = 6;
            f = 2.0f;
            f2 = 1.0f;
        }
        return 5;
    }

    public static void Wja3o2vx62(char c) {
        String hexString = Integer.toHexString(c);
        throw new IllegalArgumentException("Illegal character: " + c + " (0x" + ("0000".substring(0, 4 - hexString.length()) + hexString) + ')');
    }

    public static boolean eyd3OXAZgV(char c) {
        return c >= '0' && c <= '9';
    }
}
