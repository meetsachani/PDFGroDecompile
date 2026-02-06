package com.mbridge.msdk.foundation.entity;

import android.text.TextUtils;
import com.ironsource.d9;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.controller.a;
import com.mbridge.msdk.foundation.controller.authoritycontroller.c;
import com.mbridge.msdk.foundation.tools.o0;
import com.mbridge.msdk.mbbid.common.BidResponsedEx;
import java.util.ArrayList;
import java.util.List;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import org.json.JSONObject;

public class e {
    private String a;

    /* renamed from: b  reason: collision with root package name */
    private String f5550b;
    private String c;
    private int d;
    private int e;
    private String f;
    private String g;
    private String h;
    private int i;
    private String j;
    private int k;
    private String l;
    private int m;
    private String n;
    private String o;
    private int p;
    private String q;

    public String a() {
        return this.a;
    }

    public String b() {
        return this.c;
    }

    public int c() {
        return this.d;
    }

    public String d() {
        return this.f5550b;
    }

    public void e(int i2) {
        this.m = i2;
    }

    public void f(int i2) {
        this.p = i2;
    }

    public String g() {
        return this.g;
    }

    public void h(String str) {
        this.l = str;
    }

    public void i(String str) {
        this.n = str;
    }

    public String j() {
        return this.j;
    }

    public void k(String str) {
        this.q = str;
    }

    public String l() {
        return this.l;
    }

    public int m() {
        return this.m;
    }

    public String n() {
        return this.n;
    }

    public String o() {
        return this.o;
    }

    public int p() {
        return this.p;
    }

    public String q() {
        return this.q;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("ClickTime [campaignId=");
        sb.append(this.a);
        sb.append(", click_duration=");
        sb.append(this.f5550b);
        sb.append(", lastUrl=");
        sb.append(this.j);
        sb.append(", code=");
        sb.append(this.e);
        sb.append(", excepiton=");
        sb.append(this.g);
        sb.append(", header=");
        sb.append(this.h);
        sb.append(", content=");
        sb.append(this.f);
        sb.append(", type=");
        sb.append(this.p);
        sb.append(", click_type=");
        return C2371HISPj7KHQ7.OooO0o0(sb, this.d, d9.i.e);
    }

    public void a(int i2) {
        this.d = i2;
    }

    public void b(String str) {
        this.c = str;
    }

    public void c(int i2) {
        this.i = i2;
    }

    public void d(int i2) {
        this.k = i2;
    }

    public int e() {
        return this.e;
    }

    public String f() {
        return this.f;
    }

    public void g(String str) {
        this.j = str;
    }

    public String h() {
        return this.h;
    }

    public int i() {
        return this.i;
    }

    public void j(String str) {
        this.o = str;
    }

    public int k() {
        return this.k;
    }

    public void a(String str) {
        this.a = str;
    }

    public void b(int i2) {
        this.e = i2;
    }

    public void c(String str) {
        this.f5550b = str;
    }

    public void d(String str) {
        this.f = str;
    }

    public void e(String str) {
        this.g = str;
    }

    public void f(String str) {
        this.h = str;
    }

    public static JSONObject a(e eVar) {
        if (eVar == null) {
            return null;
        }
        String j2 = eVar.j();
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("rid", eVar.n());
            jSONObject.put("rid_n", eVar.o());
            jSONObject.put("click_type", eVar.c());
            jSONObject.put("type", eVar.p());
            jSONObject.put(BidResponsedEx.KEY_CID, eVar.a());
            jSONObject.put("click_duration", eVar.d());
            jSONObject.put("key", "2000012");
            jSONObject.put(MBridgeConstans.PROPERTIES_UNIT_ID, eVar.q());
            jSONObject.put("last_url", j2);
            jSONObject.put("code", eVar.e());
            jSONObject.put("exception", eVar.g());
            jSONObject.put(CampaignEx.JSON_KEY_LANDING_TYPE, eVar.i());
            jSONObject.put(CampaignEx.JSON_KEY_LINK_TYPE, eVar.k());
            jSONObject.put("click_time", eVar.b());
            if (c.m().c(MBridgeConstans.AUTHORITY_GENERAL_DATA)) {
                jSONObject.put("network_type", eVar.m());
                jSONObject.put("network_str", eVar.l());
            }
            return jSONObject;
        } catch (Throwable th) {
            o0.b("ClickTime", th.getMessage());
            return null;
        }
    }

    public static ArrayList<JSONObject> a(List<e> list) {
        if (list == null || list.isEmpty()) {
            return null;
        }
        ArrayList<JSONObject> arrayList = new ArrayList<>();
        for (e next : list) {
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("rid", next.n());
                jSONObject.put("rid_n", next.o());
                jSONObject.put(BidResponsedEx.KEY_CID, next.a());
                jSONObject.put("click_type", next.c());
                jSONObject.put("type", next.p());
                jSONObject.put("click_duration", next.d());
                jSONObject.put("key", "2000013");
                jSONObject.put(MBridgeConstans.PROPERTIES_UNIT_ID, next.q());
                jSONObject.put("last_url", next.j());
                jSONObject.put("content", next.f());
                jSONObject.put("code", next.e());
                jSONObject.put("exception", next.g());
                jSONObject.put("header", next.h());
                jSONObject.put(CampaignEx.JSON_KEY_LANDING_TYPE, next.i());
                jSONObject.put(CampaignEx.JSON_KEY_LINK_TYPE, next.k());
                jSONObject.put("click_time", next.b());
                if (c.m().c(MBridgeConstans.AUTHORITY_GENERAL_DATA)) {
                    jSONObject.put("network_type", next.m());
                    jSONObject.put("network_str", next.l());
                }
                String q2 = next.q();
                if (!TextUtils.isEmpty(q2)) {
                    String str = a.r.get(q2);
                    if (str == null) {
                        str = "";
                    }
                    jSONObject.put("u_stid", str);
                }
                arrayList.add(jSONObject);
            } catch (Throwable th) {
                o0.b("ClickTime", th.getMessage());
            }
        }
        return arrayList;
    }
}
