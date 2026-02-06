package com.mbridge.msdk.foundation.same.report;

import android.text.TextUtils;
import androidx.core.app.NotificationCompat;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import com.ironsource.ne;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.controller.authoritycontroller.c;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.entity.m;
import com.mbridge.msdk.foundation.same.report.metrics.d;
import com.mbridge.msdk.foundation.tools.o0;
import com.mbridge.msdk.foundation.tools.t0;
import com.mbridge.msdk.mbbid.common.BidResponsedEx;
import java.util.List;
import org.json.JSONObject;

public class o {
    public static void a(List<m> list) {
        if (list != null && !list.isEmpty()) {
            for (m next : list) {
                try {
                    JSONObject jSONObject = new JSONObject();
                    if (next.w() != null) {
                        jSONObject.put("resource_type", next.w());
                    }
                    if (next.e() != null) {
                        jSONObject.put("creative", next.e());
                    }
                    jSONObject.put("key", next.n());
                    jSONObject.put("result", next.x());
                    jSONObject.put(IronSourceConstants.EVENTS_DURATION, next.g());
                    jSONObject.put(CampaignEx.JSON_KEY_VIDEO_SIZE, next.D());
                    jSONObject.put(CampaignEx.JSON_KEY_VIDEO_LENGTHL, next.C());
                    jSONObject.put("reason", next.t());
                    jSONObject.put(BidResponsedEx.KEY_CID, next.d());
                    jSONObject.put(CampaignEx.JSON_KEY_VIDEO_URL, next.E());
                    jSONObject.put("rid", next.u());
                    jSONObject.put("rid_n", next.v());
                    jSONObject.put(MBridgeConstans.PROPERTIES_UNIT_ID, next.B());
                    jSONObject.put("offer_url", next.s());
                    if (c.m().c(MBridgeConstans.AUTHORITY_GENERAL_DATA)) {
                        jSONObject.put("network_type", next.q());
                        jSONObject.put("network_str", next.r());
                    }
                    d.b().a(jSONObject);
                } catch (Throwable th) {
                    o0.b("VideoDataReport", th.getMessage());
                }
            }
        }
    }

    public static void b(List<m> list) {
        if (list != null && !list.isEmpty()) {
            for (m next : list) {
                try {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("key", next.n());
                    jSONObject.put("result", next.x());
                    jSONObject.put(IronSourceConstants.EVENTS_DURATION, next.g());
                    jSONObject.put(CampaignEx.ENDCARD_URL, next.i());
                    jSONObject.put(BidResponsedEx.KEY_CID, next.d());
                    jSONObject.put(MBridgeConstans.PROPERTIES_UNIT_ID, next.B());
                    jSONObject.put("reason", next.t());
                    jSONObject.put("ad_type", next.a());
                    jSONObject.put("rid", next.u());
                    jSONObject.put("rid_n", next.v());
                    jSONObject.put("type", next.h());
                    jSONObject.put(CampaignEx.JSON_KEY_NEW_INTERSTITIAL_AD_SPACE_T, next.b());
                    d.b().a(jSONObject);
                } catch (Throwable th) {
                    o0.b("VideoDataReport", th.getMessage());
                }
            }
        }
    }

    public static void c(List<m> list) {
        if (list != null) {
            try {
                if (!list.isEmpty()) {
                    for (m a : list) {
                        a(a);
                    }
                }
            } catch (Throwable th) {
                o0.b("VideoDataReport", th.getMessage());
            }
        }
    }

    public static void d(List<m> list) {
        if (list != null) {
            try {
                if (!list.isEmpty()) {
                    for (m next : list) {
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("key", next.n());
                        jSONObject.put(BidResponsedEx.KEY_CID, next.d());
                        jSONObject.put(CampaignEx.JSON_KEY_IMAGE_URL, next.l());
                        jSONObject.put("reason", next.t());
                        jSONObject.put("rid", next.u());
                        jSONObject.put("rid_n", next.v());
                        jSONObject.put(MBridgeConstans.PROPERTIES_UNIT_ID, next.B());
                        if (c.m().c(MBridgeConstans.AUTHORITY_GENERAL_DATA)) {
                            jSONObject.put("network_type", next.q());
                        }
                        d.b().a(jSONObject);
                    }
                }
            } catch (Throwable th) {
                o0.b("VideoDataReport", th.getMessage());
            }
        }
    }

