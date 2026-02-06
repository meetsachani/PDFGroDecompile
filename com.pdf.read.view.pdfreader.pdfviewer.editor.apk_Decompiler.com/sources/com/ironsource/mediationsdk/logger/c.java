package com.ironsource.mediationsdk.logger;

import com.ironsource.mediationsdk.logger.IronSourceLogger;
import com.ironsource.q9;
import org.json.JSONException;
import org.json.JSONObject;

class c {
    private IronSourceLogger.IronSourceTag a;

    /* renamed from: b  reason: collision with root package name */
    private String f4963b;
    private String c;
    private int d;

    public c(IronSourceLogger.IronSourceTag ironSourceTag, String str, String str2, int i) {
        this.a = ironSourceTag;
        this.f4963b = str;
        this.c = str2;
        this.d = i;
    }

    public int a() {
        return this.d;
    }

    public JSONObject b() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("timestamp", this.f4963b);
            jSONObject.put("tag", this.a);
            jSONObject.put("level", this.d);
            jSONObject.put("message", this.c);
        } catch (JSONException e) {
            q9.d().a((Throwable) e);
            IronLog.INTERNAL.error(e.toString());
        }
        return jSONObject;
    }
}
