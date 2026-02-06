package com.ironsource.mediationsdk;

import android.security.NetworkSecurityPolicy;
import android.text.TextUtils;
import com.ironsource.ac;
import com.ironsource.environment.thread.IronSourceThreadManager;
import com.ironsource.m5;
import com.ironsource.mediationsdk.demandOnly.p;
import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.mediationsdk.utils.IronSourceUtils;
import com.ironsource.ne;
import com.ironsource.on;
import com.ironsource.q9;
import com.ironsource.tk;
import com.ironsource.u4;
import com.ironsource.vf;
import com.ironsource.zb;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

public class d {
    public static final boolean A = false;
    private static d B = new d();
    public static final String c = "auctionId";
    public static final String d = "armData";
    public static final String e = "larmData";
    public static final String f = "isAdUnitCapped";
    public static final String g = "settings";
    public static final String h = "waterfall";
    public static final String i = "genericParams";
    public static final String j = "configurations";
    public static final String k = "instances";
    public static final String l = "${AUCTION_LOSS}";
    public static final String m = "${AUCTION_MBR}";
    public static final String n = "${AUCTION_PRICE}";
    public static final String o = "${DYNAMIC_DEMAND_SOURCE}";
    public static final String p = "${INSTANCE}";
    public static final String q = "${INSTANCE_TYPE}";
    public static final String r = "${PLACEMENT_NAME}";
    private static final String s = "adMarkup";
    private static final String t = "dynamicDemandSource";
    private static final String u = "params";
    public static final String v = "dlpl";
    public static final String w = "adUnit";
    public static final String x = "parallelLoad";
    public static final String y = "bidderExclusive";
    public static final String z = "showPriorityEnabled";
    private final AtomicBoolean a = new AtomicBoolean(false);

    /* renamed from: b  reason: collision with root package name */
    private final vf f4930b = on.U().f();

    public static class b implements Runnable {
        private static final int d = 15000;
        private String a;

        /* renamed from: b  reason: collision with root package name */
        private String f4932b;
        private String c;

        public b(String str, String str2, String str3) {
            this.a = str;
            this.f4932b = str2;
            this.c = str3;
        }

