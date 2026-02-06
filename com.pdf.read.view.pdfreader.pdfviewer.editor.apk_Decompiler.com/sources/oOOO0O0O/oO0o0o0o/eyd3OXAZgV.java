package oOOO0O0O.oO0O0o0O;

import com.inmobi.commons.core.configs.AdConfig;
import java.io.EOFException;
import java.util.Arrays;
import oOOO0O0O.OoooOoo.C0810OooO0o;
import oOOO0O0O.o0ooO00o.C6676OooO0o;
import oOOO0O0O.oO0O0ooO.C7737BsUTWEAMAI;
import oOOO0O0O.oO0O0ooO.C7738DxDJysLV5r;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8258OooOO0;
import oOOO0O0O.oO0oOo00.C8337OooOOo0;
import oOOO0O0O.oO0oOo00.OooOO0;
import oOOO0O0O.oOOoOoOO.C9591OooOO0o;
import org.jetbrains.annotations.NotNull;

public abstract class eyd3OXAZgV {
    @NotNull
    private static final String BASE64_ALPHABET = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789+/";
    @NotNull
    private static final int[] BASE64_INVERSE_ALPHABET;
    private static final byte BASE64_MASK = 63;
    private static final int BASE64_MASK_INT = 63;
    private static final char BASE64_PAD = '=';
    public static final /* synthetic */ int HISPj7KHQ7 = 0;

    static {
        int[] iArr = new int[256];
        for (int i = 0; i < 256; i++) {
            iArr[i] = OooOO0.o00000OO(BASE64_ALPHABET, (char) i, 0, false, 6);
        }
        BASE64_INVERSE_ALPHABET = iArr;
    }

    public static final String HISPj7KHQ7(String str) {
        String str2;
        int OooOoO0;
        C7738DxDJysLV5r dxDJysLV5r = new C7738DxDJysLV5r();
        try {
            int o00000 = OooOO0.o00000(str);
            while (true) {
                if (-1 < o00000) {
                    if (str.charAt(o00000) != '=') {
                        str2 = str.substring(0, o00000 + 1);
                        C8255OooO0o0.OooOO0o(str2, "this as java.lang.String…ing(startIndex, endIndex)");
                        break;
                    }
                    o00000--;
                } else {
                    str2 = "";
                    break;
                }
            }
            C9591OooOO0o.OoooO0O(dxDJysLV5r, str2, 0, str2.length(), oOOO0O0O.oO0oOo00.eyd3OXAZgV.HISPj7KHQ7);
            C7737BsUTWEAMAI o000000 = dxDJysLV5r.o000000();
            C8255OooO0o0.OooOOO0(o000000, "<this>");
            dxDJysLV5r = new C7738DxDJysLV5r();
            try {
                byte[] bArr = new byte[4];
                while (o000000.Oooo0o() > 0) {
                    int OooOoO02 = C8258OooOO0.OooOoO0(o000000, bArr, 0, 4);
                    int i = 0;
                    int i2 = 0;
                    int i3 = 0;
                    while (i < 4) {
                        i2 |= ((byte) (((byte) BASE64_INVERSE_ALPHABET[bArr[i] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED]) & BASE64_MASK)) << ((3 - i3) * 6);
                        i++;
                        i3++;
                    }
                    int i4 = 4 - OooOoO02;
                    int i5 = 2;
                    if (i4 <= 2) {
                        while (true) {
                            dxDJysLV5r.Oooo0o((byte) ((i2 >> (i5 * 8)) & 255));
                            if (i5 == i4) {
                                break;
                            }
                            i5--;
                        }
                    }
                }
                C7737BsUTWEAMAI o0000002 = dxDJysLV5r.o000000();
                C8255OooO0o0.OooOOO0(o0000002, "<this>");
                long Oooo0oO = C6676OooO0o.Oooo0oO((long) Integer.MAX_VALUE, o0000002.Oooo0o());
                long j = (long) 0;
                if (Oooo0oO < j) {
                    Oooo0oO = j;
                }
                byte[] bArr2 = new byte[((int) Oooo0oO)];
                int i6 = 0;
                while (i6 < Integer.MAX_VALUE && (OooOoO0 = C8258OooOO0.OooOoO0(o0000002, bArr2, i6, Math.min(Integer.MAX_VALUE, bArr2.length) - i6)) > 0) {
                    i6 += OooOoO0;
                    if (bArr2.length == i6) {
                        bArr2 = Arrays.copyOf(bArr2, i6 * 2);
                        C8255OooO0o0.OooOO0o(bArr2, "copyOf(this, newSize)");
                    }
                }
                if (i6 >= 0) {
                    if (i6 != bArr2.length) {
                        bArr2 = Arrays.copyOf(bArr2, i6);
                        C8255OooO0o0.OooOO0o(bArr2, "copyOf(this, newSize)");
                    }
                    return new String(bArr2, 0, bArr2.length, oOOO0O0O.oO0oOo00.eyd3OXAZgV.HISPj7KHQ7);
                }
                throw new EOFException("Not enough bytes available to read 0 bytes: " + (0 - i6) + " more required");
            } catch (Throwable th) {
                throw th;
            }
        } finally {
            dxDJysLV5r.close();
        }
    }

    public static final String Wja3o2vx62(byte[] bArr) {
        int i;
        int i2;
        int i3 = 3;
        char[] cArr = new char[C0810OooO0o.eyd3OXAZgV(bArr.length, 8, 6, 3)];
        int i4 = 0;
        int i5 = 0;
        while (true) {
            int i6 = i4 + 3;
            if (i6 > bArr.length) {
                break;
            }
            byte b2 = (bArr[i4 + 2] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) | ((bArr[i4] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 16) | ((bArr[i4 + 1] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 8);
            int i7 = 3;
            while (-1 < i7) {
                cArr[i5] = BASE64_ALPHABET.charAt((b2 >> (i7 * 6)) & 63);
                i7--;
                i5++;
            }
            i4 = i6;
        }
        int length = bArr.length - i4;
        if (length == 0) {
            return C8337OooOOo0.Ooooooo(0, cArr, i5);
        }
        if (length == 1) {
            i = (bArr[i4] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 16;
        } else {
            i = ((bArr[i4 + 1] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 8) | ((bArr[i4] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 16);
        }
        int i8 = ((3 - length) * 8) / 6;
        if (i8 <= 3) {
            while (true) {
                i2 = i5 + 1;
                cArr[i5] = BASE64_ALPHABET.charAt((i >> (i3 * 6)) & 63);
                if (i3 == i8) {
                    break;
                }
                i3--;
                i5 = i2;
            }
            i5 = i2;
        }
        int i9 = 0;
        while (i9 < i8) {
            cArr[i5] = '=';
            i9++;
            i5++;
        }
        return C8337OooOOo0.Ooooooo(0, cArr, i5);
    }
}
