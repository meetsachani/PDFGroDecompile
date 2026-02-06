package com.mbridge.msdk.foundation.same.report.metrics;

import android.content.Context;
import android.text.TextUtils;
import com.facebook.appevents.UserDataStore;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.controller.c;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.same.report.metrics.callback.a;
import com.mbridge.msdk.foundation.same.report.n;
import com.mbridge.msdk.foundation.tools.k0;
import com.mbridge.msdk.foundation.tools.o0;
import com.mbridge.msdk.foundation.tools.q0;
import com.mbridge.msdk.mbbid.common.BidResponsedEx;
import com.mbridge.msdk.tracker.e;
import com.mbridge.msdk.tracker.m;
import com.mbridge.msdk.tracker.network.toolbox.h;
import com.mbridge.msdk.tracker.p;
import com.mbridge.msdk.tracker.w;
import com.mbridge.msdk.tracker.x;
import java.util.Arrays;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

public class d {
    private static d e;
    private volatile m a;

    /* renamed from: b  reason: collision with root package name */
    private Map<String, e> f5609b = new HashMap();
    private LinkedHashMap<String, c> c = new LinkedHashMap<>();
    private Map<String, e> d = new HashMap();

    private d() {
        if (this.a == null) {
            this.a = m.a("metrics_sdk", c.m().d(), a());
        }
        JSONObject b2 = com.mbridge.msdk.foundation.same.report.c.b();
        if (this.a != null) {
            this.a.a(b2);
            this.a.h();
        }
    }

    public void a(String str, e eVar) {
        Map<String, e> map = this.d;
        if (map != null) {
            map.put(str, eVar);
        }
    }

    public void b(c cVar) {
        if (cVar != null) {
            try {
                if (this.f5609b != null) {
                    e eVar = new e();
                    eVar.a("rs_rid", cVar.s());
                    eVar.a("r_stid", cVar.t());
                    eVar.a("rus_rid", cVar.u());
                    eVar.a("u_stid", cVar.x());
                    this.f5609b.put(cVar.w(), eVar);
                }
            } catch (Exception e2) {
                if (MBridgeConstans.DEBUG) {
                    e2.printStackTrace();
                }
            }
        }
    }

    public LinkedHashMap<String, c> c() {
        return this.c;
    }

    public m d() {
        try {
            JSONObject b2 = com.mbridge.msdk.foundation.same.report.c.b();
            if (this.a == null) {
                this.a = m.a("metrics_sdk", c.m().d(), a());
                if (this.a != null) {
                    this.a.a(b2);
                    this.a.h();
                }
            } else {
                this.a.a(b2);
            }
        } catch (Exception e2) {
            if (MBridgeConstans.DEBUG) {
                e2.printStackTrace();
            }
        }
        return this.a;
    }

    public void c(String str) {
        b(str, "");
    }

    public e a(int i, int i2, String str, boolean z, int i3) {
        e eVar = new e();
        try {
            eVar.a(CampaignEx.JSON_KEY_HB, Integer.valueOf(i));
            eVar.a("adtp", Integer.valueOf(i2));
            eVar.a(MBridgeConstans.PROPERTIES_UNIT_ID, str);
            if (z) {
                eVar.a("auto_load", Integer.valueOf(i3));
            }
        } catch (Exception e2) {
            if (MBridgeConstans.DEBUG) {
                e2.printStackTrace();
            }
        }
        return eVar;
    }

    private x a() {
        try {
            int b2 = q0.a().b("metrics", "t_m_e_t", q0.a().b("t_m_e_t", 604800000));
            int b3 = q0.a().b("metrics", "t_m_e_s", q0.a().b("t_m_e_s", 50));
            int b4 = q0.a().b("metrics", "t_m_r_c", q0.a().b("t_m_r_c", 50));
            int b5 = q0.a().b("metrics", "t_m_t", q0.a().b("t_m_t", 15000));
            int b6 = q0.a().b("metrics", "t_m_r_t_s", q0.a().b("t_m_r_t_s", 2));
            int b7 = q0.a().b("metrics", "t_r_t", q0.a().b("t_r_t", 1));
            if (!(b7 == 0 || b7 == 1)) {
                b7 = 0;
            }
            return new x.b().a(b2).b(b3).d(b4).c(b5).e(b6).a((com.mbridge.msdk.tracker.d) new com.mbridge.msdk.foundation.same.report.d()).a(com.mbridge.msdk.foundation.same.report.c.c()).a((w) new n()).a(b7, a(b7)).a();
        } catch (Exception e2) {
            o0.b("EventLibraryReport", "configTrackManager error: " + e2.getMessage());
            return null;
        }
    }

    public e b(String str) {
        Map<String, e> map;
        e eVar = new e();
        try {
            if (TextUtils.isEmpty(str) || (map = this.f5609b) == null || !map.containsKey(str)) {
                return eVar;
            }
            return this.f5609b.get(str);
        } catch (Exception e2) {
            if (!MBridgeConstans.DEBUG) {
                return eVar;
            }
            e2.printStackTrace();
            return eVar;
        }
    }

