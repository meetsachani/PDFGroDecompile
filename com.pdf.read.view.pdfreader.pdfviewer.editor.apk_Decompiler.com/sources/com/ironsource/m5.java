package com.ironsource;

import com.ironsource.mediationsdk.d;
import com.ironsource.mediationsdk.impressionData.ImpressionData;
import java.util.ArrayList;
import java.util.List;
import org.jetbrains.annotations.Nullable;
import org.json.JSONException;
import org.json.JSONObject;

public class m5 {
    public static final String A = "nurl";
    public static final String o = "adMarkup";
    public static final String p = "instance";
    public static final String q = "adData";
    public static final String r = "price";
    public static final String s = "serverData";
    public static final String t = "loadTimeout";
    public static final String u = "order";
    public static final String v = "show";
    public static final String w = "price";
    public static final String x = "notifications";
    public static final String y = "burl";
    public static final String z = "lurl";
    private String a;

    /* renamed from: b  reason: collision with root package name */
    private String f4909b;
    private JSONObject c;
    private String d;
    @Nullable
    private Integer e;
    private int f;
    private int g;
    private int h;
    private final List<String> i;
    private final List<String> j;
    private final List<String> k;
    private ImpressionData l;
    private cn m;
    private boolean n;

    public m5(String str) {
        this.a = null;
        this.f4909b = "";
        this.c = null;
        this.d = "";
        this.e = null;
        this.f = -1;
        this.g = -1;
        this.h = -1;
        this.i = new ArrayList();
        this.j = new ArrayList();
        this.k = new ArrayList();
        this.l = null;
        this.m = null;
        this.n = true;
        this.a = str;
    }

    public ImpressionData a(String str) {
        ImpressionData impressionData = this.l;
        if (impressionData == null) {
            return null;
        }
        ImpressionData impressionData2 = new ImpressionData(impressionData);
        impressionData2.replaceMacroForPlacementWithValue(d.r, str);
        return impressionData2;
    }

    public List<String> b() {
        return this.i;
    }

    public String c() {
        return this.a;
    }

    public cn d() {
        return this.m;
    }

    public int e() {
        return this.f;
    }

    @Nullable
    public Integer f() {
        return this.e;
    }

    public List<String> g() {
        return this.j;
    }

    public List<String> h() {
        return this.k;
    }

    public String i() {
        return this.d;
    }

    public int j() {
        return this.h;
    }

    public String k() {
        return this.f4909b;
    }

    public int l() {
        return this.g;
    }

    public boolean m() {
        return this.n;
    }

    public m5(JSONObject jSONObject) {
        this(jSONObject, -1, (JSONObject) null);
    }

    @Nullable
    public JSONObject a() {
        return this.c;
    }

