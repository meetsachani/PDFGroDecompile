package com.ironsource;

import com.ironsource.d9;
import com.ironsource.mediationsdk.logger.IronLog;
import org.json.JSONException;
import org.json.JSONObject;

public class zk {
    private String a;

    /* renamed from: b  reason: collision with root package name */
    private JSONObject f5387b;
    private String c;
    private String d;

    public zk(JSONObject jSONObject) {
        this.a = jSONObject.optString(d9.f.f4693b);
        this.f5387b = jSONObject.optJSONObject(d9.f.c);
        this.c = jSONObject.optString("success");
        this.d = jSONObject.optString(d9.f.e);
    }

    public String a() {
        return this.d;
    }

    public String b() {
        return this.a;
    }

    public JSONObject c() {
        return this.f5387b;
    }

    public String d() {
        return this.c;
    }

    public JSONObject e() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(d9.f.f4693b, this.a);
            jSONObject.put(d9.f.c, this.f5387b);
            jSONObject.put("success", this.c);
            jSONObject.put(d9.f.e, this.d);
        } catch (JSONException e) {
            q9.d().a((Throwable) e);
            IronLog.INTERNAL.error(e.toString());
        }
        return jSONObject;
    }
}