        /* JADX WARNING: Removed duplicated region for block: B:11:0x007c A[Catch:{ Exception -> 0x007f }] */
        /* JADX WARNING: Removed duplicated region for block: B:14:0x0081 A[Catch:{ Exception -> 0x007f }] */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public void run() {
            /*
                r9 = this;
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                r0.<init>()
                java.lang.String r1 = r9.a
                r0.append(r1)
                java.lang.String r1 = ";"
                r0.append(r1)
                java.lang.String r2 = r9.f4932b
                r0.append(r2)
                r0.append(r1)
                java.lang.String r2 = r9.c
                r0.append(r2)
                java.lang.String r0 = r0.toString()
                java.net.URL r2 = new java.net.URL     // Catch:{ Exception -> 0x007f }
                java.lang.String r3 = r9.c     // Catch:{ Exception -> 0x007f }
                r2.<init>(r3)     // Catch:{ Exception -> 0x007f }
                java.net.URLConnection r2 = r2.openConnection()     // Catch:{ Exception -> 0x007f }
                java.net.HttpURLConnection r2 = (java.net.HttpURLConnection) r2     // Catch:{ Exception -> 0x007f }
                java.lang.String r3 = "GET"
                r2.setRequestMethod(r3)     // Catch:{ Exception -> 0x007f }
                r3 = 15000(0x3a98, float:2.102E-41)
                r2.setReadTimeout(r3)     // Catch:{ Exception -> 0x007f }
                r2.setConnectTimeout(r3)     // Catch:{ Exception -> 0x007f }
                r2.connect()     // Catch:{ Exception -> 0x007f }
                int r3 = r2.getResponseCode()     // Catch:{ Exception -> 0x007f }
                java.lang.String r4 = r2.getResponseMessage()     // Catch:{ Exception -> 0x007f }
                r2.disconnect()     // Catch:{ Exception -> 0x007f }
                r2 = 200(0xc8, float:2.8E-43)
                r5 = 1
                if (r3 == r2) goto L_0x0054
                r2 = 204(0xcc, float:2.86E-43)
                if (r3 != r2) goto L_0x0052
                goto L_0x0054
            L_0x0052:
                r2 = 0
                goto L_0x0055
            L_0x0054:
                r2 = r5
            L_0x0055:
                org.json.JSONObject r6 = new org.json.JSONObject     // Catch:{ Exception -> 0x007f }
                r6.<init>()     // Catch:{ Exception -> 0x007f }
                java.lang.String r7 = "provider"
                java.lang.String r8 = "Mediation"
                org.json.JSONObject r6 = r6.put(r7, r8)     // Catch:{ Exception -> 0x007f }
                java.lang.String r7 = "programmatic"
                org.json.JSONObject r5 = r6.put(r7, r5)     // Catch:{ Exception -> 0x007f }
                java.lang.String r6 = "ext1"
                org.json.JSONObject r5 = r5.put(r6, r0)     // Catch:{ Exception -> 0x007f }
                java.lang.String r6 = "errorCode"
                org.json.JSONObject r3 = r5.put(r6, r3)     // Catch:{ Exception -> 0x007f }
                java.lang.String r5 = "reason"
                org.json.JSONObject r3 = r3.put(r5, r4)     // Catch:{ Exception -> 0x007f }
                if (r2 == 0) goto L_0x0081
                com.ironsource.ac r2 = com.ironsource.ac.TROUBLESHOOTING_SEND_AUCTION_URL_SUCCESS     // Catch:{ Exception -> 0x007f }
                goto L_0x0083
            L_0x007f:
                r2 = move-exception
                goto L_0x0094
            L_0x0081:
                com.ironsource.ac r2 = com.ironsource.ac.TROUBLESHOOTING_FAILED_TO_SEND_AUCTION_URL     // Catch:{ Exception -> 0x007f }
            L_0x0083:
                com.ironsource.zb r4 = new com.ironsource.zb     // Catch:{ Exception -> 0x007f }
                r4.<init>((com.ironsource.ac) r2, (org.json.JSONObject) r3)     // Catch:{ Exception -> 0x007f }
                com.ironsource.fg r2 = com.ironsource.on.U()     // Catch:{ Exception -> 0x007f }
                com.ironsource.u3 r2 = r2.z()     // Catch:{ Exception -> 0x007f }
                r2.a((com.ironsource.zb) r4)     // Catch:{ Exception -> 0x007f }
                goto L_0x00b1
            L_0x0094:
                com.ironsource.q9 r3 = com.ironsource.q9.d()
                r3.a((java.lang.Throwable) r2)
                java.lang.StringBuilder r3 = new java.lang.StringBuilder
                java.lang.String r4 = "Send auction url failed with params - "
                r3.<init>(r4)
                r3.append(r0)
                r3.append(r1)
                java.lang.String r0 = oOOO0O0O.o00oO0o.C3038OoooO.OooO0Oo(r2, r3)
                com.ironsource.mediationsdk.logger.IronLog r1 = com.ironsource.mediationsdk.logger.IronLog.INTERNAL
                r1.error(r0)
            L_0x00b1:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.ironsource.mediationsdk.d.b.run():void");
        }
    }

    public enum c {
        NOT_SECURE,
        SECURE
    }

    public static d b() {
        return B;
    }

    public a a(JSONObject jSONObject) throws JSONException {
        String optString = jSONObject.optString("auctionId");
        if (!TextUtils.isEmpty(optString)) {
            a aVar = new a(optString);
            JSONObject jSONObject2 = null;
            if (jSONObject.has("settings")) {
                JSONObject jSONObject3 = jSONObject.getJSONObject("settings");
                m5 unused = aVar.c = new m5(jSONObject3);
                if (jSONObject3.has(d)) {
                    jSONObject2 = jSONObject3.optJSONObject(d);
                }
                if (jSONObject3.has("genericParams")) {
                    JSONObject unused2 = aVar.d = jSONObject3.optJSONObject("genericParams");
                }
                if (jSONObject3.has("configurations")) {
                    JSONObject unused3 = aVar.e = jSONObject3.optJSONObject("configurations");
                }
                if (jSONObject3.has(k)) {
                    u4 unused4 = aVar.h = new u4.a(jSONObject3.optJSONObject(k));
                }
            }
            List unused5 = aVar.f4931b = new ArrayList();
            if (jSONObject.has(h)) {
                JSONArray jSONArray = jSONObject.getJSONArray(h);
                int i2 = 0;
                while (i2 < jSONArray.length()) {
                    m5 m5Var = new m5(jSONArray.getJSONObject(i2), i2, jSONObject2);
                    if (m5Var.m()) {
                        aVar.f4931b.add(m5Var);
                        i2++;
                    } else {
                        int unused6 = aVar.f = 1002;
                        String unused7 = aVar.g = "waterfall " + i2;
                        IronLog ironLog = IronLog.INTERNAL;
                        ironLog.verbose("AuctionResponseItem " + i2 + " not valid - parsing error");
                        throw new JSONException("invalid response");
                    }
                }
            }
            return aVar;
        }
        throw new JSONException("Invalid auction response - auction id is missing");
    }

    public String c(String str) {
        try {
            if (TextUtils.isEmpty(str) || !tk.a(str)) {
                return "";
            }
            JSONObject jSONObject = new JSONObject(str);
            if (!jSONObject.has("params")) {
                return "";
            }
            JSONObject jSONObject2 = jSONObject.getJSONObject("params");
            IronLog ironLog = IronLog.INTERNAL;
            ironLog.verbose("parameters = " + jSONObject2);
            if (!jSONObject2.has("dynamicDemandSource")) {
                return "";
            }
            String string = jSONObject2.getString("dynamicDemandSource");
            ironLog.verbose("demand source = " + string);
            return string;
        } catch (JSONException e2) {
            q9.d().a((Throwable) e2);
            IronLog ironLog2 = IronLog.INTERNAL;
            ironLog2.error("exception " + e2.getMessage());
            return "";
        }
    }

    public static class a {
        private String a;
        /* access modifiers changed from: private */

        /* renamed from: b  reason: collision with root package name */
        public List<m5> f4931b;
        /* access modifiers changed from: private */
        public m5 c;
        /* access modifiers changed from: private */
        public JSONObject d;
        /* access modifiers changed from: private */
        public JSONObject e;
        /* access modifiers changed from: private */
        public int f;
        /* access modifiers changed from: private */
        public String g;
        /* access modifiers changed from: private */
        public u4 h;

        public a(String str) {
            this.a = str;
        }

        public JSONObject b() {
            return this.e;
        }

        public int c() {
            return this.f;
        }

        public String d() {
            return this.g;
        }

        public m5 e() {
            return this.c;
        }

        public JSONObject f() {
            return this.d;
        }

        public u4 g() {
            return this.h;
        }

        public List<m5> h() {
            return this.f4931b;
        }

        public p a(String str) {
            u4 u4Var = this.h;
            return u4Var != null ? u4Var.a(str) : new p.b();
        }

        public String a() {
            return this.a;
        }
    }

