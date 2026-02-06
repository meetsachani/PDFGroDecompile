package com.mbridge.msdk.mbbid.common;

import android.content.Context;
import android.text.TextUtils;
import com.ironsource.d9;
import com.ironsource.e4;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.controller.c;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.same.DomainNameUtils;
import com.mbridge.msdk.foundation.same.a;
import com.mbridge.msdk.foundation.same.report.metrics.d;
import com.mbridge.msdk.foundation.same.report.metrics.e;
import com.mbridge.msdk.foundation.tools.SameMD5;
import com.mbridge.msdk.foundation.tools.e0;
import com.mbridge.msdk.foundation.tools.f;
import com.mbridge.msdk.foundation.tools.i0;
import com.mbridge.msdk.foundation.tools.j0;
import com.mbridge.msdk.foundation.tools.k0;
import com.mbridge.msdk.foundation.tools.o0;
import com.mbridge.msdk.foundation.tools.r0;
import com.mbridge.msdk.foundation.tools.t0;
import com.mbridge.msdk.foundation.tools.v0;
import com.mbridge.msdk.mbbid.out.BidConstants;
import com.mbridge.msdk.out.MBConfiguration;
import com.mbridge.msdk.setting.g;
import com.mbridge.msdk.setting.h;
import java.util.HashMap;
import java.util.Map;
import oOOO0O0O.OoooOoo.C0810OooO0o;
import org.json.JSONArray;
import org.json.JSONObject;

public class b extends a {
    public static Map<String, String> a = new HashMap();

    /* renamed from: b  reason: collision with root package name */
    public static JSONArray f5697b;

