package com.inmobi.media;

import java.util.Map;
import oOOO0O0O.oO0oOo00.C8337OooOOo0;

public final class F0 {
    public static final String a(String str, Map map) {
        if (!(map == null || str == null)) {
            for (Object next : map.keySet()) {
                str = str != null ? C8337OooOOo0.o00oO0o(str, String.valueOf(next), String.valueOf(map.get(next)), false) : null;
            }
        }
        return str;
    }
}
