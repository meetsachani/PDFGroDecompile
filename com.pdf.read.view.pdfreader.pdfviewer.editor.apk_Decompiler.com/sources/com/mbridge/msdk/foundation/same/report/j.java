package com.mbridge.msdk.foundation.same.report;

import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import com.facebook.appevents.UserDataStore;
import com.google.firebase.sessions.settings.RemoteSettings;
import com.ironsource.d9;
import com.ironsource.dc;
import com.ironsource.ne;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.entity.DomainCampaignEx;
import com.mbridge.msdk.foundation.same.directory.c;
import com.mbridge.msdk.foundation.same.directory.e;
import com.mbridge.msdk.foundation.same.report.metrics.d;
import com.mbridge.msdk.foundation.tools.f;
import com.mbridge.msdk.foundation.tools.i0;
import com.mbridge.msdk.foundation.tools.k0;
import com.mbridge.msdk.foundation.tools.m0;
import com.mbridge.msdk.foundation.tools.o0;
import com.mbridge.msdk.foundation.tools.w0;
import com.mbridge.msdk.mbbid.common.BidResponsedEx;
import com.mbridge.msdk.out.Campaign;
import com.mbridge.msdk.out.MBConfiguration;
import com.mbridge.msdk.setting.g;
import com.mbridge.msdk.setting.h;
import com.mbridge.msdk.util.b;
import com.vungle.ads.internal.signals.SignalManager;
import java.io.File;
import java.net.URLEncoder;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

public class j extends b {

    /* renamed from: b  reason: collision with root package name */
    public static final String f5602b = "j";

    public class a implements Runnable {
        public void run() {
            String[] list;
            try {
                String b2 = e.b(c.MBRIDGE_CRASH_INFO);
                if (!TextUtils.isEmpty(b2)) {
                    File file = new File(b2);
                    if (file.exists() && file.isDirectory() && (list = file.list()) != null) {
                        for (String str : list) {
                            File file2 = new File(b2 + RemoteSettings.FORWARD_SLASH_STRING + str);
                            if (file2.exists()) {
                                String e = m0.e(file2);
                                if (!TextUtils.isEmpty(e)) {
                                    String[] split = e.split("====");
                                    if (split.length > 0) {
                                        d.b().a(new JSONObject(split[0]));
                                    }
                                }
                                com.mbridge.msdk.foundation.same.d.a(file2);
                            }
                        }
                    }
                }
            } catch (Throwable th) {
                o0.b(j.f5602b, th.getMessage());
            }
        }
    }

    public static boolean a() {
        try {
            if (System.currentTimeMillis() - SignalManager.TWENTY_FOUR_HOURS_MILLIS > ((Long) w0.a(com.mbridge.msdk.foundation.controller.c.m().d(), "privateAuthorityTimesTamp", 0L)).longValue()) {
                return true;
            }
            return false;
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    public static void b(Context context, CampaignEx campaignEx, String str, String str2) {
        if (context != null && campaignEx != null) {
            try {
                if (!TextUtils.isEmpty(str)) {
                    JSONObject jSONObject = new JSONObject(str2);
                    jSONObject.put("key", "2000054");
                    jSONObject.put("network_type", k0.s(context));
                    jSONObject.put(MBridgeConstans.PROPERTIES_UNIT_ID, str);
                    jSONObject.put(BidResponsedEx.KEY_CID, campaignEx.getId());
                    jSONObject.put("reason", "");
                    jSONObject.put("result", 2);
                    if (campaignEx.getAdType() == 287) {
                        jSONObject.put("creative", campaignEx.getendcard_url());
                        jSONObject.put("ad_type", 3);
                    } else if (campaignEx.getAdType() == 94) {
                        jSONObject.put("creative", campaignEx.getendcard_url());
                        jSONObject.put("ad_type", 1);
                    } else if (campaignEx.getAdType() == 296) {
                        jSONObject.put("ad_type", 5);
                        jSONObject.put("creative", campaignEx.getCreativeId());
                    } else if (campaignEx.getAdType() == 297) {
                        jSONObject.put("ad_type", 6);
                        jSONObject.put("creative", campaignEx.getCreativeId());
                    } else if (campaignEx.getAdType() == 298) {
                        jSONObject.put("ad_type", 7);
                        jSONObject.put("creative", campaignEx.getCreativeId());
                    } else {
                        jSONObject.put("creative", campaignEx.getendcard_url());
                        jSONObject.put("ad_type", 1);
                    }
                    jSONObject.put("devid", f.d());
                    if (campaignEx.isBidCampaign()) {
                        jSONObject.put(CampaignEx.JSON_KEY_HB, "1");
                    }
                    jSONObject.put("rid", campaignEx.getRequestId());
                    jSONObject.put("rid_n", campaignEx.getRequestIdNotice());
                    jSONObject.put(CampaignEx.JSON_KEY_NEW_INTERSTITIAL_AD_SPACE_T, campaignEx.getAdSpaceT());
                    d.b().a(jSONObject);
                }
            } catch (Throwable th) {
                o0.b(f5602b, th.getMessage());
            }
        }
    }

    public static void c() {
        try {
            w0.b(com.mbridge.msdk.foundation.controller.c.m().d(), "privateAuthorityTimesTamp", Long.valueOf(System.currentTimeMillis()));
        } catch (Throwable th) {
            o0.b(f5602b, th.getMessage());
        }
    }

    public static JSONObject a(Campaign campaign, int i, String str) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("category", "adtrack");
            jSONObject.put("action", str);
            jSONObject.put("label", i);
            if (campaign != null) {
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("id", campaign.getId());
                jSONObject2.put("title", campaign.getAppName());
                jSONObject.put("value", jSONObject2);
            } else {
                jSONObject.put("value", "");
            }
        } catch (Exception e) {
            o0.b(f5602b, e.getMessage());
        }
        return jSONObject;
    }

