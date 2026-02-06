package com.mbridge.msdk.foundation.same.report;

import android.content.Context;
import android.text.TextUtils;
import com.ironsource.dc;
import com.ironsource.ne;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.controller.c;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.entity.e;
import com.mbridge.msdk.foundation.same.report.metrics.d;
import com.mbridge.msdk.foundation.tools.f;
import com.mbridge.msdk.foundation.tools.k0;
import com.mbridge.msdk.foundation.tools.o0;
import com.mbridge.msdk.mbbid.common.BidResponsedEx;
import com.mbridge.msdk.out.Campaign;
import com.mbridge.msdk.setting.g;
import java.net.URLEncoder;
import org.json.JSONObject;

public class h {

    /* renamed from: b  reason: collision with root package name */
    public static final String f5601b = "h";
    private final Context a;

    public h(Context context, int i) {
        this.a = context;
    }

    public void a(String str, e eVar, String str2) {
        JSONObject a2 = e.a(eVar);
        if (a2 != null) {
            d.b().a(a2);
        }
    }

    public void b(String str, String str2, String str3, String str4, String str5, boolean z) {
        try {
            if (!TextUtils.isEmpty(str5)) {
                JSONObject jSONObject = new JSONObject();
                if (z) {
                    jSONObject.put(CampaignEx.JSON_KEY_HB, 1);
                }
                jSONObject.put("key", URLEncoder.encode("2000066", dc.N));
                jSONObject.put("rid", URLEncoder.encode(str, dc.N));
                jSONObject.put("rid_n", URLEncoder.encode(str2, dc.N));
                jSONObject.put(BidResponsedEx.KEY_CID, URLEncoder.encode(str3, dc.N));
                jSONObject.put(MBridgeConstans.PROPERTIES_UNIT_ID, URLEncoder.encode(str4, dc.N));
                jSONObject.put("err_method", str5);
                d.b().a(jSONObject);
            }
        } catch (Exception e) {
            o0.b(f5601b, e.getMessage());
        }
    }

    public h(Context context) {
        this.a = context.getApplicationContext();
    }

    public void a(int i, int i2, String str, String str2, String str3) {
        i.a(this.a, i, i2, str, str2, str3);
    }

    public void a(String str, String str2, String str3, String str4, String str5, boolean z) {
        try {
            JSONObject jSONObject = new JSONObject();
            if (z) {
                jSONObject.put(CampaignEx.JSON_KEY_HB, 1);
            }
            jSONObject.put("key", URLEncoder.encode("2000065", dc.N));
            jSONObject.put("rid", URLEncoder.encode(str, dc.N));
            jSONObject.put("rid_n", URLEncoder.encode(str2, dc.N));
            jSONObject.put(BidResponsedEx.KEY_CID, URLEncoder.encode(str3, dc.N));
            jSONObject.put(MBridgeConstans.PROPERTIES_UNIT_ID, URLEncoder.encode(str4, dc.N));
            jSONObject.put(CampaignEx.JSON_KEY_CLICK_URL, URLEncoder.encode(str5, dc.N));
            d.b().a(jSONObject);
        } catch (Exception e) {
            o0.b(f5601b, e.getMessage());
        }
    }

    public void a(String str, String str2, String str3, String str4, String str5) {
        try {
            int s = k0.s(this.a);
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("key", URLEncoder.encode("2000071", dc.N));
            jSONObject.put("rid", URLEncoder.encode(str, dc.N));
            jSONObject.put("rid_n", URLEncoder.encode(str2, dc.N));
            jSONObject.put(BidResponsedEx.KEY_CID, URLEncoder.encode(str3, dc.N));
            jSONObject.put(MBridgeConstans.PROPERTIES_UNIT_ID, URLEncoder.encode(str4, dc.N));
            jSONObject.put("reason", URLEncoder.encode(str5, dc.N));
            jSONObject.put("network_type", URLEncoder.encode(String.valueOf(s), dc.N));
            jSONObject.put("result", URLEncoder.encode("0", dc.N));
            d.b().a(jSONObject);
        } catch (Exception e) {
            o0.b(f5601b, e.getMessage());
        }
    }

    public void a() {
        try {
            if (j.a()) {
                String b2 = c.m().b();
                g d = com.mbridge.msdk.setting.h.b().d(b2);
                if (d == null) {
                    d = com.mbridge.msdk.setting.h.b().a();
                }
                String d2 = f.d();
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("key", "2000053");
                jSONObject.put("Appid", b2);
                jSONObject.put("uptips2", d.r0());
                jSONObject.put("info_status", com.mbridge.msdk.foundation.controller.authoritycontroller.c.m().g());
                jSONObject.put("iseu", d.F());
                if (!TextUtils.isEmpty(d2)) {
                    jSONObject.put(ne.T0, d2);
                }
                jSONObject.put("GDPR_area", d.E0());
                jSONObject.put("GDPR_consent", com.mbridge.msdk.foundation.controller.authoritycontroller.c.m().e());
                d.b().a(jSONObject);
                j.c();
            }
        } catch (Throwable th) {
            o0.b(f5601b, th.getMessage());
        }
    }

    public void a(int i, String str) {
        d.b().a(j.a((Campaign) null, i, "request"));
    }

    public void a(String str, String str2, String str3) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("click_type", "1");
            jSONObject.put(BidResponsedEx.KEY_CID, str);
            jSONObject.put(MBridgeConstans.PROPERTIES_UNIT_ID, str2);
            jSONObject.put("key", "2000027");
            jSONObject.put("http_url", str3);
            d.b().a(jSONObject);
        } catch (Exception e) {
            o0.b(f5601b, e.getMessage());
        }
    }
}
