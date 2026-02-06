package com.mbridge.msdk.foundation.cache;

import android.text.TextUtils;
import com.mbridge.msdk.foundation.db.c;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.entity.j;
import com.mbridge.msdk.foundation.tools.i0;
import com.mbridge.msdk.foundation.tools.o0;
import com.mbridge.msdk.foundation.tools.z0;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import org.json.JSONArray;
import org.json.JSONObject;

public class a {
    private static String e = "BaseCandidateCache";
    public static int f = 4;
    protected c a;

    /* renamed from: b  reason: collision with root package name */
    private JSONArray f5521b;
    private JSONObject c;
    private String d;

    /* renamed from: com.mbridge.msdk.foundation.cache.a$a  reason: collision with other inner class name */
    public class C0166a implements Comparator<b> {
        public C0166a() {
        }

        /* renamed from: a */
        public int compare(b bVar, b bVar2) {
            return Double.compare(bVar.f5522b, bVar2.f5522b);
        }
    }

    public static class b {
        /* access modifiers changed from: private */
        public b a;
        /* access modifiers changed from: private */

        /* renamed from: b  reason: collision with root package name */
        public double f5522b;

        public b(double d, b bVar) {
            this.f5522b = d;
            this.a = bVar;
        }

        public b a() {
            return this.a;
        }
    }

    public void a(int i) {
        c cVar = this.a;
        if (cVar != null) {
            cVar.a(this.d, i);
            a(f, 1, (List<CampaignEx>) null, true, "", "", i, this.d);
        }
    }

