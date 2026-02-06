package oOOO0O0O.oO00ooOO;

import java.util.HashMap;
import java.util.Map;

/* renamed from: oOOO0O0O.oO00ooOO.DxDJysLV5r  reason: case insensitive filesystem */
public abstract class C7545DxDJysLV5r {
    public static final String HISPj7KHQ7 = System.getProperty("line.separator");
    private static final String ISO_8601_DATE_FORMAT = "yyyy-MM-dd'T'HH:mm:ss'Z'";
    private static Map<Character, String> JS_ESCAPE_LOOKUP_MAP;

    static {
        HashMap hashMap = new HashMap();
        JS_ESCAPE_LOOKUP_MAP = hashMap;
        hashMap.put('\'', "\\'");
        JS_ESCAPE_LOOKUP_MAP.put('\"', "\\\"");
        JS_ESCAPE_LOOKUP_MAP.put('\\', "\\\\");
        JS_ESCAPE_LOOKUP_MAP.put('/', "\\/");
        JS_ESCAPE_LOOKUP_MAP.put(8, "\\b");
        JS_ESCAPE_LOOKUP_MAP.put(10, "\\n");
        JS_ESCAPE_LOOKUP_MAP.put(9, "\\t");
        JS_ESCAPE_LOOKUP_MAP.put(12, "\\f");
        JS_ESCAPE_LOOKUP_MAP.put(13, "\\r");
    }

    public static boolean HISPj7KHQ7(String str) {
        return str != null && str.trim().length() > 0;
    }

    public static boolean Wja3o2vx62(String... strArr) {
        if (strArr.length == 0) {
            return false;
        }
        for (String eyd3OXAZgV : strArr) {
            if (eyd3OXAZgV(eyd3OXAZgV)) {
                return false;
            }
        }
        return true;
    }

    public static boolean eyd3OXAZgV(String str) {
        return !HISPj7KHQ7(str);
    }
}
