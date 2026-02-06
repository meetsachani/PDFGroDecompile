package com.mbridge.msdk.video.module.report;

import android.content.Context;
import android.text.TextUtils;
import com.ironsource.d9;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.click.a;
import com.mbridge.msdk.foundation.controller.c;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.same.report.metrics.d;
import com.mbridge.msdk.foundation.same.report.metrics.e;
import com.mbridge.msdk.foundation.tools.i0;
import com.mbridge.msdk.foundation.tools.o0;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;

public class b {
    public static HashMap<String, ArrayList<String>> a = new HashMap<>();

    public static void a(String str) {
        a.remove(str);
    }

    public static void b(Context context, CampaignEx campaignEx) {
        if (campaignEx != null && campaignEx.getNativeVideoTracking() != null && campaignEx.getNativeVideoTracking().e() != null) {
            d.b().a("2000143", campaignEx);
            a.a(context, campaignEx, campaignEx.getCampaignUnitId(), campaignEx.getNativeVideoTracking().e(), false, false);
        }
    }

    public static void c(Context context, CampaignEx campaignEx) {
        if (campaignEx != null && campaignEx.getNativeVideoTracking() != null && campaignEx.getNativeVideoTracking().n() != null) {
            a.a(context, campaignEx, campaignEx.getCampaignUnitId(), campaignEx.getNativeVideoTracking().n(), false, false);
        }
    }

    public static void d(Context context, CampaignEx campaignEx) {
        if (campaignEx != null && campaignEx.getNativeVideoTracking() != null && campaignEx.getNativeVideoTracking().k() != null) {
            d.b().a("2000141", campaignEx);
            a.a(context, campaignEx, campaignEx.getCampaignUnitId(), campaignEx.getNativeVideoTracking().k(), false, false);
        }
    }

    public static void e(Context context, CampaignEx campaignEx) {
        if (campaignEx != null && campaignEx.getNativeVideoTracking() != null && campaignEx.getNativeVideoTracking().m() != null) {
            a.a(context, campaignEx, campaignEx.getCampaignUnitId(), campaignEx.getNativeVideoTracking().m(), false, false);
        }
    }

    public static void f(Context context, CampaignEx campaignEx) {
        if (campaignEx != null && campaignEx.getNativeVideoTracking() != null && campaignEx.getNativeVideoTracking().s() != null) {
            a.a(context, campaignEx, campaignEx.getCampaignUnitId(), campaignEx.getNativeVideoTracking().s(), false, false);
        }
    }

    public static void a(Context context, CampaignEx campaignEx) {
        if (campaignEx != null && campaignEx.getNativeVideoTracking() != null && campaignEx.getNativeVideoTracking().d() != null) {
            String campaignUnitId = campaignEx.getCampaignUnitId();
            ArrayList arrayList = a.get(campaignUnitId);
            if (arrayList == null) {
                arrayList = new ArrayList();
                a.put(campaignUnitId, arrayList);
            }
            if (!arrayList.contains(campaignEx.getId())) {
                try {
                    d.b().a("2000142", campaignEx);
                } catch (Exception unused) {
                }
                a.a(context, campaignEx, campaignEx.getCampaignUnitId(), campaignEx.getNativeVideoTracking().d(), false, false);
                arrayList.add(campaignEx.getId());
            }
        }
    }

