package com.applovin.impl;

import com.applovin.impl.sdk.k;
import com.applovin.impl.sdk.o;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.applovin.impl.sdk.utils.StringUtils;
import com.facebook.internal.ServerProtocol;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import org.json.JSONObject;

public class k7 implements d4 {
    private String a;

    /* renamed from: b  reason: collision with root package name */
    private String f3343b;

    private k7() {
    }

    public static k7 a(c8 c8Var, k7 k7Var, k kVar) {
        if (c8Var == null) {
            throw new IllegalArgumentException("No node specified.");
        } else if (kVar != null) {
            if (k7Var == null) {
                try {
                    k7Var = new k7();
                } catch (Throwable th) {
                    kVar.O();
                    if (o.a()) {
                        kVar.O().a("VastSystemInfo", "Error occurred while initializing", th);
                    }
                    kVar.E().a("VastSystemInfo", th);
                    return null;
                }
            }
            if (!StringUtils.isValidString(k7Var.a)) {
                String d = c8Var.d();
                if (StringUtils.isValidString(d)) {
                    k7Var.a = d;
                }
            }
            if (!StringUtils.isValidString(k7Var.f3343b)) {
                String str = (String) c8Var.a().get(ServerProtocol.FALLBACK_DIALOG_PARAM_VERSION);
                if (StringUtils.isValidString(str)) {
                    k7Var.f3343b = str;
                }
            }
            return k7Var;
        } else {
            throw new IllegalArgumentException("No sdk specified.");
        }
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof k7)) {
            return false;
        }
        k7 k7Var = (k7) obj;
        String str = this.a;
        if (str == null ? k7Var.a != null : !str.equals(k7Var.a)) {
            return false;
        }
        String str2 = this.f3343b;
        String str3 = k7Var.f3343b;
        return str2 != null ? str2.equals(str3) : str3 == null;
    }

    public int hashCode() {
        String str = this.a;
        int i = 0;
        int hashCode = (str != null ? str.hashCode() : 0) * 31;
        String str2 = this.f3343b;
        if (str2 != null) {
            i = str2.hashCode();
        }
        return hashCode + i;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("VastSystemInfo{name='");
        sb.append(this.a);
        sb.append("', version='");
        return C2371HISPj7KHQ7.OooO0oO(sb, this.f3343b, "'}");
    }

    public static k7 a(JSONObject jSONObject, k kVar) {
        if (jSONObject == null) {
            return null;
        }
        k7 k7Var = new k7();
        k7Var.a = JsonUtils.getString(jSONObject, "name", (String) null);
        k7Var.f3343b = JsonUtils.getString(jSONObject, ServerProtocol.FALLBACK_DIALOG_PARAM_VERSION, (String) null);
        return k7Var;
    }

    public JSONObject a() {
        JSONObject jSONObject = new JSONObject();
        JsonUtils.putString(jSONObject, "name", this.a);
        JsonUtils.putString(jSONObject, ServerProtocol.FALLBACK_DIALOG_PARAM_VERSION, this.f3343b);
        return jSONObject;
    }
}
