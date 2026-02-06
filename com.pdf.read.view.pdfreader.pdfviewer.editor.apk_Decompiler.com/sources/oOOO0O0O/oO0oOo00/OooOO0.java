package oOOO0O0O.oO0oOo00;

import java.util.ArrayList;
import java.util.List;
import java.util.NoSuchElementException;
import oOOO0O0O.o000ooo0.OooOOO0;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.oO0oO0.C8179OooO0oO;
import oOOO0O0O.oO0oO0.C8180OooO0oo;
import oOOO0O0O.oO0oO0.C8181OooOO0o;
import oOOO0O0O.oO0oOO0O.C8253OooO0Oo;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOOoO.C8301R7N8DF4OVS;
import oOOO0O0O.oO0oOOoO.C8302SJowARcXwM;
import oOOO0O0O.oO0oOoO0.C8368OooOo0o;

public abstract class OooOO0 extends C8337OooOOo0 {
    public static int o0000(CharSequence charSequence, String str, int i) {
        int o00000 = (i & 2) != 0 ? o00000(charSequence) : 0;
        C8255OooO0o0.OooOOO0(charSequence, "<this>");
        C8255OooO0o0.OooOOO0(str, "string");
        return !(charSequence instanceof String) ? o00000O(charSequence, str, o00000, 0, false, true) : ((String) charSequence).lastIndexOf(str, o00000);
    }

    public static int o00000(CharSequence charSequence) {
        C8255OooO0o0.OooOOO0(charSequence, "<this>");
        return charSequence.length() - 1;
    }

    public static CharSequence o000000(CharSequence charSequence, int i) {
        if (i >= 0) {
            int length = charSequence.length() - i;
            if (length < 0) {
                length = 0;
            }
            return o0000oOO(charSequence, length);
        }
        throw new IllegalArgumentException(OooOOO0.SJowARcXwM("Requested character count ", i, " is less than zero.").toString());
    }

    public static boolean o000000O(CharSequence charSequence, String str) {
        C8255OooO0o0.OooOOO0(charSequence, "<this>");
        if (charSequence instanceof String) {
            return C8337OooOOo0.o00O0O((String) charSequence, str, false);
        }
        return o0000oo(charSequence, charSequence.length() - str.length(), str, 0, str.length(), false);
    }

    public static boolean o000000o(String str, char c) {
        C8255OooO0o0.OooOOO0(str, "<this>");
        return str.length() > 0 && C8253OooO0Oo.OooOOoo(str.charAt(o00000(str)), c, false);
    }

    public static final int o00000O(CharSequence charSequence, CharSequence charSequence2, int i, int i2, boolean z, boolean z2) {
        C8301R7N8DF4OVS r7n8df4ovs;
        if (!z2) {
            if (i < 0) {
                i = 0;
            }
            int length = charSequence.length();
            if (i2 > length) {
                i2 = length;
            }
            r7n8df4ovs = new C8301R7N8DF4OVS(i, i2, 1);
        } else {
            int o00000 = o00000(charSequence);
            if (i > o00000) {
                i = o00000;
            }
            if (i2 < 0) {
                i2 = 0;
            }
            r7n8df4ovs = new C8301R7N8DF4OVS(i, i2, -1);
        }
        if (!(charSequence instanceof String) || !(charSequence2 instanceof String)) {
            int HISPj7KHQ7 = r7n8df4ovs.HISPj7KHQ7();
            int DxDJysLV5r = r7n8df4ovs.DxDJysLV5r();
            int BsUTWEAMAI = r7n8df4ovs.BsUTWEAMAI();
            if ((BsUTWEAMAI > 0 && HISPj7KHQ7 <= DxDJysLV5r) || (BsUTWEAMAI < 0 && DxDJysLV5r <= HISPj7KHQ7)) {
                while (true) {
                    if (!o0000oo(charSequence2, 0, charSequence, HISPj7KHQ7, charSequence2.length(), z)) {
                        if (HISPj7KHQ7 == DxDJysLV5r) {
                            break;
                        }
                        HISPj7KHQ7 += BsUTWEAMAI;
                    } else {
                        return HISPj7KHQ7;
                    }
                }
            }
        } else {
            int HISPj7KHQ72 = r7n8df4ovs.HISPj7KHQ7();
            int DxDJysLV5r2 = r7n8df4ovs.DxDJysLV5r();
            int BsUTWEAMAI2 = r7n8df4ovs.BsUTWEAMAI();
            if ((BsUTWEAMAI2 > 0 && HISPj7KHQ72 <= DxDJysLV5r2) || (BsUTWEAMAI2 < 0 && DxDJysLV5r2 <= HISPj7KHQ72)) {
                while (true) {
                    String str = (String) charSequence2;
                    if (!C8337OooOOo0.o00ooo(str, 0, (String) charSequence, HISPj7KHQ72, str.length(), z)) {
                        if (HISPj7KHQ72 == DxDJysLV5r2) {
                            break;
                        }
                        HISPj7KHQ72 += BsUTWEAMAI2;
                    } else {
                        return HISPj7KHQ72;
                    }
                }
            }
        }
        return -1;
    }