    /* JADX WARNING: Exception block dominator not found, dom blocks: [] */
    /* JADX WARNING: Missing exception handler attribute for start block: B:23:0x00bb */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static void a(android.content.Context r8, com.mbridge.msdk.foundation.entity.CampaignEx r9, int r10, int r11) {
        /*
            com.mbridge.msdk.foundation.entity.j r0 = r9.getNativeVideoTracking()     // Catch:{ all -> 0x00c7 }
            java.lang.String[] r0 = r0.h()     // Catch:{ all -> 0x00c7 }
            com.mbridge.msdk.foundation.entity.j r1 = r9.getNativeVideoTracking()     // Catch:{ all -> 0x00c7 }
            if (r1 == 0) goto L_0x00ce
            if (r0 == 0) goto L_0x00ce
            int r1 = r0.length     // Catch:{ all -> 0x00c7 }
            java.lang.String[] r5 = new java.lang.String[r1]     // Catch:{ all -> 0x00c7 }
            r1 = 0
        L_0x0014:
            int r2 = r0.length     // Catch:{ all -> 0x00c7 }
            if (r1 >= r2) goto L_0x009b
            r2 = r0[r1]     // Catch:{ all -> 0x00c7 }
            org.json.JSONObject r3 = new org.json.JSONObject     // Catch:{ all -> 0x00c7 }
            r3.<init>()     // Catch:{ all -> 0x00c7 }
            java.lang.String r4 = "endscreen_type"
            r3.put(r4, r10)     // Catch:{ all -> 0x00c7 }
            java.lang.String r3 = r3.toString()     // Catch:{ all -> 0x00c7 }
            boolean r4 = android.text.TextUtils.isEmpty(r3)     // Catch:{ all -> 0x00c7 }
            if (r4 != 0) goto L_0x0031
            java.lang.String r3 = com.mbridge.msdk.foundation.tools.i0.b(r3)     // Catch:{ all -> 0x00c7 }
        L_0x0031:
            boolean r4 = android.text.TextUtils.isEmpty(r3)     // Catch:{ all -> 0x00c7 }
            if (r4 != 0) goto L_0x004f
            java.lang.StringBuilder r4 = new java.lang.StringBuilder     // Catch:{ all -> 0x00c7 }
            r4.<init>()     // Catch:{ all -> 0x00c7 }
            r4.append(r2)     // Catch:{ all -> 0x00c7 }
            java.lang.String r2 = "&value="
            r4.append(r2)     // Catch:{ all -> 0x00c7 }
            java.lang.String r2 = java.net.URLEncoder.encode(r3)     // Catch:{ all -> 0x00c7 }
            r4.append(r2)     // Catch:{ all -> 0x00c7 }
            java.lang.String r2 = r4.toString()     // Catch:{ all -> 0x00c7 }
        L_0x004f:
            int r3 = r9.getSpareOfferFlag()     // Catch:{ all -> 0x00c7 }
            java.lang.String r4 = "&tmorl="
            r6 = 1
            if (r3 != r6) goto L_0x0077
            java.lang.StringBuilder r3 = new java.lang.StringBuilder     // Catch:{ all -> 0x00c7 }
            r3.<init>()     // Catch:{ all -> 0x00c7 }
            r3.append(r2)     // Catch:{ all -> 0x00c7 }
            java.lang.String r2 = "&to=1&cbt="
            r3.append(r2)     // Catch:{ all -> 0x00c7 }
            int r2 = r9.getCbt()     // Catch:{ all -> 0x00c7 }
            r3.append(r2)     // Catch:{ all -> 0x00c7 }
            r3.append(r4)     // Catch:{ all -> 0x00c7 }
            r3.append(r11)     // Catch:{ all -> 0x00c7 }
            java.lang.String r2 = r3.toString()     // Catch:{ all -> 0x00c7 }
            goto L_0x0095
        L_0x0077:
            java.lang.StringBuilder r3 = new java.lang.StringBuilder     // Catch:{ all -> 0x00c7 }
            r3.<init>()     // Catch:{ all -> 0x00c7 }
            r3.append(r2)     // Catch:{ all -> 0x00c7 }
            java.lang.String r2 = "&to=0&cbt="
            r3.append(r2)     // Catch:{ all -> 0x00c7 }
            int r2 = r9.getCbt()     // Catch:{ all -> 0x00c7 }
            r3.append(r2)     // Catch:{ all -> 0x00c7 }
            r3.append(r4)     // Catch:{ all -> 0x00c7 }
            r3.append(r11)     // Catch:{ all -> 0x00c7 }
            java.lang.String r2 = r3.toString()     // Catch:{ all -> 0x00c7 }
        L_0x0095:
            r5[r1] = r2     // Catch:{ all -> 0x00c7 }
            int r1 = r1 + 1
            goto L_0x0014
        L_0x009b:
            com.mbridge.msdk.foundation.same.report.metrics.e r11 = new com.mbridge.msdk.foundation.same.report.metrics.e     // Catch:{ Exception -> 0x00bb }
            r11.<init>()     // Catch:{ Exception -> 0x00bb }
            java.lang.String r0 = "type"
            java.lang.Integer r10 = java.lang.Integer.valueOf(r10)     // Catch:{ Exception -> 0x00bb }
            r11.a(r0, r10)     // Catch:{ Exception -> 0x00bb }
            com.mbridge.msdk.foundation.same.report.metrics.d r10 = com.mbridge.msdk.foundation.same.report.metrics.d.b()     // Catch:{ Exception -> 0x00bb }
            java.lang.String r0 = "2000144"
            r10.a((java.lang.String) r0, (com.mbridge.msdk.foundation.entity.CampaignEx) r9, (com.mbridge.msdk.foundation.same.report.metrics.e) r11)     // Catch:{ Exception -> 0x00bb }
            com.mbridge.msdk.foundation.same.report.metrics.d r10 = com.mbridge.msdk.foundation.same.report.metrics.d.b()     // Catch:{ Exception -> 0x00bb }
            java.lang.String r0 = "2000147"
            r10.a((java.lang.String) r0, (com.mbridge.msdk.foundation.entity.CampaignEx) r9, (com.mbridge.msdk.foundation.same.report.metrics.e) r11)     // Catch:{ Exception -> 0x00bb }
        L_0x00bb:
            java.lang.String r4 = r9.getCampaignUnitId()     // Catch:{ all -> 0x00c7 }
            r6 = 0
            r7 = 1
            r2 = r8
            r3 = r9
            com.mbridge.msdk.click.a.a((android.content.Context) r2, (com.mbridge.msdk.foundation.entity.CampaignEx) r3, (java.lang.String) r4, (java.lang.String[]) r5, (boolean) r6, (boolean) r7)     // Catch:{ all -> 0x00c7 }
            goto L_0x00ce
        L_0x00c7:
            java.lang.String r8 = "VideoViewReport"
            java.lang.String r9 = "reportEndcardshowData error"
            com.mbridge.msdk.foundation.tools.o0.b(r8, r9)
        L_0x00ce:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mbridge.msdk.video.module.report.b.a(android.content.Context, com.mbridge.msdk.foundation.entity.CampaignEx, int, int):void");
    }

    public static void a(Context context, CampaignEx campaignEx, int i, int i2, int i3) {
        String str;
        CampaignEx campaignEx2 = campaignEx;
        int i4 = i3;
        if (i2 != 0 && context != null && campaignEx2 != null) {
            try {
                List<Map<Integer, String>> o = campaignEx.getNativeVideoTracking().o();
                int i5 = ((i + 1) * 100) / i2;
                if (o != null) {
                    int i6 = 0;
                    int i7 = 0;
                    while (i6 < o.size()) {
                        Map map = o.get(i6);
                        if (map != null && map.size() > 0) {
                            Iterator it2 = map.entrySet().iterator();
                            int i8 = i6;
                            while (it2.hasNext()) {
                                Map.Entry entry = (Map.Entry) it2.next();
                                Integer num = (Integer) entry.getKey();
                                int intValue = num.intValue();
                                String str2 = (String) entry.getValue();
                                if (campaignEx.getSpareOfferFlag() == 1) {
                                    str = str2 + "&to=1&cbt=" + campaignEx.getCbt() + "&tmorl=" + i4;
                                } else {
                                    str = str2 + "&to=0&cbt=" + campaignEx.getCbt() + "&tmorl=" + i4;
                                }
                                if (intValue <= i5 && !TextUtils.isEmpty(str)) {
                                    String[] strArr = {str};
                                    if (i7 < 1) {
                                        i7++;
                                        try {
                                            e eVar = new e();
                                            eVar.a("percent", num);
                                            d.b().a("2000140", campaignEx, eVar);
                                        } catch (Exception unused) {
                                        }
                                    }
                                    int i9 = i7;
                                    a.a(context, campaignEx, campaignEx.getCampaignUnitId(), strArr, false, true);
                                    it2.remove();
                                    o.remove(i8);
                                    i8--;
                                    i7 = i9;
                                }
                            }
                            i6 = i8;
                        }
                        i6++;
                    }
                }
            } catch (Throwable unused2) {
                o0.b("VideoViewReport", "reportPlayPercentageData error");
            }
        }
    }

    public static void a(CampaignEx campaignEx, Map<Integer, String> map, String str, int i) {
        if (campaignEx != null && map != null) {
            try {
                if (map.size() > 0) {
                    Iterator<Map.Entry<Integer, String>> it2 = map.entrySet().iterator();
                    while (it2.hasNext()) {
                        Map.Entry next = it2.next();
                        String str2 = (String) next.getValue();
                        if (i == ((Integer) next.getKey()).intValue() && !TextUtils.isEmpty(str2)) {
                            a.a(c.m().d(), campaignEx, str, str2, false, false);
                            it2.remove();
                        }
                    }
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    public static void a(CampaignEx campaignEx, String str) {
        if (campaignEx != null) {
            try {
                if (campaignEx.getAdUrlList() != null && campaignEx.getAdUrlList().size() > 0) {
                    for (String next : campaignEx.getAdUrlList()) {
                        if (!TextUtils.isEmpty(next)) {
                            a.a(c.m().d(), campaignEx, str, next, false, false);
                        }
                    }
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    public static void a(CampaignEx campaignEx, com.mbridge.msdk.videocommon.entity.c cVar, String str, String str2, String str3) {
        if (campaignEx != null && cVar != null) {
            try {
                com.mbridge.msdk.video.module.request.b bVar = new com.mbridge.msdk.video.module.request.b(c.m().d());
                com.mbridge.msdk.foundation.same.net.wrapper.e eVar = new com.mbridge.msdk.foundation.same.net.wrapper.e();
                eVar.a("user_id", i0.b(str2));
                eVar.a("cb_type", "1");
                eVar.a(CampaignEx.JSON_KEY_REWARD_NAME, cVar.c());
                eVar.a(CampaignEx.JSON_KEY_REWARD_AMOUNT, cVar.a() + "");
                eVar.a(MBridgeConstans.PROPERTIES_UNIT_ID, str);
                eVar.a("click_id", campaignEx.getRequestIdNotice());
                if (!TextUtils.isEmpty(str3)) {
                    eVar.a("extra", str3);
                }
                bVar.addExtraParams("", eVar);
                String a2 = a(campaignEx.getHost() + "/addReward?", eVar);
                StringBuilder sb = new StringBuilder("rewardUrl:");
                sb.append(a2);
                o0.b("VideoViewReport", sb.toString());
                a.a(c.m().d(), campaignEx, campaignEx.getCampaignUnitId(), a2, false, false);
            } catch (Throwable th) {
                o0.b("VideoViewReport", th.getMessage(), th);
            }
        }
    }

    private static String a(String str, com.mbridge.msdk.foundation.same.net.wrapper.e eVar) {
        if (eVar != null) {
            String trim = eVar.b().trim();
            if (!TextUtils.isEmpty(trim)) {
                String str2 = "?";
                if (!str.endsWith(str2) && !str.endsWith(d9.i.c)) {
                    if (str.contains(str2)) {
                        str2 = d9.i.c;
                    }
                    str = str.concat(str2);
                }
                return C2371HISPj7KHQ7.OyIbF7L6XB(str, trim);
            }
        }
        return "";
    }
}
