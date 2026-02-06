package com.mbridge.msdk.foundation.controller;

import android.util.Log;
import com.facebook.gamingservices.cloudgaming.internal.SDKConstants;
import com.mbridge.msdk.foundation.cache.d;
import java.util.HashMap;
import org.json.JSONArray;
import org.json.JSONObject;

public class b {
    private HashMap<String, d> a;

    /* renamed from: com.mbridge.msdk.foundation.controller.b$b  reason: collision with other inner class name */
    public static class C0169b {
        static b a = new b();
    }

    public static b a() {
        return C0169b.a;
    }

    public d b(String str, JSONArray jSONArray) {
        Exception e;
        JSONArray jSONArray2;
        if (this.a == null) {
            this.a = new HashMap<>();
        }
        if (this.a.containsKey(str)) {
            return this.a.get(str);
        }
        if (jSONArray == null) {
            try {
                jSONArray2 = new JSONArray();
                try {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("c_cb", 0);
                    jSONObject.put("t_disc", 0.95d);
                    jSONObject.put("u_disc", 0.95d);
                    jSONObject.put("max_ecppv_diff", 0);
                    jSONObject.put("max_cache_num", 20);
                    jSONObject.put("max_usage_limit", 10);
                    jSONObject.put(SDKConstants.PARAM_A2U_TIME_INTERVAL, 7200);
                    jSONArray2.put(jSONObject);
                } catch (Exception e2) {
                    e = e2;
                    Log.e("CandidateController", e.getMessage());
                    jSONArray = jSONArray2;
                    return a(str, jSONArray);
                }
            } catch (Exception e3) {
                Exception exc = e3;
                jSONArray2 = jSONArray;
                e = exc;
                Log.e("CandidateController", e.getMessage());
                jSONArray = jSONArray2;
                return a(str, jSONArray);
            }
            jSONArray = jSONArray2;
        }
        return a(str, jSONArray);
    }

    private b() {
        this.a = new HashMap<>();
    }

    public d a(String str, JSONArray jSONArray) {
        if (this.a == null) {
            this.a = new HashMap<>();
        }
        if (this.a.containsKey(str)) {
            return this.a.get(str);
        }
        d dVar = new d(str, jSONArray);
        this.a.put(str, dVar);
        return dVar;
    }
}
