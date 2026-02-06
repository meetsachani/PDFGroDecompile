package com.mbridge.msdk.mbbanner.common.report;

import android.content.Context;
import android.text.TextUtils;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.controller.c;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.same.report.h;
import com.mbridge.msdk.foundation.same.report.metrics.d;
import com.mbridge.msdk.foundation.same.report.metrics.e;
import com.mbridge.msdk.foundation.tools.SameMD5;
import com.mbridge.msdk.foundation.tools.k0;
import com.mbridge.msdk.foundation.tools.o0;
import com.mbridge.msdk.foundation.tools.t0;
import com.mbridge.msdk.mbbid.common.BidResponsedEx;
import com.mbridge.msdk.setting.l;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

public class a {
    public static void a(CampaignEx campaignEx, String str, String str2) {
        if (campaignEx != null) {
            try {
                if (!TextUtils.isEmpty(str2)) {
                    new h(c.m().d()).a(campaignEx.getRequestId(), campaignEx.getRequestIdNotice(), campaignEx.getId(), str, str2, campaignEx.isBidCampaign());
                }
            } catch (Exception e) {
                o0.b("BannerReport", e.getMessage());
            }
        }
    }

    public static String b(String str) {
        String md5 = SameMD5.getMD5(t0.d());
        try {
            if (TextUtils.isEmpty(str)) {
                return md5;
            }
            String[] split = str.split("_");
            if (split.length >= 3) {
                String str2 = split[2];
                return !TextUtils.isEmpty(str2) ? str2 : md5;
            }
            return "";
        } catch (Exception e) {
            o0.b("BannerReport", e.getMessage());
        }
    }

    public static void a(CampaignEx campaignEx, String str) {
        if (campaignEx != null) {
            try {
                String b2 = com.mbridge.msdk.mbsignalcommon.mraid.c.b(campaignEx.getId());
                if (!TextUtils.isEmpty(b2)) {
                    new h(c.m().d()).b(campaignEx.getRequestId(), campaignEx.getRequestIdNotice(), campaignEx.getId(), str, b2, campaignEx.isBidCampaign());
                    com.mbridge.msdk.mbsignalcommon.mraid.c.a(campaignEx.getId());
                }
            } catch (Throwable th) {
                o0.b("BannerReport", th.getMessage());
            }
        }
    }

    public static void a(String str, CampaignEx campaignEx, String str2) {
        try {
            JSONObject jSONObject = new JSONObject();
            if (campaignEx.isBidCampaign()) {
                jSONObject.put(CampaignEx.JSON_KEY_HB, 1);
            }
            jSONObject.put("key", "2000070");
            jSONObject.put("rid_n", campaignEx.getRequestIdNotice());
            jSONObject.put("rid", campaignEx.getRequestId());
            jSONObject.put(BidResponsedEx.KEY_CID, campaignEx.getId());
            jSONObject.put(MBridgeConstans.PROPERTIES_UNIT_ID, str);
            jSONObject.put(CampaignEx.JSON_KEY_CLICK_URL, str2);
            jSONObject.put("network_type", String.valueOf(k0.s(c.m().d())));
            d.b().a(jSONObject);
        } catch (Exception e) {
            o0.b("BannerReport", e.getMessage());
        }
    }