    public static final int o00000O0(int i, CharSequence charSequence, String str, boolean z) {
        C8255OooO0o0.OooOOO0(charSequence, "<this>");
        C8255OooO0o0.OooOOO0(str, "string");
        if (!z && (charSequence instanceof String)) {
            return ((String) charSequence).indexOf(str, i);
        }
        return o00000O(charSequence, str, i, charSequence.length(), z, false);
    }

    public static int o00000OO(CharSequence charSequence, char c, int i, boolean z, int i2) {
        if ((i2 & 2) != 0) {
            i = 0;
        }
        if ((i2 & 4) != 0) {
            z = false;
        }
        C8255OooO0o0.OooOOO0(charSequence, "<this>");
        if (!z && (charSequence instanceof String)) {
            return ((String) charSequence).indexOf(c, i);
        }
        return o00000o0(charSequence, new char[]{c}, i, z);
    }

    public static /* synthetic */ int o00000Oo(CharSequence charSequence, String str, int i, boolean z, int i2) {
        if ((i2 & 2) != 0) {
            i = 0;
        }
        if ((i2 & 4) != 0) {
            z = false;
        }
        return o00000O0(i, charSequence, str, z);
    }

    public static final int o00000o0(CharSequence charSequence, char[] cArr, int i, boolean z) {
        C8255OooO0o0.OooOOO0(charSequence, "<this>");
        if (z || cArr.length != 1 || !(charSequence instanceof String)) {
            if (i < 0) {
                i = 0;
            }
            int o00000 = o00000(charSequence);
            if (i > o00000) {
                return -1;
            }
            while (true) {
                char charAt = charSequence.charAt(i);
                for (char OooOOoo : cArr) {
                    if (C8253OooO0Oo.OooOOoo(OooOOoo, charAt, z)) {
                        return i;
                    }
                }
                if (i == o00000) {
                    return -1;
                }
                i++;
            }
        } else {
            return ((String) charSequence).indexOf(C8179OooO0oO.o0Oo0oo(cArr), i);
        }
    }

    public static char o00000oO(CharSequence charSequence) {
        C8255OooO0o0.OooOOO0(charSequence, "<this>");
        if (charSequence.length() != 0) {
            return charSequence.charAt(o00000(charSequence));
        }
        throw new NoSuchElementException("Char sequence is empty.");
    }

    public static int o00000oo(CharSequence charSequence, char c, int i, int i2) {
        if ((i2 & 2) != 0) {
            i = o00000(charSequence);
        }
        C8255OooO0o0.OooOOO0(charSequence, "<this>");
        if (charSequence instanceof String) {
            return ((String) charSequence).lastIndexOf(c, i);
        }
        char[] cArr = {c};
        if (charSequence instanceof String) {
            return ((String) charSequence).lastIndexOf(C8179OooO0oO.o0Oo0oo(cArr), i);
        }
        int o00000 = o00000(charSequence);
        if (i > o00000) {
            i = o00000;
        }
        while (-1 < i) {
            if (C8253OooO0Oo.OooOOoo(cArr[0], charSequence.charAt(i), false)) {
                return i;
            }
            i--;
        }
        return -1;
    }

