package com.ironsource.adqualitysdk.sdk.i;

import java.util.List;
import org.json.JSONObject;

public final class cw extends cz {
    /* renamed from: ﻐ  reason: contains not printable characters */
    public static Object m2492(cp cpVar, List<Object> list) {
        cpVar.m2302((JSONObject) cz.m2562(list, 0, JSONObject.class));
        return null;
    }

    /* renamed from: ﾇ  reason: contains not printable characters */
    public static JSONObject m2493(List<Object> list) {
        JSONObject jSONObject = (JSONObject) cz.m2562(list, 0, JSONObject.class);
        boolean z = true;
        if (list.size() > 1) {
            z = ((Boolean) cz.m2562(list, 1, Boolean.class)).booleanValue();
        }
        return kc.m3859(jSONObject, z);
    }

    /* renamed from: ﾒ  reason: contains not printable characters */
    public static Object m2494(List<Object> list) {
        Class cls = JSONObject.class;
        JSONObject jSONObject = (JSONObject) cz.m2562(list, 0, cls);
        boolean z = true;
        JSONObject jSONObject2 = (JSONObject) cz.m2562(list, 1, cls);
        if (list.size() > 2) {
            z = ((Boolean) cz.m2562(list, 2, Boolean.class)).booleanValue();
        }
        kc.m3874(jSONObject, jSONObject2, z);
        return null;
    }

    /* renamed from: ﾒ  reason: contains not printable characters */
    public static JSONObject m2495(cp cpVar) {
        return cpVar.m2299();
    }
}