    public static void a(String str, CampaignEx campaignEx) {
        if (campaignEx != null) {
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("key", "2000067");
                jSONObject.put("rid", campaignEx.getRequestId());
                jSONObject.put("rid_n", campaignEx.getRequestIdNotice());
                jSONObject.put(BidResponsedEx.KEY_CID, campaignEx.getId());
                jSONObject.put(MBridgeConstans.PROPERTIES_UNIT_ID, str);
                jSONObject.put(CampaignEx.JSON_KEY_HB, campaignEx.isBidCampaign() ? 1 : 0);
                HashMap<String, String> hashMap = com.mbridge.msdk.foundation.controller.a.r;
                if (hashMap != null) {
                    String str2 = hashMap.get(str);
                    if (!TextUtils.isEmpty(str2)) {
                        jSONObject.put("u_stid", str2);
                    }
                }
                d.b().a(jSONObject);
            } catch (Throwable th) {
                o0.b("BannerReport", th.getMessage());
            }
        }
    }

    public static void a(Context context, CampaignEx campaignEx) {
        if (campaignEx != null && campaignEx.getNativeVideoTracking() != null && campaignEx.getNativeVideoTracking().d() != null) {
            com.mbridge.msdk.click.a.a(context, campaignEx, campaignEx.getCampaignUnitId(), campaignEx.getNativeVideoTracking().d(), false, false);
        }
    }

    public static void a(String str, com.mbridge.msdk.foundation.same.report.metrics.c cVar, CampaignEx campaignEx, Context context, com.mbridge.msdk.foundation.same.report.metrics.callback.a aVar) {
        try {
            d.b().a(str, cVar, campaignEx, context, aVar);
        } catch (Exception e) {
            o0.b("BannerReport", e.getMessage());
        }
    }

    public static com.mbridge.msdk.foundation.same.report.metrics.c a(String str, String str2) {
        com.mbridge.msdk.foundation.same.report.metrics.c cVar = new com.mbridge.msdk.foundation.same.report.metrics.c();
        try {
            LinkedHashMap<String, com.mbridge.msdk.foundation.same.report.metrics.c> c = d.b().c();
            if (c != null && !c.isEmpty()) {
                Iterator<Map.Entry<String, com.mbridge.msdk.foundation.same.report.metrics.c>> it2 = c.entrySet().iterator();
                while (it2.hasNext()) {
                    Map.Entry next = it2.next();
                    if (next != null && ((com.mbridge.msdk.foundation.same.report.metrics.c) next.getValue()).z()) {
                        it2.remove();
                    }
                }
            }
            cVar = d.b().a(str2);
            if (cVar == null) {
                com.mbridge.msdk.foundation.same.report.metrics.c cVar2 = new com.mbridge.msdk.foundation.same.report.metrics.c();
                try {
                    d.b().c().put(str2, cVar2);
                    cVar2.d(true);
                    cVar = cVar2;
                } catch (Exception e) {
                    e = e;
                    cVar = cVar2;
                    o0.b("BannerReport", e.getMessage());
                    return cVar;
                }
            }
            cVar.a(296);
            cVar.h(str2);
            cVar.m(str);
        } catch (Exception e2) {
            e = e2;
        }
        return cVar;
    }

    public static void a(String str, com.mbridge.msdk.foundation.same.report.metrics.c cVar, e eVar) {
        try {
            a(cVar, eVar);
            if (eVar != null) {
                cVar.a(str, eVar);
            }
            d.b().b(str, cVar, (com.mbridge.msdk.foundation.same.report.metrics.callback.a) null);
        } catch (Exception e) {
            o0.b("BannerReport", e.getMessage());
        }
    }

    private static void a(com.mbridge.msdk.foundation.same.report.metrics.c cVar, e eVar) {
        List<CampaignEx> j;
        try {
            String w = cVar.w();
            if (TextUtils.isEmpty(w) && (j = cVar.j()) != null && !j.isEmpty() && j.get(0) != null) {
                w = j.get(0).getCampaignUnitId();
                cVar.a(j.get(0).getAdType());
                cVar.m(w);
            }
            l d = com.mbridge.msdk.setting.h.b().d(c.m().b(), w);
            if (d != null) {
                if (eVar == null) {
                    eVar = new e();
                }
                eVar.a("us_rid", d.I());
                HashMap<String, String> hashMap = com.mbridge.msdk.foundation.controller.a.r;
                if (hashMap != null) {
                    String str = hashMap.get(w);
                    if (!TextUtils.isEmpty(str)) {
                        eVar.a("u_stid", str);
                        return;
                    }
                    return;
                }
                eVar.a("u_stid", d.a());
            }
        } catch (Exception e) {
            o0.b("BannerReport", e.getMessage());
        }
    }

    public static void a(String str) {
        LinkedHashMap<String, com.mbridge.msdk.foundation.same.report.metrics.c> c;
        try {
            if (!TextUtils.isEmpty(str) && (c = d.b().c()) != null && !c.isEmpty()) {
                Iterator<Map.Entry<String, com.mbridge.msdk.foundation.same.report.metrics.c>> it2 = c.entrySet().iterator();
                while (it2.hasNext()) {
                    Map.Entry next = it2.next();
                    if (next != null) {
                        com.mbridge.msdk.foundation.same.report.metrics.c cVar = (com.mbridge.msdk.foundation.same.report.metrics.c) next.getValue();
                        if (cVar.z()) {
                            it2.remove();
                        }
                        if (cVar.w().equals(str)) {
                            it2.remove();
                        }
                    }
                }
            }
        } catch (Throwable th) {
            o0.b("BannerReport", th.getMessage());
        }
    }
}
