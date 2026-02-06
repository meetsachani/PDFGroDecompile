package com.ironsource.adqualitysdk.sdk.i;

import java.util.Collection;
import java.util.List;
import org.json.JSONArray;

public final class dc extends cz {
    /* renamed from: ﻏ  reason: contains not printable characters */
    public static String m2581(List<Object> list) {
        return kd.m3881((String) cz.m2562(list, 0, String.class));
    }

    /* renamed from: ﻐ  reason: contains not printable characters */
    public static String m2582(List<Object> list) {
        Class cls = String.class;
        String str = (String) cz.m2562(list, 0, cls);
        boolean booleanValue = list.size() > 2 ? ((Boolean) cz.m2562(list, 2, Boolean.class)).booleanValue() : true;
        return list.get(1) instanceof String ? kd.m3890(str, (String) cz.m2562(list, 1, cls), booleanValue) : kd.m3891(str, new JSONArray((Collection) cz.m2562(list, 1, List.class)), booleanValue);
    }

    /* renamed from: ﻛ  reason: contains not printable characters */
    public static boolean m2583(List<Object> list) {
        return kd.m3887((String) cz.m2562(list, 0, String.class));
    }

    /* renamed from: ｋ  reason: contains not printable characters */
    public static List<String> m2584(List<Object> list) {
        Class cls = String.class;
        String str = (String) cz.m2562(list, 0, cls);
        return list.get(1) instanceof String ? kd.m3882(str, (String) cz.m2562(list, 1, cls)) : kd.m3892(str, new JSONArray((Collection) cz.m2562(list, 1, List.class)));
    }

    /* renamed from: ﾇ  reason: contains not printable characters */
    public static List<String> m2585(List<Object> list) {
        int intValue = ((Integer) cz.m2562(list, 2, Integer.class)).intValue();
        return hr.m3249().m3252().m3325(cz.m2562(list, 0, Object.class), (List<String>) (List) cz.m2562(list, 1, List.class), intValue);
    }

    /* renamed from: ﾒ  reason: contains not printable characters */
    public static int m2586(List<Object> list) {
        Class cls = String.class;
        return kd.m3888((String) cz.m2562(list, 0, cls), (String) cz.m2562(list, 1, cls));
    }
}
