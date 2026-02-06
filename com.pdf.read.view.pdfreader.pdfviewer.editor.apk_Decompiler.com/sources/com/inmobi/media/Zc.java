package com.inmobi.media;

import java.util.List;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.json.JSONException;
import org.json.JSONObject;

public final class Zc {
    public final byte a;

    /* renamed from: b  reason: collision with root package name */
    public final String f4455b;

    public Zc(byte b2, String str) {
        this.a = b2;
        this.f4455b = str;
    }

    public final String toString() {
        JSONObject jSONObject = new JSONObject();
        try {
            byte b2 = this.a;
            String str = "unknown";
            if (b2 != 0) {
                if (b2 == 1) {
                    str = "static";
                } else if (b2 == 2) {
                    str = "html";
                } else if (b2 == 3) {
                    str = "iframe";
                }
            }
            jSONObject.put("type", str);
            jSONObject.put("content", this.f4455b);
            String jSONObject2 = jSONObject.toString();
            C8255OooO0o0.OooOO0o(jSONObject2, "toString(...)");
            return jSONObject2;
        } catch (JSONException e) {
            List list = C5743ad.h;
            C6058w5 w5Var = C6058w5.a;
            C6058w5.d.a(new C5777d2(e));
            return "";
        }
    }
}