    public static String a(Context context, String str) {
        HashMap hashMap = new HashMap();
        hashMap.put(BidConstants.BID_FILTER_KEY_UNIT_ID, str);
        return a(context, (Map<String, String>) hashMap);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:14:?, code lost:
        r14 = java.lang.System.currentTimeMillis();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:15:0x0051, code lost:
        if (r12 <= 0) goto L_0x009d;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:18:0x0062, code lost:
        if ((r14 - r12) >= (((long) r7.optInt("ttl")) * 1000)) goto L_0x0091;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:21:?, code lost:
        r8 = r7.optDouble("rate");
        r0 = new java.util.Random().nextInt(100);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:23:0x0079, code lost:
        if (r8 == 0.0d) goto L_0x0086;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:25:0x0081, code lost:
        if ((r8 * 100.0d) < ((double) r0)) goto L_0x0086;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:26:0x0083, code lost:
        r0 = 1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:28:0x0086, code lost:
        r0 = 2;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:29:0x0088, code lost:
        r4 = r0;
        r2 = 2;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:30:0x008e, code lost:
        r0 = e;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:31:0x008f, code lost:
        r2 = 2;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:33:?, code lost:
        a(r0, r9, r14);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:34:0x0094, code lost:
        r0 = 0;
        r2 = 1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:35:0x0097, code lost:
        r0 = e;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:36:0x0098, code lost:
        r2 = 1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:39:0x009d, code lost:
        a(r0, r9, r14);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:40:0x00a1, code lost:
        r5 = r2;
        r2 = r7;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:48:0x00b5, code lost:
        com.mbridge.msdk.foundation.tools.o0.b("BidCommon", r0.getMessage());
     */
    /* JADX WARNING: Removed duplicated region for block: B:48:0x00b5  */
    /* JADX WARNING: Removed duplicated region for block: B:52:0x00c7  */
    /* JADX WARNING: Removed duplicated region for block: B:59:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static boolean b(android.content.Context r19, java.lang.String r20) {
        /*
            r0 = r19
            r1 = r20
            org.json.JSONArray r2 = f5697b
            r3 = 0
            r4 = 2
            if (r2 == 0) goto L_0x00c9
            int r2 = r2.length()
            if (r2 != 0) goto L_0x0012
            goto L_0x00c9
        L_0x0012:
            org.json.JSONObject r2 = new org.json.JSONObject
            r2.<init>()
            r5 = r3
        L_0x0018:
            r6 = 1
            org.json.JSONArray r7 = f5697b     // Catch:{ Exception -> 0x00a7 }
            int r7 = r7.length()     // Catch:{ Exception -> 0x00a7 }
            if (r5 >= r7) goto L_0x00ad
            org.json.JSONArray r7 = f5697b     // Catch:{ Exception -> 0x00a7 }
            org.json.JSONObject r7 = r7.optJSONObject(r5)     // Catch:{ Exception -> 0x00a7 }
            if (r7 == 0) goto L_0x00a9
            java.lang.String r8 = "key_tpl"
            java.lang.String r8 = r7.optString(r8)     // Catch:{ Exception -> 0x00a7 }
            java.lang.String r9 = "key_value"
            java.lang.String r9 = r7.optString(r9)     // Catch:{ Exception -> 0x00a7 }
            r10 = 0
            java.lang.Long r12 = java.lang.Long.valueOf(r10)     // Catch:{ Exception -> 0x00a7 }
            java.lang.Object r12 = com.mbridge.msdk.foundation.tools.v0.a(r0, r9, r12)     // Catch:{ Exception -> 0x00a7 }
            java.lang.Long r12 = (java.lang.Long) r12     // Catch:{ Exception -> 0x00a7 }
            long r12 = r12.longValue()     // Catch:{ Exception -> 0x00a7 }
            boolean r8 = a((java.lang.String) r8, (java.lang.String) r9)     // Catch:{ Exception -> 0x00a7 }
            if (r8 == 0) goto L_0x00a9
            long r14 = java.lang.System.currentTimeMillis()     // Catch:{ Exception -> 0x009a }
            int r2 = (r12 > r10 ? 1 : (r12 == r10 ? 0 : -1))
            if (r2 <= 0) goto L_0x009d
            java.lang.String r2 = "ttl"
            int r2 = r7.optInt(r2)     // Catch:{ Exception -> 0x009a }
            long r10 = r14 - r12
            long r12 = (long) r2
            r16 = 1000(0x3e8, double:4.94E-321)
            long r12 = r12 * r16
            int r2 = (r10 > r12 ? 1 : (r10 == r12 ? 0 : -1))
            if (r2 >= 0) goto L_0x0091
            java.lang.String r0 = "rate"
            double r8 = r7.optDouble(r0)     // Catch:{ Exception -> 0x008e }
            java.util.Random r0 = new java.util.Random     // Catch:{ Exception -> 0x008e }
            r0.<init>()     // Catch:{ Exception -> 0x008e }
            r2 = 100
            int r0 = r0.nextInt(r2)     // Catch:{ Exception -> 0x008e }
            r10 = 0
            int r2 = (r8 > r10 ? 1 : (r8 == r10 ? 0 : -1))
            if (r2 == 0) goto L_0x0086
            r10 = 4636737291354636288(0x4059000000000000, double:100.0)
            double r8 = r8 * r10
            double r10 = (double) r0
            int r0 = (r8 > r10 ? 1 : (r8 == r10 ? 0 : -1))
            if (r0 < 0) goto L_0x0086
            r0 = r6
        L_0x0084:
            r2 = r0
            goto L_0x0088
        L_0x0086:
            r0 = r4
            goto L_0x0084
        L_0x0088:
            r18 = r4
            r4 = r2
            r2 = r18
            goto L_0x00a1
        L_0x008e:
            r0 = move-exception
            r2 = r4
            goto L_0x00a4
        L_0x0091:
            a((android.content.Context) r0, (java.lang.String) r9, (long) r14)     // Catch:{ Exception -> 0x0097 }
        L_0x0094:
            r0 = r3
            r2 = r6
            goto L_0x00a1
        L_0x0097:
            r0 = move-exception
            r2 = r6
            goto L_0x00a4
        L_0x009a:
            r0 = move-exception
            r2 = r3
            goto L_0x00a4
        L_0x009d:
            a((android.content.Context) r0, (java.lang.String) r9, (long) r14)     // Catch:{ Exception -> 0x0097 }
            goto L_0x0094
        L_0x00a1:
            r5 = r2
            r2 = r7
            goto L_0x00bf
        L_0x00a4:
            r5 = r2
            r2 = r7
            goto L_0x00b1
        L_0x00a7:
            r0 = move-exception
            goto L_0x00b0
        L_0x00a9:
            int r5 = r5 + 1
            goto L_0x0018
        L_0x00ad:
            r0 = r3
            r5 = r0
            goto L_0x00bf
        L_0x00b0:
            r5 = r3
        L_0x00b1:
            boolean r7 = com.mbridge.msdk.MBridgeConstans.DEBUG
            if (r7 == 0) goto L_0x00be
            java.lang.String r0 = r0.getMessage()
            java.lang.String r7 = "BidCommon"
            com.mbridge.msdk.foundation.tools.o0.b(r7, r0)
        L_0x00be:
            r0 = r3
        L_0x00bf:
            a(r4, r2, r5, r0)
            a((java.lang.String) r1, (int) r4)
            if (r4 != r6) goto L_0x00c8
            r3 = r6
        L_0x00c8:
            return r3
        L_0x00c9:
            a((java.lang.String) r1, (int) r4)
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mbridge.msdk.mbbid.common.b.b(android.content.Context, java.lang.String):boolean");
    }

    public static String a(Context context, Map<String, String> map) {
        String str;
        String str2;
        a = map;
        try {
            if (c.m().d() == null) {
                c.m().b(context);
            }
            if (f5697b == null) {
                f5697b = h.b().b(c.m().b()).i0();
            }
            str = SameMD5.getMD5(t0.d());
            try {
                if (b(context, str)) {
                    return "";
                }
                Map<String, String> map2 = a;
                if (map2 == null || !map2.containsKey(BidConstants.BID_FILTER_KEY_UNIT_ID)) {
                    str2 = "";
                } else {
                    str2 = a.get(BidConstants.BID_FILTER_KEY_UNIT_ID);
                }
                return a(context, str2, str);
            } catch (Exception unused) {
                return a(context, "", str);
            }
        } catch (Exception unused2) {
            str = "";
            return a(context, "", str);
        }
    }

    public static String a(Context context, String str, String str2) {
        long j;
        String str3;
        StringBuffer stringBuffer = new StringBuffer();
        if (context != null) {
            try {
                if (c.m().d() == null) {
                    c.m().b(context);
                }
            } catch (Exception e) {
                if (MBridgeConstans.DEBUG) {
                    o0.b("BidCommon", e.getMessage());
                }
            }
        }
        g d = h.b().d(c.m().b());
        if (d == null) {
            d = h.b().a();
        }
        stringBuffer.append(f.d());
        stringBuffer.append("|");
        stringBuffer.append(a.a(1, d, context));
        stringBuffer.append("|");
        stringBuffer.append(a.a(2, d, context));
        stringBuffer.append("|");
        stringBuffer.append("|");
        stringBuffer.append("|");
        stringBuffer.append(k0.s());
        stringBuffer.append("|");
        stringBuffer.append(k0.t());
        stringBuffer.append("|");
        stringBuffer.append(k0.s(context));
        stringBuffer.append("|");
        stringBuffer.append(MBConfiguration.SDK_VERSION);
        stringBuffer.append("|");
        stringBuffer.append(k0.n(context));
        stringBuffer.append("x");
        stringBuffer.append(k0.m(context));
        stringBuffer.append("|");
        stringBuffer.append(k0.i());
        stringBuffer.append("|");
        stringBuffer.append(a.a(3, d, context));
        stringBuffer.append("|");
        stringBuffer.append(t0.b(20));
        stringBuffer.append("|");
        stringBuffer.append(System.currentTimeMillis());
        stringBuffer.append("|");
        stringBuffer.append(a.d);
        stringBuffer.append("|");
        stringBuffer.append(k0.v());
        stringBuffer.append("|");
        stringBuffer.append(k0.h());
        stringBuffer.append("|");
        stringBuffer.append(a.a(4, d, context));
        stringBuffer.append("|");
        stringBuffer.append(a.a(5, d, context));
        stringBuffer.append("|");
        stringBuffer.append(a.a(6, d, context));
        stringBuffer.append("|");
        stringBuffer.append(r0.c());
        stringBuffer.append("|");
        stringBuffer.append(r0.a());
        stringBuffer.append("|");
        try {
            j = j0.a();
        } catch (Exception unused) {
            j = 0;
        }
        if (j > 0) {
            stringBuffer.append(j);
            stringBuffer.append("|");
        } else {
            stringBuffer.append("");
            stringBuffer.append("|");
        }
        stringBuffer.append("|");
        stringBuffer.append("|");
        stringBuffer.append(com.mbridge.msdk.foundation.buffer.sharedperference.a.b().a(DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B));
        stringBuffer.append("|");
        stringBuffer.append(com.mbridge.msdk.foundation.buffer.sharedperference.a.b().a(com.mbridge.msdk.foundation.controller.a.q));
        stringBuffer.append("|");
        stringBuffer.append(k0.j());
        if (d != null) {
            str3 = d.a();
        } else {
            str3 = "";
        }
        stringBuffer.append("|");
        stringBuffer.append(str3);
        stringBuffer.append("|");
        stringBuffer.append(t0.a());
        stringBuffer.append("|");
        String c = t0.c();
        if (TextUtils.isEmpty(c)) {
            c = "";
        }
        stringBuffer.append(c);
        stringBuffer.append("|");
        stringBuffer.append(t0.c(str));
        stringBuffer.append("|");
        if (d != null && d.s0() == 1 && com.mbridge.msdk.foundation.controller.authoritycontroller.c.m().c(MBridgeConstans.AUTHORITY_DEVICE_ID)) {
            stringBuffer.append(a.a(7, d, context));
        }
        stringBuffer.append("|");
        stringBuffer.append(k0.D());
        stringBuffer.append("|");
        stringBuffer.append(k0.D(context));
        stringBuffer.append("|");
        stringBuffer.append(k0.B() + "");
        stringBuffer.append("|");
        stringBuffer.append(k0.e(c.m().i()) + "");
        stringBuffer.append("|");
        stringBuffer.append(k0.C());
        stringBuffer.append("|");
        stringBuffer.append(com.mbridge.msdk.foundation.controller.authoritycontroller.b.i() ? "1" : "2");
        stringBuffer.append("|");
        if (com.mbridge.msdk.foundation.controller.authoritycontroller.c.m().c(MBridgeConstans.AUTHORITY_GENERAL_DATA)) {
            stringBuffer.append(a.a(8, d, context));
        }
        stringBuffer.append("|");
        stringBuffer.append("");
        stringBuffer.append("|");
        stringBuffer.append("");
        stringBuffer.append("|");
        stringBuffer.append("");
        stringBuffer.append("|");
        stringBuffer.append("1");
        stringBuffer.append("|");
        stringBuffer.append(com.mbridge.msdk.foundation.controller.authoritycontroller.c.m().c());
        stringBuffer.append("|");
        if (k0.y() != 0) {
            stringBuffer.append(k0.y() + "");
        }
        if (DomainNameUtils.getInstance().isExcludeCNDomain()) {
            stringBuffer.append("|");
            stringBuffer.append(1);
        } else {
            stringBuffer.append("|");
            stringBuffer.append("");
        }
        stringBuffer.append("|");
        stringBuffer.append("");
        stringBuffer.append("|");
        stringBuffer.append(str2);
        stringBuffer.append("|");
        stringBuffer.append(k0.r(context));
        stringBuffer.append("|");
        stringBuffer.append(k0.q(context));
        stringBuffer.append("|");
        stringBuffer.append(f.e());
        stringBuffer.append("|");
        stringBuffer.append(f.a());
        stringBuffer.append("|");
        stringBuffer.append(com.mbridge.msdk.util.c.f6043b);
        stringBuffer.append("|");
        stringBuffer.append("");
        stringBuffer.append("|");
        stringBuffer.append(e0.a().b());
        stringBuffer.append("|");
        stringBuffer.append(k0.k(context));
        stringBuffer.append("|");
        stringBuffer.append(k0.u(context));
        stringBuffer.append("|");
        stringBuffer.append(k0.o(context));
        return i0.b(stringBuffer.toString());
    }

    public static void a(Context context, String str, long j) {
        v0.b(context, str, Long.valueOf(j));
    }

    public static boolean a(String str, String str2) {
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            return false;
        }
        if (str.equals(str2)) {
            return true;
        }
        for (String str3 : str.split("-")) {
            if (!TextUtils.isEmpty(str3) && str3.length() > 2 && str3.startsWith("{") && str3.endsWith("}")) {
                String SJowARcXwM = C0810OooO0o.SJowARcXwM(1, 1, str3);
                Map<String, String> map = a;
                if (map != null && map.containsKey(SJowARcXwM)) {
                    String valueOf = String.valueOf(a.get(SJowARcXwM));
                    if (!TextUtils.isEmpty(valueOf)) {
                        str = str.replace(str3, valueOf.concat(""));
                    }
                } else if (BidConstants.BID_FILTER_KEY_NETWORK.equals(str3)) {
                    str = str.replace(str3, k0.s(c.m().d()) + "");
                }
            }
        }
        return str.equals(str2);
    }

    private static void a(int i, JSONObject jSONObject, int i2, int i3) {
        try {
            Context d = c.m().d();
            if (d != null) {
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("key", "2000122");
                jSONObject2.put("filter", i);
                jSONObject2.put("network_type", k0.s(d));
                jSONObject2.put(e4.f, i2);
                if (jSONObject != null && jSONObject.length() > 0) {
                    jSONObject2.put("hitNode", jSONObject);
                }
                jSONObject2.put("hitRate", i3);
                Map<String, String> map = a;
                if (map != null) {
                    if (map.containsKey(BidConstants.BID_FILTER_KEY_UNIT_ID)) {
                        jSONObject2.put(MBridgeConstans.PROPERTIES_UNIT_ID, a.get(BidConstants.BID_FILTER_KEY_UNIT_ID));
                    }
                    if (a.containsKey(BidConstants.BID_FILTER_KEY_PLACEMENT_ID)) {
                        jSONObject2.put(d9.j, a.get(BidConstants.BID_FILTER_KEY_PLACEMENT_ID));
                    }
                    if (a.containsKey(BidConstants.BID_FILTER_KEY_AD_TYPE)) {
                        jSONObject2.put("adType", a.get(BidConstants.BID_FILTER_KEY_AD_TYPE));
                    }
                }
                d.b().a(jSONObject2);
            }
        } catch (Throwable th) {
            o0.b("BidCommon", th.getMessage());
        }
    }

    private static void a(String str, int i) {
        e eVar = new e();
        eVar.a("filter", Integer.valueOf(i));
        eVar.a("lrid", str);
        d.b().b("2000124", eVar);
    }
}