    public double b(String str) {
        c a2 = a(str);
        if (!(a2 == null || a2.g() == c.k || a2.g() == c.i)) {
            try {
                String[] split = i0.a(str.split("_")[3]).split("\\|");
                if (split.length > 0) {
                    return Double.parseDouble(split[0]);
                }
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
        return -1.0d;
    }

    public JSONObject c(String str) {
        JSONArray jSONArray = this.f5521b;
        if (jSONArray == null) {
            return null;
        }
        if (jSONArray.length() <= 1) {
            return this.f5521b.optJSONObject(0);
        }
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        for (int i = 0; i < this.f5521b.length(); i++) {
            try {
                JSONObject optJSONObject = this.f5521b.optJSONObject(i);
                if (optJSONObject != null && str.equals(optJSONObject.getString("g"))) {
                    this.c = optJSONObject;
                    return optJSONObject;
                }
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
        return null;
    }

    public String d(String str) {
        c a2 = a(str);
        if (!(a2 == null || a2.g() == c.k || a2.g() == c.i)) {
            String[] split = i0.a(str.split("_")[3]).split("\\|");
            if (split.length > 1) {
                return split[1];
            }
        }
        return "";
    }

    public void e(String str) {
        this.d = str;
    }

    public c a(String str) {
        c cVar = new c();
        if (TextUtils.isEmpty(str) || str.split("_").length <= 3 || TextUtils.isEmpty(str.split("_")[3])) {
            cVar.d("bid token exception");
            cVar.a(c.i);
            return cVar;
        }
        JSONArray jSONArray = this.f5521b;
        if (jSONArray == null || jSONArray.length() == 0) {
            cVar.d("config is empty");
            cVar.a(c.i);
            return cVar;
        }
        String a2 = i0.a(str.split("_")[3]);
        if (TextUtils.isEmpty(a2)) {
            cVar.d("bid token exception:decode error");
            cVar.a(c.i);
            return cVar;
        }
        String[] split = a2.split("\\|");
        if (split.length == 0) {
            cVar.d("bid token can not get bid price");
            cVar.a(c.i);
            return cVar;
        }
        if (split.length > 0) {
            try {
                Double.parseDouble(split[0]);
            } catch (Exception unused) {
                cVar.d("bid token can not cast bid price");
                cVar.a(c.i);
                return cVar;
            }
        }
        if (TextUtils.isEmpty(this.d)) {
            cVar.d("unitId is empty");
            cVar.a(c.k);
        }
        return cVar;
    }

    private List<Map<Integer, String>> b(List<Map<Integer, String>> list, int i, String str, String str2) {
        if (list == null || list.size() == 0) {
            return list;
        }
        ArrayList arrayList = new ArrayList();
        for (int i2 = 0; i2 < list.size(); i2++) {
            Map map = list.get(i2);
            if (map != null && map.size() > 0) {
                for (Map.Entry entry : map.entrySet()) {
                    map.put((Integer) entry.getKey(), a((String) entry.getValue(), i, str, str2));
                }
                arrayList.add(map);
            }
        }
        return arrayList;
    }

    public void a(JSONArray jSONArray) {
        this.f5521b = jSONArray;
    }

    public void a(List<CampaignEx> list, com.mbridge.msdk.foundation.same.report.metrics.c cVar, String str, int i, String str2, int i2, double d2) {
        if (list != null) {
            try {
                if (list.size() > 0) {
                    for (int i3 = 0; i3 < list.size(); i3++) {
                        CampaignEx campaignEx = list.get(i3);
                        campaignEx.setReadyState(0);
                        if (cVar != null) {
                            campaignEx.setNLRid(cVar.o());
                        }
                        campaignEx.setNRid(str);
                        campaignEx.setReasond(str2);
                        campaignEx.setTyped(i);
                        String b2 = i0.b(d2 + "");
                        campaignEx.setNoticeUrl(a(campaignEx.getNoticeUrl(), i2, str, b2));
                        campaignEx.setClickURL(a(campaignEx.getClickURL(), i2, str, b2));
                        campaignEx.setImpressionURL(a(campaignEx.getImpressionURL(), i2, str, b2));
                        campaignEx.setOnlyImpressionURL(a(campaignEx.getOnlyImpressionURL(), i2, str, b2));
                        campaignEx.setAdvImp(a(campaignEx.getAdvImpList(), i2, str, b2));
                        j nativeVideoTracking = campaignEx.getNativeVideoTracking();
                        if (nativeVideoTracking != null) {
                            nativeVideoTracking.d(a(nativeVideoTracking.d(), i2, str, b2));
                            nativeVideoTracking.c(a(nativeVideoTracking.c(), i2, str, b2));
                            nativeVideoTracking.k(a(nativeVideoTracking.k(), i2, str, b2));
                            nativeVideoTracking.s(a(nativeVideoTracking.t(), i2, str, b2));
                            nativeVideoTracking.a(a(nativeVideoTracking.a(), i2, str, b2));
                            nativeVideoTracking.b(a(nativeVideoTracking.b(), i2, str, b2));
                            nativeVideoTracking.e(a(nativeVideoTracking.e(), i2, str, b2));
                            nativeVideoTracking.t(a(nativeVideoTracking.u(), i2, str, b2));
                            nativeVideoTracking.u(a(nativeVideoTracking.u(), i2, str, b2));
                            nativeVideoTracking.v(a(nativeVideoTracking.w(), i2, str, b2));
                            nativeVideoTracking.f(a(nativeVideoTracking.f(), i2, str, b2));
                            nativeVideoTracking.g(a(nativeVideoTracking.g(), i2, str, b2));
                            nativeVideoTracking.h(a(nativeVideoTracking.h(), i2, str, b2));
                            nativeVideoTracking.i(a(nativeVideoTracking.i(), i2, str, b2));
                            nativeVideoTracking.j(a(nativeVideoTracking.j(), i2, str, b2));
                            nativeVideoTracking.l(a(nativeVideoTracking.l(), i2, str, b2));
                            nativeVideoTracking.q(a(nativeVideoTracking.r(), i2, str, b2));
                            nativeVideoTracking.m(a(nativeVideoTracking.m(), i2, str, b2));
                            nativeVideoTracking.r(a(nativeVideoTracking.s(), i2, str, b2));
                            nativeVideoTracking.n(a(nativeVideoTracking.n(), i2, str, b2));
                            nativeVideoTracking.a(b(nativeVideoTracking.o(), i2, str, b2));
                            nativeVideoTracking.p(a(nativeVideoTracking.q(), i2, str, b2));
                            nativeVideoTracking.o(a(nativeVideoTracking.p(), i2, str, b2));
                            campaignEx.setNativeVideoTracking(nativeVideoTracking);
                            campaignEx.setNativeVideoTrackingString(CampaignEx.object2TrackingStr(nativeVideoTracking));
                        }
                        campaignEx.setPv_urls(a(campaignEx.getPv_urls(), i2, str, b2));
                    }
                }
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
    }

    public c a() {
        c cVar = new c();
        try {
            JSONArray jSONArray = this.f5521b;
            if (jSONArray != null) {
                if (jSONArray.length() != 0) {
                    if (this.a == null) {
                        cVar.d("db error");
                        cVar.a(c.k);
                        return cVar;
                    }
                    return cVar;
                }
            }
            cVar.d("setting config is null");
            cVar.a(c.i);
            return cVar;
        } catch (Exception unused) {
            cVar.d("checkConfigAndDB exception");
            cVar.a(c.k);
        }
    }

    public List<b> a(int i, long j) {
        if (i >= 0) {
            a(i);
        }
        c cVar = this.a;
        if (cVar != null) {
            return cVar.a(this.d, j);
        }
        return null;
    }

    public void a(List<b> list, int i) {
        if (list != null) {
            try {
                if (list.size() > 0) {
                    Collections.sort(list, new C0166a());
                    int size = list.size() - i;
                    if (size > 0) {
                        List<b> subList = list.subList(0, size);
                        if (this.a != null && subList.size() > 0) {
                            for (int i2 = 0; i2 < subList.size(); i2++) {
                                b b2 = subList.get(i2).a;
                                this.a.a(this.d, b2.e(), b2.d());
                                a(f, 1, (List<CampaignEx>) null, true, b2.e(), b2.d(), -1, this.d);
                            }
                        }
                    }
                }
            } catch (Exception e2) {
                o0.a(e, (Throwable) e2);
            }
        }
    }

    private String a(String str, int i, String str2, String str3) {
        if (TextUtils.isEmpty(str) || str.contains("ca_sce") || str.contains("real_rid") || str.contains("real_bp")) {
            return str;
        }
        if (z0.c(str) > 0) {
            StringBuilder sb = new StringBuilder();
            sb.append(str);
            sb.append("&ca_sce=");
            sb.append(i);
            sb.append("&real_rid=");
            sb.append(str2);
            return C2371HISPj7KHQ7.OooO0oO(sb, "&real_bp=", str3);
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append(str);
        sb2.append("?ca_sce=");
        sb2.append(i);
        sb2.append("&real_rid=");
        sb2.append(str2);
        return C2371HISPj7KHQ7.OooO0oO(sb2, "&real_bp=", str3);
    }

    private String a(Map<Integer, String> map, int i, String str, String str2) {
        if (map == null || map.size() == 0) {
            return null;
        }
        JSONArray jSONArray = new JSONArray();
        try {
            for (Map.Entry next : map.entrySet()) {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put(CampaignEx.JSON_AD_IMP_KEY, next.getKey());
                jSONObject.put("url", a((String) next.getValue(), i, str, str2));
                jSONArray.put(jSONObject);
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
        if (jSONArray.length() == 0) {
            return null;
        }
        return jSONArray.toString();
    }

    private String[] a(String[] strArr, int i, String str, String str2) {
        if (strArr == null || strArr.length == 0) {
            return strArr;
        }
        String[] strArr2 = new String[strArr.length];
        for (int i2 = 0; i2 < strArr.length; i2++) {
            strArr2[i2] = a(strArr[i2], i, str, str2);
        }
        return strArr2;
    }

    private List<String> a(List<String> list, int i, String str, String str2) {
        if (list == null || list.size() == 0) {
            return list;
        }
        ArrayList arrayList = new ArrayList();
        for (int i2 = 0; i2 < list.size(); i2++) {
            arrayList.add(a(list.get(i2), i, str, str2));
        }
        return arrayList;
    }

    public long a(List<CampaignEx> list, String str) {
        if (list == null || list.size() == 0) {
            return 0;
        }
        String ecppv = list.get(0).getEcppv();
        if (TextUtils.isEmpty(ecppv)) {
            return 0;
        }
        String a2 = i0.a(ecppv);
        if (TextUtils.isEmpty(a2)) {
            return 0;
        }
        try {
            if (Double.parseDouble(a2) <= 0.0d) {
                return 0;
            }
            JSONObject c2 = c(d(str));
            int i = 20;
            if (c2 != null) {
                i = c2.optInt("max_cache_num", 20);
            }
            c cVar = this.a;
            if (cVar == null || i <= 0) {
                return -1;
            }
            return cVar.a(list, this.d);
        } catch (Exception e2) {
            e2.printStackTrace();
            return -1;
        }
    }

    public void a(String str, String str2, int i, String str3) {
        try {
            if (this.a == null || TextUtils.isEmpty(str3)) {
                return;
            }
            if (i == 1) {
                this.a.a(str2, str, this.d, i);
                a(f, 3, (List<CampaignEx>) null, true, str2, str, -1, this.d);
            } else if (i == 2) {
                this.a.a(this.d, str2, str);
                a(f, 1, (List<CampaignEx>) null, true, str2, str, -1, this.d);
            } else if (i == 3) {
                this.a.b(str2, str, this.d);
                a(f, 4, (List<CampaignEx>) null, true, str2, str, -1, this.d);
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    /* JADX WARNING: type inference failed for: r10v0 */
    /* JADX WARNING: type inference failed for: r10v1 */
    /* JADX WARNING: type inference failed for: r10v13 */
    /* JADX WARNING: type inference failed for: r10v31 */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Removed duplicated region for block: B:65:0x0188 A[Catch:{ Exception -> 0x002c }] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void a(int r17, int r18, java.util.List<com.mbridge.msdk.foundation.entity.CampaignEx> r19, boolean r20, java.lang.String r21, java.lang.String r22, int r23, java.lang.String r24) {
        /*
            r16 = this;
            r1 = r16
            r0 = r18
            r2 = r19
            r3 = r24
            java.lang.String r4 = "m_candidate_db"
            java.lang.String r5 = ""
            com.mbridge.msdk.foundation.same.report.metrics.e r6 = new com.mbridge.msdk.foundation.same.report.metrics.e
            r6.<init>()
            java.lang.String r7 = "type"
            java.lang.StringBuilder r8 = new java.lang.StringBuilder     // Catch:{ Exception -> 0x002c }
            r8.<init>()     // Catch:{ Exception -> 0x002c }
            r8.append(r0)     // Catch:{ Exception -> 0x002c }
            r8.append(r5)     // Catch:{ Exception -> 0x002c }
            java.lang.String r8 = r8.toString()     // Catch:{ Exception -> 0x002c }
            r6.a(r7, r8)     // Catch:{ Exception -> 0x002c }
            java.lang.String r7 = "result"
            if (r20 == 0) goto L_0x002f
            java.lang.String r8 = "1"
            goto L_0x0031
        L_0x002c:
            r0 = move-exception
            goto L_0x019b
        L_0x002f:
            java.lang.String r8 = "2"
        L_0x0031:
            r6.a(r7, r8)     // Catch:{ Exception -> 0x002c }
            java.lang.String r7 = "max_usage_limit"
            java.lang.StringBuilder r8 = new java.lang.StringBuilder     // Catch:{ Exception -> 0x002c }
            r8.<init>()     // Catch:{ Exception -> 0x002c }
            r9 = r23
            r8.append(r9)     // Catch:{ Exception -> 0x002c }
            r8.append(r5)     // Catch:{ Exception -> 0x002c }
            java.lang.String r8 = r8.toString()     // Catch:{ Exception -> 0x002c }
            r6.a(r7, r8)     // Catch:{ Exception -> 0x002c }
            java.lang.String r7 = "unit_id"
            java.lang.StringBuilder r8 = new java.lang.StringBuilder     // Catch:{ Exception -> 0x002c }
            r8.<init>()     // Catch:{ Exception -> 0x002c }
            r8.append(r3)     // Catch:{ Exception -> 0x002c }
            r8.append(r5)     // Catch:{ Exception -> 0x002c }
            java.lang.String r8 = r8.toString()     // Catch:{ Exception -> 0x002c }
            r6.a(r7, r8)     // Catch:{ Exception -> 0x002c }
            java.lang.String r7 = "scene"
            java.lang.String r8 = "db"
            r6.a(r7, r8)     // Catch:{ Exception -> 0x002c }
            org.json.JSONObject r7 = r1.c     // Catch:{ Exception -> 0x002c }
            if (r7 == 0) goto L_0x0072
            java.lang.String r8 = "config"
            java.lang.String r7 = r7.toString()     // Catch:{ Exception -> 0x002c }
            r6.a(r8, r7)     // Catch:{ Exception -> 0x002c }
        L_0x0072:
            java.lang.String r7 = "lrid"
            java.lang.String r8 = "rid"
            r10 = 1
            if (r0 != r10) goto L_0x0116
            boolean r0 = android.text.TextUtils.isEmpty(r22)     // Catch:{ Exception -> 0x002c }
            if (r0 == 0) goto L_0x0116
            com.mbridge.msdk.foundation.db.c r0 = r1.a     // Catch:{ Exception -> 0x002c }
            if (r0 == 0) goto L_0x0116
            r10 = -1
            r11 = -1
            java.util.List r0 = r0.a((java.lang.String) r3, (int) r10, (long) r11)     // Catch:{ JSONException -> 0x0101 }
            org.json.JSONArray r10 = new org.json.JSONArray     // Catch:{ JSONException -> 0x0101 }
            r10.<init>()     // Catch:{ JSONException -> 0x0101 }
            if (r0 == 0) goto L_0x0108
            int r11 = r0.size()     // Catch:{ JSONException -> 0x0101 }
            if (r11 <= 0) goto L_0x0108
            r11 = 0
        L_0x0098:
            int r12 = r0.size()     // Catch:{ JSONException -> 0x0101 }
            if (r11 >= r12) goto L_0x0108
            java.lang.Object r12 = r0.get(r11)     // Catch:{ JSONException -> 0x0101 }
            com.mbridge.msdk.foundation.cache.b r12 = (com.mbridge.msdk.foundation.cache.b) r12     // Catch:{ JSONException -> 0x0101 }
            if (r12 == 0) goto L_0x0103
            org.json.JSONObject r13 = new org.json.JSONObject     // Catch:{ JSONException -> 0x0101 }
            r13.<init>()     // Catch:{ JSONException -> 0x0101 }
            java.lang.String r14 = r12.e()     // Catch:{ JSONException -> 0x0101 }
            r13.put(r8, r14)     // Catch:{ JSONException -> 0x0101 }
            java.lang.String r14 = "ts"
            r18 = r10
            long r9 = r12.h()     // Catch:{ JSONException -> 0x0101 }
            r13.put(r14, r9)     // Catch:{ JSONException -> 0x0101 }
            java.lang.String r9 = r12.d()     // Catch:{ JSONException -> 0x0101 }
            r13.put(r7, r9)     // Catch:{ JSONException -> 0x0101 }
            java.lang.String r9 = "ecppv"
            java.lang.StringBuilder r10 = new java.lang.StringBuilder     // Catch:{ JSONException -> 0x0101 }
            r10.<init>()     // Catch:{ JSONException -> 0x0101 }
            double r14 = r12.b()     // Catch:{ JSONException -> 0x0101 }
            r10.append(r14)     // Catch:{ JSONException -> 0x0101 }
            r10.append(r5)     // Catch:{ JSONException -> 0x0101 }
            java.lang.String r10 = r10.toString()     // Catch:{ JSONException -> 0x0101 }
            java.lang.String r10 = com.mbridge.msdk.foundation.tools.i0.b(r10)     // Catch:{ JSONException -> 0x0101 }
            r13.put(r9, r10)     // Catch:{ JSONException -> 0x0101 }
            java.lang.String r9 = "state"
            int r10 = r12.g()     // Catch:{ JSONException -> 0x0101 }
            r13.put(r9, r10)     // Catch:{ JSONException -> 0x0101 }
            java.lang.String r9 = "showCount"
            int r10 = r12.f()     // Catch:{ JSONException -> 0x0101 }
            r13.put(r9, r10)     // Catch:{ JSONException -> 0x0101 }
            java.lang.String r9 = "interval_ts"
            long r14 = r12.c()     // Catch:{ JSONException -> 0x0101 }
            r13.put(r9, r14)     // Catch:{ JSONException -> 0x0101 }
            r9 = r18
            r9.put(r13)     // Catch:{ JSONException -> 0x0101 }
            goto L_0x0104
        L_0x0101:
            r0 = move-exception
            goto L_0x0113
        L_0x0103:
            r9 = r10
        L_0x0104:
            int r11 = r11 + 1
            r10 = r9
            goto L_0x0098
        L_0x0108:
            r9 = r10
            java.lang.String r0 = "cache"
            java.lang.String r5 = r9.toString()     // Catch:{ JSONException -> 0x0101 }
            r6.a(r0, r5)     // Catch:{ JSONException -> 0x0101 }
            goto L_0x0116
        L_0x0113:
            r0.printStackTrace()     // Catch:{ Exception -> 0x002c }
        L_0x0116:
            r5 = 0
            if (r2 == 0) goto L_0x017c
            int r0 = r19.size()     // Catch:{ Exception -> 0x002c }
            if (r0 <= 0) goto L_0x017c
            org.json.JSONArray r0 = new org.json.JSONArray     // Catch:{ JSONException -> 0x013a }
            r0.<init>()     // Catch:{ JSONException -> 0x013a }
            r9 = 0
            java.lang.Object r10 = r2.get(r9)     // Catch:{ JSONException -> 0x013a }
            com.mbridge.msdk.foundation.entity.CampaignEx r10 = (com.mbridge.msdk.foundation.entity.CampaignEx) r10     // Catch:{ JSONException -> 0x013a }
            if (r10 == 0) goto L_0x013e
            java.lang.String r10 = r10.getCurrentLocalRid()     // Catch:{ JSONException -> 0x013a }
            com.mbridge.msdk.foundation.same.report.metrics.d r11 = com.mbridge.msdk.foundation.same.report.metrics.d.b()     // Catch:{ JSONException -> 0x0167 }
            com.mbridge.msdk.foundation.same.report.metrics.c r5 = r11.a((java.lang.String) r10)     // Catch:{ JSONException -> 0x0167 }
            goto L_0x0140
        L_0x013a:
            r0 = move-exception
            r10 = r22
            goto L_0x0178
        L_0x013e:
            r10 = r22
        L_0x0140:
            int r11 = r19.size()     // Catch:{ JSONException -> 0x0167 }
            if (r9 >= r11) goto L_0x016c
            java.lang.Object r11 = r2.get(r9)     // Catch:{ JSONException -> 0x0167 }
            com.mbridge.msdk.foundation.entity.CampaignEx r11 = (com.mbridge.msdk.foundation.entity.CampaignEx) r11     // Catch:{ JSONException -> 0x0167 }
            if (r11 == 0) goto L_0x0169
            org.json.JSONObject r12 = new org.json.JSONObject     // Catch:{ JSONException -> 0x0167 }
            r12.<init>()     // Catch:{ JSONException -> 0x0167 }
            java.lang.String r13 = r11.getRequestId()     // Catch:{ JSONException -> 0x0167 }
            r12.put(r8, r13)     // Catch:{ JSONException -> 0x0167 }
            java.lang.String r13 = "rid_n"
            java.lang.String r11 = r11.getRequestIdNotice()     // Catch:{ JSONException -> 0x0167 }
            r12.put(r13, r11)     // Catch:{ JSONException -> 0x0167 }
            r0.put(r12)     // Catch:{ JSONException -> 0x0167 }
            goto L_0x0169
        L_0x0167:
            r0 = move-exception
            goto L_0x0178
        L_0x0169:
            int r9 = r9 + 1
            goto L_0x0140
        L_0x016c:
            java.lang.String r2 = "c_info"
            java.lang.String r0 = r0.toString()     // Catch:{ JSONException -> 0x0167 }
            r6.a(r2, r0)     // Catch:{ JSONException -> 0x0167 }
        L_0x0175:
            r2 = r21
            goto L_0x0180
        L_0x0178:
            r0.printStackTrace()     // Catch:{ Exception -> 0x002c }
            goto L_0x0175
        L_0x017c:
            r2 = r21
            r10 = r22
        L_0x0180:
            r6.a(r8, r2)     // Catch:{ Exception -> 0x002c }
            r6.a(r7, r10)     // Catch:{ Exception -> 0x002c }
            if (r5 != 0) goto L_0x018d
            com.mbridge.msdk.foundation.same.report.metrics.c r5 = new com.mbridge.msdk.foundation.same.report.metrics.c     // Catch:{ Exception -> 0x002c }
            r5.<init>()     // Catch:{ Exception -> 0x002c }
        L_0x018d:
            r5.m(r3)     // Catch:{ Exception -> 0x002c }
            r5.a(r4, r6)     // Catch:{ Exception -> 0x002c }
            com.mbridge.msdk.foundation.same.report.metrics.d r0 = com.mbridge.msdk.foundation.same.report.metrics.d.b()     // Catch:{ Exception -> 0x002c }
            r0.a((java.lang.String) r4, (com.mbridge.msdk.foundation.same.report.metrics.c) r5)     // Catch:{ Exception -> 0x002c }
            goto L_0x019e
        L_0x019b:
            r0.printStackTrace()
        L_0x019e:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mbridge.msdk.foundation.cache.a.a(int, int, java.util.List, boolean, java.lang.String, java.lang.String, int, java.lang.String):void");
    }
}
