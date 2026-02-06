package com.mbridge.msdk.mbbanner.common.util;

import android.content.Context;
import com.mbridge.msdk.foundation.db.f;
import com.mbridge.msdk.foundation.db.g;
import com.mbridge.msdk.foundation.db.j;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.same.buffer.b;
import com.mbridge.msdk.foundation.same.metadata.a;
import com.mbridge.msdk.foundation.tools.y0;
import com.mbridge.msdk.mbbid.common.BidResponsedEx;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;

public class BannerUtils {
    private static final String TAG = "BannerUtils";
    public static final /* synthetic */ int a = 0;

    private static synchronized List<a> fillIdInList(List<a> list, List<CampaignEx> list2) {
        synchronized (BannerUtils.class) {
            if (list2 != null) {
                try {
                    if (list2.size() > 0) {
                        if (list == null) {
                            list = new ArrayList<>();
                        }
                        for (CampaignEx next : list2) {
                            if (next != null) {
                                a aVar = new a(next.getId(), next.getCreativeId());
                                if (list.size() >= 20) {
                                    list.remove(0);
                                }
                                list.add(aVar);
                            }
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return list;
    }

    public static String getCloseIds(String str) {
        List list;
        try {
            Map<String, List<a>> map = b.f5566b;
            if (map != null && y0.b(str) && map.containsKey(str) && (list = map.get(str)) != null && list.size() > 0) {
                JSONArray jSONArray = new JSONArray();
                for (int i = 0; i < list.size(); i++) {
                    JSONObject jSONObject = new JSONObject();
                    a aVar = (a) list.get(i);
                    jSONObject.put(BidResponsedEx.KEY_CID, aVar.a());
                    jSONObject.put("crid", aVar.b());
                    jSONArray.put(jSONObject);
                }
                return jSONArray.toString();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return "";
    }

    public static void inserCloseId(String str, List<CampaignEx> list) {
        Map<String, List<a>> map = b.f5566b;
        if (map != null && list != null && list.size() > 0) {
            if (y0.b(str)) {
                if (map.containsKey(str)) {
                    map.put(str, fillIdInList(map.get(str), list));
                } else {
                    map.put(str, fillIdInList(new ArrayList(), list));
                }
            }
            b.f5566b = map;
        }
    }

    /* JADX WARNING: Can't wrap try/catch for region: R(3:45|43|42) */
    /* JADX WARNING: Missing exception handler attribute for start block: B:42:0x011c */
    /* JADX WARNING: Removed duplicated region for block: B:45:0x0122 A[Catch:{ JSONException -> 0x0130 }, LOOP:1: B:42:0x011c->B:45:0x0122, LOOP_END] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static com.mbridge.msdk.foundation.entity.CampaignEx managerCampaignEX(java.lang.String r7, com.mbridge.msdk.foundation.entity.CampaignEx r8) {
        /*
            java.lang.String r0 = "deep_link"
            boolean r1 = android.text.TextUtils.isEmpty(r7)
            if (r1 == 0) goto L_0x0009
            return r8
        L_0x0009:
            boolean r1 = android.text.TextUtils.isEmpty(r7)
            if (r1 == 0) goto L_0x0015
            if (r8 == 0) goto L_0x0012
            goto L_0x0015
        L_0x0012:
            r8 = 0
            goto L_0x0148
        L_0x0015:
            java.lang.String r1 = "notice"
            boolean r1 = r7.contains(r1)
            java.lang.String r2 = "unitId"
            if (r1 != 0) goto L_0x0104
            org.json.JSONObject r0 = com.mbridge.msdk.foundation.entity.CampaignEx.campaignToJsonObject(r8)     // Catch:{ JSONException -> 0x0148 }
            com.mbridge.msdk.foundation.entity.CampaignEx r1 = com.mbridge.msdk.foundation.entity.CampaignEx.parseCampaignWithBackData(r0)     // Catch:{ JSONException -> 0x0148 }
            if (r1 != 0) goto L_0x002a
            r1 = r8
        L_0x002a:
            boolean r3 = android.text.TextUtils.isEmpty(r7)     // Catch:{ JSONException -> 0x0148 }
            if (r3 != 0) goto L_0x0102
            java.lang.String r0 = r0.optString(r2)     // Catch:{ JSONException -> 0x0148 }
            boolean r2 = android.text.TextUtils.isEmpty(r0)     // Catch:{ JSONException -> 0x0148 }
            if (r2 != 0) goto L_0x003d
            r1.setCampaignUnitId(r0)     // Catch:{ JSONException -> 0x0148 }
        L_0x003d:
            org.json.JSONObject r0 = new org.json.JSONObject     // Catch:{ JSONException -> 0x0148 }
            r0.<init>(r7)     // Catch:{ JSONException -> 0x0148 }
            java.lang.String r7 = com.mbridge.msdk.foundation.same.a.j     // Catch:{ JSONException -> 0x0148 }
            org.json.JSONObject r7 = r0.optJSONObject(r7)     // Catch:{ JSONException -> 0x0148 }
            if (r7 == 0) goto L_0x0089
            com.mbridge.msdk.foundation.controller.c r0 = com.mbridge.msdk.foundation.controller.c.m()     // Catch:{ JSONException -> 0x0148 }
            android.content.Context r0 = r0.d()     // Catch:{ JSONException -> 0x0148 }
            java.lang.String r2 = com.mbridge.msdk.foundation.same.a.h     // Catch:{ JSONException -> 0x0148 }
            java.lang.String r2 = r7.getString(r2)     // Catch:{ JSONException -> 0x0148 }
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)     // Catch:{ JSONException -> 0x0148 }
            int r2 = r2.intValue()     // Catch:{ JSONException -> 0x0148 }
            float r2 = (float) r2     // Catch:{ JSONException -> 0x0148 }
            int r0 = com.mbridge.msdk.foundation.tools.t0.a((android.content.Context) r0, (float) r2)     // Catch:{ JSONException -> 0x0148 }
            java.lang.String r0 = java.lang.String.valueOf(r0)     // Catch:{ JSONException -> 0x0148 }
            com.mbridge.msdk.foundation.controller.c r2 = com.mbridge.msdk.foundation.controller.c.m()     // Catch:{ JSONException -> 0x0148 }
            android.content.Context r2 = r2.d()     // Catch:{ JSONException -> 0x0148 }
            java.lang.String r3 = com.mbridge.msdk.foundation.same.a.i     // Catch:{ JSONException -> 0x0148 }
            java.lang.String r3 = r7.getString(r3)     // Catch:{ JSONException -> 0x0148 }
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)     // Catch:{ JSONException -> 0x0148 }
            int r3 = r3.intValue()     // Catch:{ JSONException -> 0x0148 }
            float r3 = (float) r3     // Catch:{ JSONException -> 0x0148 }
            int r2 = com.mbridge.msdk.foundation.tools.t0.a((android.content.Context) r2, (float) r3)     // Catch:{ JSONException -> 0x0148 }
            java.lang.String r2 = java.lang.String.valueOf(r2)     // Catch:{ JSONException -> 0x0148 }
            goto L_0x008c
        L_0x0089:
            java.lang.String r0 = "-999"
            r2 = r0
        L_0x008c:
            java.lang.String r3 = r1.getClickURL()     // Catch:{ JSONException -> 0x0148 }
            java.lang.String r0 = com.mbridge.msdk.click.c.a((java.lang.String) r3, (java.lang.String) r0, (java.lang.String) r2)     // Catch:{ JSONException -> 0x0148 }
            r1.setClickURL(r0)     // Catch:{ JSONException -> 0x0148 }
            java.lang.String r0 = r1.getNoticeUrl()     // Catch:{ JSONException -> 0x0148 }
            if (r7 == 0) goto L_0x0102
            java.util.Iterator r2 = r7.keys()     // Catch:{ JSONException -> 0x0148 }
            java.lang.StringBuilder r3 = new java.lang.StringBuilder     // Catch:{ JSONException -> 0x0148 }
            r3.<init>()     // Catch:{ JSONException -> 0x0148 }
        L_0x00a6:
            boolean r4 = r2.hasNext()     // Catch:{ JSONException -> 0x0148 }
            if (r4 == 0) goto L_0x00f0
            java.lang.String r4 = "&"
            r3.append(r4)     // Catch:{ JSONException -> 0x0148 }
            java.lang.Object r4 = r2.next()     // Catch:{ JSONException -> 0x0148 }
            java.lang.String r4 = (java.lang.String) r4     // Catch:{ JSONException -> 0x0148 }
            java.lang.String r5 = r7.optString(r4)     // Catch:{ JSONException -> 0x0148 }
            java.lang.String r6 = com.mbridge.msdk.foundation.same.a.h     // Catch:{ JSONException -> 0x0148 }
            boolean r6 = r6.equals(r4)     // Catch:{ JSONException -> 0x0148 }
            if (r6 != 0) goto L_0x00cb
            java.lang.String r6 = com.mbridge.msdk.foundation.same.a.i     // Catch:{ JSONException -> 0x0148 }
            boolean r6 = r6.equals(r4)     // Catch:{ JSONException -> 0x0148 }
            if (r6 == 0) goto L_0x00e4
        L_0x00cb:
            com.mbridge.msdk.foundation.controller.c r6 = com.mbridge.msdk.foundation.controller.c.m()     // Catch:{ JSONException -> 0x0148 }
            android.content.Context r6 = r6.d()     // Catch:{ JSONException -> 0x0148 }
            java.lang.Integer r5 = java.lang.Integer.valueOf(r5)     // Catch:{ JSONException -> 0x0148 }
            int r5 = r5.intValue()     // Catch:{ JSONException -> 0x0148 }
            float r5 = (float) r5     // Catch:{ JSONException -> 0x0148 }
            int r5 = com.mbridge.msdk.foundation.tools.t0.a((android.content.Context) r6, (float) r5)     // Catch:{ JSONException -> 0x0148 }
            java.lang.String r5 = java.lang.String.valueOf(r5)     // Catch:{ JSONException -> 0x0148 }
        L_0x00e4:
            r3.append(r4)     // Catch:{ JSONException -> 0x0148 }
            java.lang.String r4 = "="
            r3.append(r4)     // Catch:{ JSONException -> 0x0148 }
            r3.append(r5)     // Catch:{ JSONException -> 0x0148 }
            goto L_0x00a6
        L_0x00f0:
            java.lang.StringBuilder r7 = new java.lang.StringBuilder     // Catch:{ JSONException -> 0x0148 }
            r7.<init>()     // Catch:{ JSONException -> 0x0148 }
            r7.append(r0)     // Catch:{ JSONException -> 0x0148 }
            r7.append(r3)     // Catch:{ JSONException -> 0x0148 }
            java.lang.String r7 = r7.toString()     // Catch:{ JSONException -> 0x0148 }
            r1.setNoticeUrl(r7)     // Catch:{ JSONException -> 0x0148 }
        L_0x0102:
            r8 = r1
            goto L_0x0148
        L_0x0104:
            org.json.JSONObject r1 = com.mbridge.msdk.foundation.entity.CampaignEx.campaignToJsonObject(r8)     // Catch:{ JSONException -> 0x0130 }
            org.json.JSONObject r3 = new org.json.JSONObject     // Catch:{ JSONException -> 0x0130 }
            r3.<init>(r7)     // Catch:{ JSONException -> 0x0130 }
            java.util.Iterator r7 = r3.keys()     // Catch:{ JSONException -> 0x0130 }
            boolean r4 = r3.has(r0)     // Catch:{ Exception -> 0x011c }
            if (r4 != 0) goto L_0x011c
            java.lang.String r4 = ""
            r1.put(r0, r4)     // Catch:{ Exception -> 0x011c }
        L_0x011c:
            boolean r0 = r7.hasNext()     // Catch:{ JSONException -> 0x0130 }
            if (r0 == 0) goto L_0x0132
            java.lang.Object r0 = r7.next()     // Catch:{ JSONException -> 0x0130 }
            java.lang.String r0 = (java.lang.String) r0     // Catch:{ JSONException -> 0x0130 }
            java.lang.String r4 = r3.getString(r0)     // Catch:{ JSONException -> 0x0130 }
            r1.put(r0, r4)     // Catch:{ JSONException -> 0x0130 }
            goto L_0x011c
        L_0x0130:
            r7 = move-exception
            goto L_0x0145
        L_0x0132:
            com.mbridge.msdk.foundation.entity.CampaignEx r7 = com.mbridge.msdk.foundation.entity.CampaignEx.parseCampaignWithBackData(r1)     // Catch:{ JSONException -> 0x0130 }
            java.lang.String r0 = r1.optString(r2)     // Catch:{ JSONException -> 0x0130 }
            boolean r1 = android.text.TextUtils.isEmpty(r0)     // Catch:{ JSONException -> 0x0130 }
            if (r1 != 0) goto L_0x0143
            r7.setCampaignUnitId(r0)     // Catch:{ JSONException -> 0x0130 }
        L_0x0143:
            r8 = r7
            goto L_0x0148
        L_0x0145:
            r7.printStackTrace()
        L_0x0148:
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mbridge.msdk.mbbanner.common.util.BannerUtils.managerCampaignEX(java.lang.String, com.mbridge.msdk.foundation.entity.CampaignEx):com.mbridge.msdk.foundation.entity.CampaignEx");
    }

    public static void uisList(Context context, List<CampaignEx> list) {
        if (context != null && list != null && list.size() != 0) {
            j a2 = j.a((f) g.a(context));
            for (int i = 0; i < list.size(); i++) {
                CampaignEx campaignEx = list.get(i);
                if (a2 != null && !a2.a(campaignEx.getId())) {
                    com.mbridge.msdk.foundation.entity.g gVar = new com.mbridge.msdk.foundation.entity.g();
                    gVar.a(campaignEx.getId());
                    gVar.b(campaignEx.getFca());
                    gVar.c(campaignEx.getFcb());
                    gVar.a(0);
                    gVar.d(0);
                    gVar.a(System.currentTimeMillis());
                    a2.b(gVar);
                }
            }
        }
    }
}
