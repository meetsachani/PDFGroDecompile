package com.applovin.impl;

import com.applovin.impl.sdk.k;
import com.applovin.impl.sdk.utils.JsonUtils;
import oOOO0O0O.OoooOoo.C0810OooO0o;
import org.json.JSONObject;

public class n6 {
    private final a a;

    /* renamed from: b  reason: collision with root package name */
    private final Integer f3411b;
    private final String c;
    private final String d;
    private Boolean e;

    public enum a {
        TCF_VENDOR,
        ATP_NETWORK,
        OTHER;

        /* access modifiers changed from: private */
        public static a b(int i) {
            return i != 0 ? i != 1 ? OTHER : ATP_NETWORK : TCF_VENDOR;
        }
    }

    public n6(JSONObject jSONObject, String str) {
        this.d = str;
        this.a = a.b(JsonUtils.getInt(jSONObject, "type", a.OTHER.ordinal()));
        this.f3411b = JsonUtils.getInteger(jSONObject, "id", (Integer) null);
        this.c = JsonUtils.getString(jSONObject, "name", (String) null);
    }

    public void a(Boolean bool) {
        this.e = bool;
    }

    public String b() {
        return this.d;
    }

    public String c() {
        return this.c;
    }

    public Integer d() {
        return this.f3411b;
    }

    public String e() {
        Boolean bool = this.e;
        return C0810OooO0o.OooOO0O(new StringBuilder("\n"), this.d, " - ", bool != null ? String.valueOf(bool) : l0.b().a(k.o()));
    }

    public a f() {
        return this.a;
    }

    public Boolean a() {
        return this.e;
    }
}
