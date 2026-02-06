package oOOO0O0O.o0o0O0o0;

import com.google.zxing.BarcodeFormat;
import com.moloco.sdk.internal.publisher.C6887OooO0oo;
import java.util.EnumMap;
import oOOO0O0O.o000ooo0.OooOOO0;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.o0o0O00O.C6228Wja3o2vx62;

public final class BsUTWEAMAI extends C6887OooO0oo {
    public final /* synthetic */ int o0000OO0;

    public /* synthetic */ BsUTWEAMAI(int i) {
        this.o0000OO0 = i;
    }

    public static void OoooOoo(boolean[] zArr, int i, int[] iArr) {
        int length = iArr.length;
        int i2 = 0;
        while (i2 < length) {
            int i3 = i + 1;
            zArr[i] = iArr[i2] != 0;
            i2++;
            i = i3;
        }
    }

    public static int Ooooo00(int i, String str) {
        int i2 = 0;
        int i3 = 1;
        for (int length = str.length() - 1; length >= 0; length--) {
            i2 += "0123456789ABCDEFGHIJKLMNOPQRSTUVWXYZ-. $/+%abcd*".indexOf(str.charAt(length)) * i3;
            i3++;
            if (i3 > i) {
                i3 = 1;
            }
        }
        return i2 % 47;
    }

    public static void Ooooo0o(int i, int[] iArr) {
        for (int i2 = 0; i2 < 9; i2++) {
            int i3 = 1;
            if (((1 << (8 - i2)) & i) != 0) {
                i3 = 2;
            }
            iArr[i2] = i3;
        }
    }

    public static void OooooO0(int i, int[] iArr) {
        for (int i2 = 0; i2 < 9; i2++) {
            int i3 = 1;
            if (((1 << (8 - i2)) & i) == 0) {
                i3 = 0;
            }
            iArr[i2] = i3;
        }
    }

