package oOOO0O0O.oO0oOo00;

import com.mbridge.msdk.playercommon.exoplayer2.C;
import java.util.Comparator;
import oOOO0O0O.OoooOoo.C0810OooO0o;
import oOOO0O0O.o000ooo0.OooOOO0;
import oOOO0O0O.oO0oO0.cWbN6pumKk;
import oOOO0O0O.oO0oO0.eyd3OXAZgV;
import oOOO0O0O.oO0oOO0O.C8253OooO0Oo;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oOO000oo.C8900eyd3OXAZgV;

/* renamed from: oOOO0O0O.oO0oOo00.OooOOo0  reason: case insensitive filesystem */
public abstract class C8337OooOOo0 extends C8335OooOOOo {
    public static String Ooooooo(int i, char[] cArr, int i2) {
        eyd3OXAZgV eyd3oxazgv = cWbN6pumKk.Companion;
        int length = cArr.length;
        eyd3oxazgv.getClass();
        if (i < 0 || i2 > length) {
            StringBuilder BsUTWEAMAI = C8900eyd3OXAZgV.BsUTWEAMAI(i, i2, "startIndex: ", ", endIndex: ", ", size: ");
            BsUTWEAMAI.append(length);
            throw new IndexOutOfBoundsException(BsUTWEAMAI.toString());
        } else if (i <= i2) {
            return new String(cArr, i, i2 - i);
        } else {
            throw new IllegalArgumentException(C8900eyd3OXAZgV.eyd3OXAZgV(i, i2, "startIndex: ", " > endIndex: "));
        }
    }

    public static boolean o00O0O(String str, String str2, boolean z) {
        C8255OooO0o0.OooOOO0(str, "<this>");
        C8255OooO0o0.OooOOO0(str2, "suffix");
        if (!z) {
            return str.endsWith(str2);
        }
        return o00ooo(str, str.length() - str2.length(), str2, 0, str2.length(), true);
    }

    public static boolean o00Oo0(String str, String str2, boolean z) {
        return str == null ? str2 == null : !z ? str.equals(str2) : str.equalsIgnoreCase(str2);
    }

    public static Comparator o00Ooo() {
        Comparator comparator = String.CASE_INSENSITIVE_ORDER;
        C8255OooO0o0.OooOO0o(comparator, "CASE_INSENSITIVE_ORDER");
        return comparator;
    }

    public static final void o00o0O(String str) {
        throw new NumberFormatException(OooOOO0.eyd3OXAZgV('\'', "Invalid number format: '", str));
    }

    public static String o00oO0O(String str, char c, char c2) {
        C8255OooO0o0.OooOOO0(str, "<this>");
        String replace = str.replace(c, c2);
        C8255OooO0o0.OooOO0o(replace, "replace(...)");
        return replace;
    }

    public static String o00oO0o(String str, String str2, String str3, boolean z) {
        C8255OooO0o0.OooOOO0(str, "<this>");
        C8255OooO0o0.OooOOO0(str2, "oldValue");
        C8255OooO0o0.OooOOO0(str3, "newValue");
        int i = 0;
        int o00000O0 = OooOO0.o00000O0(0, str, str2, z);
        if (o00000O0 < 0) {
            return str;
        }
        int length = str2.length();
        int i2 = 1;
        if (length >= 1) {
            i2 = length;
        }
        int length2 = str3.length() + (str.length() - length);
        if (length2 >= 0) {
            StringBuilder sb = new StringBuilder(length2);
            do {
                sb.append(str, i, o00000O0);
                sb.append(str3);
                i = o00000O0 + length;
                if (o00000O0 >= str.length() || (o00000O0 = OooOO0.o00000O0(o00000O0 + i2, str, str2, z)) <= 0) {
                    sb.append(str, i, str.length());
                    String sb2 = sb.toString();
                    C8255OooO0o0.OooOO0o(sb2, "toString(...)");
                }
                sb.append(str, i, o00000O0);
                sb.append(str3);
                i = o00000O0 + length;
                break;
            } while ((o00000O0 = OooOO0.o00000O0(o00000O0 + i2, str, str2, z)) <= 0);
            sb.append(str, i, str.length());
            String sb22 = sb.toString();
            C8255OooO0o0.OooOO0o(sb22, "toString(...)");
            return sb22;
        }
        throw new OutOfMemoryError();
    }

    public static boolean o00ooo(String str, int i, String str2, int i2, int i3, boolean z) {
        C8255OooO0o0.OooOOO0(str, "<this>");
        C8255OooO0o0.OooOOO0(str2, "other");
        return !z ? str.regionMatches(i, str2, i2, i3) : str.regionMatches(z, i, str2, i2, i3);
    }

