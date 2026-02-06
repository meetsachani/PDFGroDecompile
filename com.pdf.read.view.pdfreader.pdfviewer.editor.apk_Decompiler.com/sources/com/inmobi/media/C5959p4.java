package com.inmobi.media;

import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.json.JSONObject;

/* renamed from: com.inmobi.media.p4  reason: case insensitive filesystem */
public abstract class C5959p4 {
    public static final JSONObject a(C5944o4 o4Var) {
        C8255OooO0o0.OooOOO0(o4Var, "<this>");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("x", Float.valueOf(C6083y2.a(o4Var.a)));
        jSONObject.put("y", Float.valueOf(C6083y2.a(o4Var.f4548b)));
        jSONObject.put("width", o4Var.c);
        jSONObject.put("height", o4Var.d);
        return jSONObject;
    }
}