    public static com.mbridge.msdk.foundation.same.net.wrapper.e a(Context context) {
        String str = "1";
        com.mbridge.msdk.foundation.same.net.wrapper.e eVar = new com.mbridge.msdk.foundation.same.net.wrapper.e();
        try {
            eVar.a(ne.G, str);
            eVar.a("package_name", URLEncoder.encode(k0.t(context)));
            if (com.mbridge.msdk.foundation.controller.authoritycontroller.c.m().c(MBridgeConstans.AUTHORITY_GENERAL_DATA)) {
                eVar.a("os_version", Build.VERSION.RELEASE);
                eVar.a("brand", URLEncoder.encode(k0.s()));
                eVar.a("model", URLEncoder.encode(k0.n()));
                if (b.a()) {
                    eVar.a(ne.T0, "");
                } else {
                    eVar.a(ne.T0, f.d());
                }
                eVar.a("mnc", k0.r(context));
                eVar.a("mcc", k0.q(context));
                int s = k0.s(context);
                eVar.a("network_type", s + "");
                eVar.a("network_str", k0.a(context, s));
                eVar.a("language", URLEncoder.encode(k0.p(context)));
                eVar.a("timezone", URLEncoder.encode(k0.w()));
                eVar.a(ne.c0, URLEncoder.encode(k0.i()));
                eVar.a("adid_limit", f.a() + "");
                if (!com.mbridge.msdk.foundation.controller.authoritycontroller.b.j()) {
                    str = "0";
                }
                eVar.a("adid_limit_dev", str);
            }
            eVar.a("sdk_version", MBConfiguration.SDK_VERSION);
            eVar.a("app_version_name", URLEncoder.encode(k0.B(context)));
            eVar.a(d9.h.n, URLEncoder.encode(k0.F(context) + ""));
            eVar.a("screen_size", k0.n(context) + "x" + k0.m(context));
            if (b.a()) {
                com.mbridge.msdk.foundation.same.net.wrapper.f.f(eVar);
            }
            k.a(eVar, context);
            g d = h.b().d(com.mbridge.msdk.foundation.controller.c.m().b());
            if (d == null) {
                d = h.b().a();
            }
            if (d != null) {
                JSONObject a2 = a(context, d);
                if (!TextUtils.isEmpty(a2.toString())) {
                    String b2 = i0.b(a2.toString());
                    if (!TextUtils.isEmpty(b2)) {
                        eVar.a("dvi", b2);
                    }
                }
            }
        } catch (Exception e) {
            if (MBridgeConstans.DEBUG) {
                e.printStackTrace();
            }
        }
        return eVar;
    }

    public static void b() {
        try {
            com.mbridge.msdk.foundation.same.threadpool.a.e().execute(new a());
        } catch (Throwable th) {
            o0.b(f5602b, th.getMessage());
        }
    }

