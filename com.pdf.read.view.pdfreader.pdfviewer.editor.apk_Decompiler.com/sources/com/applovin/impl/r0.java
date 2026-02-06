package com.applovin.impl;

import com.applovin.impl.sdk.k;
import com.applovin.impl.sdk.utils.JsonUtils;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

public class r0 extends q0 {
    public r0(JSONObject jSONObject, k kVar) {
        super(jSONObject, kVar);
    }

    public List d() {
        s0 a;
        JSONArray jSONArray = JsonUtils.getJSONArray(this.f3440b, "transitions", (JSONArray) null);
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < jSONArray.length(); i++) {
            JSONObject jSONObject = JsonUtils.getJSONObject(jSONArray, i, (JSONObject) null);
            if (!(jSONObject == null || (a = s0.a(jSONObject, this.a)) == null)) {
                arrayList.add(a);
            }
        }
        return arrayList;
    }

    public String e() {
        return b("message");
    }

    public String f() {
        return b("title");
    }

    public String toString() {
        return "ConsentFlowState{id=" + b() + ", type=" + c() + ", title=" + f() + ", message=" + e() + ", actions=" + d() + "}";
    }
}
