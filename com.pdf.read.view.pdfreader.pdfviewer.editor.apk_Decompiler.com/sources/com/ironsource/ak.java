package com.ironsource;

import androidx.annotation.Nullable;
import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.sdk.utils.SDKUtils;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

public class ak {
    private String a;

    /* renamed from: b  reason: collision with root package name */
    private boolean f4634b = false;
    private boolean c = false;
    private bh d = null;
    private String e;
    private Map<String, String> f;
    private final kp g;
    private boolean h;
    protected boolean i = false;
    protected String j = null;

    public ak(String str, kp kpVar) throws NullPointerException {
        this.a = SDKUtils.requireNonEmptyOrNull(str, "Instance name can't be null");
        this.g = (kp) SDKUtils.requireNonNull(kpVar, "AdListener name can't be null");
    }

    public ak a(bh bhVar) {
        this.d = bhVar;
        return this;
    }

    public ak b(@Nullable String str) {
        this.j = str;
        return this;
    }

    public ak c() {
        this.f4634b = true;
        return this;
    }

    public ak a(String str) {
        this.e = str;
        return this;
    }

    public ak b(boolean z) {
        this.i = z;
        return this;
    }

    public ak c(boolean z) {
        this.h = z;
        return this;
    }

    public ak a(Map<String, String> map) {
        this.f = map;
        return this;
    }

    public String b() {
        String str = this.e;
        if (str != null) {
            return str;
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("name", this.a);
            jSONObject.put("rewarded", this.f4634b);
        } catch (JSONException e2) {
            q9.d().a((Throwable) e2);
            IronLog.INTERNAL.error(e2.toString());
        }
        return (this.c || this.h) ? jk.a() : jk.a(jSONObject);
    }

    public ak a(boolean z) {
        this.c = z;
        return this;
    }

    public zj a() {
        return new zj(b(), this.a, this.f4634b, this.c, this.h, this.i, this.j, this.f, this.g, this.d);
    }
}
