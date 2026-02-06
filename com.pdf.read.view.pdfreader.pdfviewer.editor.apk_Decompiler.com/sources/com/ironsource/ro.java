package com.ironsource;

import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import com.ironsource.d9;
import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.mh;
import com.ironsource.sdk.utils.IronSourceQaProperties;
import com.ironsource.sdk.utils.IronSourceStorageUtils;
import com.ironsource.sdk.utils.SDKUtils;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

public class ro {
    re a = new re();

    /* renamed from: b  reason: collision with root package name */
    private final vf f5100b = on.U().f();

    public void a() {
        JSONObject jSONObject = new JSONObject(IronSourceQaProperties.getInstance().getParameters());
        if (jSONObject.length() > 0) {
            this.a.a("debug", jSONObject);
        }
    }

    public void b() {
        String controllerConfig = SDKUtils.getControllerConfig();
        if (!TextUtils.isEmpty(controllerConfig)) {
            try {
                this.a.a(ne.i, new JSONObject(controllerConfig).opt(d9.a.q));
            } catch (JSONException e) {
                q9.d().a((Throwable) e);
                IronLog.INTERNAL.error(e.toString());
            }
        }
    }

    public void c() {
        this.a.a("uxt", (Object) Boolean.valueOf(IronSourceStorageUtils.isUxt()));
    }

    public void d() {
        this.a.a(ne.U, (Object) "8.10.0");
    }

    public void e() {
        HashMap hashMap = new HashMap();
        hashMap.put(ne.D, jp.f);
        hashMap.put(ne.C, jp.e);
        this.a.a((Map<String, Object>) hashMap);
    }

    public void a(Context context) {
        if (context instanceof Activity) {
            this.a.a(ne.n, (Object) Boolean.valueOf(this.f5100b.a((Activity) context)));
        }
    }

    public void b(Context context) {
        this.a.a("gpi", (Object) Boolean.valueOf(fq.d(context)));
    }

    public void a(mh.c cVar) {
        this.a.a(ne.w1, (Object) Integer.valueOf(cVar.ordinal()));
    }

    public void a(List<String> list) {
        this.a.a(ne.z1, (Object) list);
    }

    public void a(Map<String, JSONObject> map) {
        for (Map.Entry next : map.entrySet()) {
            this.a.a((String) next.getKey(), next.getValue());
        }
    }

    public void a(JSONObject jSONObject) {
        this.a.a(ne.l, jSONObject);
    }

    public void a(boolean z) {
        this.a.a(ne.Q0, (Object) Boolean.valueOf(z));
    }
}
