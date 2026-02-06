package com.inmobi.media;

import android.content.Context;
import com.ironsource.ko;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.json.JSONObject;

public final class S extends C5904l9 {
    public String A = "json";
    public String B;
    public String C;
    public Map D;
    public final Y y;
    public final C5992r9 z;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public S(String str, Kc kc, String str2, Y y2, C5992r9 r9Var, C5810f5 f5Var, boolean z2) {
        super(ko.f4878b, str, kc, false, f5Var, "application/x-www-form-urlencoded", z2);
        String str3 = str2;
        C8255OooO0o0.OooOOO0(y2, "adPlacement");
        this.y = y2;
        this.z = r9Var;
        this.m = Kb.b();
        HashMap hashMap = this.k;
        if (hashMap != null) {
            hashMap.putAll(N3.c());
            String str4 = C5761c1.f4469b;
            if (str4 != null) {
                String str5 = (String) hashMap.put("u-appIS", str4);
            }
            hashMap.put("client-request-id", y2.d());
            if (str3 != null) {
                hashMap.put("u-appcache", str2);
            }
            hashMap.put("sdk-flavor", "row");
        }
    }

    public static JSONObject a(String str) {
        C8255OooO0o0.OooOOO0(str, "adType");
        if (str.equals("banner")) {
            return C5750b5.c.a();
        }
        if (!MimeTypes.BASE_TYPE_AUDIO.equals(str)) {
            return new JSONObject();
        }
        X4 x4 = X4.c;
        JSONObject jSONObject = new JSONObject();
        long j = x4.a / 1000;
        if (j != 0) {
            jSONObject.put("a-lastAudioPlayedTs", String.valueOf(j));
        }
        int i = x4.f4408b;
        if (i > 0) {
            jSONObject.put("a-audioFreq", String.valueOf(i));
        }
        Context d = Kb.d();
        if (d != null) {
            ConcurrentHashMap concurrentHashMap = C5796e6.f4488b;
            int i2 = C5781d6.a(d, "audio_pref_file").a.getInt("user_mute_count", -1);
            if (i2 > 0) {
                jSONObject.put("a-umc", String.valueOf(i2));
            }
        }
        return jSONObject;
    }