    private c a() {
        return NetworkSecurityPolicy.getInstance().isCleartextTrafficPermitted() ? c.NOT_SECURE : c.SECURE;
    }

    public Map<String, String> b(String str) {
        HashMap hashMap = new HashMap();
        try {
            JSONObject jSONObject = new JSONObject(str);
            if (jSONObject.has("params")) {
                JSONObject jSONObject2 = jSONObject.getJSONObject("params");
                Iterator<String> keys = jSONObject2.keys();
                while (keys.hasNext()) {
                    String next = keys.next();
                    Object obj = jSONObject2.get(next);
                    if (obj instanceof String) {
                        hashMap.put(next, (String) obj);
                    }
                }
            }
        } catch (JSONException e2) {
            q9.d().a((Throwable) e2);
            IronLog ironLog = IronLog.INTERNAL;
            ironLog.error("exception " + e2.getMessage());
        }
        return hashMap;
    }

    public String a(String str) {
        try {
            if (TextUtils.isEmpty(str)) {
                return str;
            }
            JSONObject jSONObject = new JSONObject(str);
            return jSONObject.has("adMarkup") ? jSONObject.getString("adMarkup") : str;
        } catch (JSONException e2) {
            q9.d().a((Throwable) e2);
            IronLog ironLog = IronLog.INTERNAL;
            ironLog.error("exception " + e2.getMessage());
            return str;
        }
    }

    public String a(String str, int i2, m5 m5Var, String str2, String str3, String str4) {
        String i3 = m5Var.i();
        return a(str, m5Var.c(), i2, b().c(m5Var.k()), i3, b().a(i3, str2), str3, str4);
    }

    private String a(String str, String str2) {
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            return "";
        }
        double parseDouble = Double.parseDouble(str);
        double parseDouble2 = Double.parseDouble(str2);
        return parseDouble2 == 0.0d ? "" : String.valueOf(((double) Math.round((parseDouble / parseDouble2) * 1000.0d)) / 1000.0d);
    }

