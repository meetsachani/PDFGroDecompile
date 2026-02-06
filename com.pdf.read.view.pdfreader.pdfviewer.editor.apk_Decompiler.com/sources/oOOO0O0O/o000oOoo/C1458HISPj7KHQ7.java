package oOOO0O0O.o000OoOO;

import android.os.Build;
import java.util.Locale;
import oOOO0O0O.o000OOo0.HISPj7KHQ7;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: oOOO0O0O.o000OoOO.HISPj7KHQ7  reason: case insensitive filesystem */
public abstract class C1458HISPj7KHQ7 {
    static {
        int i = Build.VERSION.SDK_INT;
        if (i >= 30) {
            HISPj7KHQ7.BsUTWEAMAI(30);
        }
        if (i >= 30) {
            HISPj7KHQ7.BsUTWEAMAI(31);
        }
        if (i >= 30) {
            HISPj7KHQ7.BsUTWEAMAI(33);
        }
        if (i >= 30) {
            HISPj7KHQ7.BsUTWEAMAI(1000000);
        }
    }

    public static final boolean HISPj7KHQ7() {
        int i = Build.VERSION.SDK_INT;
        if (i < 35) {
            if (i >= 34) {
                String str = Build.VERSION.CODENAME;
                C8255OooO0o0.OooOO0o(str, "CODENAME");
                if (!"REL".equals(str)) {
                    Locale locale = Locale.ROOT;
                    String upperCase = str.toUpperCase(locale);
                    C8255OooO0o0.OooOO0o(upperCase, "this as java.lang.String).toUpperCase(Locale.ROOT)");
                    String upperCase2 = "VanillaIceCream".toUpperCase(locale);
                    C8255OooO0o0.OooOO0o(upperCase2, "this as java.lang.String).toUpperCase(Locale.ROOT)");
                    if (upperCase.compareTo(upperCase2) >= 0) {
                        return true;
                    }
                }
            }
            return false;
        }
        return true;
    }
}