    /* JADX WARNING: Removed duplicated region for block: B:16:0x0082 A[Catch:{ Exception -> 0x004c }] */
    /* JADX WARNING: Removed duplicated region for block: B:19:0x00b0 A[Catch:{ Exception -> 0x004c }] */
    /* JADX WARNING: Removed duplicated region for block: B:20:0x00b9 A[Catch:{ Exception -> 0x004c }] */
    /* JADX WARNING: Removed duplicated region for block: B:23:0x00c2 A[Catch:{ Exception -> 0x004c }] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public m5(org.json.JSONObject r12, int r13, org.json.JSONObject r14) {
        /*
            r11 = this;
            java.lang.String r0 = "loadTimeout"
            java.lang.String r1 = "larmData"
            java.lang.String r2 = "notifications"
            java.lang.String r3 = "serverData"
            java.lang.String r4 = "adMarkup"
            java.lang.String r5 = "instance"
            r11.<init>()
            r6 = 0
            r11.a = r6
            java.lang.String r7 = ""
            r11.f4909b = r7
            r11.c = r6
            r11.d = r7
            r11.e = r6
            r7 = -1
            r11.f = r7
            r11.g = r7
            r11.h = r7
            java.util.ArrayList r7 = new java.util.ArrayList
            r7.<init>()
            r11.i = r7
            java.util.ArrayList r8 = new java.util.ArrayList
            r8.<init>()
            r11.j = r8
            java.util.ArrayList r9 = new java.util.ArrayList
            r9.<init>()
            r11.k = r9
            r11.l = r6
            r11.m = r6
            r10 = 1
            r11.n = r10
            boolean r10 = r12.has(r5)     // Catch:{ Exception -> 0x004c }
            if (r10 == 0) goto L_0x004f
            java.lang.String r5 = r12.getString(r5)     // Catch:{ Exception -> 0x004c }
            r11.a = r5     // Catch:{ Exception -> 0x004c }
            goto L_0x004f
        L_0x004c:
            r12 = move-exception
            goto L_0x00dd
        L_0x004f:
            boolean r5 = r12.has(r4)     // Catch:{ Exception -> 0x004c }
            if (r5 == 0) goto L_0x005a
            java.lang.String r3 = r12.getString(r4)     // Catch:{ Exception -> 0x004c }
            goto L_0x0068
        L_0x005a:
            boolean r4 = r12.has(r3)     // Catch:{ Exception -> 0x004c }
            if (r4 == 0) goto L_0x006a
            org.json.JSONObject r3 = r12.getJSONObject(r3)     // Catch:{ Exception -> 0x004c }
            java.lang.String r3 = r3.toString()     // Catch:{ Exception -> 0x004c }
        L_0x0068:
            r11.f4909b = r3     // Catch:{ Exception -> 0x004c }
        L_0x006a:
            java.lang.String r3 = "adData"
            org.json.JSONObject r3 = r12.optJSONObject(r3)     // Catch:{ Exception -> 0x004c }
            r11.c = r3     // Catch:{ Exception -> 0x004c }
            java.lang.String r3 = "price"
            java.lang.String r4 = "0"
            java.lang.String r3 = r12.optString(r3, r4)     // Catch:{ Exception -> 0x004c }
            r11.d = r3     // Catch:{ Exception -> 0x004c }
            boolean r3 = r12.has(r2)     // Catch:{ Exception -> 0x004c }
            if (r3 == 0) goto L_0x0095
            org.json.JSONObject r2 = r12.getJSONObject(r2)     // Catch:{ Exception -> 0x004c }
            java.lang.String r3 = "burl"
            r11.a(r2, r3, r7)     // Catch:{ Exception -> 0x004c }
            java.lang.String r3 = "lurl"
            r11.a(r2, r3, r8)     // Catch:{ Exception -> 0x004c }
            java.lang.String r3 = "nurl"
            r11.a(r2, r3, r9)     // Catch:{ Exception -> 0x004c }
        L_0x0095:
            java.lang.String r2 = "armData"
            org.json.JSONObject r2 = r12.optJSONObject(r2)     // Catch:{ Exception -> 0x004c }
            com.ironsource.mediationsdk.impressionData.ImpressionData r3 = new com.ironsource.mediationsdk.impressionData.ImpressionData     // Catch:{ Exception -> 0x004c }
            org.json.JSONObject[] r14 = new org.json.JSONObject[]{r14, r2}     // Catch:{ Exception -> 0x004c }
            org.json.JSONObject r14 = com.ironsource.tk.a((org.json.JSONObject[]) r14)     // Catch:{ Exception -> 0x004c }
            r3.<init>((org.json.JSONObject) r14)     // Catch:{ Exception -> 0x004c }
            r11.l = r3     // Catch:{ Exception -> 0x004c }
            boolean r14 = r12.has(r1)     // Catch:{ Exception -> 0x004c }
            if (r14 == 0) goto L_0x00b9
            org.json.JSONObject r14 = r12.getJSONObject(r1)     // Catch:{ Exception -> 0x004c }
            com.ironsource.cn r14 = com.ironsource.cn.a(r14)     // Catch:{ Exception -> 0x004c }
            goto L_0x00ba
        L_0x00b9:
            r14 = r6
        L_0x00ba:
            r11.m = r14     // Catch:{ Exception -> 0x004c }
            boolean r14 = r12.has(r0)     // Catch:{ Exception -> 0x004c }
            if (r14 == 0) goto L_0x00d1
            java.util.concurrent.TimeUnit r14 = java.util.concurrent.TimeUnit.MILLISECONDS     // Catch:{ Exception -> 0x004c }
            long r0 = r12.getLong(r0)     // Catch:{ Exception -> 0x004c }
            long r0 = r14.toSeconds(r0)     // Catch:{ Exception -> 0x004c }
            int r14 = (int) r0     // Catch:{ Exception -> 0x004c }
            java.lang.Integer r6 = java.lang.Integer.valueOf(r14)     // Catch:{ Exception -> 0x004c }
        L_0x00d1:
            r11.e = r6     // Catch:{ Exception -> 0x004c }
            java.lang.String r14 = "order"
            org.json.JSONObject r12 = r12.optJSONObject(r14)     // Catch:{ Exception -> 0x004c }
            r11.a(r12, r13)     // Catch:{ Exception -> 0x004c }
            goto L_0x00fe
        L_0x00dd:
            com.ironsource.q9 r13 = com.ironsource.q9.d()
            r13.a((java.lang.Throwable) r12)
            r13 = 0
            r11.n = r13
            com.ironsource.mediationsdk.logger.IronLog r13 = com.ironsource.mediationsdk.logger.IronLog.INTERNAL
            java.lang.StringBuilder r14 = new java.lang.StringBuilder
            java.lang.String r0 = "exception "
            r14.<init>(r0)
            java.lang.String r12 = r12.getMessage()
            r14.append(r12)
            java.lang.String r12 = r14.toString()
            r13.error(r12)
        L_0x00fe:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.m5.<init>(org.json.JSONObject, int, org.json.JSONObject):void");
    }

    private void a(@Nullable JSONObject jSONObject, int i2) {
        this.f = i2;
        this.g = i2;
        this.h = i2;
        if (jSONObject != null) {
            int optInt = jSONObject.optInt(v, i2);
            this.g = optInt;
            this.h = jSONObject.optInt("price", optInt);
        }
    }

    private void a(JSONObject jSONObject, String str, List<String> list) throws JSONException {
        if (jSONObject.has(str)) {
            list.addAll(tk.b(jSONObject.getJSONArray(str)));
        }
    }
}