    public static void e(List<m> list) {
        if (list != null) {
            try {
                if (!list.isEmpty()) {
                    for (m next : list) {
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("key", next.n());
                        jSONObject.put("reason", next.t());
                        jSONObject.put(BidResponsedEx.KEY_CID, next.d());
                        jSONObject.put(CampaignEx.JSON_KEY_VIDEO_URL, next.E());
                        jSONObject.put("rid", next.u());
                        jSONObject.put("rid_n", next.v());
                        jSONObject.put(MBridgeConstans.PROPERTIES_UNIT_ID, next.B());
                        jSONObject.put("offer_url", next.s());
                        if (c.m().c(MBridgeConstans.AUTHORITY_GENERAL_DATA)) {
                            jSONObject.put("network_type", next.q());
                            jSONObject.put("network_str", next.r());
                        }
                        d.b().a(jSONObject);
                    }
                }
            } catch (Throwable th) {
                o0.b("VideoDataReport", th.getMessage());
            }
        }
    }

    public static void f(m mVar) {
        if (mVar != null) {
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("key", mVar.n());
                jSONObject.put("result", mVar.x());
                jSONObject.put(IronSourceConstants.EVENTS_DURATION, mVar.g());
                jSONObject.put(BidResponsedEx.KEY_CID, mVar.d());
                jSONObject.put(MBridgeConstans.PROPERTIES_UNIT_ID, mVar.B());
                jSONObject.put("reason", mVar.t());
                jSONObject.put("ad_type", mVar.a());
                jSONObject.put("rid", mVar.u());
                jSONObject.put("rid_n", mVar.v());
                jSONObject.put("network_type", mVar.q());
                jSONObject.put("mraid_type", mVar.p());
                jSONObject.put("devid", mVar.f());
                jSONObject.put("type", mVar.h());
                if (mVar.w() != null) {
                    jSONObject.put("resource_type", mVar.w());
                }
                if (!TextUtils.isEmpty(mVar.i())) {
                    jSONObject.put(CampaignEx.ENDCARD_URL, mVar.i());
                }
                d.b().a(jSONObject);
            } catch (Throwable th) {
                o0.b("VideoDataReport", th.getMessage());
            }
        }
    }

    public static void g(m mVar) {
        if (mVar != null) {
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("key", mVar.n());
                jSONObject.put("result", mVar.x());
                jSONObject.put(IronSourceConstants.EVENTS_DURATION, mVar.g());
                jSONObject.put(BidResponsedEx.KEY_CID, mVar.d());
                jSONObject.put("reason", mVar.t());
                jSONObject.put("ad_type", mVar.a());
                jSONObject.put(MBridgeConstans.PROPERTIES_UNIT_ID, mVar.B());
                jSONObject.put("devid", mVar.f());
                jSONObject.put("mraid_type", mVar.p());
                jSONObject.put("network_type", mVar.q());
                jSONObject.put("rid_n", mVar.v());
                jSONObject.put("rid", mVar.u());
                if (!TextUtils.isEmpty(mVar.i())) {
                    jSONObject.put(CampaignEx.ENDCARD_URL, mVar.i());
                }
                if (!TextUtils.isEmpty(mVar.h())) {
                    jSONObject.put("type", mVar.h());
                }
                if (mVar.w() != null) {
                    jSONObject.put("resource_type", mVar.w());
                }
                d.b().a(jSONObject);
            } catch (Throwable th) {
                o0.b("VideoDataReport", th.getMessage());
            }
        }
    }

    public static void h(m mVar) {
        if (mVar != null) {
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("key", mVar.n());
                jSONObject.put(BidResponsedEx.KEY_CID, mVar.d());
                jSONObject.put(MBridgeConstans.PROPERTIES_UNIT_ID, mVar.B());
                jSONObject.put("network_type", mVar.q());
                jSONObject.put("mraid_type", mVar.p());
                jSONObject.put("rid_n", mVar.v());
                jSONObject.put("rid", mVar.u());
                d.b().a(jSONObject);
            } catch (Throwable th) {
                o0.b("VideoDataReport", th.getMessage());
            }
        }
    }

    public static void i(m mVar) {
        if (mVar != null) {
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("key", mVar.n());
                jSONObject.put("error", t0.a(mVar.j()));
                jSONObject.put("template_url", t0.a(mVar.z()));
                jSONObject.put(MBridgeConstans.PROPERTIES_UNIT_ID, t0.a(mVar.B()));
                jSONObject.put(BidResponsedEx.KEY_CID, t0.a(mVar.d()));
                if (c.m().c(MBridgeConstans.AUTHORITY_GENERAL_DATA)) {
                    jSONObject.put("network_str", mVar.r());
                    jSONObject.put("network_type", mVar.q());
                }
                d.b().a(jSONObject);
            } catch (Exception e) {
                o0.b("VideoDataReport", e.getMessage());
            }
        }
    }

    public static void c(m mVar) {
        if (mVar != null) {
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("key", mVar.n());
                jSONObject.put(BidResponsedEx.KEY_CID, mVar.d());
                jSONObject.put("rid", mVar.u());
                jSONObject.put("rid_n", mVar.v());
                jSONObject.put(MBridgeConstans.PROPERTIES_UNIT_ID, mVar.B());
                jSONObject.put("network_type", mVar.q());
                jSONObject.put("mraid_type", mVar.p());
                jSONObject.put(ne.G, "1");
                d.b().a(jSONObject);
            } catch (Throwable th) {
                o0.b("VideoDataReport", th.getMessage());
            }
        }
    }

    public static void d(m mVar) {
        if (mVar != null) {
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("key", mVar.n());
                jSONObject.put(BidResponsedEx.KEY_CID, mVar.d());
                jSONObject.put("rid", mVar.u());
                jSONObject.put("rid_n", mVar.v());
                jSONObject.put(MBridgeConstans.PROPERTIES_UNIT_ID, mVar.B());
                jSONObject.put("reason", mVar.t());
                jSONObject.put("case", mVar.c());
                jSONObject.put("network_type", mVar.q());
                d.b().a(jSONObject);
            } catch (Throwable th) {
                o0.b("VideoDataReport", th.getMessage());
            }
        }
    }

    public static void e(m mVar) {
        if (mVar != null) {
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("key", mVar.n());
                jSONObject.put(BidResponsedEx.KEY_CID, mVar.d());
                jSONObject.put(MBridgeConstans.PROPERTIES_UNIT_ID, mVar.B());
                jSONObject.put("network_type", mVar.q());
                jSONObject.put("rid", mVar.u());
                jSONObject.put("rid_n", mVar.v());
                jSONObject.put("reason", mVar.t());
                d.b().a(jSONObject);
            } catch (Throwable th) {
                o0.b("VideoDataReport", th.getMessage());
            }
        }
    }

    public static String b(m mVar) {
        if (mVar == null) {
            return "";
        }
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("key", mVar.n());
            jSONObject.put(NotificationCompat.CATEGORY_EVENT, t0.a(mVar.k()));
            jSONObject.put("template", t0.a(mVar.A()));
            jSONObject.put(TtmlNode.TAG_LAYOUT, t0.a(mVar.o()));
            jSONObject.put(MBridgeConstans.PROPERTIES_UNIT_ID, t0.a(mVar.B()));
            jSONObject.put(BidResponsedEx.KEY_CID, t0.a(mVar.d()));
            if (c.m().c(MBridgeConstans.AUTHORITY_GENERAL_DATA)) {
                jSONObject.put("network_str", mVar.r());
                jSONObject.put("network_type", mVar.q());
            }
            return jSONObject.toString();
        } catch (Exception e) {
            o0.b("VideoDataReport", e.getMessage());
            return "";
        }
    }

    public static String f(List<m> list) {
        if (list == null) {
            return null;
        }
        try {
            if (list.isEmpty()) {
                return null;
            }
            for (m next : list) {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("key", next.n());
                jSONObject.put(BidResponsedEx.KEY_CID, next.d());
                jSONObject.put("template_url", next.z());
                jSONObject.put("reason", next.t());
                jSONObject.put("rid", next.u());
                jSONObject.put("rid_n", next.v());
                jSONObject.put(MBridgeConstans.PROPERTIES_UNIT_ID, next.B());
                jSONObject.put("result", next.x());
                if (c.m().c(MBridgeConstans.AUTHORITY_GENERAL_DATA)) {
                    jSONObject.put("network_type", next.q());
                }
                d.b().a(jSONObject);
            }
            return null;
        } catch (Throwable th) {
            o0.b("VideoDataReport", th.getMessage());
            return null;
        }
    }

    public static void a(m mVar) {
        if (mVar != null) {
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("key", mVar.n());
                jSONObject.put(NotificationCompat.CATEGORY_EVENT, t0.a(mVar.k()));
                jSONObject.put("template", t0.a(mVar.A()));
                jSONObject.put(TtmlNode.TAG_LAYOUT, t0.a(mVar.o()));
                jSONObject.put(MBridgeConstans.PROPERTIES_UNIT_ID, t0.a(mVar.B()));
                jSONObject.put(BidResponsedEx.KEY_CID, t0.a(mVar.d()));
                if (c.m().c(MBridgeConstans.AUTHORITY_GENERAL_DATA)) {
                    jSONObject.put("network_str", mVar.r());
                    jSONObject.put("network_type", mVar.q());
                }
                d.b().a(jSONObject);
            } catch (Exception e) {
                o0.b("VideoDataReport", e.getMessage());
            }
        }
    }
}