    /* JADX WARNING: Removed duplicated region for block: B:109:0x026a  */
    /* JADX WARNING: Removed duplicated region for block: B:112:0x0275  */
    /* JADX WARNING: Removed duplicated region for block: B:115:0x0286  */
    /* JADX WARNING: Removed duplicated region for block: B:118:0x0297  */
    /* JADX WARNING: Removed duplicated region for block: B:121:0x02a8  */
    /* JADX WARNING: Removed duplicated region for block: B:124:0x02b9  */
    /* JADX WARNING: Removed duplicated region for block: B:127:0x02ca  */
    /* JADX WARNING: Removed duplicated region for block: B:130:0x02db  */
    /* JADX WARNING: Removed duplicated region for block: B:133:0x02ec  */
    /* JADX WARNING: Removed duplicated region for block: B:136:0x02fd  */
    /* JADX WARNING: Removed duplicated region for block: B:139:0x030e  */
    /* JADX WARNING: Removed duplicated region for block: B:142:0x031f  */
    /* JADX WARNING: Removed duplicated region for block: B:150:0x0361  */
    /* JADX WARNING: Removed duplicated region for block: B:156:0x03a4  */
    /* JADX WARNING: Removed duplicated region for block: B:163:? A[RETURN, SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:87:0x01ef  */
    /* JADX WARNING: Removed duplicated region for block: B:95:0x0233  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void f() {
        /*
            r11 = this;
            super.f()
            java.util.HashMap r0 = r11.k
            if (r0 == 0) goto L_0x03b0
            com.inmobi.media.Qc r1 = com.inmobi.media.Pc.a()
            java.lang.String r2 = r1.a
            if (r2 == 0) goto L_0x0017
            java.lang.String r3 = "ufid"
            java.lang.Object r2 = r0.put(r3, r2)
            java.lang.String r2 = (java.lang.String) r2
        L_0x0017:
            boolean r1 = r1.f4413b
            java.lang.String r1 = java.lang.String.valueOf(r1)
            java.lang.String r2 = "is-unifid-service-used"
            r0.put(r2, r1)
            java.lang.String r1 = r11.A
            java.lang.String r2 = "format"
            r0.put(r2, r1)
            java.lang.String r1 = r11.B
            if (r1 == 0) goto L_0x0035
            java.lang.String r2 = "adtype"
            java.lang.Object r1 = r0.put(r2, r1)
            java.lang.String r1 = (java.lang.String) r1
        L_0x0035:
            com.inmobi.media.y6 r1 = com.inmobi.media.C6087y6.a
            java.util.HashMap r1 = r1.b()
            r0.putAll(r1)
            java.util.HashMap r1 = new java.util.HashMap
            r1.<init>()
            boolean r2 = com.inmobi.media.C6087y6.c()
            java.lang.String r3 = "DENIED"
            if (r2 == 0) goto L_0x0053
            boolean r2 = com.inmobi.media.C6087y6.e()
            if (r2 == 0) goto L_0x0053
            java.lang.String r3 = "AUTHORISED"
        L_0x0053:
            java.util.Locale r2 = java.util.Locale.ENGLISH
            java.lang.String r4 = "ENGLISH"
            java.lang.String r5 = "this as java.lang.String).toLowerCase(locale)"
            java.lang.String r2 = oOOO0O0O.o000ooo0.OooOOO0.OooO0o(r2, r4, r3, r2, r5)
            java.lang.String r3 = "loc-consent-status"
            r1.put(r3, r2)
            r0.putAll(r1)
            java.util.HashMap r1 = com.inmobi.media.C5807f2.a()
            r0.putAll(r1)
            java.util.HashMap r1 = com.inmobi.media.C5807f2.b()
            r0.putAll(r1)
            java.util.HashMap r1 = com.inmobi.media.C5807f2.c()
            r0.putAll(r1)
            com.inmobi.media.r9 r1 = r11.z
            if (r1 == 0) goto L_0x0085
            java.util.Map r1 = r1.a
            if (r1 == 0) goto L_0x0085
            r0.putAll(r1)
        L_0x0085:
            java.util.LinkedHashMap r1 = com.inmobi.media.K2.a
            java.lang.String r1 = r11.m
            java.lang.String r2 = "signals"
            r3 = 0
            com.inmobi.commons.core.configs.Config r1 = com.inmobi.media.I2.a(r2, r1, r3)
            boolean r4 = r1 instanceof com.inmobi.commons.core.configs.SignalsConfig
            if (r4 == 0) goto L_0x0097
            com.inmobi.commons.core.configs.SignalsConfig r1 = (com.inmobi.commons.core.configs.SignalsConfig) r1
            goto L_0x0098
        L_0x0097:
            r1 = r3
        L_0x0098:
            r4 = 0
            java.lang.String r5 = "toString(...)"
            r6 = 1
            if (r1 == 0) goto L_0x00cd
            com.inmobi.commons.core.configs.SignalsConfig$PublisherConfig r1 = r1.getPublisherConfig()
            if (r1 == 0) goto L_0x00cd
            boolean r1 = r1.getEnableMCO()
            if (r1 != r6) goto L_0x00cd
            com.inmobi.media.aa r1 = com.inmobi.media.C5740aa.a
            r1.getClass()
            com.inmobi.media.v1 r7 = com.inmobi.media.C5740aa.d
            kotlin.reflect.KProperty[] r8 = com.inmobi.media.C5740aa.f4459b
            r8 = r8[r4]
            java.lang.Object r1 = r7.getValue(r1, r8)
            org.json.JSONObject r1 = (org.json.JSONObject) r1
            int r7 = r1.length()
            if (r7 <= 0) goto L_0x00cd
            java.lang.String r1 = r1.toString()
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r1, r5)
            java.lang.String r7 = "extData"
            r0.put(r7, r1)
        L_0x00cd:
            java.util.HashMap r1 = new java.util.HashMap
            r1.<init>()
            java.util.HashMap r7 = com.inmobi.media.B2.a
            r1.putAll(r7)
            r0.putAll(r1)
            java.lang.String r1 = r11.C
            if (r1 == 0) goto L_0x00e6
            java.lang.String r7 = "p-keywords"
            java.lang.Object r1 = r0.put(r7, r1)
            java.lang.String r1 = (java.lang.String) r1
        L_0x00e6:
            com.inmobi.media.Y r1 = r11.y
            java.lang.String r1 = r1.j()
            java.lang.String r7 = "others"
            boolean r1 = r7.equals(r1)
            if (r1 == 0) goto L_0x00f7
            java.lang.String r1 = "M10N_CONTEXT_OTHER"
            goto L_0x00f9
        L_0x00f7:
            java.lang.String r1 = "M10N_CONTEXT_ACTIVITY"
        L_0x00f9:
            java.lang.String r7 = "m10n_context"
            r0.put(r7, r1)
            com.inmobi.media.Y r1 = r11.y
            java.util.Map r1 = r1.f()
            if (r1 == 0) goto L_0x0130
            java.util.Set r1 = r1.entrySet()
            java.util.Iterator r1 = r1.iterator()
        L_0x010e:
            boolean r7 = r1.hasNext()
            if (r7 == 0) goto L_0x0130
            java.lang.Object r7 = r1.next()
            java.util.Map$Entry r7 = (java.util.Map.Entry) r7
            java.lang.Object r8 = r7.getKey()
            java.lang.String r8 = (java.lang.String) r8
            java.lang.Object r7 = r7.getValue()
            java.lang.String r7 = (java.lang.String) r7
            boolean r9 = r0.containsKey(r8)
            if (r9 != 0) goto L_0x010e
            r0.put(r8, r7)
            goto L_0x010e
        L_0x0130:
            java.util.Map r1 = r11.D
            if (r1 == 0) goto L_0x0137
            r0.putAll(r1)
        L_0x0137:
            com.inmobi.media.Y r1 = r11.y
            long r7 = r1.g()
            r9 = -9223372036854775808
            int r1 = (r7 > r9 ? 1 : (r7 == r9 ? 0 : -1))
            if (r1 == 0) goto L_0x0152
            com.inmobi.media.Y r1 = r11.y
            long r7 = r1.g()
            java.lang.String r1 = java.lang.String.valueOf(r7)
            java.lang.String r7 = "im-plid"
            r0.put(r7, r1)
        L_0x0152:
            com.inmobi.media.Y r1 = r11.y
            java.lang.String r1 = r1.h()
            java.lang.String r7 = "int-origin"
            r0.put(r7, r1)
            java.util.LinkedHashMap r1 = com.inmobi.media.K2.a
            java.lang.String r1 = r11.m
            com.inmobi.commons.core.configs.Config r1 = com.inmobi.media.I2.a(r2, r1, r3)
            boolean r2 = r1 instanceof com.inmobi.commons.core.configs.SignalsConfig
            if (r2 == 0) goto L_0x016c
            com.inmobi.commons.core.configs.SignalsConfig r1 = (com.inmobi.commons.core.configs.SignalsConfig) r1
            goto L_0x016d
        L_0x016c:
            r1 = r3
        L_0x016d:
            if (r1 == 0) goto L_0x0174
            org.json.JSONObject r1 = r1.getExt()
            goto L_0x0175
        L_0x0174:
            r1 = r3
        L_0x0175:
            if (r1 == 0) goto L_0x0189
            int r2 = r1.length()
            if (r2 <= 0) goto L_0x0189
            java.lang.String r1 = r1.toString()
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r1, r5)
            java.lang.String r2 = "im-ext"
            r0.put(r2, r1)
        L_0x0189:
            java.lang.String r1 = com.inmobi.media.C5815fa.a
            java.util.LinkedHashMap r1 = new java.util.LinkedHashMap
            r1.<init>()
            java.lang.String r2 = com.inmobi.media.C5815fa.a
            if (r2 == 0) goto L_0x019a
            java.lang.String r7 = "u-nip"
            r1.put(r7, r2)
            goto L_0x019b
        L_0x019a:
            r1 = r3
        L_0x019b:
            if (r1 == 0) goto L_0x01a0
            r0.putAll(r1)
        L_0x01a0:
            com.inmobi.media.E3 r1 = com.inmobi.media.E3.a
            boolean r2 = r1.y()
            if (r2 == 0) goto L_0x01b3
            java.lang.String r2 = com.inmobi.media.N3.e()
            if (r2 == 0) goto L_0x01b3
            java.lang.String r7 = "d-device-gesture-margins"
            r0.put(r7, r2)
        L_0x01b3:
            android.content.Context r2 = com.inmobi.media.Kb.d()
            java.lang.String r2 = com.inmobi.media.C6000s3.a(r2)
            if (r2 == 0) goto L_0x01d7
            java.lang.String r2 = r11.m
            java.lang.String r7 = "ads"
            com.inmobi.commons.core.configs.Config r2 = com.inmobi.media.I2.a(r7, r2, r3)
            boolean r7 = r2 instanceof com.inmobi.commons.core.configs.AdConfig
            if (r7 == 0) goto L_0x01cc
            com.inmobi.commons.core.configs.AdConfig r2 = (com.inmobi.commons.core.configs.AdConfig) r2
            goto L_0x01cd
        L_0x01cc:
            r2 = r3
        L_0x01cd:
            if (r2 == 0) goto L_0x01d7
            boolean r2 = r2.isCCTEnabled()
            if (r2 != r6) goto L_0x01d7
            r2 = r6
            goto L_0x01d8
        L_0x01d7:
            r2 = r4
        L_0x01d8:
            java.lang.String r2 = java.lang.String.valueOf(r2)
            java.lang.String r7 = "cct-enabled"
            r0.put(r7, r2)
            oOOO0O0O.oO0oO00o.SJowARcXwM r2 = com.inmobi.media.C5790e0.c
            java.lang.Object r7 = r2.getValue()
            java.util.concurrent.CopyOnWriteArrayList r7 = (java.util.concurrent.CopyOnWriteArrayList) r7
            boolean r7 = r7.isEmpty()
            if (r7 != 0) goto L_0x0206
            org.json.JSONArray r7 = new org.json.JSONArray
            java.lang.Object r2 = r2.getValue()
            java.util.concurrent.CopyOnWriteArrayList r2 = (java.util.concurrent.CopyOnWriteArrayList) r2
            r7.<init>(r2)
            java.lang.String r2 = r7.toString()
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r2, r5)
            java.lang.String r7 = "u-r-crid"
            r0.put(r7, r2)
        L_0x0206:
            java.lang.String r2 = r11.B
            if (r2 == 0) goto L_0x0224
            org.json.JSONObject r7 = a(r2)
            int r7 = r7.length()
            if (r7 <= 0) goto L_0x0224
            org.json.JSONObject r2 = a(r2)
            java.lang.String r2 = r2.toString()
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r2, r5)
            java.lang.String r7 = "audioObject"
            r0.put(r7, r2)
        L_0x0224:
            java.util.HashMap r2 = com.inmobi.media.C5770ca.a()
            r0.putAll(r2)
            android.content.Context r2 = com.inmobi.media.Kb.d()
            java.lang.String r7 = ""
            if (r2 == 0) goto L_0x0263
            android.content.Context r2 = com.inmobi.media.Kb.d()
            java.lang.StringBuilder r8 = new java.lang.StringBuilder
            r8.<init>()
            if (r2 == 0) goto L_0x0243
            java.lang.String r9 = r2.getPackageName()
            goto L_0x0244
        L_0x0243:
            r9 = r3
        L_0x0244:
            java.lang.String r10 = "_preferences"
            java.lang.String r8 = oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7.OooO0oO(r8, r9, r10)
            if (r2 == 0) goto L_0x0250
            android.content.SharedPreferences r3 = r2.getSharedPreferences(r8, r4)
        L_0x0250:
            if (r3 == 0) goto L_0x0263
            java.lang.String r2 = "IABGPP_HDR_GppString"
            boolean r4 = r3.contains(r2)
            if (r4 != r6) goto L_0x0263
            java.lang.String r2 = r3.getString(r2, r7)
            java.lang.String r2 = java.lang.String.valueOf(r2)
            goto L_0x0264
        L_0x0263:
            r2 = r7
        L_0x0264:
            boolean r3 = com.inmobi.media.C6083y2.a((java.lang.String) r2)
            if (r3 == 0) goto L_0x026f
            java.lang.String r3 = "gpp"
            r0.put(r3, r2)
        L_0x026f:
            kotlin.Pair r2 = r1.i()
            if (r2 == 0) goto L_0x0280
            java.lang.Object r3 = r2.getFirst()
            java.lang.Object r2 = r2.getSecond()
            r0.put(r3, r2)
        L_0x0280:
            kotlin.Pair r2 = r1.k()
            if (r2 == 0) goto L_0x0291
            java.lang.Object r3 = r2.getFirst()
            java.lang.Object r2 = r2.getSecond()
            r0.put(r3, r2)
        L_0x0291:
            kotlin.Pair r2 = r1.c()
            if (r2 == 0) goto L_0x02a2
            java.lang.Object r3 = r2.getFirst()
            java.lang.Object r2 = r2.getSecond()
            r0.put(r3, r2)
        L_0x02a2:
            kotlin.Pair r2 = r1.f()
            if (r2 == 0) goto L_0x02b3
            java.lang.Object r3 = r2.getFirst()
            java.lang.Object r2 = r2.getSecond()
            r0.put(r3, r2)
        L_0x02b3:
            kotlin.Pair r2 = r1.t()
            if (r2 == 0) goto L_0x02c4
            java.lang.Object r3 = r2.getFirst()
            java.lang.Object r2 = r2.getSecond()
            r0.put(r3, r2)
        L_0x02c4:
            kotlin.Pair r2 = r1.d()
            if (r2 == 0) goto L_0x02d5
            java.lang.Object r3 = r2.getFirst()
            java.lang.Object r2 = r2.getSecond()
            r0.put(r3, r2)
        L_0x02d5:
            kotlin.Pair r2 = r1.u()
            if (r2 == 0) goto L_0x02e6
            java.lang.Object r3 = r2.getFirst()
            java.lang.Object r2 = r2.getSecond()
            r0.put(r3, r2)
        L_0x02e6:
            kotlin.Pair r2 = r1.g()
            if (r2 == 0) goto L_0x02f7
            java.lang.Object r3 = r2.getFirst()
            java.lang.Object r2 = r2.getSecond()
            r0.put(r3, r2)
        L_0x02f7:
            kotlin.Pair r2 = r1.h()
            if (r2 == 0) goto L_0x0308
            java.lang.Object r3 = r2.getFirst()
            java.lang.Object r2 = r2.getSecond()
            r0.put(r3, r2)
        L_0x0308:
            kotlin.Pair r2 = r1.b()
            if (r2 == 0) goto L_0x0319
            java.lang.Object r3 = r2.getFirst()
            java.lang.Object r2 = r2.getSecond()
            r0.put(r3, r2)
        L_0x0319:
            kotlin.Pair r1 = r1.j()
            if (r1 == 0) goto L_0x032a
            java.lang.Object r2 = r1.getFirst()
            java.lang.Object r1 = r1.getSecond()
            r0.put(r2, r1)
        L_0x032a:
            boolean r1 = com.inmobi.media.C5791e1.a()
            if (r1 != 0) goto L_0x0331
            goto L_0x035b
        L_0x0331:
            com.google.android.gms.appset.AppSetIdInfo r1 = com.inmobi.media.C5791e1.a
            if (r1 == 0) goto L_0x035b
            java.lang.String r2 = r1.getId()
            java.lang.String r3 = "getId(...)"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r2, r3)
            java.lang.String r3 = "d-app-set-id"
            r0.put(r3, r2)
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>(r7)
            int r1 = r1.getScope()
            r2.append(r1)
            java.lang.String r1 = r2.toString()
            java.lang.String r2 = "d-app-set-scope"
            java.lang.Object r1 = r0.put(r2, r1)
            java.lang.String r1 = (java.lang.String) r1
        L_0x035b:
            boolean r1 = com.inmobi.media.C5763c3.d()
            if (r1 == 0) goto L_0x0398
            java.lang.String r1 = "ik"
            java.lang.String r2 = com.inmobi.media.C5763c3.g
            r0.put(r1, r2)
            java.lang.String r1 = com.inmobi.media.C5763c3.c()
            java.lang.String r2 = "c_data"
            r0.put(r2, r1)
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>(r7)
            android.content.Context r2 = com.inmobi.media.Kb.d()
            if (r2 == 0) goto L_0x038c
            java.util.concurrent.ConcurrentHashMap r3 = com.inmobi.media.C5796e6.f4488b
            java.lang.String r3 = "c_data_store"
            com.inmobi.media.e6 r2 = com.inmobi.media.C5781d6.a(r2, r3)
            java.lang.String r3 = "akv"
            android.content.SharedPreferences r2 = r2.a
            int r6 = r2.getInt(r3, r6)
        L_0x038c:
            r1.append(r6)
            java.lang.String r1 = r1.toString()
            java.lang.String r2 = "aKV"
            r0.put(r2, r1)
        L_0x0398:
            com.inmobi.media.Pb r1 = com.inmobi.media.Pb.a
            org.json.JSONObject r1 = r1.b()
            int r2 = r1.length()
            if (r2 <= 0) goto L_0x03b0
            java.lang.String r1 = r1.toString()
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r1, r5)
            java.lang.String r2 = "sData"
            r0.put(r2, r1)
        L_0x03b0:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.inmobi.media.S.f():void");
    }
}