    public final boolean[] OooOo0o(String str) {
        switch (this.o0000OO0) {
            case 0:
                int length = str.length();
                if (length <= 80) {
                    int i = 0;
                    while (true) {
                        if (i < length) {
                            if ("0123456789ABCDEFGHIJKLMNOPQRSTUVWXYZ-. $/+%".indexOf(str.charAt(i)) < 0) {
                                int length2 = str.length();
                                StringBuilder sb = new StringBuilder();
                                for (int i2 = 0; i2 < length2; i2++) {
                                    char charAt = str.charAt(i2);
                                    if (charAt != 0) {
                                        if (charAt != ' ') {
                                            if (charAt == '@') {
                                                sb.append("%V");
                                            } else if (charAt == '`') {
                                                sb.append("%W");
                                            } else if (!(charAt == '-' || charAt == '.')) {
                                                if (charAt <= 26) {
                                                    sb.append('$');
                                                    sb.append((char) (charAt + '@'));
                                                } else if (charAt < ' ') {
                                                    sb.append('%');
                                                    sb.append((char) (charAt + '&'));
                                                } else if (charAt <= ',' || charAt == '/' || charAt == ':') {
                                                    sb.append('/');
                                                    sb.append((char) (charAt + ' '));
                                                } else if (charAt <= '9') {
                                                    sb.append((char) charAt);
                                                } else if (charAt <= '?') {
                                                    sb.append('%');
                                                    sb.append((char) (charAt + 11));
                                                } else if (charAt <= 'Z') {
                                                    sb.append((char) charAt);
                                                } else if (charAt <= '_') {
                                                    sb.append('%');
                                                    sb.append((char) (charAt - 16));
                                                } else if (charAt <= 'z') {
                                                    sb.append('+');
                                                    sb.append((char) (charAt - ' '));
                                                } else if (charAt <= 127) {
                                                    sb.append('%');
                                                    sb.append((char) (charAt - '+'));
                                                } else {
                                                    throw new IllegalArgumentException("Requested content contains a non-encodable character: '" + str.charAt(i2) + "'");
                                                }
                                            }
                                        }
                                        sb.append(charAt);
                                    } else {
                                        sb.append("%U");
                                    }
                                }
                                str = sb.toString();
                                length = str.length();
                                if (length > 80) {
                                    throw new IllegalArgumentException(OooOOO0.SJowARcXwM("Requested contents should be less than 80 digits long, but got ", length, " (extended full ASCII mode)"));
                                }
                            } else {
                                i++;
                            }
                        }
                    }
                    int[] iArr = new int[9];
                    int i3 = length + 25;
                    int i4 = 0;
                    while (true) {
                        int[] iArr2 = DxDJysLV5r.HISPj7KHQ7;
                        if (i4 < length) {
                            Ooooo0o(iArr2["0123456789ABCDEFGHIJKLMNOPQRSTUVWXYZ-. $/+%".indexOf(str.charAt(i4))], iArr);
                            for (int i5 = 0; i5 < 9; i5++) {
                                i3 += iArr[i5];
                            }
                            i4++;
                        } else {
                            boolean[] zArr = new boolean[i3];
                            Ooooo0o(148, iArr);
                            int OooO0OO = C6887OooO0oo.OooO0OO(zArr, 0, iArr, true);
                            int[] iArr3 = {1};
                            int OooO0OO2 = C6887OooO0oo.OooO0OO(zArr, OooO0OO, iArr3, false) + OooO0OO;
                            for (int i6 = 0; i6 < length; i6++) {
                                Ooooo0o(iArr2["0123456789ABCDEFGHIJKLMNOPQRSTUVWXYZ-. $/+%".indexOf(str.charAt(i6))], iArr);
                                int OooO0OO3 = C6887OooO0oo.OooO0OO(zArr, OooO0OO2, iArr, true) + OooO0OO2;
                                OooO0OO2 = C6887OooO0oo.OooO0OO(zArr, OooO0OO3, iArr3, false) + OooO0OO3;
                            }
                            Ooooo0o(148, iArr);
                            C6887OooO0oo.OooO0OO(zArr, OooO0OO2, iArr, true);
                            return zArr;
                        }
                    }
                } else {
                    throw new IllegalArgumentException("Requested contents should be less than 80 digits long, but got ".concat(String.valueOf(length)));
                }
            default:
                int length3 = str.length();
                if (length3 <= 80) {
                    int i7 = 9;
                    int[] iArr4 = new int[9];
                    OooooO0(R7N8DF4OVS.HISPj7KHQ7[47], iArr4);
                    boolean[] zArr2 = new boolean[(((str.length() + 4) * 9) + 1)];
                    OoooOoo(zArr2, 0, iArr4);
                    for (int i8 = 0; i8 < length3; i8++) {
                        OooooO0(R7N8DF4OVS.HISPj7KHQ7["0123456789ABCDEFGHIJKLMNOPQRSTUVWXYZ-. $/+%abcd*".indexOf(str.charAt(i8))], iArr4);
                        OoooOoo(zArr2, i7, iArr4);
                        i7 += 9;
                    }
                    int Ooooo00 = Ooooo00(20, str);
                    int[] iArr5 = R7N8DF4OVS.HISPj7KHQ7;
                    OooooO0(iArr5[Ooooo00], iArr4);
                    OoooOoo(zArr2, i7, iArr4);
                    StringBuilder OooOO0O = C2371HISPj7KHQ7.OooOO0O(str);
                    OooOO0O.append("0123456789ABCDEFGHIJKLMNOPQRSTUVWXYZ-. $/+%abcd*".charAt(Ooooo00));
                    OooooO0(iArr5[Ooooo00(15, OooOO0O.toString())], iArr4);
                    OoooOoo(zArr2, i7 + 9, iArr4);
                    OooooO0(iArr5[47], iArr4);
                    OoooOoo(zArr2, i7 + 18, iArr4);
                    zArr2[i7 + 27] = true;
                    return zArr2;
                }
                throw new IllegalArgumentException("Requested contents should be less than 80 digits long, but got ".concat(String.valueOf(length3)));
        }
    }

    public final C6228Wja3o2vx62 cWbN6pumKk(String str, BarcodeFormat barcodeFormat, EnumMap enumMap) {
        switch (this.o0000OO0) {
            case 0:
                if (barcodeFormat == BarcodeFormat.CODE_39) {
                    return super.cWbN6pumKk(str, barcodeFormat, enumMap);
                }
                throw new IllegalArgumentException("Can only encode CODE_39, but got ".concat(String.valueOf(barcodeFormat)));
            default:
                if (barcodeFormat == BarcodeFormat.CODE_93) {
                    return super.cWbN6pumKk(str, barcodeFormat, enumMap);
                }
                throw new IllegalArgumentException("Can only encode CODE_93, but got ".concat(String.valueOf(barcodeFormat)));
        }
    }
}
