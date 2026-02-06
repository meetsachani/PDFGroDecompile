package com.mbridge.msdk.setting;

import org.json.JSONObject;

public class d {
    private int a = 1;

    /* renamed from: b  reason: collision with root package name */
    private int f5836b = 1;
    private int c = 0;
    private int d = 30;
    private int e = 0;
    private String f;
    private String g;
    private int h;
    private int i = 0;

    public static d a(String str) {
        d dVar;
        Exception e2;
        try {
            JSONObject jSONObject = new JSONObject(str);
            dVar = new d();
            try {
                dVar.b(jSONObject.optString("h_d", com.mbridge.msdk.foundation.same.net.utils.d.h().f));
                dVar.c(jSONObject.optString("t_d", com.mbridge.msdk.foundation.same.net.utils.d.h().k));
                dVar.c(jSONObject.optInt("t_p", com.mbridge.msdk.foundation.same.net.utils.d.h().o));
                dVar.d(jSONObject.optInt("type", 1));
                dVar.b(jSONObject.optInt("d_t", 30));
                dVar.a(jSONObject.optInt("d_a", 0));
            } catch (Exception e3) {
                e2 = e3;
            }
        } catch (Exception e4) {
            e2 = e4;
            dVar = null;
            e2.printStackTrace();
            return dVar;
        }
        return dVar;
    }

    public int b() {
        return this.d;
    }

    public String c() {
        return this.f;
    }

    public String d() {
        return this.g;
    }

    public int e() {
        return this.h;
    }

    public void b(int i2) {
        this.d = i2;
    }

    public void c(String str) {
        this.g = str;
    }

    public void d(int i2) {
        this.i = i2;
    }

    public void b(String str) {
        this.f = str;
    }

    public void c(int i2) {
        this.h = i2;
    }

    public int a() {
        return this.c;
    }

    public void a(int i2) {
        this.c = i2;
    }
}
