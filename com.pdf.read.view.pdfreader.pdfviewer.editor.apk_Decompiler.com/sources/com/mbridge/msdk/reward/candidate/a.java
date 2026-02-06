package com.mbridge.msdk.reward.candidate;

import android.text.TextUtils;
import com.facebook.gamingservices.cloudgaming.internal.SDKConstants;
import com.mbridge.msdk.foundation.cache.a;
import com.mbridge.msdk.foundation.cache.d;
import com.mbridge.msdk.foundation.controller.b;
import com.mbridge.msdk.foundation.controller.c;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.same.report.metrics.e;
import com.mbridge.msdk.foundation.tools.i0;
import com.mbridge.msdk.foundation.tools.t0;
import com.vungle.ads.internal.presenter.MRAIDPresenter;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import oOOO0O0O.oO0OooOO.C8027R7N8DF4OVS;
import org.json.JSONArray;
import org.json.JSONObject;

public class a {
    private d a;

    public a(String str, boolean z) {
        try {
            this.a = b.a().b(str, com.mbridge.msdk.videocommon.setting.b.b().a(c.m().b(), str, z).B());
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void a(List<CampaignEx> list, String str, com.mbridge.msdk.reward.adapter.c cVar, String str2) {
        String str3 = str;
        try {
            if (this.a != null && !TextUtils.isEmpty(str)) {
                this.a.a(com.mbridge.msdk.foundation.cache.a.f, 2, list, this.a.a(list, str3) > 0, "", "", -1, str2);
                d dVar = this.a;
                JSONObject c = dVar.c(dVar.d(str3));
                if (c != null && this.a.b(str3) > 0.0d) {
                    a(this.a.a(c.optInt("max_usage_limit", 10), 0), c, c.optInt("max_cache_num", 20), -1.0d, cVar, new com.mbridge.msdk.foundation.same.report.metrics.c(), str, false, 0);
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public com.mbridge.msdk.foundation.cache.c a(String str, com.mbridge.msdk.foundation.same.report.metrics.c cVar, CampaignEx campaignEx, com.mbridge.msdk.foundation.error.b bVar, int i, com.mbridge.msdk.reward.adapter.c cVar2) {
        String requestId;
        com.mbridge.msdk.foundation.cache.c cVar3 = new com.mbridge.msdk.foundation.cache.c();
        if (campaignEx == null) {
            requestId = "";
        } else {
            try {
                requestId = campaignEx.getRequestId();
            } catch (Exception unused) {
                try {
                    cVar3.d("getRewardCandidateCampaignList result exception");
                    cVar3.a(com.mbridge.msdk.foundation.cache.c.k);
                    return cVar3;
                } catch (Exception unused2) {
                    cVar3.d("getCandidateCampaignList result exception");
                    cVar3.a(com.mbridge.msdk.foundation.cache.c.k);
                    return cVar3;
                }
            }
        }
        return a(str, cVar, requestId, bVar, i, cVar2);
    }

    private com.mbridge.msdk.foundation.cache.c a(String str, com.mbridge.msdk.foundation.same.report.metrics.c cVar, String str2, com.mbridge.msdk.foundation.error.b bVar, int i, com.mbridge.msdk.reward.adapter.c cVar2) {
        String str3;
        int i2;
        String str4;
        String str5 = str;
        if (bVar != null) {
            int c = bVar.c();
            str3 = bVar.g();
            i2 = c;
        } else {
            str3 = null;
            i2 = 0;
        }
        String str6 = str3;
        d dVar = this.a;
        if (dVar == null) {
            com.mbridge.msdk.foundation.cache.c cVar3 = new com.mbridge.msdk.foundation.cache.c();
            cVar3.d("can not get manager");
            cVar3.a(com.mbridge.msdk.foundation.cache.c.k);
            return cVar3;
        }
        com.mbridge.msdk.foundation.cache.c a2 = dVar.a(str5);
        if (a2.g() > com.mbridge.msdk.foundation.cache.c.j) {
            return a2;
        }
        String[] split = i0.a(str5.split("_")[3]).split("\\|");
        double parseDouble = Double.parseDouble(split[0]);
        if (split.length > 1) {
            str4 = split[1];
        } else {
            str4 = "";
        }
        com.mbridge.msdk.foundation.cache.c a3 = a(parseDouble, str4, cVar2, cVar, str, i);
        this.a.a(a3.c(), cVar, str2, i2, str6, i, parseDouble);
        return a3;
    }

    private com.mbridge.msdk.foundation.cache.c a(double d, String str, com.mbridge.msdk.reward.adapter.c cVar, com.mbridge.msdk.foundation.same.report.metrics.c cVar2, String str2, int i) {
        com.mbridge.msdk.foundation.cache.c a2 = this.a.a();
        try {
            if (a2.g() > 0) {
                return a2;
            }
            JSONObject c = this.a.c(str);
            if (c != null) {
                int optInt = c.optInt("max_usage_limit", 10);
                int optInt2 = c.optInt("max_cache_num", 20);
                if (optInt2 > 0) {
                    long j = 8640000;
                    long optLong = c.optLong("show_interval_time", 8640000);
                    if (optLong != 0) {
                        j = optLong;
                    }
                    List<com.mbridge.msdk.foundation.cache.b> a3 = this.a.a(optInt, System.currentTimeMillis() - (j * 1000));
                    if (a3 != null && a3.size() > 0) {
                        return a(a3, c, optInt2, d, cVar, cVar2, str2, true, i);
                    }
                    a2.d("no cache");
                    a2.a(com.mbridge.msdk.foundation.cache.c.k);
                    a(cVar2, str2, a2, (List<a.b>) null, c, 2);
                } else {
                    a2.d("max cache num error");
                    a2.a(com.mbridge.msdk.foundation.cache.c.k);
                }
            } else {
                a2.d("setting config not mapping");
                a2.a(com.mbridge.msdk.foundation.cache.c.k);
            }
            return a2;
        } catch (Exception unused) {
            a2.d("getHighestCampaigns exception");
            a2.a(com.mbridge.msdk.foundation.cache.c.k);
        }
    }

    private com.mbridge.msdk.foundation.cache.c a(List<com.mbridge.msdk.foundation.cache.b> list, JSONObject jSONObject, int i, double d, com.mbridge.msdk.reward.adapter.c cVar, com.mbridge.msdk.foundation.same.report.metrics.c cVar2, String str, boolean z, int i2) {
        ArrayList arrayList;
        com.mbridge.msdk.foundation.cache.c cVar3;
        int i3;
        a aVar = this;
        List<com.mbridge.msdk.foundation.cache.b> list2 = list;
        JSONObject jSONObject2 = jSONObject;
        com.mbridge.msdk.foundation.cache.c cVar4 = new com.mbridge.msdk.foundation.cache.c();
        if (jSONObject2 == null) {
            cVar4.d("config is null");
            cVar4.a(com.mbridge.msdk.foundation.cache.c.k);
            return cVar4;
        } else if (list2 == null || list.size() == 0) {
            cVar4.d("candidate is null");
            cVar4.a(com.mbridge.msdk.foundation.cache.c.k);
            return cVar4;
        } else {
            int i4 = 0;
            for (int i5 = 0; i5 < list.size(); i5++) {
                com.mbridge.msdk.foundation.cache.b bVar = list2.get(i5);
                if (bVar != null) {
                    cVar4.a(bVar.e());
                }
            }
            if (list.size() > 0 && ((list2 = aVar.a(list2, cVar4)) == null || list2.size() == 0)) {
                cVar4.d("existed");
                cVar4.a(com.mbridge.msdk.foundation.cache.c.k);
            }
            if (list2.size() > 0 && ((list2 = aVar.a(list2, cVar, cVar4)) == null || list2.size() == 0)) {
                cVar4.d("not ready");
                cVar4.a(com.mbridge.msdk.foundation.cache.c.k);
            }
            com.mbridge.msdk.foundation.cache.b bVar2 = null;
            if (list2 == null || list2.size() <= 0) {
                arrayList = null;
            } else {
                ArrayList arrayList2 = new ArrayList();
                double optDouble = jSONObject2.optDouble("t_disc", 0.8d);
                double optDouble2 = jSONObject2.optDouble("u_disc", 0.95d);
                double d2 = 0.0d;
                double optDouble3 = jSONObject2.optDouble("max_ecppv_diff", 0.0d);
                int optInt = jSONObject2.optInt(SDKConstants.PARAM_A2U_TIME_INTERVAL, 1800);
                int size = list2.size();
                while (i4 < size) {
                    List<com.mbridge.msdk.foundation.cache.b> list3 = list2;
                    com.mbridge.msdk.foundation.cache.b bVar3 = list2.get(i4);
                    if (bVar3 != null) {
                        i3 = size;
                        cVar3 = cVar4;
                        double pow = Math.pow(optDouble2, (double) bVar3.f()) * Math.pow(optDouble, ((double) (System.currentTimeMillis() - bVar3.h())) / (((double) optInt) * 1000.0d)) * bVar3.b();
                        arrayList2.add(new a.b(pow, bVar3));
                        if (pow >= d - optDouble3 && pow > d2) {
                            bVar2 = bVar3;
                            d2 = pow;
                        }
                    } else {
                        i3 = size;
                        cVar3 = cVar4;
                    }
                    i4++;
                    aVar = this;
                    list2 = list3;
                    JSONObject jSONObject3 = jSONObject;
                    size = i3;
                    cVar4 = cVar3;
                }
                com.mbridge.msdk.foundation.cache.c cVar5 = cVar4;
                d dVar = aVar.a;
                if (dVar != null) {
                    dVar.a((List<a.b>) arrayList2, i);
                }
                if (bVar2 != null) {
                    cVar4 = cVar5;
                    cVar4.a(bVar2.a());
                    cVar4.a(com.mbridge.msdk.foundation.cache.c.l);
                } else {
                    cVar4 = cVar5;
                    cVar4.d("no match campaign");
                    cVar4.a(com.mbridge.msdk.foundation.cache.c.k);
                }
                arrayList = arrayList2;
            }
            if (z) {
                a(cVar2, str, cVar4, (List<a.b>) arrayList, jSONObject, 2);
            }
            return cVar4;
        }
    }

    private List<com.mbridge.msdk.foundation.cache.b> a(List<com.mbridge.msdk.foundation.cache.b> list, com.mbridge.msdk.foundation.cache.c cVar) {
        CopyOnWriteArrayList<CampaignEx> a2;
        if (list == null || list.size() == 0) {
            return list;
        }
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < list.size(); i++) {
            com.mbridge.msdk.foundation.cache.b bVar = list.get(i);
            if (!(bVar == null || (a2 = bVar.a()) == null || a2.size() == 0)) {
                int i2 = 0;
                boolean z = false;
                while (true) {
                    if (i2 >= a2.size()) {
                        break;
                    }
                    CampaignEx campaignEx = a2.get(i2);
                    boolean c = t0.c(c.m().d(), campaignEx.getPackageName());
                    if (c) {
                        cVar.b(bVar.e());
                        d dVar = this.a;
                        if (dVar != null) {
                            dVar.a(bVar.d(), bVar.e(), 2, campaignEx.getEcppv());
                        }
                        z = c;
                    } else {
                        i2++;
                        z = c;
                    }
                }
                if (!z) {
                    arrayList.add(bVar);
                }
            }
        }
        return arrayList;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:17:0x003d, code lost:
        r6 = r12.a((java.util.List<com.mbridge.msdk.foundation.entity.CampaignEx>) r4, !android.text.TextUtils.isEmpty(r7.getCMPTEntryUrl()));
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private java.util.List<com.mbridge.msdk.foundation.cache.b> a(java.util.List<com.mbridge.msdk.foundation.cache.b> r11, com.mbridge.msdk.reward.adapter.c r12, com.mbridge.msdk.foundation.cache.c r13) {
        /*
            r10 = this;
            if (r11 == 0) goto L_0x0075
            int r0 = r11.size()
            if (r0 != 0) goto L_0x000a
            goto L_0x0075
        L_0x000a:
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            r1 = 0
            r2 = r1
        L_0x0011:
            int r3 = r11.size()
            if (r2 >= r3) goto L_0x0074
            java.lang.Object r3 = r11.get(r2)
            com.mbridge.msdk.foundation.cache.b r3 = (com.mbridge.msdk.foundation.cache.b) r3
            if (r3 != 0) goto L_0x0020
            goto L_0x0071
        L_0x0020:
            java.util.concurrent.CopyOnWriteArrayList r4 = r3.a()
            if (r4 == 0) goto L_0x0071
            int r5 = r4.size()
            if (r5 != 0) goto L_0x002d
            goto L_0x0071
        L_0x002d:
            r5 = r1
            r6 = r5
        L_0x002f:
            int r7 = r4.size()
            if (r5 >= r7) goto L_0x006c
            java.lang.Object r7 = r4.get(r5)
            com.mbridge.msdk.foundation.entity.CampaignEx r7 = (com.mbridge.msdk.foundation.entity.CampaignEx) r7
            if (r12 == 0) goto L_0x0069
            java.lang.String r6 = r7.getCMPTEntryUrl()
            boolean r6 = android.text.TextUtils.isEmpty(r6)
            r6 = r6 ^ 1
            boolean r6 = r12.a((java.util.List<com.mbridge.msdk.foundation.entity.CampaignEx>) r4, (boolean) r6)
            if (r6 != 0) goto L_0x0069
            java.lang.String r4 = r3.e()
            r13.c(r4)
            com.mbridge.msdk.foundation.cache.d r4 = r10.a
            if (r4 == 0) goto L_0x006c
            java.lang.String r5 = r3.d()
            java.lang.String r8 = r3.e()
            java.lang.String r7 = r7.getEcppv()
            r9 = 2
            r4.a((java.lang.String) r5, (java.lang.String) r8, (int) r9, (java.lang.String) r7)
            goto L_0x006c
        L_0x0069:
            int r5 = r5 + 1
            goto L_0x002f
        L_0x006c:
            if (r6 == 0) goto L_0x0071
            r0.add(r3)
        L_0x0071:
            int r2 = r2 + 1
            goto L_0x0011
        L_0x0074:
            return r0
        L_0x0075:
            return r11
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mbridge.msdk.reward.candidate.a.a(java.util.List, com.mbridge.msdk.reward.adapter.c, com.mbridge.msdk.foundation.cache.c):java.util.List");
    }

    public boolean a(String str) {
        JSONObject c;
        try {
            d dVar = this.a;
            if (dVar == null || (c = dVar.c(dVar.d(str))) == null || c.optInt("c_cb", 0) != 1) {
                return false;
            }
            return true;
        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }

    public void a(String str, String str2, int i, String str3) {
        d dVar = this.a;
        if (dVar != null) {
            dVar.a(str, str2, i, str3);
        }
    }

    public void a(com.mbridge.msdk.foundation.same.report.metrics.c cVar, String str, com.mbridge.msdk.foundation.cache.c cVar2, List<a.b> list, JSONObject jSONObject, int i) {
        String str2;
        try {
            e eVar = new e();
            if (i == 1) {
                str2 = C8027R7N8DF4OVS.o0000OOo;
            } else if (i == 2) {
                str2 = "candidate";
            } else if (i != 3) {
                str2 = "unknown";
            } else {
                str2 = "track";
            }
            eVar.a("scene", str2);
            d dVar = this.a;
            if (dVar != null) {
                double b2 = dVar.b(str);
                if (b2 >= 0.0d) {
                    eVar.a("bp", i0.b(b2 + ""));
                }
                eVar.a("cb_state", a(str) ? MRAIDPresenter.OPEN : "close");
                try {
                    d dVar2 = this.a;
                    JSONObject c = dVar2.c(dVar2.d(str));
                    if (c != null) {
                        eVar.a("config", c.toString());
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
            if (cVar2 != null) {
                if (cVar2.g() == com.mbridge.msdk.foundation.cache.c.l) {
                    eVar.a("result", 1);
                } else {
                    eVar.a("result", 2);
                    eVar.a("reason", cVar2.e());
                }
                eVar.a("acr", cVar2.a());
                eVar.a("her", cVar2.d());
                eVar.a("nrr", cVar2.f());
                eVar.a("cer", cVar2.b());
            } else {
                eVar.a("result", 2);
                eVar.a("reason", "candidate result is null");
            }
            if (list != null && list.size() > 0) {
                JSONArray jSONArray = new JSONArray();
                for (int i2 = 0; i2 < list.size(); i2++) {
                    com.mbridge.msdk.foundation.cache.b a2 = list.get(i2).a();
                    if (a2 != null) {
                        JSONObject jSONObject2 = new JSONObject();
                        jSONObject2.put("ecppv", i0.b(a2.b() + ""));
                        jSONObject2.put("showCount", a2.f());
                        jSONObject2.put("intervalTime", System.currentTimeMillis() - a2.h());
                        jSONArray.put(jSONObject2);
                    }
                }
                eVar.a("data", jSONArray.toString());
            }
            if (cVar != null) {
                cVar.i("m_candidate_data");
                cVar.d("m_candidate_data");
                cVar.a("m_candidate_data", eVar);
                if (!(cVar2 == null || cVar2.c() == null)) {
                    cVar.b((List<CampaignEx>) cVar2.c());
                }
            }
            com.mbridge.msdk.foundation.same.report.metrics.d.b().b("m_candidate_data", cVar, (com.mbridge.msdk.foundation.same.report.metrics.callback.a) null);
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }
}