    public static Long o0OOO0o(String str) {
        boolean z;
        String str2 = str;
        C8255OooO0o0.OooOOO0(str2, "<this>");
        C8253OooO0Oo.OooOO0o(10);
        int length = str.length();
        if (length == 0) {
            return null;
        }
        int i = 0;
        char charAt = str2.charAt(0);
        int OooOOo = C8255OooO0o0.OooOOo(charAt, 48);
        long j = C.TIME_UNSET;
        if (OooOOo < 0) {
            z = true;
            if (length == 1) {
                return null;
            }
            if (charAt == '+') {
                z = false;
                i = 1;
            } else if (charAt != '-') {
                return null;
            } else {
                j = Long.MIN_VALUE;
                i = 1;
            }
        } else {
            z = false;
        }
        long j2 = -256204778801521550L;
        long j3 = 0;
        long j4 = -256204778801521550L;
        while (i < length) {
            int digit = Character.digit(str2.charAt(i), 10);
            if (digit < 0) {
                return null;
            }
            if (j3 < j4) {
                if (j4 != j2) {
                    return null;
                }
                j4 = j / ((long) 10);
                if (j3 < j4) {
                    return null;
                }
            }
            long j5 = j3 * ((long) 10);
            long j6 = (long) digit;
            if (j5 < j + j6) {
                return null;
            }
            j3 = j5 - j6;
            i++;
            j2 = -256204778801521550L;
        }
        return z ? Long.valueOf(j3) : Long.valueOf(-j3);
    }

    public static String o0OoOo0(byte[] bArr) {
        C8255OooO0o0.OooOOO0(bArr, "<this>");
        return new String(bArr, eyd3OXAZgV.HISPj7KHQ7);
    }

    public static boolean o0ooOO0(String str, String str2, int i, boolean z) {
        C8255OooO0o0.OooOOO0(str, "<this>");
        if (!z) {
            return str.startsWith(str2, i);
        }
        return o00ooo(str, i, str2, 0, str2.length(), z);
    }

    public static boolean o0ooOOo(String str, String str2, boolean z) {
        C8255OooO0o0.OooOOO0(str, "<this>");
        C8255OooO0o0.OooOOO0(str2, "prefix");
        if (!z) {
            return str.startsWith(str2);
        }
        return o00ooo(str, 0, str2, 0, str2.length(), z);
    }

    public static Integer o0ooOoO(String str) {
        int i;
        boolean z;
        int i2;
        C8255OooO0o0.OooOOO0(str, "<this>");
        C8253OooO0Oo.OooOO0o(10);
        int length = str.length();
        if (length == 0) {
            return null;
        }
        int i3 = 0;
        char charAt = str.charAt(0);
        int i4 = -2147483647;
        if (C8255OooO0o0.OooOOo(charAt, 48) < 0) {
            i = 1;
            if (length == 1) {
                return null;
            }
            if (charAt == '+') {
                z = false;
            } else if (charAt != '-') {
                return null;
            } else {
                i4 = Integer.MIN_VALUE;
                z = true;
            }
        } else {
            z = false;
            i = 0;
        }
        int i5 = -59652323;
        while (i < length) {
            int digit = Character.digit(str.charAt(i), 10);
            if (digit < 0) {
                return null;
            }
            if ((i3 < i5 && (i5 != -59652323 || i3 < (i5 = i4 / 10))) || (i2 = i3 * 10) < i4 + digit) {
                return null;
            }
            i3 = i2 - digit;
            i++;
        }
        return z ? Integer.valueOf(i3) : Integer.valueOf(-i3);
    }

    public static String oo000o(int i, String str) {
        if (i < 0) {
            throw new IllegalArgumentException(C0810OooO0o.OooO0Oo("Count 'n' must be non-negative, but was ", i, '.').toString());
        } else if (i == 0) {
            return "";
        } else {
            int i2 = 1;
            if (i == 1) {
                return str.toString();
            }
            int length = str.length();
            if (length == 0) {
                return "";
            }
            if (length != 1) {
                StringBuilder sb = new StringBuilder(str.length() * i);
                if (1 <= i) {
                    while (true) {
                        sb.append(str);
                        if (i2 == i) {
                            break;
                        }
                        i2++;
                    }
                }
                String sb2 = sb.toString();
                C8255OooO0o0.OooOO0(sb2);
                return sb2;
            }
            char charAt = str.charAt(0);
            char[] cArr = new char[i];
            for (int i3 = 0; i3 < i; i3++) {
                cArr[i3] = charAt;
            }
            return new String(cArr);
        }
    }

    public static byte[] ooOO(String str) {
        C8255OooO0o0.OooOOO0(str, "<this>");
        byte[] bytes = str.getBytes(eyd3OXAZgV.HISPj7KHQ7);
        C8255OooO0o0.OooOO0o(bytes, "getBytes(...)");
        return bytes;
    }
}
