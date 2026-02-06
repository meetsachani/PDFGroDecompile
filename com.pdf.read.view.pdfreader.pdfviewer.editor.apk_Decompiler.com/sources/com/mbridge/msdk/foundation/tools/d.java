package com.mbridge.msdk.foundation.tools;

import android.content.Context;
import com.google.firebase.remoteconfig.RemoteConfigConstants;
import com.ironsource.d9;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.controller.authoritycontroller.b;
import com.mbridge.msdk.foundation.controller.c;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.same.DomainNameUtils;
import com.mbridge.msdk.foundation.same.a;
import com.mbridge.msdk.foundation.same.net.wrapper.e;
import org.json.JSONException;
import org.json.JSONObject;

public class d {
    public int a;

    /* renamed from: b  reason: collision with root package name */
    public int f5630b;
    public String c;
    public String d;
    public String e;
    public String f;
    public String g;
    public String h;
    public String i = k0.t();
    public String j;
    public String k;
    public String l = f.d();
    public int m;
    public String n;
    public String o;
    public String p;
    public String q = "android";
    public String r;
    public String s;
    public String t;
    public String u = k0.q();
    public String v;

    public d(Context context) {
        int s2 = k0.s(context);
        this.n = String.valueOf(s2);
        this.o = k0.a(context, s2);
        this.j = k0.l(context);
        this.e = c.m().c();
        this.d = c.m().b();
        this.t = String.valueOf(t0.g(context));
        this.s = String.valueOf(t0.f(context));
        this.r = String.valueOf(t0.d(context));
        this.v = c.m().j().toString();
        this.g = k0.s();
        this.m = t0.a();
        if (context.getResources().getConfiguration().orientation == 2) {
            this.p = d9.h.C;
        } else {
            this.p = d9.h.D;
        }
        this.f = a.V;
        this.h = a.g;
        this.k = k0.u();
        this.c = f.e();
        this.a = f.a();
        this.f5630b = b.j() ? 1 : 0;
    }

    public JSONObject a() {
        JSONObject jSONObject = new JSONObject();
        try {
            if (com.mbridge.msdk.foundation.controller.authoritycontroller.c.m().c(MBridgeConstans.AUTHORITY_GENERAL_DATA)) {
                jSONObject.put("device", this.i);
                jSONObject.put("system_version", this.u);
                jSONObject.put("network_type", this.n);
                jSONObject.put("network_type_str", this.o);
                jSONObject.put("device_ua", this.j);
                jSONObject.put("has_wx", k0.D(c.m().d()));
                jSONObject.put("integrated_wx", k0.D());
                jSONObject.put("opensdk_ver", k0.B() + "");
                jSONObject.put("wx_api_ver", k0.e(c.m().i()) + "");
                jSONObject.put("brand", this.g);
                jSONObject.put("mnc", k0.r(c.m().d()));
                jSONObject.put("mcc", k0.q(c.m().d()));
                jSONObject.put("adid_limit", this.a);
                jSONObject.put("adid_limit_dev", this.f5630b);
            }
            jSONObject.put("plantform", this.q);
            if (com.mbridge.msdk.foundation.controller.authoritycontroller.c.m().c(MBridgeConstans.AUTHORITY_DEVICE_ID)) {
                jSONObject.put("google_ad_id", this.l);
                jSONObject.put("az_aid_info", this.c);
            }
            jSONObject.put("appkey", this.e);
            jSONObject.put(RemoteConfigConstants.RequestFieldKey.APP_ID, this.d);
            jSONObject.put("screen_width", this.t);
            jSONObject.put("screen_height", this.s);
            jSONObject.put(d9.h.n, this.p);
            jSONObject.put("scale", this.r);
            jSONObject.put(DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, this.f);
            jSONObject.put(com.mbridge.msdk.foundation.controller.a.q, this.h);
            jSONObject.put("web_env", this.v);
            jSONObject.put("f", this.k);
            jSONObject.put("misk_spt", this.m);
            if (k0.y() != 0) {
                jSONObject.put("tun", k0.y());
            }
            String str = e.f;
            jSONObject.put(str, com.mbridge.msdk.foundation.controller.authoritycontroller.c.m().c() + "");
            if (com.mbridge.msdk.foundation.controller.authoritycontroller.c.m().c(MBridgeConstans.AUTHORITY_GENERAL_DATA)) {
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("adid_limit", this.a);
                jSONObject2.put("adid_limit_dev", this.f5630b);
                jSONObject.put("dvi", i0.b(jSONObject2.toString()));
            }
            if (!b.i()) {
                jSONObject.put("dev_source", "2");
            }
            if (DomainNameUtils.getInstance().isExcludeCNDomain()) {
                jSONObject.put("re_domain", "1");
            }
        } catch (JSONException e2) {
            e2.printStackTrace();
        }
        return jSONObject;
    }
}
