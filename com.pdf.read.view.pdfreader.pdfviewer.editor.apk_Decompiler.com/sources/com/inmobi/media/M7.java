package com.inmobi.media;

import java.util.Locale;
import oOOO0O0O.o000ooo0.OooOOO0;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

public abstract class M7 {
    public static byte a(String str) {
        C8255OooO0o0.OooOOO0(str, "referencedCreativeString");
        Locale locale = Locale.US;
        String OooO0o = OooOOO0.OooO0o(locale, "US", str, locale, "this as java.lang.String).toLowerCase(locale)");
        int length = OooO0o.length() - 1;
        int i = 0;
        boolean z = false;
        while (i <= length) {
            boolean z2 = C8255OooO0o0.OooOOo(OooO0o.charAt(!z ? i : length), 32) <= 0;
            if (!z) {
                if (!z2) {
                    z = true;
                } else {
                    i++;
                }
            } else if (!z2) {
                break;
            } else {
                length--;
            }
        }
        String a = C5857i7.a(length, 1, OooO0o, i);
        int hashCode = a.hashCode();
        if (hashCode != -1412832500) {
            if (hashCode != 0) {
                if (hashCode == 112202875 && a.equals("video")) {
                    return 1;
                }
            } else if (a.equals("")) {
                return 1;
            }
        } else if (a.equals("companion")) {
            return 2;
        }
        return 0;
    }
}
