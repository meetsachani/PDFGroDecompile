package oOOO0O0O.o0000o0O;

import com.moloco.sdk.acm.db.HISPj7KHQ7;
import java.util.Locale;
import oOOO0O0O.o0000ooO.C1395DxDJysLV5r;
import oOOO0O0O.o0000ooO.C1396HISPj7KHQ7;
import oOOO0O0O.o0000ooO.C1398Wja3o2vx62;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

public abstract class OooO {
    private static final OooO0o stringDelegate = new HISPj7KHQ7(22);

    public static final String DxDJysLV5r(String str, C1398Wja3o2vx62 wja3o2vx62) {
        C8255OooO0o0.OooOOO0(wja3o2vx62, "locale");
        OooO0o oooO0o = stringDelegate;
        C1395DxDJysLV5r HISPj7KHQ7 = wja3o2vx62.HISPj7KHQ7();
        ((HISPj7KHQ7) oooO0o).getClass();
        C8255OooO0o0.OooOOO0(HISPj7KHQ7, "locale");
        String upperCase = str.toUpperCase(((C1396HISPj7KHQ7) HISPj7KHQ7).HISPj7KHQ7());
        C8255OooO0o0.OooOO0o(upperCase, "this as java.lang.String).toUpperCase(locale)");
        return upperCase;
    }

    public static final String HISPj7KHQ7(String str, C1398Wja3o2vx62 wja3o2vx62) {
        String str2;
        C8255OooO0o0.OooOOO0(wja3o2vx62, "locale");
        OooO0o oooO0o = stringDelegate;
        C1395DxDJysLV5r HISPj7KHQ7 = wja3o2vx62.HISPj7KHQ7();
        ((HISPj7KHQ7) oooO0o).getClass();
        C8255OooO0o0.OooOOO0(HISPj7KHQ7, "locale");
        if (str.length() <= 0) {
            return str;
        }
        StringBuilder sb = new StringBuilder();
        char charAt = str.charAt(0);
        if (Character.isLowerCase(charAt)) {
            Locale HISPj7KHQ72 = ((C1396HISPj7KHQ7) HISPj7KHQ7).HISPj7KHQ7();
            C8255OooO0o0.OooOOO0(HISPj7KHQ72, "locale");
            String valueOf = String.valueOf(charAt);
            C8255OooO0o0.OooOO0O(valueOf, "null cannot be cast to non-null type java.lang.String");
            str2 = valueOf.toUpperCase(HISPj7KHQ72);
            C8255OooO0o0.OooOO0o(str2, "toUpperCase(...)");
            if (str2.length() <= 1) {
                String valueOf2 = String.valueOf(charAt);
                C8255OooO0o0.OooOO0O(valueOf2, "null cannot be cast to non-null type java.lang.String");
                String upperCase = valueOf2.toUpperCase(Locale.ROOT);
                C8255OooO0o0.OooOO0o(upperCase, "toUpperCase(...)");
                if (str2.equals(upperCase)) {
                    str2 = String.valueOf(Character.toTitleCase(charAt));
                }
            } else if (charAt != 329) {
                char charAt2 = str2.charAt(0);
                String substring = str2.substring(1);
                C8255OooO0o0.OooOO0o(substring, "substring(...)");
                String lowerCase = substring.toLowerCase(Locale.ROOT);
                C8255OooO0o0.OooOO0o(lowerCase, "toLowerCase(...)");
                str2 = charAt2 + lowerCase;
            }
        } else {
            str2 = String.valueOf(charAt);
        }
        sb.append(str2);
        String substring2 = str.substring(1);
        C8255OooO0o0.OooOO0o(substring2, "this as java.lang.String).substring(startIndex)");
        sb.append(substring2);
        return sb.toString();
    }

    public static final String Wja3o2vx62(String str, C1398Wja3o2vx62 wja3o2vx62) {
        C8255OooO0o0.OooOOO0(wja3o2vx62, "locale");
        OooO0o oooO0o = stringDelegate;
        C1395DxDJysLV5r HISPj7KHQ7 = wja3o2vx62.HISPj7KHQ7();
        ((HISPj7KHQ7) oooO0o).getClass();
        C8255OooO0o0.OooOOO0(HISPj7KHQ7, "locale");
        if (str.length() <= 0) {
            return str;
        }
        StringBuilder sb = new StringBuilder();
        char charAt = str.charAt(0);
        Locale HISPj7KHQ72 = ((C1396HISPj7KHQ7) HISPj7KHQ7).HISPj7KHQ7();
        C8255OooO0o0.OooOOO0(HISPj7KHQ72, "locale");
        String valueOf = String.valueOf(charAt);
        C8255OooO0o0.OooOO0O(valueOf, "null cannot be cast to non-null type java.lang.String");
        String lowerCase = valueOf.toLowerCase(HISPj7KHQ72);
        C8255OooO0o0.OooOO0o(lowerCase, "toLowerCase(...)");
        sb.append(lowerCase);
        String substring = str.substring(1);
        C8255OooO0o0.OooOO0o(substring, "this as java.lang.String).substring(startIndex)");
        sb.append(substring);
        return sb.toString();
    }

    public static final String eyd3OXAZgV(String str, C1398Wja3o2vx62 wja3o2vx62) {
        C8255OooO0o0.OooOOO0(wja3o2vx62, "locale");
        OooO0o oooO0o = stringDelegate;
        C1395DxDJysLV5r HISPj7KHQ7 = wja3o2vx62.HISPj7KHQ7();
        ((HISPj7KHQ7) oooO0o).getClass();
        C8255OooO0o0.OooOOO0(HISPj7KHQ7, "locale");
        String lowerCase = str.toLowerCase(((C1396HISPj7KHQ7) HISPj7KHQ7).HISPj7KHQ7());
        C8255OooO0o0.OooOO0o(lowerCase, "this as java.lang.String).toLowerCase(locale)");
        return lowerCase;
    }
}