    public static final List o0000O(int i, CharSequence charSequence, String str, boolean z) {
        o000OO(i);
        int i2 = 0;
        int o00000O0 = o00000O0(0, charSequence, str, z);
        if (o00000O0 == -1 || i == 1) {
            return C8368OooOo0o.Oooo0o0(charSequence.toString());
        }
        boolean z2 = i > 0;
        int i3 = 10;
        if (z2 && i <= 10) {
            i3 = i;
        }
        ArrayList arrayList = new ArrayList(i3);
        do {
            arrayList.add(charSequence.subSequence(i2, o00000O0).toString());
            i2 = str.length() + o00000O0;
            if ((z2 && arrayList.size() == i - 1) || (o00000O0 = o00000O0(i2, charSequence, str, z)) == -1) {
                arrayList.add(charSequence.subSequence(i2, charSequence.length()).toString());
            }
            arrayList.add(charSequence.subSequence(i2, o00000O0).toString());
            i2 = str.length() + o00000O0;
            break;
        } while ((o00000O0 = o00000O0(i2, charSequence, str, z)) == -1);
        arrayList.add(charSequence.subSequence(i2, charSequence.length()).toString());
        return arrayList;
    }

    public static String o0000O0(String str, String str2) {
        C8255OooO0o0.OooOOO0(str, "<this>");
        if (!o000000O(str, str2)) {
            return str;
        }
        String substring = str.substring(0, str.length() - str2.length());
        C8255OooO0o0.OooOO0o(substring, "substring(...)");
        return substring;
    }

    public static String o0000O00(int i, String str) {
        CharSequence charSequence;
        C8255OooO0o0.OooOOO0(str, "<this>");
        if (i >= 0) {
            if (i <= str.length()) {
                charSequence = str.subSequence(0, str.length());
            } else {
                StringBuilder sb = new StringBuilder(i);
                int length = i - str.length();
                int i2 = 1;
                if (1 <= length) {
                    while (true) {
                        sb.append('0');
                        if (i2 == length) {
                            break;
                        }
                        i2++;
                    }
                }
                sb.append(str);
                charSequence = sb;
            }
            return charSequence.toString();
        }
        throw new IllegalArgumentException(OooOOO0.SJowARcXwM("Desired length ", i, " is less than zero."));
    }

    public static String o0000O0O(String str) {
        C8255OooO0o0.OooOOO0(str, "<this>");
        if (str.length() < "\"".length() + "\"".length() || !o0000OOo(str, "\"") || !o000000O(str, "\"")) {
            return str;
        }
        String substring = str.substring("\"".length(), str.length() - "\"".length());
        C8255OooO0o0.OooOO0o(substring, "substring(...)");
        return substring;
    }

    public static List o0000OO(CharSequence charSequence, String[] strArr, int i, int i2) {
        if ((i2 & 4) != 0) {
            i = 0;
        }
        C8255OooO0o0.OooOOO0(charSequence, "<this>");
        if (strArr.length == 1) {
            String str = strArr[0];
            if (str.length() != 0) {
                return o0000O(i, charSequence, str, false);
            }
        }
        o000OO(i);
        BsUTWEAMAI<C8302SJowARcXwM> bsUTWEAMAI = new BsUTWEAMAI(charSequence, 0, i, new C8336OooOOo(1, C8179OooO0oO.OoooOo0(strArr), false));
        ArrayList arrayList = new ArrayList(C8181OooOO0o.o0ooOO0(new C8180OooO0oo(bsUTWEAMAI, 5), 10));
        for (C8302SJowARcXwM o0000Oo0 : bsUTWEAMAI) {
            arrayList.add(o0000Oo0(charSequence, o0000Oo0));
        }
        return arrayList;
    }

    public static List o0000OO0(CharSequence charSequence, char[] cArr) {
        C8255OooO0o0.OooOOO0(charSequence, "<this>");
        if (cArr.length == 1) {
            return o0000O(0, charSequence, String.valueOf(cArr[0]), false);
        }
        o000OO(0);
        BsUTWEAMAI<C8302SJowARcXwM> bsUTWEAMAI = new BsUTWEAMAI(charSequence, 0, 0, new C8336OooOOo(0, cArr, false));
        ArrayList arrayList = new ArrayList(C8181OooOO0o.o0ooOO0(new C8180OooO0oo(bsUTWEAMAI, 5), 10));
        for (C8302SJowARcXwM o0000Oo0 : bsUTWEAMAI) {
            arrayList.add(o0000Oo0(charSequence, o0000Oo0));
        }
        return arrayList;
    }

    public static boolean o0000OOO(CharSequence charSequence, char c) {
        C8255OooO0o0.OooOOO0(charSequence, "<this>");
        return charSequence.length() > 0 && C8253OooO0Oo.OooOOoo(charSequence.charAt(0), c, false);
    }

