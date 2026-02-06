package com.applovin.impl;

import com.applovin.mediation.MaxAdFormat;
import java.util.List;

public class m implements Comparable {
    private final String a;

    /* renamed from: b  reason: collision with root package name */
    private final String f3358b;
    private final MaxAdFormat c;
    private final n d;
    private final List e;

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v5, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v3, resolved type: com.applovin.impl.n} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public m(org.json.JSONObject r7, java.util.Map r8, com.applovin.impl.sdk.k r9) {
        /*
            r6 = this;
            r6.<init>()
            java.lang.String r0 = "name"
            java.lang.String r1 = ""
            java.lang.String r0 = com.applovin.impl.sdk.utils.JsonUtils.getString(r7, r0, r1)
            r6.a = r0
            java.lang.String r0 = "display_name"
            java.lang.String r0 = com.applovin.impl.sdk.utils.JsonUtils.getString(r7, r0, r1)
            r6.f3358b = r0
            java.lang.String r0 = "format"
            r1 = 0
            java.lang.String r0 = com.applovin.impl.sdk.utils.JsonUtils.getString(r7, r0, r1)
            com.applovin.mediation.MaxAdFormat r0 = com.applovin.mediation.MaxAdFormat.formatFromString(r0)
            r6.c = r0
            java.lang.String r0 = "waterfalls"
            org.json.JSONArray r7 = oOOO0O0O.o00oO0o.C3038OoooO.OooO(r7, r0)
            java.util.ArrayList r0 = new java.util.ArrayList
            int r2 = r7.length()
            r0.<init>(r2)
            r6.e = r0
            r0 = 0
            r2 = r0
        L_0x0035:
            int r3 = r7.length()
            if (r2 >= r3) goto L_0x0050
            org.json.JSONObject r3 = com.applovin.impl.sdk.utils.JsonUtils.getJSONObject((org.json.JSONArray) r7, (int) r2, (org.json.JSONObject) r1)
            if (r3 == 0) goto L_0x004d
            com.applovin.impl.n r4 = new com.applovin.impl.n
            com.applovin.mediation.MaxAdFormat r5 = r6.c
            r4.<init>(r3, r8, r5, r9)
            java.util.List r3 = r6.e
            r3.add(r4)
        L_0x004d:
            int r2 = r2 + 1
            goto L_0x0035
        L_0x0050:
            java.util.List r7 = r6.e
            boolean r7 = r7.isEmpty()
            if (r7 != 0) goto L_0x0061
            java.util.List r7 = r6.e
            java.lang.Object r7 = r7.get(r0)
            r1 = r7
            com.applovin.impl.n r1 = (com.applovin.impl.n) r1
        L_0x0061:
            r6.d = r1
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.applovin.impl.m.<init>(org.json.JSONObject, java.util.Map, com.applovin.impl.sdk.k):void");
    }

    public MaxAdFormat a() {
        return this.c;
    }

    public String b() {
        MaxAdFormat maxAdFormat = this.c;
        return maxAdFormat != null ? maxAdFormat.getLabel() : "Unknown";
    }

    public String c() {
        return this.a;
    }

    public String d() {
        return this.f3358b;
    }

    public String e() {
        return "\n---------- " + this.f3358b + " ----------\nIdentifier - " + this.a + "\nFormat     - " + b();
    }

    public n f() {
        return this.d;
    }

    public List g() {
        return this.e;
    }

    /* renamed from: a */
    public int compareTo(m mVar) {
        return this.f3358b.compareToIgnoreCase(mVar.f3358b);
    }
}
