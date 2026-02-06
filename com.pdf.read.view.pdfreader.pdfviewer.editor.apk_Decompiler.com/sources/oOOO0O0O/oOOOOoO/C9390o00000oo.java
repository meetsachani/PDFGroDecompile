package oOOO0O0O.oOOOOoo;

import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import oOOO0O0O.oO00ooOO.C7545DxDJysLV5r;

/* renamed from: oOOO0O0O.oOOOOoo.o00000oo  reason: case insensitive filesystem */
public final class C9390o00000oo {
    private static final Map<String, String> forwardLookupMap;

    static {
        HashMap hashMap = new HashMap();
        forwardLookupMap = hashMap;
        hashMap.put("iw", "he");
        hashMap.put("nb", "no");
        hashMap.put("in", "id");
        hashMap.put("ji", "yi");
    }

    public static String HISPj7KHQ7(Locale locale) {
        if (locale == null || !C7545DxDJysLV5r.HISPj7KHQ7(locale.getLanguage())) {
            locale = Locale.getDefault();
        }
        String str = forwardLookupMap.get(locale.getLanguage());
        if (!C7545DxDJysLV5r.HISPj7KHQ7(str)) {
            str = locale.getLanguage();
        }
        StringBuilder sb = new StringBuilder(str);
        if (C7545DxDJysLV5r.HISPj7KHQ7(locale.getCountry())) {
            sb.append("-");
            sb.append(locale.getCountry());
        }
        return sb.toString().toLowerCase();
    }
}
