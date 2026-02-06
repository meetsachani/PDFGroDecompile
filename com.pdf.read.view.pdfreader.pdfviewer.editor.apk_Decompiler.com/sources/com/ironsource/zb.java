package com.ironsource;

import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.s9;
import java.util.UUID;
import oOOO0O0O.OoooOoo.C0810OooO0o;
import org.jetbrains.annotations.NotNull;
import org.json.JSONException;
import org.json.JSONObject;

public class zb {
    static final String e = "euid";
    static final String f = "esat";
    static final String g = "esfr";
    static final int h = 1;
    private int a;

    /* renamed from: b  reason: collision with root package name */
    private long f5376b;
    private int c;
    private final JSONObject d;

    public zb(int i, long j, String str) throws JSONException {
        this(i, j, new JSONObject(str));
    }

    public String a() {
        return this.d.toString();
    }

    public JSONObject b() {
        return this.d;
    }

    public int c() {
        return this.a;
    }

    public long d() {
        return this.f5376b;
    }

    public boolean equals(Object obj) {
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        zb zbVar = (zb) obj;
        return this.a == zbVar.a && this.f5376b == zbVar.f5376b && this.c == zbVar.c && el.a(this.d, zbVar.d);
    }

    public int hashCode() {
        return ((this.d.toString().hashCode() + C0810OooO0o.DxDJysLV5r(Integer.hashCode(this.a) * 31, 31, this.f5376b)) * 31) + this.c;
    }

    @NotNull
    public String toString() {
        return ("{\"eventId\":" + c() + ",\"timestamp\":" + d() + "," + a().substring(1) + "}").replace(",", "\n");
    }

    public zb(int i, long j, JSONObject jSONObject) {
        this.c = 1;
        this.a = i;
        this.f5376b = j;
        jSONObject = jSONObject == null ? new JSONObject() : jSONObject;
        this.d = jSONObject;
        if (!jSONObject.has(e)) {
            a(e, UUID.randomUUID().toString());
        }
        if (jSONObject.has(f)) {
            this.c = jSONObject.optInt(f, 1);
        } else {
            a(f, Integer.valueOf(this.c));
        }
    }

    public void a(int i) {
        this.a = i;
    }

    public zb(int i, JSONObject jSONObject) {
        this(i, new s9.a().a(), jSONObject);
    }

    public void a(String str) {
        a(g, str);
        int i = this.c + 1;
        this.c = i;
        a(f, Integer.valueOf(i));
    }

    public zb(ac acVar, long j, JSONObject jSONObject) {
        this(acVar.b(), j, jSONObject);
    }

    public void a(String str, Object obj) {
        if (str != null && obj != null) {
            try {
                this.d.put(str, obj);
            } catch (JSONException e2) {
                q9.d().a((Throwable) e2);
                IronLog.INTERNAL.error(e2.toString());
            }
        }
    }

    public zb(ac acVar, JSONObject jSONObject) {
        this(acVar.b(), jSONObject);
    }
}