    public String a(String str, String str2, int i2, String str3, String str4, String str5, String str6, String str7) {
        return str.replace(n, str4).replace(l, str6).replace(m, str5).replace(p, str2).replace(q, Integer.toString(i2)).replace(o, str3).replace(r, str7);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:58:0x0202, code lost:
        if (r0 != null) goto L_0x01fa;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public org.json.JSONObject a(com.ironsource.mediationsdk.i r24) throws org.json.JSONException {
        /*
            r23 = this;
            com.ironsource.mediationsdk.IronSource$AD_UNIT r0 = r24.c()
            boolean r1 = r24.t()
            java.util.Map r2 = r24.h()
            java.util.List r3 = r24.l()
            com.ironsource.mediationsdk.h r4 = r24.e()
            int r5 = r24.o()
            com.ironsource.mediationsdk.ISBannerSize r6 = r24.f()
            com.ironsource.mediationsdk.IronSourceSegment r7 = r24.n()
            boolean r8 = r24.p()
            boolean r9 = r24.q()
            java.util.ArrayList r10 = r24.k()
            org.json.JSONObject r11 = new org.json.JSONObject
            r11.<init>()
            org.json.JSONObject r12 = new org.json.JSONObject
            r12.<init>()
            java.util.Set r13 = r2.keySet()
            java.util.Iterator r13 = r13.iterator()
        L_0x003e:
            boolean r14 = r13.hasNext()
            java.lang.String r15 = "ts"
            r16 = r8
            java.lang.String r8 = "badt"
            r17 = r1
            java.lang.String r1 = "prfm"
            java.lang.String r19 = ""
            r20 = r6
            java.lang.String r6 = "instp"
            if (r14 == 0) goto L_0x0091
            java.lang.Object r14 = r13.next()
            java.lang.String r14 = (java.lang.String) r14
            r21 = r13
            org.json.JSONObject r13 = new org.json.JSONObject
            r13.<init>()
            r22 = r7
            r7 = 2
            r13.put(r6, r7)
            org.json.JSONObject r6 = new org.json.JSONObject
            java.lang.Object r7 = r2.get(r14)
            java.util.Map r7 = (java.util.Map) r7
            r6.<init>(r7)
            r13.put(r8, r6)
            if (r4 == 0) goto L_0x007b
            java.lang.String r19 = r4.a((java.lang.String) r14)
        L_0x007b:
            r6 = r19
            r13.put(r1, r6)
            r13.put(r15, r9)
            r12.put(r14, r13)
            r8 = r16
            r1 = r17
            r6 = r20
            r13 = r21
            r7 = r22
            goto L_0x003e
        L_0x0091:
            r22 = r7
            r7 = 2
            java.util.Iterator r2 = r3.iterator()
        L_0x0098:
            boolean r3 = r2.hasNext()
            r13 = 1
            if (r3 == 0) goto L_0x00bd
            java.lang.Object r3 = r2.next()
            java.lang.String r3 = (java.lang.String) r3
            org.json.JSONObject r14 = new org.json.JSONObject
            r14.<init>()
            r14.put(r6, r13)
            if (r4 == 0) goto L_0x00b4
            java.lang.String r13 = r4.a((java.lang.String) r3)
            goto L_0x00b6
        L_0x00b4:
            r13 = r19
        L_0x00b6:
            r14.put(r1, r13)
            r12.put(r3, r14)
            goto L_0x0098
        L_0x00bd:
            java.util.Iterator r2 = r10.iterator()
        L_0x00c1:
            boolean r3 = r2.hasNext()
            if (r3 == 0) goto L_0x011f
            java.lang.Object r3 = r2.next()
            com.ironsource.f5 r3 = (com.ironsource.f5) r3
            org.json.JSONObject r10 = new org.json.JSONObject
            r10.<init>()
            boolean r14 = r3.e()
            if (r14 == 0) goto L_0x00da
            r14 = r7
            goto L_0x00db
        L_0x00da:
            r14 = r13
        L_0x00db:
            r10.put(r6, r14)
            java.util.Map r14 = r3.f()
            boolean r18 = r14.isEmpty()
            if (r18 != 0) goto L_0x00f0
            org.json.JSONObject r7 = new org.json.JSONObject
            r7.<init>(r14)
            r10.put(r8, r7)
        L_0x00f0:
            if (r4 == 0) goto L_0x00fb
            java.lang.String r7 = r3.g()
            java.lang.String r7 = r4.a((java.lang.String) r7)
            goto L_0x00fd
        L_0x00fb:
            r7 = r19
        L_0x00fd:
            r10.put(r1, r7)
            r10.put(r15, r9)
            java.lang.String r7 = r3.h()
            boolean r7 = r7.isEmpty()
            if (r7 != 0) goto L_0x0116
            java.lang.String r7 = r3.h()
            java.lang.String r14 = "dlpl"
            r10.put(r14, r7)
        L_0x0116:
            java.lang.String r3 = r3.g()
            r12.put(r3, r10)
            r7 = 2
            goto L_0x00c1
        L_0x011f:
            java.lang.String r1 = "inst"
            r11.put(r1, r12)
            boolean r1 = r24.v()
            if (r1 == 0) goto L_0x012f
            java.lang.String r1 = "eof"
            r11.put(r1, r13)
        L_0x012f:
            boolean r1 = r24.s()
            if (r1 == 0) goto L_0x013a
            java.lang.String r1 = "do"
            r11.put(r1, r13)
        L_0x013a:
            com.ironsource.hk r1 = new com.ironsource.hk
            r1.<init>()
            com.ironsource.environment.ContextProvider r2 = com.ironsource.environment.ContextProvider.getInstance()
            android.content.Context r2 = r2.getApplicationContext()
            r1.b((android.content.Context) r2)
            com.ironsource.b5 r1 = new com.ironsource.b5
            com.ironsource.ne$a r2 = com.ironsource.v2.a(r0)
            r1.<init>(r2)
            org.json.JSONObject r1 = r1.a()
            r2 = 0
            r3 = r23
            r3.a((org.json.JSONObject) r1, (boolean) r2)
            java.lang.String r2 = "sd"
            r1.put(r2, r5)
            com.ironsource.mediationsdk.d$c r2 = r23.a()
            int r2 = r2.ordinal()
            java.lang.String r4 = "scr"
            r1.put(r4, r2)
            if (r22 == 0) goto L_0x017a
            org.json.JSONObject r2 = r22.toJson()
            java.lang.String r4 = "sg"
            r1.put(r4, r2)
        L_0x017a:
            java.lang.String r2 = "ctdt"
            r11.put(r2, r1)
            if (r20 == 0) goto L_0x01a6
            org.json.JSONObject r2 = new org.json.JSONObject
            r2.<init>()
            java.lang.String r4 = r20.getDescription()
            java.lang.String r5 = "bns"
            r2.put(r5, r4)
            int r4 = r20.getWidth()
            java.lang.String r5 = "bnw"
            r2.put(r5, r4)
            int r4 = r20.getHeight()
            java.lang.String r5 = "bnh"
            r2.put(r5, r4)
            java.lang.String r4 = "bndt"
            r11.put(r4, r2)
        L_0x01a6:
            java.lang.String r0 = r0.toString()
            java.lang.String r2 = "adu"
            r11.put(r2, r0)
            java.lang.String r0 = r24.b()
            if (r0 == 0) goto L_0x01be
            java.lang.String r0 = r24.b()
            java.lang.String r2 = "adf"
            r11.put(r2, r0)
        L_0x01be:
            java.lang.String r0 = r24.d()
            if (r0 == 0) goto L_0x01cd
            java.lang.String r0 = r24.d()
            java.lang.String r2 = "mediationAdUnitId"
            r11.put(r2, r0)
        L_0x01cd:
            java.lang.Boolean r0 = r24.u()
            if (r0 == 0) goto L_0x01dc
            java.lang.Boolean r0 = r24.u()
            java.lang.String r2 = "isMultipleAdsFlow"
            r11.put(r2, r0)
        L_0x01dc:
            java.lang.String r0 = "dner"
            r2 = r17 ^ 1
            r11.put(r0, r2)
            java.lang.Double r0 = r24.g()
            java.lang.String r2 = "infp"
            if (r0 == 0) goto L_0x01fe
            org.json.JSONObject r0 = new org.json.JSONObject
            r0.<init>()
            java.lang.Double r1 = r24.g()
            java.lang.String r4 = "flr"
            org.json.JSONObject r0 = r0.put(r4, r1)
        L_0x01fa:
            r11.put(r2, r0)
            goto L_0x0205
        L_0x01fe:
            java.lang.Object r0 = r1.remove(r2)
            if (r0 == 0) goto L_0x0205
            goto L_0x01fa
        L_0x0205:
            if (r16 == 0) goto L_0x020c
            java.lang.String r0 = "tss"
            r11.put(r0, r13)
        L_0x020c:
            return r11
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.mediationsdk.d.a(com.ironsource.mediationsdk.i):org.json.JSONObject");
    }

    public void a(String str, String str2, String str3) {
        IronSourceThreadManager.INSTANCE.postMediationBackgroundTask(new b(str, str2, str3));
    }

    public void a(JSONObject jSONObject, boolean z2) {
        if (jSONObject != null && jSONObject.length() > 0 && !TextUtils.isEmpty(jSONObject.optString(ne.j1)) && this.a.compareAndSet(false, true)) {
            on.U().z().a(new zb(ac.TROUBLESHOOTING_MEDIATION_TCS_CALCULATED, IronSourceUtils.getMediationAdditionalData(z2, true, -1)));
        }
    }
}
