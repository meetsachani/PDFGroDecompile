package com.mbridge.msdk.foundation.same.report.campaignreport;

import android.content.Context;
import android.text.TextUtils;
import com.ironsource.e4;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.controller.c;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.entity.h;
import com.mbridge.msdk.foundation.same.report.metrics.d;
import com.mbridge.msdk.foundation.tools.k0;
import com.mbridge.msdk.tracker.e;
import org.json.JSONObject;

public class a {
    protected Context a;

    /* renamed from: b  reason: collision with root package name */
    protected h f5592b;

    public a(h hVar) {
        this.f5592b = hVar;
        Context d = c.m().d();
        this.a = d;
        if (this.f5592b != null && d != null) {
            int s = k0.s(d);
            this.f5592b.c(s);
            this.f5592b.a(k0.a(this.a, s));
        }
    }

    public void a() {
        if (this.f5592b != null) {
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("time", this.f5592b.f());
                jSONObject.put(CampaignEx.JSON_KEY_HB, this.f5592b.i());
                jSONObject.put("fb", this.f5592b.b());
                jSONObject.put("num", this.f5592b.e());
                jSONObject.put(CampaignEx.JSON_KEY_AD_SOURCE_ID, this.f5592b.a());
                jSONObject.put(e4.f, this.f5592b.g());
                jSONObject.put(MBridgeConstans.PROPERTIES_UNIT_ID, this.f5592b.h());
                if (com.mbridge.msdk.foundation.controller.authoritycontroller.c.m().c(MBridgeConstans.AUTHORITY_GENERAL_DATA)) {
                    jSONObject.put("network_type", this.f5592b.d());
                    jSONObject.put("network_str", this.f5592b.c());
                }
                e eVar = new e("2000006");
                eVar.a(0);
                eVar.b(0);
                eVar.a(jSONObject);
                eVar.a(com.mbridge.msdk.foundation.same.report.c.d());
                d.b().d().d(eVar);
            } catch (Throwable unused) {
            }
        }
    }

    public void b(int i) {
        h hVar = this.f5592b;
        if (hVar != null) {
            hVar.a(i);
        }
    }

    public void c(int i) {
        h hVar = this.f5592b;
        if (hVar != null) {
            hVar.b(i);
        }
    }

    public void b(String str) {
        h hVar = this.f5592b;
        if (hVar != null) {
            hVar.c(str);
        }
    }

    public void a(int i) {
        h hVar = this.f5592b;
        if (hVar != null) {
            hVar.d(i);
        }
    }

    public void a(String str) {
        if (!TextUtils.isEmpty(str)) {
            this.f5592b.b(str);
        }
    }
}
