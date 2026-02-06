package com.ironsource;

import java.util.ArrayList;
import java.util.Iterator;
import org.json.JSONArray;
import org.json.JSONObject;

class yp extends e {
    private final String i = mq.a;

    public yp(int i2) {
        this.g = i2;
    }

    public String a() {
        return mq.a;
    }

    public String c() {
        return "outcome";
    }

    public String a(ArrayList<zb> arrayList, JSONObject jSONObject) {
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        this.f = jSONObject;
        JSONArray jSONArray = new JSONArray();
        if (arrayList != null && !arrayList.isEmpty()) {
            Iterator<zb> it2 = arrayList.iterator();
            while (it2.hasNext()) {
                JSONObject a = a(it2.next());
                if (a != null) {
                    jSONArray.put(a);
                }
            }
        }
        return a(jSONArray);
    }
}
