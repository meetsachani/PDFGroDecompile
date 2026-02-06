package com.inmobi.media;

import com.inmobi.commons.core.configs.Config;
import com.ironsource.dc;
import java.util.HashMap;
import java.util.Map;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

public final class Q2 extends C5904l9 {
    public final int A;
    public final String B;
    public final boolean C;
    public final Map y;
    public final int z;

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public Q2(java.util.Map r12, com.inmobi.media.Kc r13, java.lang.String r14, int r15, int r16, boolean r17, java.lang.String r18, boolean r19) {
        /*
            r11 = this;
            r8 = r11
            r9 = r12
            r10 = r18
            java.lang.String r0 = "requestedConfigMap"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r12, r0)
            java.lang.String r0 = "uidMap"
            r3 = r13
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r13, r0)
            java.lang.String r0 = "url"
            r1 = r14
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r14, r0)
            java.lang.String r0 = "accountId"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r10, r0)
            java.lang.String r0 = "root"
            java.lang.Object r0 = r12.get(r0)
            if (r0 == 0) goto L_0x0023
            goto L_0x0031
        L_0x0023:
            java.lang.CharSequence r0 = oOOO0O0O.oO0oOo00.OooOO0.o0000ooO(r14)
            java.lang.String r0 = r0.toString()
            int r0 = r0.length()
            if (r0 != 0) goto L_0x0035
        L_0x0031:
            java.lang.String r0 = "https://config.inmobi.com/config-server/v1/config/secure.cfg"
            r2 = r0
            goto L_0x0036
        L_0x0035:
            r2 = r1
        L_0x0036:
            java.lang.String r6 = "application/x-www-form-urlencoded"
            r7 = 64
            java.lang.String r1 = "POST"
            r5 = 0
            r0 = r11
            r3 = r13
            r4 = r17
            r0.<init>((java.lang.String) r1, (java.lang.String) r2, (com.inmobi.media.Kc) r3, (boolean) r4, (com.inmobi.media.C5810f5) r5, (java.lang.String) r6, (int) r7)
            r8.y = r9
            r0 = r15
            r8.z = r0
            r0 = r16
            r8.A = r0
            r8.B = r10
            r0 = r19
            r8.C = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.inmobi.media.Q2.<init>(java.util.Map, com.inmobi.media.Kc, java.lang.String, int, int, boolean, java.lang.String, boolean):void");
    }

    public final void f() {
        String str;
        this.u = false;
        super.f();
        HashMap hashMap = this.k;
        if (hashMap != null) {
            M2 m2 = new M2();
            try {
                JSONArray jSONArray = new JSONArray();
                for (Map.Entry entry : this.y.entrySet()) {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put(dc.q, entry.getKey());
                    jSONObject.put("t", m2.a((String) entry.getKey(), ((Config) entry.getValue()).getAccountId$media_release()));
                    jSONArray.put(jSONObject);
                }
                str = jSONArray.toString();
                C8255OooO0o0.OooOO0o(str, "toString(...)");
            } catch (JSONException unused) {
                str = "";
            }
            String str2 = (String) hashMap.put(TtmlNode.TAG_P, str);
        }
        HashMap hashMap2 = this.k;
        if (hashMap2 != null) {
            String str3 = (String) hashMap2.put("im-accid", this.B);
        }
        if (this.C) {
            this.i.put("rip", "true");
        }
    }
}
