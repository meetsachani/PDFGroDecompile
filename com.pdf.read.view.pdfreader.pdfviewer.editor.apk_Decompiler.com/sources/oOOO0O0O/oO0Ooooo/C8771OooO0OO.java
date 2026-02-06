package oOOO0O0O.oO0oooOO;

import java.io.EOFException;
import java.io.InputStream;
import java.util.Arrays;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.oO0oO0.C8179OooO0oO;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOo00.eyd3OXAZgV;
import oOOO0O0O.oOo00oo0.C9911Wja3o2vx62;
import okio.ByteString;

/* renamed from: oOOO0O0O.oO0oooOO.OooO0OO  reason: case insensitive filesystem */
public final class C8771OooO0OO {
    public static ByteString BsUTWEAMAI(InputStream inputStream, int i) {
        C8255OooO0o0.OooOOO0(inputStream, "<this>");
        if (i >= 0) {
            byte[] bArr = new byte[i];
            int i2 = 0;
            while (i2 < i) {
                int read = inputStream.read(bArr, i2, i - i2);
                if (read != -1) {
                    i2 += read;
                } else {
                    throw new EOFException();
                }
            }
            return new ByteString(bArr);
        }
        throw new IllegalArgumentException(C2371HISPj7KHQ7.cWbN6pumKk(i, "byteCount < 0: ").toString());
    }

    public static ByteString DxDJysLV5r(C8771OooO0OO oooO0OO, byte[] bArr) {
        int eyd3OXAZgV = C8806Wja3o2vx62.eyd3OXAZgV();
        oooO0OO.getClass();
        int BsUTWEAMAI = C8806Wja3o2vx62.BsUTWEAMAI(eyd3OXAZgV, bArr);
        C8806Wja3o2vx62.Wja3o2vx62((long) bArr.length, (long) 0, (long) BsUTWEAMAI);
        return new ByteString(C8179OooO0oO.Ooooooo(0, BsUTWEAMAI, bArr));
    }

    public static ByteString HISPj7KHQ7(String str) {
        int i;
        String str2 = str;
        C8255OooO0o0.OooOOO0(str2, "<this>");
        int i2 = C8767HISPj7KHQ7.HISPj7KHQ7;
        int length = str.length();
        while (length > 0 && ((r10 = str2.charAt(length - 1)) == '=' || r10 == 10 || r10 == 13 || r10 == ' ' || r10 == 9)) {
            length--;
        }
        int i3 = (int) ((((long) length) * 6) / 8);
        byte[] bArr = new byte[i3];
        int i4 = 0;
        int i5 = 0;
        int i6 = 0;
        int i7 = 0;
        while (true) {
            if (i4 < length) {
                char charAt = str2.charAt(i4);
                if ('A' <= charAt && charAt < '[') {
                    i = charAt - 'A';
                } else if ('a' <= charAt && charAt < '{') {
                    i = charAt - 'G';
                } else if ('0' > charAt || charAt >= ':') {
                    if (charAt != '+' && charAt != '-') {
                        if (charAt != '/' && charAt != '_') {
                            if (charAt != 10 && charAt != 13 && charAt != ' ' && charAt != 9) {
                                break;
                            }
                            i4++;
                        } else {
                            i = 63;
                        }
                    } else {
                        i = 62;
                    }
                } else {
                    i = charAt + 4;
                }
                int i8 = i | (i6 << 6);
                i5++;
                if (i5 % 4 == 0) {
                    bArr[i7] = (byte) (i8 >> 16);
                    int i9 = i7 + 2;
                    bArr[i7 + 1] = (byte) (i8 >> 8);
                    i7 += 3;
                    bArr[i9] = (byte) i8;
                }
                i6 = i8;
                i4++;
            } else {
                int i10 = i5 % 4;
                if (i10 != 1) {
                    if (i10 == 2) {
                        bArr[i7] = (byte) ((i6 << 12) >> 16);
                        i7 = 1 + i7;
                    } else if (i10 == 3) {
                        int i11 = i6 << 6;
                        int i12 = 1 + i7;
                        bArr[i7] = (byte) (i11 >> 16);
                        i7 += 2;
                        bArr[i12] = (byte) (i11 >> 8);
                    }
                    if (i7 != i3) {
                        bArr = Arrays.copyOf(bArr, i7);
                        C8255OooO0o0.OooOO0o(bArr, "copyOf(this, newSize)");
                    }
                }
            }
        }
        bArr = null;
        if (bArr != null) {
            return new ByteString(bArr);
        }
        return null;
    }

    public static ByteString Wja3o2vx62(String str) {
        C8255OooO0o0.OooOOO0(str, "<this>");
        if (str.length() % 2 == 0) {
            int length = str.length() / 2;
            byte[] bArr = new byte[length];
            for (int i = 0; i < length; i++) {
                int i2 = i * 2;
                bArr[i] = (byte) (C9911Wja3o2vx62.HISPj7KHQ7(str.charAt(i2 + 1)) + (C9911Wja3o2vx62.HISPj7KHQ7(str.charAt(i2)) << 4));
            }
            return new ByteString(bArr);
        }
        throw new IllegalArgumentException("Unexpected hex string: ".concat(str).toString());
    }

    public static ByteString eyd3OXAZgV(String str) {
        C8255OooO0o0.OooOOO0(str, "<this>");
        byte[] bytes = str.getBytes(eyd3OXAZgV.HISPj7KHQ7);
        C8255OooO0o0.OooOO0o(bytes, "this as java.lang.String).getBytes(charset)");
        ByteString byteString = new ByteString(bytes);
        byteString.setUtf8$okio(str);
        return byteString;
    }
}
