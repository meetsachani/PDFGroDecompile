package okhttp3.internal;

import com.ironsource.d9;
import java.net.IDN;
import java.net.InetAddress;
import java.util.Arrays;
import java.util.Locale;
import oOOO0O0O.o000ooo0.OooOOO0;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOo00.C8337OooOOo0;
import oOOO0O0O.oO0oOo00.OooOO0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class HostnamesKt {
    private static final boolean containsInvalidHostnameAsciiCodes(String str) {
        int length = str.length();
        int i = 0;
        while (i < length) {
            int i2 = i + 1;
            char charAt = str.charAt(i);
            if (C8255OooO0o0.OooOOo(charAt, 31) <= 0 || C8255OooO0o0.OooOOo(charAt, 127) >= 0 || OooOO0.o00000OO(" #%/:?@[\\]", charAt, 0, false, 6) != -1) {
                return true;
            }
            i = i2;
        }
        return false;
    }

    private static final boolean decodeIpv4Suffix(String str, int i, int i2, byte[] bArr, int i3) {
        int i4 = i3;
        while (i < i2) {
            if (i4 == bArr.length) {
                return false;
            }
            if (i4 != i3) {
                if (str.charAt(i) != '.') {
                    return false;
                }
                i++;
            }
            int i5 = i;
            int i6 = 0;
            while (i5 < i2) {
                char charAt = str.charAt(i5);
                if (C8255OooO0o0.OooOOo(charAt, 48) < 0 || C8255OooO0o0.OooOOo(charAt, 57) > 0) {
                    break;
                } else if ((i6 == 0 && i != i5) || (i6 = ((i6 * 10) + charAt) - 48) > 255) {
                    return false;
                } else {
                    i5++;
                }
            }
            if (i5 - i == 0) {
                return false;
            }
            bArr[i4] = (byte) i6;
            i4++;
            i = i5;
        }
        return i4 == i3 + 4;
    }

    private static final InetAddress decodeIpv6(String str, int i, int i2) {
        byte[] bArr = new byte[16];
        int i3 = 0;
        int i4 = -1;
        int i5 = -1;
        while (true) {
            if (i >= i2) {
                break;
            } else if (i3 == 16) {
                return null;
            } else {
                int i6 = i + 2;
                if (i6 > i2 || !C8337OooOOo0.o0ooOO0(str, "::", i, false)) {
                    if (i3 != 0) {
                        if (C8337OooOOo0.o0ooOO0(str, ":", i, false)) {
                            i++;
                        } else if (!C8337OooOOo0.o0ooOO0(str, ".", i, false) || !decodeIpv4Suffix(str, i5, i2, bArr, i3 - 2)) {
                            return null;
                        } else {
                            i3 += 2;
                        }
                    }
                    i5 = i;
                } else if (i4 != -1) {
                    return null;
                } else {
                    i3 += 2;
                    i4 = i3;
                    if (i6 == i2) {
                        break;
                    }
                    i5 = i6;
                }
                int i7 = 0;
                i = i5;
                while (i < i2) {
                    int parseHexDigit = Util.parseHexDigit(str.charAt(i));
                    if (parseHexDigit == -1) {
                        break;
                    }
                    i7 = (i7 << 4) + parseHexDigit;
                    i++;
                }
                int i8 = i - i5;
                if (i8 == 0 || i8 > 4) {
                    return null;
                }
                int i9 = i3 + 1;
                bArr[i3] = (byte) ((i7 >>> 8) & 255);
                i3 += 2;
                bArr[i9] = (byte) (i7 & 255);
            }
        }
        if (i3 != 16) {
            if (i4 == -1) {
                return null;
            }
            int i10 = i3 - i4;
            System.arraycopy(bArr, i4, bArr, 16 - i10, i10);
            Arrays.fill(bArr, i4, (16 - i3) + i4, (byte) 0);
        }
        return InetAddress.getByAddress(bArr);
    }

    /* JADX WARNING: type inference failed for: r2v2, types: [oOOO0O0O.oO0oooOO.OyIbF7L6XB, java.lang.Object] */
    private static final String inet6AddressToAscii(byte[] bArr) {
        int i = -1;
        int i2 = 0;
        int i3 = 0;
        int i4 = 0;
        while (i3 < bArr.length) {
            int i5 = i3;
            while (i5 < 16 && bArr[i5] == 0 && bArr[i5 + 1] == 0) {
                i5 += 2;
            }
            int i6 = i5 - i3;
            if (i6 > i4 && i6 >= 4) {
                i = i3;
                i4 = i6;
            }
            i3 = i5 + 2;
        }
        ? obj = new Object();
        while (i2 < bArr.length) {
            if (i2 == i) {
                obj.o00000o0(58);
                i2 += i4;
                if (i2 == 16) {
                    obj.o00000o0(58);
                }
            } else {
                if (i2 > 0) {
                    obj.o00000o0(58);
                }
                obj.o0000O0((long) ((Util.and(bArr[i2], 255) << 8) | Util.and(bArr[i2 + 1], 255)));
                i2 += 2;
            }
        }
        return obj.Oooo0o0();
    }

    @Nullable
    public static final String toCanonicalHost(@NotNull String str) {
        C8255OooO0o0.OooOOO0(str, "<this>");
        if (OooOO0.o0Oo0oo(str, ":", false)) {
            InetAddress decodeIpv6 = (!C8337OooOOo0.o0ooOOo(str, d9.i.d, false) || !C8337OooOOo0.o00O0O(str, d9.i.e, false)) ? decodeIpv6(str, 0, str.length()) : decodeIpv6(str, 1, str.length() - 1);
            if (decodeIpv6 == null) {
                return null;
            }
            byte[] address = decodeIpv6.getAddress();
            if (address.length == 16) {
                return inet6AddressToAscii(address);
            }
            if (address.length == 4) {
                return decodeIpv6.getHostAddress();
            }
            throw new AssertionError(OooOOO0.eyd3OXAZgV('\'', "Invalid IPv6 address: '", str));
        }
        try {
            String ascii = IDN.toASCII(str);
            C8255OooO0o0.OooOO0o(ascii, "toASCII(host)");
            Locale locale = Locale.US;
            C8255OooO0o0.OooOO0o(locale, "US");
            String lowerCase = ascii.toLowerCase(locale);
            C8255OooO0o0.OooOO0o(lowerCase, "this as java.lang.String).toLowerCase(locale)");
            if (lowerCase.length() != 0 && !containsInvalidHostnameAsciiCodes(lowerCase)) {
                return lowerCase;
            }
            return null;
        } catch (IllegalArgumentException unused) {
            return null;
        }
    }
}
