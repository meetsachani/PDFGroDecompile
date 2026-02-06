package com.inmobi.media;

import java.util.HashMap;
import java.util.Map;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.inmobi.media.u8  reason: case insensitive filesystem */
public class C6033u8 {
    public static final /* synthetic */ int f = 0;
    public final int a;

    /* renamed from: b  reason: collision with root package name */
    public final String f4576b;
    public Map c;
    public final String d;
    public HashMap e;

    public C6033u8(String str, int i, String str2, HashMap hashMap) {
        C8255OooO0o0.OooOOO0(str, "url");
        C8255OooO0o0.OooOOO0(str2, "eventType");
        this.a = i;
        this.f4576b = str2;
        this.c = hashMap;
        int length = str.length() - 1;
        int i2 = 0;
        boolean z = false;
        while (i2 <= length) {
            boolean z2 = C8255OooO0o0.OooOOo(str.charAt(!z ? i2 : length), 32) <= 0;
            if (!z) {
                if (!z2) {
                    z = true;
                } else {
                    i2++;
                }
            } else if (!z2) {
                break;
            } else {
                length--;
            }
        }
        this.d = C5857i7.a(length, 1, str, i2);
    }

    public String toString() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("type", "url_ping");
            jSONObject.put("url", this.d);
            jSONObject.put("eventType", this.f4576b);
            jSONObject.put("eventId", this.a);
            boolean z = C5964p9.a;
            Map map = this.c;
            if (map == null) {
                map = new HashMap();
            }
            jSONObject.put("extras", C5964p9.a(",", map));
            String jSONObject2 = jSONObject.toString();
            C8255OooO0o0.OooOO0o(jSONObject2, "toString(...)");
            return jSONObject2;
        } catch (JSONException e2) {
            C6058w5 w5Var = C6058w5.a;
            C6058w5.d.a(new C5777d2(e2));
            return "";
        }
    }
}