    public static void b(String str) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("key", "2000090");
            jSONObject.put("reason", TextUtils.isEmpty(str) ? "" : str);
            jSONObject.put("result", str);
            d.b().a(jSONObject);
        } catch (Exception e) {
            o0.b(f5602b, e.getMessage());
        }
    }

    public static JSONObject a(Context context, g gVar) throws Exception {
        return k.a(context, gVar);
    }

    public static JSONObject a(String str, Map<String, Object> map) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("key", str);
            if (map != null && !map.isEmpty()) {
                for (Map.Entry next : map.entrySet()) {
                    jSONObject.put((String) next.getKey(), next.getValue());
                }
            }
            return jSONObject;
        } catch (Throwable th) {
            o0.b(f5602b, th.getMessage());
            return null;
        }
    }

    public static void a(Context context, String str, String str2, int i, String str3) {
        if (context != null) {
            try {
                if (!TextUtils.isEmpty(str2)) {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("key", "2000076");
                    jSONObject.put("network_type", k0.s(context));
                    jSONObject.put(MBridgeConstans.PROPERTIES_UNIT_ID, str2);
                    jSONObject.put("reason", str3);
                    jSONObject.put("result", i);
                    jSONObject.put("url", str);
                    d.b().a(jSONObject);
                }
            } catch (Throwable th) {
                o0.b(f5602b, th.getMessage());
            }
        }
    }

    public static void a(Context context, CampaignEx campaignEx, String str, String str2, int i, String str3, int i2) {
        if (context != null && campaignEx != null) {
            try {
                if (!TextUtils.isEmpty(str2)) {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("key", "2000073");
                    jSONObject.put("network_type", k0.s(context));
                    jSONObject.put(MBridgeConstans.PROPERTIES_UNIT_ID, str2);
                    jSONObject.put(BidResponsedEx.KEY_CID, campaignEx.getId());
                    jSONObject.put("reason", str3);
                    jSONObject.put("result", i);
                    jSONObject.put("rid", campaignEx.getRequestId());
                    jSONObject.put("rid_n", campaignEx.getRequestIdNotice());
                    if (i2 != -1) {
                        jSONObject.put("d_t", i2);
                    }
                    jSONObject.put("url", str);
                    d.b().a(jSONObject);
                }
            } catch (Throwable th) {
                o0.b(f5602b, th.getMessage());
            }
        }
    }

    public static void a(Context context, CampaignEx campaignEx, String str, String str2, int i, int i2, int i3) {
        if (context != null && campaignEx != null) {
            try {
                if (!TextUtils.isEmpty(str2)) {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("key", "2000075");
                    jSONObject.put("network_type", k0.s(context));
                    jSONObject.put(MBridgeConstans.PROPERTIES_UNIT_ID, str2);
                    jSONObject.put(BidResponsedEx.KEY_CID, campaignEx.getId());
                    jSONObject.put("type", i);
                    jSONObject.put("adtp", campaignEx.getAdType());
                    jSONObject.put("rid", campaignEx.getRequestId());
                    jSONObject.put("rid_n", campaignEx.getRequestIdNotice());
                    jSONObject.put("status", i2);
                    if (i3 != -1) {
                        jSONObject.put("d_t", i3);
                    }
                    jSONObject.put("url", str);
                    d.b().a(jSONObject);
                }
            } catch (Throwable th) {
                o0.b(f5602b, th.getMessage());
            }
        }
    }

    public static void a(Context context, CampaignEx campaignEx, String str, String str2, int i, int i2) {
        if (context != null && campaignEx != null) {
            try {
                if (!TextUtils.isEmpty(str2)) {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("key", "2000074");
                    jSONObject.put("network_type", k0.s(context));
                    jSONObject.put(MBridgeConstans.PROPERTIES_UNIT_ID, str2);
                    jSONObject.put(BidResponsedEx.KEY_CID, campaignEx.getId());
                    jSONObject.put("type", i);
                    jSONObject.put("adtp", campaignEx.getAdType());
                    jSONObject.put("rid", campaignEx.getRequestId());
                    jSONObject.put("rid_n", campaignEx.getRequestIdNotice());
                    if (i2 != -1) {
                        jSONObject.put("d_t", i2);
                    }
                    jSONObject.put("url", str);
                    d.b().a(jSONObject);
                }
            } catch (Throwable th) {
                o0.b(f5602b, th.getMessage());
            }
        }
    }

    public static void a(Context context, String str, String str2, boolean z, CampaignEx campaignEx) {
        if (context != null) {
            try {
                if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("key", "2000047");
                    if (!TextUtils.isEmpty(str2)) {
                        String str3 = com.mbridge.msdk.foundation.controller.a.r.get(str2);
                        if (str3 == null) {
                            str3 = "";
                        }
                        jSONObject.put("u_stid", str3);
                    }
                    if (campaignEx != null) {
                        jSONObject.put(BidResponsedEx.KEY_CID, campaignEx.getId());
                        jSONObject.put("adtp", campaignEx.getAdType());
                        jSONObject.put("rid", campaignEx.getRequestId());
                        jSONObject.put("rid_n", campaignEx.getRequestIdNotice());
                    }
                    jSONObject.put(UserDataStore.STATE, System.currentTimeMillis());
                    jSONObject.put("network_type", k0.s(context));
                    jSONObject.put(MBridgeConstans.PROPERTIES_UNIT_ID, str2);
                    jSONObject.put(CampaignEx.JSON_KEY_HB, z ? 1 : 0);
                    jSONObject.put("reason", str);
                    d.b().a(jSONObject);
                }
            } catch (Throwable th) {
                o0.b(f5602b, th.getMessage());
            }
        }
    }

    public static void a(Context context, List<CampaignEx> list, String str, boolean z) {
        if (context != null && list != null) {
            try {
                if (!list.isEmpty() && !TextUtils.isEmpty(str)) {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("key", "2000048");
                    jSONObject.put(UserDataStore.STATE, System.currentTimeMillis());
                    jSONObject.put("network_type", k0.s(context));
                    jSONObject.put(MBridgeConstans.PROPERTIES_UNIT_ID, str);
                    jSONObject.put(CampaignEx.JSON_KEY_HB, z ? 1 : 0);
                    CampaignEx campaignEx = list.get(0);
                    if (campaignEx != null) {
                        jSONObject.put(BidResponsedEx.KEY_CID, campaignEx.getId());
                        jSONObject.put("rid", campaignEx.getRequestId());
                        jSONObject.put("rid_n", campaignEx.getRequestIdNotice());
                    }
                    StringBuilder sb = new StringBuilder();
                    for (int i = 0; i < list.size(); i++) {
                        CampaignEx campaignEx2 = list.get(i);
                        if (i < list.size() - 1) {
                            sb.append(campaignEx2.getRtinsType());
                            sb.append(",");
                        } else {
                            sb.append(campaignEx2.getRtinsType());
                        }
                    }
                    jSONObject.put(CampaignEx.JSON_KEY_RETARGET_TYPE, sb.toString());
                    d.b().a(jSONObject);
                }
            } catch (Throwable th) {
                o0.b(f5602b, th.getMessage());
            }
        }
    }

    public static void a(Context context, String str, String str2, boolean z, String str3, String str4, String str5, String str6) {
        if (context != null) {
            try {
                if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("key", "2000104");
                    if (!TextUtils.isEmpty(str2)) {
                        String str7 = com.mbridge.msdk.foundation.controller.a.r.get(str2);
                        if (str7 == null) {
                            str7 = "";
                        }
                        jSONObject.put("u_stid", str7);
                    }
                    jSONObject.put("network_type", k0.s(context));
                    jSONObject.put("rid", str3);
                    jSONObject.put("rid_n", str4);
                    jSONObject.put(BidResponsedEx.KEY_CID, str5);
                    jSONObject.put("template_id", str6);
                    jSONObject.put(MBridgeConstans.PROPERTIES_UNIT_ID, str2);
                    jSONObject.put(CampaignEx.JSON_KEY_HB, z ? 1 : 0);
                    jSONObject.put("reason", str);
                    d.b().a(jSONObject);
                }
            } catch (Throwable th) {
                o0.b(f5602b, th.getMessage());
            }
        }
    }

    public static void a(Context context, CampaignEx campaignEx, String str, String str2) {
        if (context != null) {
            try {
                if ((!TextUtils.isEmpty(str)) && (!TextUtils.isEmpty(str2))) {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("key", "2000054");
                    jSONObject.put("network_type", k0.s(context));
                    jSONObject.put(MBridgeConstans.PROPERTIES_UNIT_ID, str);
                    jSONObject.put("reason", str2);
                    jSONObject.put("result", 1);
                    jSONObject.put("devid", f.d());
                    if (campaignEx != null) {
                        jSONObject.put(BidResponsedEx.KEY_CID, campaignEx.getId());
                        if (campaignEx.getAdType() == 287) {
                            jSONObject.put("creative", campaignEx.getendcard_url());
                            jSONObject.put("ad_type", 3);
                        } else if (campaignEx.getAdType() == 94) {
                            jSONObject.put("creative", campaignEx.getendcard_url());
                            jSONObject.put("ad_type", 1);
                        } else if (campaignEx.getAdType() == 296) {
                            jSONObject.put("ad_type", 5);
                            jSONObject.put("creative", campaignEx.getCreativeId());
                        } else if (campaignEx.getAdType() == 297) {
                            jSONObject.put("ad_type", 6);
                            jSONObject.put(CampaignEx.JSON_KEY_AD_HTML, campaignEx.getCreativeId());
                            jSONObject.put(CampaignEx.JSON_KEY_AD_ZIP, campaignEx.getAdZip());
                        } else if (campaignEx.getAdType() == 298) {
                            jSONObject.put("ad_type", 7);
                            jSONObject.put(CampaignEx.JSON_KEY_AD_HTML, campaignEx.getCreativeId());
                            jSONObject.put(CampaignEx.JSON_KEY_AD_ZIP, campaignEx.getAdZip());
                        } else {
                            jSONObject.put("creative", campaignEx.getendcard_url());
                            jSONObject.put("ad_type", 1);
                        }
                        jSONObject.put("devid", f.d());
                        if (campaignEx.isBidCampaign()) {
                            jSONObject.put(CampaignEx.JSON_KEY_HB, "1");
                        }
                        jSONObject.put("rid", campaignEx.getRequestId());
                        jSONObject.put("rid_n", campaignEx.getRequestIdNotice());
                        jSONObject.put(CampaignEx.JSON_KEY_NEW_INTERSTITIAL_AD_SPACE_T, campaignEx.getAdSpaceT());
                    }
                    d.b().a(jSONObject);
                }
            } catch (Throwable th) {
                o0.b(f5602b, th.getMessage());
            }
        }
    }

    public static void a(CampaignEx campaignEx, String str, int i, int i2, String str2, int i3, int i4, int i5, String str3) {
        com.mbridge.msdk.foundation.same.report.metrics.c cVar;
        try {
            com.mbridge.msdk.foundation.same.report.metrics.e eVar = new com.mbridge.msdk.foundation.same.report.metrics.e();
            eVar.a("key", URLEncoder.encode("2000094", dc.N));
            if (campaignEx != null) {
                eVar.a("rid", URLEncoder.encode(campaignEx.getRequestId(), dc.N));
                eVar.a("rid_n", URLEncoder.encode(campaignEx.getRequestIdNotice(), dc.N));
                eVar.a(BidResponsedEx.KEY_CID, URLEncoder.encode(campaignEx.getId(), dc.N));
                cVar = d.b().a(campaignEx.getCurrentLocalRid());
            } else {
                cVar = null;
            }
            eVar.a(MBridgeConstans.PROPERTIES_UNIT_ID, URLEncoder.encode(str, dc.N));
            if (i == 0) {
                if (TextUtils.isEmpty(str3)) {
                    str3 = "0";
                }
                eVar.a("video_prg", str3 + "");
            } else {
                eVar.a("video_prg", i + "");
            }
            eVar.a("phase", i2 + "");
            eVar.a("feedback_content", URLEncoder.encode(str2, dc.N));
            eVar.a("feedback_close", i3 + "");
            eVar.a("type", i5 + "");
            eVar.a("ad_type", i4 + "");
            eVar.a("network_type", URLEncoder.encode(String.valueOf(k0.s(com.mbridge.msdk.foundation.controller.c.m().d())), dc.N));
            if (cVar == null) {
                cVar = new com.mbridge.msdk.foundation.same.report.metrics.c();
            }
            cVar.m(str);
            cVar.a(i4);
            cVar.a("2000094", eVar);
            d.b().a("2000094", cVar);
        } catch (Exception e) {
            o0.b(f5602b, e.getMessage());
        }
    }

    public static void a(String str) {
        try {
            if (com.mbridge.msdk.foundation.controller.c.m().d() != null) {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("key", "2000088");
                jSONObject.put("state", str);
                g d = h.b().d(com.mbridge.msdk.foundation.controller.c.m().b());
                if (d == null || b.a(d, jSONObject.toString())) {
                    d.b().a(jSONObject);
                }
            }
        } catch (Throwable th) {
            o0.b(f5602b, th.getMessage());
        }
    }

    public static void a(Context context, CampaignEx campaignEx, int i, String str, String str2) {
        String str3;
        if (context != null && campaignEx != null) {
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("key", "2000114");
                jSONObject.put("network_type", k0.s(context));
                jSONObject.put(DomainCampaignEx.KEY_GH_ID, TextUtils.isEmpty(campaignEx.getGhId()) ? "" : campaignEx.getGhId());
                if (TextUtils.isEmpty(campaignEx.getGhPath())) {
                    str3 = "";
                } else {
                    str3 = campaignEx.getGhPath();
                }
                jSONObject.put(DomainCampaignEx.KEY_GH_PATH, str3);
                jSONObject.put(MBridgeConstans.PROPERTIES_UNIT_ID, str2);
                jSONObject.put("rid", campaignEx.getRequestId());
                jSONObject.put("rid_n", campaignEx.getRequestIdNotice());
                jSONObject.put("result", i);
                if (TextUtils.isEmpty(str)) {
                    str = "";
                }
                jSONObject.put("reason", str);
                jSONObject.put(BidResponsedEx.KEY_CID, campaignEx.getId());
                d.b().a(jSONObject);
            } catch (Throwable th) {
                o0.b(f5602b, th.getMessage());
            }
        }
    }

    public static void a(int i, String str, String str2) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("key", "2000080");
            jSONObject.put("ad_type", i);
            jSONObject.put("url", str);
            jSONObject.put("reason", str2);
            d.b().a(jSONObject);
        } catch (Exception e) {
            o0.b(f5602b, e.getMessage());
        }
    }

    public static void a(CampaignEx campaignEx, String str, int i, int i2, String str2) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("key", "2000121");
            jSONObject.put("rid", campaignEx.getRequestId());
            jSONObject.put("rid_n", campaignEx.getRequestIdNotice());
            jSONObject.put(BidResponsedEx.KEY_CID, campaignEx.getId());
            jSONObject.put(MBridgeConstans.PROPERTIES_UNIT_ID, str);
            jSONObject.put("type", i);
            jSONObject.put("result", i2);
            jSONObject.put("reason", str2);
            d.b().a(jSONObject);
        } catch (Exception e) {
            o0.b(f5602b, e.getMessage());
        }
    }

    public static void a(String str, int i, int i2, String str2, int i3, String str3) {
        try {
            com.mbridge.msdk.foundation.same.report.metrics.e eVar = new com.mbridge.msdk.foundation.same.report.metrics.e();
            eVar.a("key", URLEncoder.encode("m_water_mark_result", dc.N));
            eVar.a("water_mark_result", i2 + "");
            eVar.a("water_mark_error_msg", URLEncoder.encode(str2, dc.N));
            eVar.a("render_result", i3 + "");
            eVar.a("water_mark_str", URLEncoder.encode(str3, dc.N));
            com.mbridge.msdk.foundation.same.report.metrics.c cVar = new com.mbridge.msdk.foundation.same.report.metrics.c();
            cVar.a(i);
            cVar.m(str);
            cVar.a("m_water_mark_result", eVar);
            d.b().a("m_water_mark_result", cVar);
        } catch (Throwable th) {
            o0.b(f5602b, th.getMessage());
        }
    }

    public static void a(boolean z, long j, String str) {
        String str2;
        try {
            com.mbridge.msdk.foundation.same.report.metrics.e eVar = new com.mbridge.msdk.foundation.same.report.metrics.e();
            String str3 = "2";
            eVar.a("status", z ? "1" : str3);
            if (com.mbridge.msdk.foundation.controller.c.m().e().b()) {
                str2 = "1";
            } else {
                str2 = str3;
            }
            eVar.a("is_allow_crash", str2);
            if (com.mbridge.msdk.foundation.controller.c.m().e().a()) {
                str3 = "1";
            }
            eVar.a("is_allow_anr", str3);
            eVar.a("executionTime", String.valueOf(j));
            if (!TextUtils.isEmpty(str)) {
                eVar.a("reason", str);
            }
            com.mbridge.msdk.foundation.same.report.metrics.c cVar = new com.mbridge.msdk.foundation.same.report.metrics.c();
            cVar.a("m_init_sdk", eVar);
            d.b().a("m_init_sdk", cVar);
        } catch (Throwable th) {
            o0.b(f5602b, th.getMessage());
        }
    }
}
