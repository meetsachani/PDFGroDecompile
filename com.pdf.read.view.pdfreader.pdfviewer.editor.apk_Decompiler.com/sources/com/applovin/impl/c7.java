package com.applovin.impl;

import com.applovin.impl.sdk.k;
import com.applovin.impl.sdk.o;
import com.applovin.impl.sdk.utils.JsonUtils;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import oOOO0O0O.o00oO0o.C3038OoooO;
import org.json.JSONArray;
import org.json.JSONObject;

public class c7 implements d4 {
    private final String a;

    /* renamed from: b  reason: collision with root package name */
    private final List f3290b;
    private final String c;
    private final Set d;

    private c7(String str, List list, String str2, Set set) {
        this.a = str;
        this.f3290b = list;
        this.c = str2;
        this.d = set;
    }

    public static c7 a(c8 c8Var, f7 f7Var, k kVar) {
        try {
            String str = (String) c8Var.a().get("vendor");
            c8 b2 = c8Var.b("VerificationParameters");
            String d2 = b2 != null ? b2.d() : null;
            List<c8> a2 = c8Var.a("JavaScriptResource");
            ArrayList arrayList = new ArrayList(a2.size());
            for (c8 a3 : a2) {
                i7 a4 = i7.a(a3, kVar);
                if (a4 != null) {
                    arrayList.add(a4);
                }
            }
            HashMap hashMap = new HashMap();
            n7.a(c8Var, (Map) hashMap, f7Var, kVar);
            return new c7(str, arrayList, d2, (Set) hashMap.get("verificationNotExecuted"));
        } catch (Throwable th) {
            kVar.O();
            if (o.a()) {
                kVar.O().a("VastAdVerification", "Error occurred while initializing", th);
            }
            kVar.E().a("VastAdVerification", th);
            return null;
        }
    }

    public Set b() {
        return this.d;
    }

    public List c() {
        return this.f3290b;
    }

    public String d() {
        return this.a;
    }

    public String e() {
        return this.c;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        c7 c7Var = (c7) obj;
        String str = this.a;
        if (str == null ? c7Var.a != null : !str.equals(c7Var.a)) {
            return false;
        }
        List list = this.f3290b;
        if (list == null ? c7Var.f3290b != null : !list.equals(c7Var.f3290b)) {
            return false;
        }
        String str2 = this.c;
        if (str2 == null ? c7Var.c != null : !str2.equals(c7Var.c)) {
            return false;
        }
        Set set = this.d;
        Set set2 = c7Var.d;
        return set != null ? set.equals(set2) : set2 == null;
    }

    public int hashCode() {
        String str = this.a;
        int i = 0;
        int hashCode = (str != null ? str.hashCode() : 0) * 31;
        List list = this.f3290b;
        int hashCode2 = (hashCode + (list != null ? list.hashCode() : 0)) * 31;
        String str2 = this.c;
        int hashCode3 = (hashCode2 + (str2 != null ? str2.hashCode() : 0)) * 31;
        Set set = this.d;
        if (set != null) {
            i = set.hashCode();
        }
        return hashCode3 + i;
    }

    public String toString() {
        return "VastAdVerification{vendorId='" + this.a + "'javascriptResources='" + this.f3290b + "'verificationParameters='" + this.c + "'errorEventTrackers='" + this.d + "'}";
    }

    public static c7 a(JSONObject jSONObject, k kVar) {
        if (jSONObject == null) {
            return null;
        }
        String string = JsonUtils.getString(jSONObject, "vendor_id", (String) null);
        JSONArray OooO = C3038OoooO.OooO(jSONObject, "javascript_resources");
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < OooO.length(); i++) {
            i7 a2 = i7.a(JsonUtils.getJSONObject(OooO, i, (JSONObject) null), kVar);
            if (a2 != null) {
                arrayList.add(a2);
            }
        }
        String string2 = JsonUtils.getString(jSONObject, "verification_parameters", (String) null);
        JSONArray OooO2 = C3038OoooO.OooO(jSONObject, "error_event_trackers");
        HashSet hashSet = new HashSet();
        for (int i2 = 0; i2 < OooO2.length(); i2++) {
            l7 a3 = l7.a(JsonUtils.getJSONObject(OooO2, i2, (JSONObject) null), kVar);
            if (a3 != null) {
                hashSet.add(a3);
            }
        }
        return new c7(string, arrayList, string2, hashSet);
    }

    public JSONObject a() {
        JSONObject jSONObject = new JSONObject();
        JsonUtils.putString(jSONObject, "vendor_id", this.a);
        if (this.f3290b != null) {
            JSONArray jSONArray = new JSONArray();
            for (i7 a2 : this.f3290b) {
                jSONArray.put(a2.a());
            }
            JsonUtils.putJsonArray(jSONObject, "javascript_resources", jSONArray);
        }
        JsonUtils.putString(jSONObject, "verification_parameters", this.c);
        if (this.d != null) {
            JSONArray jSONArray2 = new JSONArray();
            for (l7 a3 : this.d) {
                jSONArray2.put(a3.a());
            }
            JsonUtils.putJsonArray(jSONObject, "error_event_trackers", jSONArray2);
        }
        return jSONObject;
    }
}