    public static boolean o0000OOo(CharSequence charSequence, String str) {
        C8255OooO0o0.OooOOO0(charSequence, "<this>");
        C8255OooO0o0.OooOOO0(str, "prefix");
        if (charSequence instanceof String) {
            return C8337OooOOo0.o0ooOOo((String) charSequence, str, false);
        }
        return o0000oo(charSequence, 0, str, 0, str.length(), false);
    }

    public static String o0000Oo(char c, String str, String str2) {
        C8255OooO0o0.OooOOO0(str2, "missingDelimiterValue");
        int o00000OO = o00000OO(str, c, 0, false, 6);
        if (o00000OO == -1) {
            return str2;
        }
        String substring = str.substring(o00000OO + 1, str.length());
        C8255OooO0o0.OooOO0o(substring, "substring(...)");
        return substring;
    }

    public static final String o0000Oo0(CharSequence charSequence, C8302SJowARcXwM sJowARcXwM) {
        C8255OooO0o0.OooOOO0(charSequence, "<this>");
        C8255OooO0o0.OooOOO0(sJowARcXwM, "range");
        return charSequence.subSequence(sJowARcXwM.OooO0O0().intValue(), sJowARcXwM.OooO00o().intValue() + 1).toString();
    }

    public static String o0000OoO(String str, String str2) {
        C8255OooO0o0.OooOOO0(str2, "delimiter");
        int o00000Oo = o00000Oo(str, str2, 0, false, 6);
        if (o00000Oo == -1) {
            return str;
        }
        String substring = str.substring(str2.length() + o00000Oo, str.length());
        C8255OooO0o0.OooOO0o(substring, "substring(...)");
        return substring;
    }

    public static boolean o0000Ooo(CharSequence charSequence) {
        C8255OooO0o0.OooOOO0(charSequence, "<this>");
        for (int i = 0; i < charSequence.length(); i++) {
            if (!C8253OooO0Oo.OooOo(charSequence.charAt(i))) {
                return false;
            }
        }
        return true;
    }

    public static String o0000o(String str, String str2) {
        C8255OooO0o0.OooOOO0(str2, "missingDelimiterValue");
        int o0000 = o0000(str, ".", 6);
        if (o0000 == -1) {
            return str2;
        }
        String substring = str.substring(0, o0000);
        C8255OooO0o0.OooOO0o(substring, "substring(...)");
        return substring;
    }

    public static String o0000o0(char c, String str, String str2) {
        C8255OooO0o0.OooOOO0(str, "<this>");
        C8255OooO0o0.OooOOO0(str2, "missingDelimiterValue");
        int o00000oo = o00000oo(str, c, 0, 6);
        if (o00000oo == -1) {
            return str2;
        }
        String substring = str.substring(o00000oo + 1, str.length());
        C8255OooO0o0.OooOO0o(substring, "substring(...)");
        return substring;
    }

    public static String o0000o0O(String str, String str2, String str3) {
        C8255OooO0o0.OooOOO0(str, "<this>");
        C8255OooO0o0.OooOOO0(str3, "missingDelimiterValue");
        int o0000 = o0000(str, str2, 6);
        if (o0000 == -1) {
            return str3;
        }
        String substring = str.substring(str2.length() + o0000, str.length());
        C8255OooO0o0.OooOO0o(substring, "substring(...)");
        return substring;
    }

    public static String o0000o0o(String str, char c) {
        int o00000OO = o00000OO(str, c, 0, false, 6);
        if (o00000OO == -1) {
            return str;
        }
        String substring = str.substring(0, o00000OO);
        C8255OooO0o0.OooOO0o(substring, "substring(...)");
        return substring;
    }

    public static String o0000oO(String str, String str2) {
        C8255OooO0o0.OooOOO0(str, "<this>");
        C8255OooO0o0.OooOOO0(str2, "prefix");
        if (!o0000OOo(str, str2)) {
            return str;
        }
        String substring = str.substring(str2.length());
        C8255OooO0o0.OooOO0o(substring, "substring(...)");
        return substring;
    }

    public static String o0000oO0(String str, char c) {
        C8255OooO0o0.OooOOO0(str, "<this>");
        C8255OooO0o0.OooOOO0(str, "missingDelimiterValue");
        int o00000oo = o00000oo(str, c, 0, 6);
        if (o00000oo == -1) {
            return str;
        }
        String substring = str.substring(0, o00000oo);
        C8255OooO0o0.OooOO0o(substring, "substring(...)");
        return substring;
    }