    public void d(String str) {
        try {
            JSONObject a2 = com.mbridge.msdk.foundation.same.c.a(str);
            if (a2 == null) {
                return;
            }
            if (a2.length() != 0) {
                String optString = a2.optString("key");
                if (!TextUtils.isEmpty(optString)) {
                    e eVar = new e(optString);
                    eVar.a(0);
                    eVar.b(0);
                    eVar.a(com.mbridge.msdk.foundation.same.report.c.d());
                    eVar.a(a2);
                    m d2 = b().d();
                    if (d2 != null && d2.g()) {
                        d2.d(eVar);
                    }
                }
            }
        } catch (Exception e2) {
            if (MBridgeConstans.DEBUG) {
                o0.b("EventLibraryReport", "reportByTrackManager error: " + e2.getMessage());
            }
        }
    }

    public static d b() {
        if (e == null) {
            synchronized (d.class) {
                try {
                    if (e == null) {
                        e = new d();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return e;
    }

    public void b(String str, c cVar, a aVar) {
        a(str, cVar, aVar);
    }

    public void b(String str, e eVar) {
        try {
            c cVar = new c();
            if (eVar.b(MBridgeConstans.PROPERTIES_UNIT_ID) != null) {
                cVar.m(String.valueOf(eVar.b(MBridgeConstans.PROPERTIES_UNIT_ID)));
            }
            if (eVar.b("lrid") != null && (eVar.b("lrid") instanceof String)) {
                cVar.h(String.valueOf(eVar.b("lrid")));
            }
            cVar.a(str, eVar);
            new f().b(str, d(), cVar, (a) null);
        } catch (Exception e2) {
            if (MBridgeConstans.DEBUG) {
                e2.printStackTrace();
            }
        }
    }

    public void b(String str, String str2) {
        LinkedHashMap<String, c> linkedHashMap;
        try {
            String str3 = str + str2;
            if (!TextUtils.isEmpty(str3) && (linkedHashMap = this.c) != null) {
                if (linkedHashMap.containsKey(str3)) {
                    this.c.remove(str3);
                }
            }
        } catch (Exception e2) {
            if (MBridgeConstans.DEBUG) {
                e2.printStackTrace();
            }
        }
    }

    private p a(int i) {
        if (i == 1) {
            return new p(new com.mbridge.msdk.foundation.same.report.m((byte) 2), com.mbridge.msdk.foundation.same.net.utils.d.h().j, com.mbridge.msdk.foundation.same.net.utils.d.h().n);
        }
        return new p(new h(), com.mbridge.msdk.foundation.same.net.utils.d.h().d, 0);
    }

    public void a(String str, CampaignEx campaignEx, e eVar) {
        c cVar;
        String str2 = "";
        if (campaignEx != null) {
            try {
                str2 = campaignEx.getLocalRequestId();
                cVar = c().get(str2);
            } catch (Exception e2) {
                if (MBridgeConstans.DEBUG) {
                    e2.printStackTrace();
                    return;
                }
                return;
            }
        } else {
            cVar = null;
        }
        if (cVar == null) {
            cVar = new c();
        } else if (Arrays.asList(b.h).contains(str)) {
            cVar = a(cVar);
        }
        cVar.a(campaignEx);
        cVar.h(str2);
        cVar.a(str, eVar);
        a(str, cVar, (a) null);
    }

    public void a(String str, CampaignEx campaignEx) {
        String str2 = "";
        if (campaignEx != null) {
            try {
                str2 = campaignEx.getCurrentLocalRid();
            } catch (Exception e2) {
                if (MBridgeConstans.DEBUG) {
                    e2.printStackTrace();
                    return;
                }
                return;
            }
        }
        c cVar = c().get(str2);
        if (cVar == null) {
            cVar = new c();
        }
        if (cVar.j() != null && !cVar.j().isEmpty() && campaignEx != null) {
            int i = 0;
            while (true) {
                if (i >= cVar.j().size()) {
                    break;
                } else if (cVar.j().get(i).getId().equals(campaignEx.getId())) {
                    cVar.j().set(i, campaignEx);
                    break;
                } else {
                    i++;
                }
            }
        }
        cVar.a(campaignEx);
        cVar.h(str2);
        a(str, cVar, (a) null);
    }

    public void a(String str, List<CampaignEx> list, e eVar) {
        CampaignEx campaignEx;
        String str2 = "";
        if (list != null) {
            try {
                if (list.size() > 0 && (campaignEx = list.get(0)) != null) {
                    str2 = campaignEx.getCurrentLocalRid();
                }
            } catch (Exception e2) {
                if (MBridgeConstans.DEBUG) {
                    e2.printStackTrace();
                    return;
                }
                return;
            }
        }
        c cVar = c().get(str2);
        if (cVar == null) {
            cVar = new c();
        }
        cVar.b(list);
        if (list != null && list.size() > 0) {
            cVar.h(list.get(0).getCurrentLocalRid());
        }
        cVar.a(str, eVar);
        a(str, cVar, (a) null);
    }

    public void a(com.mbridge.msdk.foundation.entity.m mVar, CampaignEx campaignEx) {
        e eVar = new e();
        eVar.a("result", Integer.valueOf(mVar.x()));
        eVar.a("scenes", mVar.a("scenes", ""));
        eVar.a("resource_type", Integer.valueOf(mVar.y()));
        eVar.a("url", mVar.a("url", ""));
        eVar.a("reason", mVar.t());
        eVar.a("mraid_type", Integer.valueOf(mVar.p()));
        b().a(mVar.n(), campaignEx, eVar);
    }

    public void a(String str, c cVar) {
        try {
            Map<String, e> map = this.d;
            if (!(map == null || !map.containsKey(str) || cVar == null)) {
                cVar.a(str, this.d.get(str));
            }
            new f().a(str, d(), cVar, (a) null);
        } catch (Exception e2) {
            if (MBridgeConstans.DEBUG) {
                e2.printStackTrace();
            }
        }
    }

    public void a(String str, c cVar, CampaignEx campaignEx, Context context, a aVar) {
        try {
            if (!TextUtils.isEmpty(str)) {
                if (cVar == null) {
                    cVar = new c();
                }
                e eVar = new e();
                eVar.a(UserDataStore.STATE, Long.valueOf(System.currentTimeMillis()));
                if (campaignEx != null) {
                    eVar.a(BidResponsedEx.KEY_CID, campaignEx.getId());
                    eVar.a("lrid", campaignEx.getLocalRequestId());
                    eVar.a("rid", campaignEx.getRequestId());
                    eVar.a("rid_n", campaignEx.getRequestIdNotice());
                    eVar.a("adtp", Integer.valueOf(campaignEx.getAdType()));
                    if (!eVar.a(MBridgeConstans.PROPERTIES_UNIT_ID)) {
                        eVar.a(MBridgeConstans.PROPERTIES_UNIT_ID, campaignEx.getCampaignUnitId());
                    }
                    eVar.a(CampaignEx.JSON_KEY_HB, Integer.valueOf(campaignEx.isBidCampaign() ? 1 : 0));
                    eVar.a("bid_tk", campaignEx.getBidToken());
                }
                if (context != null) {
                    eVar.a("network_type", Integer.valueOf(k0.s(context)));
                }
                cVar.a(str, eVar);
                a(str, cVar, aVar);
            }
        } catch (Exception e2) {
            if (MBridgeConstans.DEBUG) {
                e2.printStackTrace();
            }
        }
    }

    private void a(String str, c cVar, a aVar) {
        try {
            if (Arrays.asList(b.c).contains(str)) {
                cVar.c(str);
            }
            Map<String, e> map = this.d;
            if (map != null && map.containsKey(str)) {
                cVar.a(str, this.d.get(str));
            }
            new f().a(str, d(), cVar, aVar);
        } catch (Exception e2) {
            if (MBridgeConstans.DEBUG) {
                e2.printStackTrace();
            }
        }
    }

    public c a(String str) {
        return a(str, "");
    }

    public c a(String str, String str2) {
        LinkedHashMap<String, c> linkedHashMap;
        try {
            String str3 = str + str2;
            if (!TextUtils.isEmpty(str3) && (linkedHashMap = this.c) != null) {
                if (linkedHashMap.containsKey(str3)) {
                    return this.c.get(str3);
                }
            }
            return null;
        } catch (Exception e2) {
            if (MBridgeConstans.DEBUG) {
                e2.printStackTrace();
            }
            return null;
        }
    }

    public c a(c cVar) {
        if (cVar == null) {
            return null;
        }
        try {
            return (c) cVar.clone();
        } catch (CloneNotSupportedException e2) {
            if (!MBridgeConstans.DEBUG) {
                return null;
            }
            e2.printStackTrace();
            return null;
        }
    }

    public void a(JSONObject jSONObject) {
        if (jSONObject != null) {
            try {
                if (jSONObject.length() != 0) {
                    String optString = jSONObject.optString("key");
                    if (!TextUtils.isEmpty(optString)) {
                        e eVar = new e(optString);
                        eVar.a(0);
                        eVar.b(0);
                        eVar.a(com.mbridge.msdk.foundation.same.report.c.d());
                        eVar.a(jSONObject);
                        m d2 = b().d();
                        if (d2 != null && d2.g()) {
                            d2.d(eVar);
                        }
                    }
                }
            } catch (Exception e2) {
                if (MBridgeConstans.DEBUG) {
                    o0.b("EventLibraryReport", "reportByTrackManager error: " + e2.getMessage());
                }
            }
        }
    }
}
