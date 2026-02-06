package com.applovin.impl;

import com.applovin.impl.sdk.k;
import com.applovin.impl.sdk.o;
import com.applovin.impl.sdk.utils.JsonUtils;
import java.util.ArrayList;
import java.util.List;
import oOOO0O0O.o00oO0o.C3038OoooO;
import org.json.JSONArray;
import org.json.JSONObject;

public class d7 implements d4 {
    private final List a;

    private d7(List list) {
        this.a = list;
    }

    public static d7 a(c8 c8Var, d7 d7Var, f7 f7Var, k kVar) {
        List list;
        if (d7Var != null) {
            try {
                list = d7Var.b();
            } catch (Throwable th) {
                kVar.O();
                if (o.a()) {
                    kVar.O().a("VastAdVerifications", "Error occurred while initializing", th);
                }
                kVar.E().a("VastAdVerifications", th);
                return null;
            }
        } else {
            list = new ArrayList();
        }
        for (c8 a2 : c8Var.a("Verification")) {
            c7 a3 = c7.a(a2, f7Var, kVar);
            if (a3 != null) {
                list.add(a3);
            }
        }
        return new d7(list);
    }

    public List b() {
        return this.a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d7)) {
            return false;
        }
        return this.a.equals(((d7) obj).a);
    }

    public int hashCode() {
        return this.a.hashCode();
    }

    public String toString() {
        return "VastAdVerification{verifications='" + this.a + "'}";
    }

    public static d7 a(JSONObject jSONObject, k kVar) {
        if (jSONObject == null) {
            return null;
        }
        JSONArray OooO = C3038OoooO.OooO(jSONObject, "verifications");
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < OooO.length(); i++) {
            c7 a2 = c7.a(JsonUtils.getJSONObject(OooO, i, (JSONObject) null), kVar);
            if (a2 != null) {
                arrayList.add(a2);
            }
        }
        return new d7(arrayList);
    }

    public JSONObject a() {
        JSONObject jSONObject = new JSONObject();
        if (this.a != null) {
            JSONArray jSONArray = new JSONArray();
            for (c7 a2 : this.a) {
                jSONArray.put(a2.a());
            }
            JsonUtils.putJsonArray(jSONObject, "verifications", jSONArray);
        }
        return jSONObject;
    }
}
