package com.inmobi.media;

import com.inmobi.commons.core.configs.Config;
import com.inmobi.commons.core.configs.RootConfig;
import com.inmobi.sdk.InMobiSdk;
import java.util.HashMap;
import java.util.LinkedHashMap;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.Nullable;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.inmobi.media.t4  reason: case insensitive filesystem */
public final class C6015t4 {
    public static final C6015t4 a = new C6015t4();

    /* renamed from: b  reason: collision with root package name */
    public static JSONObject f4567b;
    public static JSONObject c;
    public static JSONObject d;
    public static RootConfig e;

    /* JADX WARNING: Removed duplicated region for block: B:21:0x0039 A[SYNTHETIC, Splitter:B:21:0x0039] */
    /* JADX WARNING: Removed duplicated region for block: B:28:0x004e  */
    /* JADX WARNING: Removed duplicated region for block: B:39:0x005f A[SYNTHETIC, Splitter:B:39:0x005f] */
    /* JADX WARNING: Removed duplicated region for block: B:49:0x0075  */
    /* JADX WARNING: Removed duplicated region for block: B:50:0x0078  */
    /* JADX WARNING: Removed duplicated region for block: B:89:? A[ORIG_RETURN, RETURN, SYNTHETIC] */
    @org.jetbrains.annotations.Nullable
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final org.json.JSONObject c() {
        /*
            android.content.Context r0 = com.inmobi.media.Kb.d()
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            r2 = 0
            if (r0 == 0) goto L_0x0011
            java.lang.String r3 = r0.getPackageName()
            goto L_0x0012
        L_0x0011:
            r3 = r2
        L_0x0012:
            java.lang.String r4 = "_preferences"
            java.lang.String r1 = oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7.OooO0oO(r1, r3, r4)
            if (r0 == 0) goto L_0x0020
            r3 = 0
            android.content.SharedPreferences r0 = r0.getSharedPreferences(r1, r3)
            goto L_0x0021
        L_0x0020:
            r0 = r2
        L_0x0021:
            if (r0 == 0) goto L_0x0071
            r1 = -1
            java.lang.String r3 = "IABTCF_TCString"
            java.lang.String r3 = r0.getString(r3, r2)     // Catch:{ Exception -> 0x0031 }
            java.lang.String r4 = "IABTCF_gdprApplies"
            int r4 = r0.getInt(r4, r1)     // Catch:{ Exception -> 0x0032 }
            goto L_0x0033
        L_0x0031:
            r3 = r2
        L_0x0032:
            r4 = r1
        L_0x0033:
            java.lang.String r5 = "gdpr"
            java.lang.String r6 = "gdpr_consent"
            if (r3 == 0) goto L_0x004b
            org.json.JSONObject r7 = new org.json.JSONObject     // Catch:{ JSONException -> 0x004b }
            r7.<init>()     // Catch:{ JSONException -> 0x004b }
            r7.put(r6, r3)     // Catch:{ JSONException -> 0x004b }
            if (r4 == r1) goto L_0x004c
            java.lang.String r1 = java.lang.String.valueOf(r4)     // Catch:{ JSONException -> 0x004b }
            r7.put(r5, r1)     // Catch:{ JSONException -> 0x004b }
            goto L_0x004c
        L_0x004b:
            r7 = r2
        L_0x004c:
            if (r7 != 0) goto L_0x006f
            java.lang.String r1 = "IABConsent_ConsentString"
            java.lang.String r1 = r0.getString(r1, r2)     // Catch:{ Exception -> 0x005b }
            java.lang.String r3 = "IABConsent_SubjectToGDPR"
            java.lang.String r0 = r0.getString(r3, r2)     // Catch:{ Exception -> 0x005c }
            goto L_0x005d
        L_0x005b:
            r1 = r2
        L_0x005c:
            r0 = r2
        L_0x005d:
            if (r1 == 0) goto L_0x006e
            org.json.JSONObject r3 = new org.json.JSONObject     // Catch:{ JSONException -> 0x006e }
            r3.<init>()     // Catch:{ JSONException -> 0x006e }
            r3.put(r6, r1)     // Catch:{ JSONException -> 0x006e }
            if (r0 == 0) goto L_0x006c
            r3.put(r5, r0)     // Catch:{ JSONException -> 0x006e }
        L_0x006c:
            r7 = r3
            goto L_0x006f
        L_0x006e:
            r7 = r2
        L_0x006f:
            if (r7 != 0) goto L_0x00cf
        L_0x0071:
            org.json.JSONObject r0 = c
            if (r0 != 0) goto L_0x0078
            org.json.JSONObject r7 = f4567b
            goto L_0x00cf
        L_0x0078:
            org.json.JSONObject r1 = f4567b
            if (r1 != 0) goto L_0x007e
        L_0x007c:
            r7 = r0
            goto L_0x00cf
        L_0x007e:
            org.json.JSONObject r0 = new org.json.JSONObject
            r0.<init>()
            org.json.JSONObject r1 = c
            if (r1 == 0) goto L_0x008c
            java.util.Iterator r1 = r1.keys()
            goto L_0x008d
        L_0x008c:
            r1 = r2
        L_0x008d:
            if (r1 == 0) goto L_0x00a9
        L_0x008f:
            boolean r3 = r1.hasNext()
            if (r3 == 0) goto L_0x00a9
            java.lang.Object r3 = r1.next()
            java.lang.String r3 = (java.lang.String) r3
            org.json.JSONObject r4 = c     // Catch:{ JSONException -> 0x008f }
            if (r4 == 0) goto L_0x00a4
            java.lang.Object r4 = r4.opt(r3)     // Catch:{ JSONException -> 0x008f }
            goto L_0x00a5
        L_0x00a4:
            r4 = r2
        L_0x00a5:
            r0.put(r3, r4)     // Catch:{ JSONException -> 0x008f }
            goto L_0x008f
        L_0x00a9:
            org.json.JSONObject r1 = f4567b
            if (r1 == 0) goto L_0x00b2
            java.util.Iterator r1 = r1.keys()
            goto L_0x00b3
        L_0x00b2:
            r1 = r2
        L_0x00b3:
            if (r1 == 0) goto L_0x007c
        L_0x00b5:
            boolean r3 = r1.hasNext()
            if (r3 == 0) goto L_0x007c
            java.lang.Object r3 = r1.next()
            java.lang.String r3 = (java.lang.String) r3
            org.json.JSONObject r4 = f4567b     // Catch:{ JSONException -> 0x00b5 }
            if (r4 == 0) goto L_0x00ca
            java.lang.Object r4 = r4.opt(r3)     // Catch:{ JSONException -> 0x00b5 }
            goto L_0x00cb
        L_0x00ca:
            r4 = r2
        L_0x00cb:
            r0.put(r3, r4)     // Catch:{ JSONException -> 0x00b5 }
            goto L_0x00b5
        L_0x00cf:
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.inmobi.media.C6015t4.c():org.json.JSONObject");
    }

    public static /* synthetic */ void d() {
    }

    public static final byte e() {
        JSONObject c2 = c();
        if (c2 == null) {
            return -1;
        }
        if (c2.has(InMobiSdk.IM_GDPR_CONSENT_IAB)) {
            return 1;
        }
        if (!c2.has(InMobiSdk.IM_GDPR_CONSENT_AVAILABLE)) {
            return -1;
        }
        try {
            return c2.getBoolean(InMobiSdk.IM_GDPR_CONSENT_AVAILABLE) ? (byte) 1 : 0;
        } catch (JSONException unused) {
            return -1;
        }
    }

    public static /* synthetic */ void f() {
    }

    public static final void h() {
        HashMap hashMap = C6084y3.a;
        Config a2 = C6084y3.a(Kb.b(), "root");
        C8255OooO0o0.OooOO0O(a2, "null cannot be cast to non-null type com.inmobi.commons.core.configs.RootConfig");
        e = (RootConfig) a2;
    }

    public static final void i() {
        f4567b = null;
        c = null;
        d = null;
        e = null;
    }

    public final void a(@Nullable JSONObject jSONObject) {
        d = jSONObject;
    }

    @Nullable
    public final JSONObject b() {
        return d;
    }

    @Nullable
    public final JSONObject g() {
        return f4567b;
    }

    public final void j() {
        LinkedHashMap linkedHashMap = K2.a;
        e = (RootConfig) V4.a("root", "null cannot be cast to non-null type com.inmobi.commons.core.configs.RootConfig", (J2) null);
    }

    public static /* synthetic */ boolean a(C6015t4 t4Var, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            z = false;
        }
        return t4Var.a(z);
    }

    public static final void b(@Nullable JSONObject jSONObject) {
        if (jSONObject != null) {
            f4567b = jSONObject;
        }
    }

    public final boolean a(boolean z) {
        if (e == null) {
            j();
        }
        byte e2 = e();
        RootConfig rootConfig = e;
        Boolean valueOf = rootConfig != null ? Boolean.valueOf(rootConfig.shouldTransmitRequest()) : null;
        if (e2 == 1 || C8255OooO0o0.OooO0o(valueOf, Boolean.TRUE) || z) {
            return true;
        }
        return false;
    }

    public final boolean a() {
        return a(this, false, 1, (Object) null);
    }

    public static final void c(@Nullable JSONObject jSONObject) {
        if (jSONObject != null) {
            c = jSONObject;
        }
    }
}