    public static CharSequence o0000oOO(CharSequence charSequence, int i) {
        if (i >= 0) {
            int length = charSequence.length();
            if (i > length) {
                i = length;
            }
            return charSequence.subSequence(0, i);
        }
        throw new IllegalArgumentException(OooOOO0.SJowARcXwM("Requested character count ", i, " is less than zero.").toString());
    }

    public static String o0000oOo(int i, String str) {
        C8255OooO0o0.OooOOO0(str, "<this>");
        if (i >= 0) {
            int length = str.length();
            if (i > length) {
                i = length;
            }
            String substring = str.substring(0, i);
            C8255OooO0o0.OooOO0o(substring, "substring(...)");
            return substring;
        }
        throw new IllegalArgumentException(OooOOO0.SJowARcXwM("Requested character count ", i, " is less than zero.").toString());
    }

    public static final boolean o0000oo(CharSequence charSequence, int i, CharSequence charSequence2, int i2, int i3, boolean z) {
        C8255OooO0o0.OooOOO0(charSequence, "<this>");
        C8255OooO0o0.OooOOO0(charSequence2, "other");
        if (i2 < 0 || i < 0 || i > charSequence.length() - i3 || i2 > charSequence2.length() - i3) {
            return false;
        }
        for (int i4 = 0; i4 < i3; i4++) {
            if (!C8253OooO0Oo.OooOOoo(charSequence.charAt(i + i4), charSequence2.charAt(i2 + i4), z)) {
                return false;
            }
        }
        return true;
    }

    public static String o0000oo0(int i, String str) {
        if (i >= 0) {
            int length = str.length();
            if (i > length) {
                i = length;
            }
            String substring = str.substring(length - i);
            C8255OooO0o0.OooOO0o(substring, "substring(...)");
            return substring;
        }
        throw new IllegalArgumentException(OooOOO0.SJowARcXwM("Requested character count ", i, " is less than zero.").toString());
    }

    public static CharSequence o0000ooO(CharSequence charSequence) {
        C8255OooO0o0.OooOOO0(charSequence, "<this>");
        int length = charSequence.length() - 1;
        int i = 0;
        boolean z = false;
        while (i <= length) {
            boolean OooOo = C8253OooO0Oo.OooOo(charSequence.charAt(!z ? i : length));
            if (!z) {
                if (!OooOo) {
                    z = true;
                } else {
                    i++;
                }
            } else if (!OooOo) {
                break;
            } else {
                length--;
            }
        }
        return charSequence.subSequence(i, length + 1);
    }

    public static final void o000OO(int i) {
        if (i < 0) {
            throw new IllegalArgumentException(C2371HISPj7KHQ7.cWbN6pumKk(i, "Limit must be non-negative, but was ").toString());
        }
    }

    public static String o000OOo(int i, String str) {
        C8255OooO0o0.OooOOO0(str, "<this>");
        if (i >= 0) {
            int length = str.length();
            if (i > length) {
                i = length;
            }
            String substring = str.substring(i);
            C8255OooO0o0.OooOO0o(substring, "substring(...)");
            return substring;
        }
        throw new IllegalArgumentException(OooOOO0.SJowARcXwM("Requested character count ", i, " is less than zero.").toString());
    }

    public static CharSequence o0O0O00(CharSequence charSequence, int i) {
        if (i >= 0) {
            int length = charSequence.length();
            if (i > length) {
                i = length;
            }
            return charSequence.subSequence(i, charSequence.length());
        }
        throw new IllegalArgumentException(OooOOO0.SJowARcXwM("Requested character count ", i, " is less than zero.").toString());
    }

    public static boolean o0OO00O(CharSequence charSequence, char c) {
        C8255OooO0o0.OooOOO0(charSequence, "<this>");
        return o00000OO(charSequence, c, 0, false, 2) >= 0;
    }

    public static boolean o0Oo0oo(CharSequence charSequence, CharSequence charSequence2, boolean z) {
        C8255OooO0o0.OooOOO0(charSequence, "<this>");
        C8255OooO0o0.OooOOO0(charSequence2, "other");
        if (!(charSequence2 instanceof String)) {
            if (o00000O(charSequence, charSequence2, 0, charSequence.length(), z, false) < 0) {
                return false;
            }
        } else if (o00000Oo(charSequence, (String) charSequence2, 0, z, 2) < 0) {
            return false;
        }
        return true;
    }
}
