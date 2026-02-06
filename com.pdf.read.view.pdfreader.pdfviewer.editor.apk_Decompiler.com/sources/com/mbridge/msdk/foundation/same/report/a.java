package com.mbridge.msdk.foundation.same.report;

import android.content.Context;
import android.text.TextUtils;
import com.mbridge.msdk.foundation.controller.authoritycontroller.b;
import com.mbridge.msdk.foundation.controller.c;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.same.DomainNameUtils;
import com.mbridge.msdk.foundation.same.net.Aa;
import com.mbridge.msdk.foundation.tools.i0;
import com.mbridge.msdk.foundation.tools.o0;
import com.mbridge.msdk.foundation.tools.t0;
import com.mbridge.msdk.setting.g;
import com.mbridge.msdk.setting.h;
import com.vungle.ads.internal.presenter.MRAIDPresenter;
import org.json.JSONException;
import org.json.JSONObject;

public class a {
    public static JSONObject a() {
        JSONObject jSONObject;
        Context d = c.m().d();
        try {
            jSONObject = j.a(d).c();
        } catch (Exception e) {
            o0.b("CommonDeviceInfo", "getCommonProperty error", e);
            jSONObject = null;
        }
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        try {
            if (TextUtils.isEmpty(com.mbridge.msdk.foundation.same.a.V)) {
                com.mbridge.msdk.foundation.same.a.V = com.mbridge.msdk.foundation.buffer.sharedperference.a.b().a(DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B);
            }
            if (!TextUtils.isEmpty(com.mbridge.msdk.foundation.same.a.V)) {
                jSONObject.put(DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, com.mbridge.msdk.foundation.same.a.V);
            }
            if (TextUtils.isEmpty(com.mbridge.msdk.foundation.same.a.g)) {
                com.mbridge.msdk.foundation.same.a.g = com.mbridge.msdk.foundation.buffer.sharedperference.a.b().a(com.mbridge.msdk.foundation.controller.a.q);
            }
            if (!TextUtils.isEmpty(com.mbridge.msdk.foundation.same.a.g)) {
                jSONObject.put(com.mbridge.msdk.foundation.controller.a.q, com.mbridge.msdk.foundation.same.a.g);
            }
            jSONObject.put(MRAIDPresenter.OPEN, com.mbridge.msdk.foundation.same.a.S);
            String a = Aa.a();
            if (a == null) {
                a = "";
            }
            jSONObject.put("channel", a);
            jSONObject.put("band_width", com.mbridge.msdk.foundation.same.net.a.b().a());
            if (!b.i()) {
                jSONObject.put("dev_source", "2");
            }
            if (DomainNameUtils.getInstance().isExcludeCNDomain()) {
                jSONObject.put("re_domain", "1");
            }
            g d2 = h.b().d(c.m().b());
            if (d2 == null) {
                d2 = h.b().a();
            }
            JSONObject a2 = a(d2);
            if (a2 != null) {
                String jSONObject2 = a2.toString();
                if (!TextUtils.isEmpty(jSONObject2)) {
                    String b2 = i0.b(jSONObject2);
                    if (!TextUtils.isEmpty(b2)) {
                        jSONObject.put("dvi", b2);
                    }
                }
            }
            jSONObject.put("app_id", c.m().b());
            jSONObject.put("m_sdk", "msdk");
            jSONObject.put("lqswt", String.valueOf(1));
            jSONObject.put("network_available", String.valueOf(t0.m(d)));
            String str = "UNKNOWN";
            if (d2 != null) {
                str = d2.k();
                jSONObject.put("a_stid", d2.a());
            }
            jSONObject.put("country_code", str);
        } catch (JSONException unused) {
        }
        return jSONObject;
    }

    public static JSONObject a(g gVar) {
        try {
            return j.a(c.m().d(), gVar);
        } catch (Exception unused) {
            return null;
        }
    }
}
