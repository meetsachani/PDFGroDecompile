package com.ironsource.adqualitysdk.sdk.i;

import java.util.HashMap;
import java.util.Map;

public final class dw {

    /* renamed from: ﻐ  reason: contains not printable characters */
    private static Map<String, String> f1837 = new HashMap();

    /* renamed from: ﾒ  reason: contains not printable characters */
    public static String m2847(String str) {
        String str2 = f1837.get(str);
        if (str2 != null) {
            return str2;
        }
        f1837.put(str, str);
        return str;
    }
}
