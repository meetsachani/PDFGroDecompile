package com.inmobi.media;

import java.util.HashMap;
import java.util.Map;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.json.JSONException;
import org.json.JSONObject;

public final class A9 extends C6033u8 {
    public final String g;
    public final String h;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public A9(String str, String str2, String str3, HashMap hashMap) {
        super(str3, 0, "OMID_VIEWABILITY", hashMap);
        C8255OooO0o0.OooOOO0(str, "vendorKey");
        C8255OooO0o0.OooOOO0(str3, "url");
        this.h = str;
        this.g = str2;
    }

    public final String toString() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("type", "url_ping");
            jSONObject.put("url", this.d);
            jSONObject.put("eventType", this.f4576b);
            jSONObject.put("eventId", this.a);
            if (C6083y2.a(this.h)) {
                jSONObject.put("vendorKey", this.h);
            }
            if (C6083y2.a(this.g)) {
                jSONObject.put("verificationParams", this.g);
            }
            Map map = this.c;
            boolean z = C5964p9.a;
            if (map == null) {
                map = new HashMap();
            }
            jSONObject.put("extras", C5964p9.a(",", map));
            String jSONObject2 = jSONObject.toString();
            C8255OooO0o0.OooOO0o(jSONObject2, "toString(...)");
            return jSONObject2;
        } catch (JSONException e) {
            C6058w5 w5Var = C6058w5.a;
            C6058w5.d.a(new C5777d2(e));
            return "";
        }
    }
}
