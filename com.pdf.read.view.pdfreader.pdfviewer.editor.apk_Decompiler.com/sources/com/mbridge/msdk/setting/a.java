package com.mbridge.msdk.setting;

import com.ironsource.mediationsdk.utils.IronSourceConstants;
import com.mbridge.msdk.foundation.same.net.utils.d;
import org.json.JSONObject;

public class a {
    private int a = 1;

    /* renamed from: b  reason: collision with root package name */
    private int f5831b = 0;
    private int c = 0;
    private int d = 0;
    private String e;
    private String f;
    private int g;
    private int h = 0;

    public static a a(String str) {
        a aVar;
        Exception e2;
        try {
            JSONObject jSONObject = new JSONObject(str);
            aVar = new a();
            try {
                aVar.b(jSONObject.optString("http_domain", d.h().h));
                aVar.c(jSONObject.optString("tcp_domain", d.h().l));
                aVar.e(jSONObject.optInt("tcp_port", d.h().p));
                aVar.f(jSONObject.optInt("type", 0));
                aVar.a(jSONObject.optInt("batch_size", 1));
                aVar.c(jSONObject.optInt(IronSourceConstants.EVENTS_DURATION, 0));
                aVar.b(jSONObject.optInt("disable", 0));
                aVar.d(jSONObject.optInt("e_t_l", 0));
            } catch (Exception e3) {
                e2 = e3;
            }
        } catch (Exception e4) {
            e2 = e4;
            aVar = null;
            e2.printStackTrace();
            return aVar;
        }
        return aVar;
    }

    public int b() {
        return this.f5831b;
    }

    public int c() {
        return this.c;
    }

    public int d() {
        return this.d;
    }

    public String e() {
        return this.e;
    }

    public String f() {
        return this.f;
    }

    public int g() {
        return this.g;
    }

    public int h() {
        return this.h;
    }

    public void b(int i) {
        this.f5831b = i;
    }

    public void c(int i) {
        this.c = i;
    }

    public void d(int i) {
        this.d = i;
    }

    public void e(int i) {
        this.g = i;
    }

    public void f(int i) {
        this.h = i;
    }

    public void b(String str) {
        this.e = str;
    }

    public void c(String str) {
        this.f = str;
    }

    public int a() {
        return this.a;
    }

    public void a(int i) {
        if (i < 1) {
            i = 1;
        }
        this.a = i;
    }
}
