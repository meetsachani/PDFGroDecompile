package com.inmobi.media;

import com.inmobi.commons.core.configs.AdConfig;
import com.inmobi.commons.core.configs.RootConfig;
import com.ironsource.ko;
import java.util.Map;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

public final class Gc extends C5904l9 {
    public final String A = "Gc";
    public String B;
    public Map C;
    public final RootConfig y;
    public final AdConfig z;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public Gc(Kc kc, C5825g5 g5Var, RootConfig rootConfig, AdConfig adConfig) {
        super(ko.f4878b, (String) null, kc, false, (C5810f5) g5Var, "application/x-www-form-urlencoded", 64);
        C8255OooO0o0.OooOOO0(kc, "uidMap");
        C8255OooO0o0.OooOOO0(rootConfig, "rootConfig");
        C8255OooO0o0.OooOOO0(adConfig, "adConfig");
        this.y = rootConfig;
        this.z = adConfig;
        this.m = Kb.b();
        this.t = true;
        this.u = true;
        this.o = Kb.o();
    }

    /* JADX WARNING: type inference failed for: r1v34, types: [com.inmobi.commons.core.configs.Config] */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Removed duplicated region for block: B:102:0x0204  */
    /* JADX WARNING: Removed duplicated region for block: B:107:0x022d  */
    /* JADX WARNING: Removed duplicated region for block: B:114:0x0266  */
    /* JADX WARNING: Removed duplicated region for block: B:117:0x027b  */
    /* JADX WARNING: Removed duplicated region for block: B:120:0x029e  */
    /* JADX WARNING: Removed duplicated region for block: B:123:0x02b2  */
    /* JADX WARNING: Removed duplicated region for block: B:126:0x02c3  */
    /* JADX WARNING: Removed duplicated region for block: B:129:0x02d4  */
    /* JADX WARNING: Removed duplicated region for block: B:132:0x02e5  */
    /* JADX WARNING: Removed duplicated region for block: B:135:0x02f6  */
    /* JADX WARNING: Removed duplicated region for block: B:138:0x0307  */
    /* JADX WARNING: Removed duplicated region for block: B:141:0x0318  */
    /* JADX WARNING: Removed duplicated region for block: B:144:0x0329  */
    /* JADX WARNING: Removed duplicated region for block: B:147:0x033a  */
    /* JADX WARNING: Removed duplicated region for block: B:150:0x034b  */
    /* JADX WARNING: Removed duplicated region for block: B:153:0x035c  */
    /* JADX WARNING: Removed duplicated region for block: B:161:0x039e  */
    /* JADX WARNING: Removed duplicated region for block: B:168:0x03e3  */
    /* JADX WARNING: Removed duplicated region for block: B:170:0x03e6  */
    /* JADX WARNING: Removed duplicated region for block: B:177:? A[RETURN, SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:25:0x007b  */
    /* JADX WARNING: Removed duplicated region for block: B:28:0x008b  */
    /* JADX WARNING: Removed duplicated region for block: B:31:0x00ca  */
    /* JADX WARNING: Removed duplicated region for block: B:34:0x00e3  */
    /* JADX WARNING: Removed duplicated region for block: B:42:0x011b  */
    /* JADX WARNING: Removed duplicated region for block: B:43:0x011e  */
    /* JADX WARNING: Removed duplicated region for block: B:45:0x0121  */
    /* JADX WARNING: Removed duplicated region for block: B:46:0x0126  */
    /* JADX WARNING: Removed duplicated region for block: B:51:0x0130  */
    /* JADX WARNING: Removed duplicated region for block: B:52:0x0132  */
    /* JADX WARNING: Removed duplicated region for block: B:54:0x0135  */
    /* JADX WARNING: Removed duplicated region for block: B:57:0x0149  */
    /* JADX WARNING: Removed duplicated region for block: B:58:0x014f  */
    /* JADX WARNING: Removed duplicated region for block: B:60:0x0152  */
    /* JADX WARNING: Removed duplicated region for block: B:70:0x017b  */
    /* JADX WARNING: Removed duplicated region for block: B:71:0x017d  */
    /* JADX WARNING: Removed duplicated region for block: B:74:0x0196  */
    /* JADX WARNING: Removed duplicated region for block: B:89:0x01cf  */
    /* JADX WARNING: Removed duplicated region for block: B:92:0x01ec  */
    /* JADX WARNING: Removed duplicated region for block: B:98:0x01fd  */
    /* JADX WARNING: Removed duplicated region for block: B:99:0x01ff  */
    /* JADX WARNING: Unknown variable types count: 1 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void f() {
        /*
            r10 = this;
            super.f()
            java.util.HashMap r0 = r10.k
            if (r0 == 0) goto L_0x03f2
            java.lang.Boolean r1 = com.inmobi.media.C5770ca.f4474b
            r2 = 0
            if (r1 == 0) goto L_0x0011
            boolean r1 = r1.booleanValue()
            goto L_0x0037
        L_0x0011:
            android.content.Context r1 = com.inmobi.media.Kb.d()
            if (r1 == 0) goto L_0x002d
            java.util.concurrent.ConcurrentHashMap r3 = com.inmobi.media.C5796e6.f4488b
            java.lang.String r3 = "user_info_store"
            com.inmobi.media.e6 r1 = com.inmobi.media.C5781d6.a(r1, r3)
            java.lang.String r3 = "user_age_restricted"
            android.content.SharedPreferences r1 = r1.a
            boolean r1 = r1.getBoolean(r3, r2)
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r1)
            com.inmobi.media.C5770ca.f4474b = r1
        L_0x002d:
            java.lang.Boolean r1 = com.inmobi.media.C5770ca.f4474b
            if (r1 == 0) goto L_0x0036
            boolean r1 = r1.booleanValue()
            goto L_0x0037
        L_0x0036:
            r1 = r2
        L_0x0037:
            java.lang.String r3 = "TAG"
            r4 = 0
            if (r1 == 0) goto L_0x0043
            java.lang.String r1 = r10.A
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r1, r3)
        L_0x0041:
            r1 = r4
            goto L_0x0079
        L_0x0043:
            com.inmobi.commons.core.configs.RootConfig r1 = r10.y
            java.util.List r1 = r1.getIpAddrTPSupport()
            java.lang.String r5 = com.inmobi.media.Lb.d()
            boolean r1 = oOOO0O0O.oO0oO0.OooOO0.o00000(r1, r5)
            if (r1 != 0) goto L_0x0065
            java.lang.String r1 = r10.A
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r1, r3)
            com.inmobi.commons.core.configs.RootConfig r1 = r10.y
            java.util.List r1 = r1.getIpAddrTPSupport()
            java.util.Objects.toString(r1)
            com.inmobi.media.Lb.d()
            goto L_0x0041
        L_0x0065:
            java.lang.String r1 = com.inmobi.media.C5930n5.c
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0(r1)
            java.lang.String r1 = com.inmobi.media.C5930n5.f4542b
            if (r1 == 0) goto L_0x0074
            int r5 = r1.length()
            if (r5 != 0) goto L_0x0079
        L_0x0074:
            java.lang.String r5 = r10.A
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r5, r3)
        L_0x0079:
            if (r1 == 0) goto L_0x0083
            java.lang.String r3 = "cip"
            java.lang.Object r1 = r0.put(r3, r1)
            java.lang.String r1 = (java.lang.String) r1
        L_0x0083:
            com.inmobi.media.Qc r1 = com.inmobi.media.Pc.a()
            java.lang.String r3 = r1.a
            if (r3 == 0) goto L_0x0093
            java.lang.String r5 = "ufid"
            java.lang.Object r3 = r0.put(r5, r3)
            java.lang.String r3 = (java.lang.String) r3
        L_0x0093:
            boolean r1 = r1.f4413b
            java.lang.String r1 = java.lang.String.valueOf(r1)
            java.lang.String r3 = "is-unifid-service-used"
            r0.put(r3, r1)
            com.inmobi.media.y6 r1 = com.inmobi.media.C6087y6.a
            java.util.HashMap r1 = r1.b()
            r0.putAll(r1)
            java.util.HashMap r1 = com.inmobi.media.G4.a()
            r0.putAll(r1)
            com.inmobi.media.E3 r1 = com.inmobi.media.E3.a
            android.content.Context r3 = com.inmobi.media.Kb.d()
            boolean r5 = r10.o
            int r1 = r1.a(r3, r5)
            java.lang.String r1 = java.lang.String.valueOf(r1)
            java.lang.String r3 = "d-media-volume"
            r0.put(r3, r1)
            r10.a((java.util.HashMap) r0)
            java.lang.String r1 = r10.B
            if (r1 == 0) goto L_0x00d2
            java.lang.String r3 = "p-keywords"
            java.lang.Object r1 = r0.put(r3, r1)
            java.lang.String r1 = (java.lang.String) r1
        L_0x00d2:
            java.util.HashMap r1 = new java.util.HashMap
            r1.<init>()
            java.util.HashMap r3 = com.inmobi.media.B2.a
            r1.putAll(r3)
            r0.putAll(r1)
            java.util.Map r1 = r10.C
            if (r1 == 0) goto L_0x010d
            java.util.Set r1 = r1.entrySet()
            java.util.Iterator r1 = r1.iterator()
        L_0x00eb:
            boolean r3 = r1.hasNext()
            if (r3 == 0) goto L_0x010d
            java.lang.Object r3 = r1.next()
            java.util.Map$Entry r3 = (java.util.Map.Entry) r3
            java.lang.Object r5 = r3.getKey()
            boolean r5 = r0.containsKey(r5)
            if (r5 != 0) goto L_0x00eb
            java.lang.Object r5 = r3.getKey()
            java.lang.Object r3 = r3.getValue()
            r0.put(r5, r3)
            goto L_0x00eb
        L_0x010d:
            java.util.LinkedHashMap r1 = com.inmobi.media.K2.a
            java.lang.String r1 = r10.m
            java.lang.String r3 = "signals"
            com.inmobi.commons.core.configs.Config r1 = com.inmobi.media.I2.a(r3, r1, r4)
            boolean r5 = r1 instanceof com.inmobi.commons.core.configs.SignalsConfig
            if (r5 == 0) goto L_0x011e
            com.inmobi.commons.core.configs.SignalsConfig r1 = (com.inmobi.commons.core.configs.SignalsConfig) r1
            goto L_0x011f
        L_0x011e:
            r1 = r4
        L_0x011f:
            if (r1 == 0) goto L_0x0126
            org.json.JSONObject r1 = r1.getExt()
            goto L_0x0127
        L_0x0126:
            r1 = r4
        L_0x0127:
            r5 = 1
            if (r1 == 0) goto L_0x0132
            int r6 = r1.length()
            if (r6 <= 0) goto L_0x0132
            r6 = r5
            goto L_0x0133
        L_0x0132:
            r6 = r2
        L_0x0133:
            if (r6 == 0) goto L_0x013e
            java.lang.String r1 = java.lang.String.valueOf(r1)
            java.lang.String r6 = "im-ext"
            r0.put(r6, r1)
        L_0x013e:
            java.lang.String r1 = com.inmobi.media.C5815fa.a
            java.util.LinkedHashMap r1 = new java.util.LinkedHashMap
            r1.<init>()
            java.lang.String r6 = com.inmobi.media.C5815fa.a
            if (r6 == 0) goto L_0x014f
            java.lang.String r7 = "u-nip"
            r1.put(r7, r6)
            goto L_0x0150
        L_0x014f:
            r1 = r4
        L_0x0150:
            if (r1 == 0) goto L_0x0155
            r0.putAll(r1)
        L_0x0155:
            int r1 = android.os.Build.VERSION.SDK_INT
            r6 = 29
            if (r1 < r6) goto L_0x0169
            java.lang.String r1 = com.inmobi.media.N3.e()
            if (r1 == 0) goto L_0x0169
            java.lang.String r6 = "d-device-gesture-margins"
            java.lang.Object r1 = r0.put(r6, r1)
            java.lang.String r1 = (java.lang.String) r1
        L_0x0169:
            com.inmobi.commons.core.configs.AdConfig r1 = r10.z
            boolean r1 = r1.isCCTEnabled()
            if (r1 == 0) goto L_0x017d
            android.content.Context r1 = com.inmobi.media.Kb.d()
            java.lang.String r1 = com.inmobi.media.C6000s3.a(r1)
            if (r1 == 0) goto L_0x017d
            r1 = r5
            goto L_0x017e
        L_0x017d:
            r1 = r2
        L_0x017e:
            java.lang.String r1 = java.lang.String.valueOf(r1)
            java.lang.String r6 = "cct-enabled"
            r0.put(r6, r1)
            java.util.HashMap r1 = com.inmobi.media.C5770ca.a()
            r0.putAll(r1)
            android.content.Context r1 = com.inmobi.media.Kb.d()
            java.lang.String r6 = ""
            if (r1 == 0) goto L_0x01c8
            android.content.Context r1 = com.inmobi.media.Kb.d()
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            r7.<init>()
            if (r1 == 0) goto L_0x01a6
            java.lang.String r8 = r1.getPackageName()
            goto L_0x01a7
        L_0x01a6:
            r8 = r4
        L_0x01a7:
            java.lang.String r9 = "_preferences"
            java.lang.String r7 = oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7.OooO0oO(r7, r8, r9)
            if (r1 == 0) goto L_0x01b4
            android.content.SharedPreferences r1 = r1.getSharedPreferences(r7, r2)
            goto L_0x01b5
        L_0x01b4:
            r1 = r4
        L_0x01b5:
            if (r1 == 0) goto L_0x01c8
            java.lang.String r7 = "IABGPP_HDR_GppString"
            boolean r8 = r1.contains(r7)
            if (r8 != r5) goto L_0x01c8
            java.lang.String r1 = r1.getString(r7, r6)
            java.lang.String r1 = java.lang.String.valueOf(r1)
            goto L_0x01c9
        L_0x01c8:
            r1 = r6
        L_0x01c9:
            boolean r7 = com.inmobi.media.C6083y2.a((java.lang.String) r1)
            if (r7 == 0) goto L_0x01d4
            java.lang.String r7 = "gpp"
            r0.put(r7, r1)
        L_0x01d4:
            java.util.HashMap r1 = com.inmobi.media.N3.c()
            r0.putAll(r1)
            java.util.HashMap r1 = com.inmobi.media.C5807f2.a()
            r0.putAll(r1)
            java.lang.String r1 = r10.m
            com.inmobi.commons.core.configs.Config r1 = com.inmobi.media.I2.a(r3, r1, r4)
            boolean r3 = r1 instanceof com.inmobi.commons.core.configs.SignalsConfig
            if (r3 == 0) goto L_0x01ef
            r4 = r1
            com.inmobi.commons.core.configs.SignalsConfig r4 = (com.inmobi.commons.core.configs.SignalsConfig) r4
        L_0x01ef:
            if (r4 == 0) goto L_0x01ff
            com.inmobi.commons.core.configs.SignalsConfig$PublisherConfig r1 = r4.getPublisherConfig()
            if (r1 == 0) goto L_0x01ff
            boolean r1 = r1.getEnableAB()
            if (r1 != r5) goto L_0x01ff
            r1 = r5
            goto L_0x0200
        L_0x01ff:
            r1 = r2
        L_0x0200:
            java.lang.String r3 = "toString(...)"
            if (r1 == 0) goto L_0x0227
            com.inmobi.media.aa r1 = com.inmobi.media.C5740aa.a
            r1.getClass()
            com.inmobi.media.v1 r4 = com.inmobi.media.C5740aa.d
            kotlin.reflect.KProperty[] r7 = com.inmobi.media.C5740aa.f4459b
            r7 = r7[r2]
            java.lang.Object r1 = r4.getValue(r1, r7)
            org.json.JSONObject r1 = (org.json.JSONObject) r1
            int r4 = r1.length()
            if (r4 <= 0) goto L_0x0227
            java.lang.String r1 = r1.toString()
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r1, r3)
            java.lang.String r4 = "extData"
            r0.put(r4, r1)
        L_0x0227:
            android.content.Context r1 = com.inmobi.media.Kb.d()
            if (r1 == 0) goto L_0x0266
            com.inmobi.media.t9 r4 = new com.inmobi.media.t9
            com.inmobi.media.f5 r7 = r10.e
            r4.<init>(r1, r7)
            boolean r1 = r4.d
            if (r1 != 0) goto L_0x024d
            if (r7 == 0) goto L_0x0243
            com.inmobi.media.g5 r7 = (com.inmobi.media.C5825g5) r7
            java.lang.String r1 = "NovatiqDataHandler"
            java.lang.String r4 = "Novatiq disabled. skip"
            r7.a(r1, r4)
        L_0x0243:
            com.inmobi.media.r9 r1 = new com.inmobi.media.r9
            java.util.Map r4 = kotlin.collections.HISPj7KHQ7.BsUTWEAMAI()
            r1.<init>(r4)
            goto L_0x0263
        L_0x024d:
            com.inmobi.media.r9 r1 = new com.inmobi.media.r9
            java.lang.String r4 = r4.c
            kotlin.Pair r7 = new kotlin.Pair
            java.lang.String r8 = "n-h-id"
            r7.<init>(r8, r4)
            kotlin.Pair[] r4 = new kotlin.Pair[]{r7}
            java.util.HashMap r4 = kotlin.collections.HISPj7KHQ7.cWbN6pumKk(r4)
            r1.<init>(r4)
        L_0x0263:
            java.util.Map r1 = r1.a
            goto L_0x026a
        L_0x0266:
            java.util.Map r1 = kotlin.collections.HISPj7KHQ7.BsUTWEAMAI()
        L_0x026a:
            r0.putAll(r1)
            oOOO0O0O.oO0oO00o.SJowARcXwM r1 = com.inmobi.media.C5790e0.c
            java.lang.Object r4 = r1.getValue()
            java.util.concurrent.CopyOnWriteArrayList r4 = (java.util.concurrent.CopyOnWriteArrayList) r4
            boolean r4 = r4.isEmpty()
            if (r4 != 0) goto L_0x0292
            org.json.JSONArray r4 = new org.json.JSONArray
            java.lang.Object r1 = r1.getValue()
            java.util.concurrent.CopyOnWriteArrayList r1 = (java.util.concurrent.CopyOnWriteArrayList) r1
            r4.<init>(r1)
            java.lang.String r1 = r4.toString()
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r1, r3)
            java.lang.String r4 = "u-r-crid"
            r0.put(r4, r1)
        L_0x0292:
            com.inmobi.media.b5 r1 = com.inmobi.media.C5750b5.c
            org.json.JSONObject r1 = r1.a()
            int r4 = r1.length()
            if (r4 <= 0) goto L_0x02aa
            java.lang.String r1 = r1.toString()
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r1, r3)
            java.lang.String r4 = "audioObject"
            r0.put(r4, r1)
        L_0x02aa:
            com.inmobi.media.E3 r1 = com.inmobi.media.E3.a
            kotlin.Pair r4 = r1.i()
            if (r4 == 0) goto L_0x02bd
            java.lang.Object r7 = r4.getFirst()
            java.lang.Object r4 = r4.getSecond()
            r0.put(r7, r4)
        L_0x02bd:
            kotlin.Pair r4 = r1.k()
            if (r4 == 0) goto L_0x02ce
            java.lang.Object r7 = r4.getFirst()
            java.lang.Object r4 = r4.getSecond()
            r0.put(r7, r4)
        L_0x02ce:
            kotlin.Pair r4 = r1.c()
            if (r4 == 0) goto L_0x02df
            java.lang.Object r7 = r4.getFirst()
            java.lang.Object r4 = r4.getSecond()
            r0.put(r7, r4)
        L_0x02df:
            kotlin.Pair r4 = r1.f()
            if (r4 == 0) goto L_0x02f0
            java.lang.Object r7 = r4.getFirst()
            java.lang.Object r4 = r4.getSecond()
            r0.put(r7, r4)
        L_0x02f0:
            kotlin.Pair r4 = r1.t()
            if (r4 == 0) goto L_0x0301
            java.lang.Object r7 = r4.getFirst()
            java.lang.Object r4 = r4.getSecond()
            r0.put(r7, r4)
        L_0x0301:
            kotlin.Pair r4 = r1.d()
            if (r4 == 0) goto L_0x0312
            java.lang.Object r7 = r4.getFirst()
            java.lang.Object r4 = r4.getSecond()
            r0.put(r7, r4)
        L_0x0312:
            kotlin.Pair r4 = r1.u()
            if (r4 == 0) goto L_0x0323
            java.lang.Object r7 = r4.getFirst()
            java.lang.Object r4 = r4.getSecond()
            r0.put(r7, r4)
        L_0x0323:
            kotlin.Pair r4 = r1.g()
            if (r4 == 0) goto L_0x0334
            java.lang.Object r7 = r4.getFirst()
            java.lang.Object r4 = r4.getSecond()
            r0.put(r7, r4)
        L_0x0334:
            kotlin.Pair r4 = r1.h()
            if (r4 == 0) goto L_0x0345
            java.lang.Object r7 = r4.getFirst()
            java.lang.Object r4 = r4.getSecond()
            r0.put(r7, r4)
        L_0x0345:
            kotlin.Pair r4 = r1.b()
            if (r4 == 0) goto L_0x0356
            java.lang.Object r7 = r4.getFirst()
            java.lang.Object r4 = r4.getSecond()
            r0.put(r7, r4)
        L_0x0356:
            kotlin.Pair r1 = r1.j()
            if (r1 == 0) goto L_0x0367
            java.lang.Object r4 = r1.getFirst()
            java.lang.Object r1 = r1.getSecond()
            r0.put(r4, r1)
        L_0x0367:
            boolean r1 = com.inmobi.media.C5791e1.a()
            if (r1 != 0) goto L_0x036e
            goto L_0x0398
        L_0x036e:
            com.google.android.gms.appset.AppSetIdInfo r1 = com.inmobi.media.C5791e1.a
            if (r1 == 0) goto L_0x0398
            java.lang.String r4 = r1.getId()
            java.lang.String r7 = "getId(...)"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r4, r7)
            java.lang.String r7 = "d-app-set-id"
            r0.put(r7, r4)
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>(r6)
            int r1 = r1.getScope()
            r4.append(r1)
            java.lang.String r1 = r4.toString()
            java.lang.String r4 = "d-app-set-scope"
            java.lang.Object r1 = r0.put(r4, r1)
            java.lang.String r1 = (java.lang.String) r1
        L_0x0398:
            boolean r1 = com.inmobi.media.C5763c3.d()
            if (r1 == 0) goto L_0x03d7
            java.lang.String r1 = "ik"
            java.lang.String r4 = com.inmobi.media.C5763c3.g
            r0.put(r1, r4)
            java.lang.String r1 = com.inmobi.media.C5763c3.c()
            java.lang.String r4 = "c_data"
            r0.put(r4, r1)
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>(r6)
            android.content.Context r4 = com.inmobi.media.Kb.d()
            if (r4 == 0) goto L_0x03ca
            java.util.concurrent.ConcurrentHashMap r6 = com.inmobi.media.C5796e6.f4488b
            java.lang.String r6 = "c_data_store"
            com.inmobi.media.e6 r4 = com.inmobi.media.C5781d6.a(r4, r6)
            java.lang.String r6 = "akv"
            android.content.SharedPreferences r4 = r4.a
            int r4 = r4.getInt(r6, r5)
            goto L_0x03cb
        L_0x03ca:
            r4 = r5
        L_0x03cb:
            r1.append(r4)
            java.lang.String r1 = r1.toString()
            java.lang.String r4 = "aKV"
            r0.put(r4, r1)
        L_0x03d7:
            com.inmobi.media.Pb r1 = com.inmobi.media.Pb.a
            org.json.JSONObject r1 = r1.b()
            int r4 = r1.length()
            if (r4 <= 0) goto L_0x03e4
            r2 = r5
        L_0x03e4:
            if (r2 == 0) goto L_0x03f2
            java.lang.String r1 = r1.toString()
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r1, r3)
            java.lang.String r2 = "sData"
            r0.put(r2, r1)
        L_0x03f2:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.inmobi.media.Gc.f():void");
    }
}
