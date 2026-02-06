package com.applovin.impl;

import com.applovin.impl.sdk.k;
import com.applovin.impl.sdk.o;
import com.applovin.impl.sdk.utils.JsonUtils;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import org.json.JSONObject;

public class i7 implements d4 {
    private final String a;

    /* renamed from: b  reason: collision with root package name */
    private final String f3326b;

    private i7(String str, String str2) {
        this.a = str;
        this.f3326b = str2;
    }

    public static i7 a(c8 c8Var, k kVar) {
        if (c8Var == null) {
            throw new IllegalArgumentException("No node specified.");
        } else if (kVar != null) {
            try {
                return new i7((String) c8Var.a().get("apiFramework"), c8Var.d());
            } catch (Throwable th) {
                kVar.O();
                if (o.a()) {
                    kVar.O().a("VastJavaScriptResource", "Error occurred while initializing", th);
                }
                kVar.E().a("VastJavaScriptResource", th);
                return null;
            }
        } else {
            throw new IllegalArgumentException("No sdk specified.");
        }
    }

    public String b() {
        return this.a;
    }

    public String c() {
        return this.f3326b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        i7 i7Var = (i7) obj;
        String str = this.a;
        if (str == null ? i7Var.a != null : !str.equals(i7Var.a)) {
            return false;
        }
        String str2 = this.f3326b;
        String str3 = i7Var.f3326b;
        return str2 != null ? str2.equals(str3) : str3 == null;
    }

    public int hashCode() {
        String str = this.a;
        int i = 0;
        int hashCode = (str != null ? str.hashCode() : 0) * 31;
        String str2 = this.f3326b;
        if (str2 != null) {
            i = str2.hashCode();
        }
        return hashCode + i;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("VastJavaScriptResource{apiFramework='");
        sb.append(this.a);
        sb.append("', javascriptResourceUrl='");
        return C2371HISPj7KHQ7.OooO0oO(sb, this.f3326b, "'}");
    }

    public static i7 a(JSONObject jSONObject, k kVar) {
        if (jSONObject == null) {
            return null;
        }
        return new i7(JsonUtils.getString(jSONObject, "api_framework", (String) null), JsonUtils.getString(jSONObject, "javascript_resource_url", (String) null));
    }

    public JSONObject a() {
        JSONObject jSONObject = new JSONObject();
        JsonUtils.putString(jSONObject, "api_framework", this.a);
        JsonUtils.putString(jSONObject, "javascript_resource_url", this.f3326b);
        return jSONObject;
    }
}
