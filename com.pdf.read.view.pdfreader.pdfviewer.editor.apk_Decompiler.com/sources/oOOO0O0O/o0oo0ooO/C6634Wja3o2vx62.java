package oOOO0O0O.o0oo0ooO;

import java.util.MissingResourceException;
import java.util.ResourceBundle;

/* renamed from: oOOO0O0O.o0oo0ooO.Wja3o2vx62  reason: case insensitive filesystem */
public abstract class C6634Wja3o2vx62 {
    private static ResourceBundle bundle;

    public static String HISPj7KHQ7(String str) {
        ResourceBundle resourceBundle = bundle;
        if (resourceBundle == null) {
            return str;
        }
        try {
            return resourceBundle.getString(str);
        } catch (MissingResourceException unused) {
            return "Missing message: ".concat(str);
        }
    }
}
