package com.inmobi.media;

import android.os.Handler;
import android.os.Looper;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.ThreadPoolExecutor;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

public final class E2 extends Handler {
    public final ArrayList a = new ArrayList();

    /* renamed from: b  reason: collision with root package name */
    public final LinkedHashMap f4344b = new LinkedHashMap();
    public Map c = new LinkedHashMap();
    public ThreadPoolExecutor d;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public E2(Looper looper) {
        super(looper);
        C8255OooO0o0.OooOOO0(looper, "looper");
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r14v3, resolved type: java.util.HashMap} */
    /* JADX WARNING: type inference failed for: r9v2, types: [kotlin.Unit] */
    /* JADX WARNING: type inference failed for: r9v7, types: [kotlin.Unit] */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Removed duplicated region for block: B:201:? A[RETURN, SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:82:0x02a2  */
    /* JADX WARNING: Removed duplicated region for block: B:83:0x02b4  */
    /* JADX WARNING: Removed duplicated region for block: B:86:0x02d1  */
    /* JADX WARNING: Removed duplicated region for block: B:87:0x02f7  */
    /* JADX WARNING: Removed duplicated region for block: B:94:0x0307 A[Catch:{ OutOfMemoryError -> 0x0313 }] */
    /* JADX WARNING: Removed duplicated region for block: B:95:0x030a A[Catch:{ OutOfMemoryError -> 0x0313 }] */
    /* JADX WARNING: Removed duplicated region for block: B:97:0x030e A[Catch:{ OutOfMemoryError -> 0x0313 }] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void handleMessage(android.os.Message r26) {
        /*
            r25 = this;
            r0 = r25
            r1 = r26
            java.lang.String r2 = "message"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r1, r2)
            java.util.concurrent.atomic.AtomicBoolean r2 = com.inmobi.media.K2.d
            boolean r2 = r2.get()
            if (r2 != 0) goto L_0x0012
            return
        L_0x0012:
            int r2 = r1.what
            r3 = 1000(0x3e8, float:1.401E-42)
            r4 = 3
            java.lang.String r5 = "user_age_restricted"
            java.lang.String r6 = "user_info_store"
            java.lang.String r7 = "null cannot be cast to non-null type com.inmobi.commons.core.configs.RootConfig"
            r8 = 0
            r9 = 0
            java.lang.String r10 = "root"
            r11 = 1
            java.lang.String r12 = "access$getTAG$cp(...)"
            switch(r2) {
                case 0: goto L_0x0481;
                case 1: goto L_0x03f4;
                case 2: goto L_0x03d0;
                case 3: goto L_0x0336;
                case 4: goto L_0x01ea;
                case 5: goto L_0x01c3;
                case 6: goto L_0x00a9;
                case 7: goto L_0x0030;
                default: goto L_0x0027;
            }
        L_0x0027:
            java.lang.String r1 = com.inmobi.media.K2.f()
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r1, r12)
            goto L_0x05b1
        L_0x0030:
            java.lang.Object r1 = r1.obj
            java.lang.String r2 = "null cannot be cast to non-null type com.inmobi.commons.core.configs.ConfigNetworkResponse.IPAddress"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0O(r1, r2)
            com.inmobi.media.V2 r1 = (com.inmobi.media.V2) r1
            java.lang.String r2 = com.inmobi.media.K2.f()
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r2, r12)
            java.util.Objects.toString(r1)
            boolean r2 = r1 instanceof com.inmobi.media.U2
            if (r2 == 0) goto L_0x00a0
            java.lang.Boolean r2 = com.inmobi.media.C5770ca.f4474b
            if (r2 == 0) goto L_0x0050
            boolean r8 = r2.booleanValue()
            goto L_0x0070
        L_0x0050:
            android.content.Context r2 = com.inmobi.media.Kb.d()
            if (r2 == 0) goto L_0x0068
            java.util.concurrent.ConcurrentHashMap r3 = com.inmobi.media.C5796e6.f4488b
            com.inmobi.media.e6 r2 = com.inmobi.media.C5781d6.a(r2, r6)
            android.content.SharedPreferences r2 = r2.a
            boolean r2 = r2.getBoolean(r5, r8)
            java.lang.Boolean r2 = java.lang.Boolean.valueOf(r2)
            com.inmobi.media.C5770ca.f4474b = r2
        L_0x0068:
            java.lang.Boolean r2 = com.inmobi.media.C5770ca.f4474b
            if (r2 == 0) goto L_0x0070
            boolean r8 = r2.booleanValue()
        L_0x0070:
            if (r8 != 0) goto L_0x009b
            oOOO0O0O.oO0oO00o.SJowARcXwM r2 = com.inmobi.media.C5930n5.a
            com.inmobi.media.U2 r1 = (com.inmobi.media.U2) r1
            java.lang.String r4 = r1.a
            java.lang.String r1 = "ipAddress"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r4, r1)
            com.inmobi.media.C5930n5.f4542b = r4
            oOOO0O0O.oO0oO00o.SJowARcXwM r1 = com.inmobi.media.C5930n5.a
            java.lang.Object r1 = r1.getValue()
            r2 = r1
            com.inmobi.media.e6 r2 = (com.inmobi.media.C5796e6) r2
            if (r2 == 0) goto L_0x0094
            r6 = 4
            r7 = 0
            java.lang.String r3 = "cip"
            r5 = 0
            com.inmobi.media.C5796e6.a((com.inmobi.media.C5796e6) r2, (java.lang.String) r3, (java.lang.String) r4, (boolean) r5, (int) r6, (java.lang.Object) r7)
            kotlin.Unit r1 = kotlin.Unit.INSTANCE
        L_0x0094:
            java.lang.String r1 = com.inmobi.media.C5930n5.c
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0(r1)
            goto L_0x05b1
        L_0x009b:
            com.inmobi.media.C5930n5.a()
            goto L_0x05b1
        L_0x00a0:
            boolean r1 = r1 instanceof com.inmobi.media.T2
            if (r1 == 0) goto L_0x05b1
            com.inmobi.media.C5930n5.a()
            goto L_0x05b1
        L_0x00a9:
            java.lang.Object r1 = r1.obj
            java.lang.String r2 = "null cannot be cast to non-null type com.inmobi.commons.core.configs.ConfigNetworkResponse.ConfigResponse"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0O(r1, r2)
            com.inmobi.media.S2 r1 = (com.inmobi.media.S2) r1
            java.lang.String r2 = com.inmobi.media.K2.f()
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r2, r12)
            com.inmobi.media.N2 r2 = r1.c
            if (r2 == 0) goto L_0x00be
            r8 = r11
        L_0x00be:
            if (r8 != 0) goto L_0x01b5
            int r2 = r1.f4421b
            r3 = 304(0x130, float:4.26E-43)
            java.lang.String r4 = "account_id=? AND config_type=?"
            if (r2 != r3) goto L_0x0114
            java.lang.String r2 = com.inmobi.media.K2.f()
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r2, r12)
            com.inmobi.commons.core.configs.Config r2 = r1.a
            r2.getType()
            com.inmobi.commons.core.configs.Config r1 = r1.a
            java.lang.String r2 = r1.getAccountId$media_release()
            if (r2 == 0) goto L_0x0113
            oOOO0O0O.oO0oO00o.SJowARcXwM r2 = com.inmobi.media.K2.f
            java.lang.Object r2 = r2.getValue()
            com.inmobi.media.M2 r2 = (com.inmobi.media.M2) r2
            java.lang.String r3 = r1.getType()
            java.lang.String r1 = r1.getAccountId$media_release()
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0(r1)
            long r5 = java.lang.System.currentTimeMillis()
            r2.getClass()
            java.lang.String r7 = "type"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r3, r7)
            java.lang.String[] r7 = new java.lang.String[]{r1, r3}
            java.lang.Object r7 = r2.b(r4, r7)
            com.inmobi.commons.core.configs.Config r7 = (com.inmobi.commons.core.configs.Config) r7
            if (r7 == 0) goto L_0x0113
            r7.setLastUpdateTimeStamp(r5)
            java.lang.String[] r1 = new java.lang.String[]{r1, r3}
            r2.a(r7, r4, r1)
        L_0x0113:
            return
        L_0x0114:
            com.inmobi.commons.core.configs.Config r2 = r1.a
            java.lang.String r2 = r2.getType()
            boolean r2 = oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooO0o(r2, r10)
            if (r2 == 0) goto L_0x0134
            com.inmobi.commons.core.configs.Config r2 = r1.a
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0O(r2, r7)
            com.inmobi.commons.core.configs.RootConfig r2 = (com.inmobi.commons.core.configs.RootConfig) r2
            java.util.List r2 = r2.getIpAddrTPSupport()
            boolean r2 = r2.isEmpty()
            if (r2 == 0) goto L_0x0134
            com.inmobi.media.C5930n5.a()
        L_0x0134:
            oOOO0O0O.oO0oO00o.SJowARcXwM r2 = com.inmobi.media.K2.f
            java.lang.Object r2 = r2.getValue()
            com.inmobi.media.M2 r2 = (com.inmobi.media.M2) r2
            com.inmobi.commons.core.configs.Config r3 = r1.a
            r2.getClass()
            java.lang.String r5 = "config"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r3, r5)
            java.lang.String r5 = r3.getAccountId$media_release()     // Catch:{ Exception -> 0x0164 }
            if (r5 != 0) goto L_0x014f
            goto L_0x0164
        L_0x014f:
            r3.getType()     // Catch:{ Exception -> 0x0164 }
            r3.getAccountId$media_release()     // Catch:{ Exception -> 0x0164 }
            java.lang.String r5 = r3.getType()     // Catch:{ Exception -> 0x0164 }
            java.lang.String r6 = r3.getAccountId$media_release()     // Catch:{ Exception -> 0x0164 }
            java.lang.String[] r5 = new java.lang.String[]{r6, r5}     // Catch:{ Exception -> 0x0164 }
            r2.a(r3, r4, r5)     // Catch:{ Exception -> 0x0164 }
        L_0x0164:
            java.lang.String r2 = com.inmobi.media.K2.f()
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r2, r12)
            com.inmobi.commons.core.configs.Config r2 = r1.a
            r2.getType()
            java.lang.String r2 = com.inmobi.media.K2.f()
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r2, r12)
            com.inmobi.commons.core.configs.Config r2 = r1.a
            org.json.JSONObject r2 = r2.toJson()
            java.util.Objects.toString(r2)
            java.lang.String r2 = com.inmobi.media.K2.f()
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r2, r12)
            com.inmobi.commons.core.configs.Config r2 = r1.a
            r2.getAccountId$media_release()
            com.inmobi.commons.core.configs.Config r2 = r1.a
            java.lang.String r3 = com.inmobi.media.K2.f()
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r3, r12)
            r2.getType()
            r2.getAccountId$media_release()
            java.util.concurrent.ConcurrentHashMap r3 = com.inmobi.media.K2.e
            java.util.HashMap r4 = com.inmobi.media.C6084y3.a
            java.lang.String r4 = r2.getAccountId$media_release()
            java.lang.String r5 = r2.getType()
            java.lang.String r4 = com.inmobi.media.C6084y3.b(r4, r5)
            r3.put(r4, r2)
            com.inmobi.commons.core.configs.Config r1 = r1.a
            com.inmobi.media.I2.b(r1)
            goto L_0x05b1
        L_0x01b5:
            java.lang.String r2 = com.inmobi.media.K2.f()
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r2, r12)
            com.inmobi.commons.core.configs.Config r1 = r1.a
            r1.getType()
            goto L_0x05b1
        L_0x01c3:
            java.util.concurrent.ThreadPoolExecutor r1 = r0.d
            if (r1 == 0) goto L_0x01d1
            boolean r1 = r1.isShutdown()
            if (r1 != r11) goto L_0x01d1
            r0.d = r9
            r1 = r9
            goto L_0x01d3
        L_0x01d1:
            java.util.concurrent.ThreadPoolExecutor r1 = r0.d
        L_0x01d3:
            if (r1 == 0) goto L_0x05b1
            boolean r2 = r1.isShutdown()
            if (r2 != 0) goto L_0x05b1
            r0.c = r9
            java.util.LinkedHashMap r2 = r0.f4344b
            r2.clear()
            r0.removeMessages(r4)
            r1.shutdownNow()
            goto L_0x05b1
        L_0x01ea:
            java.lang.String r1 = com.inmobi.media.K2.f()
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r1, r12)
            java.util.LinkedHashMap r1 = r0.f4344b
            boolean r1 = r1.isEmpty()
            r2 = 5
            if (r1 != 0) goto L_0x032a
            java.lang.String r1 = com.inmobi.media.K2.f()
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r1, r12)
            java.util.LinkedHashMap r1 = r0.f4344b
            java.util.Set r1 = r1.entrySet()
            java.util.Iterator r1 = r1.iterator()
            java.lang.Object r1 = r1.next()
            java.util.Map$Entry r1 = (java.util.Map.Entry) r1
            java.lang.Object r3 = r1.getValue()
            java.util.Map r3 = (java.util.Map) r3
            r0.c = r3
            java.util.LinkedHashMap r3 = r0.f4344b
            java.lang.Object r4 = r1.getKey()
            r3.remove(r4)
            java.lang.Object r3 = r1.getKey()
            com.inmobi.media.F2 r3 = (com.inmobi.media.F2) r3
            java.util.Map r4 = r0.c
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0(r4)
            java.lang.Object r1 = r1.getKey()
            com.inmobi.media.F2 r1 = (com.inmobi.media.F2) r1
            java.lang.String r1 = r1.f4350b
            java.lang.String r13 = com.inmobi.media.K2.f()
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r13, r12)
            java.util.Objects.toString(r3)
            com.inmobi.commons.core.configs.Config r13 = com.inmobi.media.I2.a((java.lang.String) r1)
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0O(r13, r7)
            r7 = r13
            com.inmobi.commons.core.configs.RootConfig r7 = (com.inmobi.commons.core.configs.RootConfig) r7
            int r22 = r7.getRetryInterval()
            int r23 = r7.getMaxRetries()
            com.inmobi.media.Kc r15 = new com.inmobi.media.Kc
            com.inmobi.media.A5 r13 = r7.getIncludeIdParams()
            r15.<init>(r13)
            java.util.List r13 = r7.getIpAddrTPSupport()
            boolean r13 = r13.isEmpty()
            if (r13 != 0) goto L_0x0293
            java.lang.Boolean r13 = com.inmobi.media.C5770ca.f4474b
            if (r13 == 0) goto L_0x026d
            boolean r5 = r13.booleanValue()
            goto L_0x028f
        L_0x026d:
            android.content.Context r13 = com.inmobi.media.Kb.d()
            if (r13 == 0) goto L_0x0285
            java.util.concurrent.ConcurrentHashMap r14 = com.inmobi.media.C5796e6.f4488b
            com.inmobi.media.e6 r6 = com.inmobi.media.C5781d6.a(r13, r6)
            android.content.SharedPreferences r6 = r6.a
            boolean r5 = r6.getBoolean(r5, r8)
            java.lang.Boolean r5 = java.lang.Boolean.valueOf(r5)
            com.inmobi.media.C5770ca.f4474b = r5
        L_0x0285:
            java.lang.Boolean r5 = com.inmobi.media.C5770ca.f4474b
            if (r5 == 0) goto L_0x028e
            boolean r5 = r5.booleanValue()
            goto L_0x028f
        L_0x028e:
            r5 = r8
        L_0x028f:
            if (r5 != 0) goto L_0x0293
            r5 = r11
            goto L_0x0294
        L_0x0293:
            r5 = r8
        L_0x0294:
            com.inmobi.media.t4 r6 = com.inmobi.media.C6015t4.a
            boolean r6 = com.inmobi.media.C6015t4.a(r6, r8, r11, r9)
            if (r6 != 0) goto L_0x02b4
            boolean r8 = r4.containsKey(r10)
            if (r8 == 0) goto L_0x02b4
            java.util.HashMap r6 = new java.util.HashMap
            r6.<init>(r11)
            java.lang.Object r8 = r4.get(r10)
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0(r8)
            r6.put(r10, r8)
            r14 = r6
            r6 = r11
            goto L_0x02b5
        L_0x02b4:
            r14 = r4
        L_0x02b5:
            com.inmobi.media.Q2 r8 = new com.inmobi.media.Q2
            java.lang.String r3 = r3.a
            r13 = r8
            r24 = r15
            r16 = r3
            r17 = r23
            r18 = r22
            r19 = r6
            r20 = r1
            r21 = r5
            r13.<init>(r14, r15, r16, r17, r18, r19, r20, r21)
            boolean r3 = r4.containsKey(r10)
            if (r3 == 0) goto L_0x02f7
            java.lang.String r16 = r7.getFallbackUrlForRootType()
            com.inmobi.media.Q2 r3 = new com.inmobi.media.Q2
            java.util.HashMap r14 = new java.util.HashMap
            r14.<init>(r11)
            java.lang.Object r4 = r4.get(r10)
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0(r4)
            r14.put(r10, r4)
            r13 = r3
            r15 = r24
            r17 = r23
            r18 = r22
            r19 = r6
            r20 = r1
            r21 = r5
            r13.<init>(r14, r15, r16, r17, r18, r19, r20, r21)
            goto L_0x02f8
        L_0x02f7:
            r3 = r9
        L_0x02f8:
            com.inmobi.media.P2 r1 = new com.inmobi.media.P2
            r1.<init>(r0, r8, r3)
            java.util.concurrent.ThreadPoolExecutor r3 = r0.d     // Catch:{ OutOfMemoryError -> 0x0313 }
            if (r3 == 0) goto L_0x030a
            boolean r3 = r3.isShutdown()     // Catch:{ OutOfMemoryError -> 0x0313 }
            if (r3 != r11) goto L_0x030a
            r0.d = r9     // Catch:{ OutOfMemoryError -> 0x0313 }
            goto L_0x030c
        L_0x030a:
            java.util.concurrent.ThreadPoolExecutor r9 = r0.d     // Catch:{ OutOfMemoryError -> 0x0313 }
        L_0x030c:
            if (r9 == 0) goto L_0x05b1
            r9.execute(r1)     // Catch:{ OutOfMemoryError -> 0x0313 }
            goto L_0x05b1
        L_0x0313:
            com.inmobi.media.K2.f()
            java.util.LinkedHashMap r1 = r0.f4344b
            boolean r1 = r1.isEmpty()
            if (r1 == 0) goto L_0x05b1
            java.lang.String r1 = com.inmobi.media.K2.f()
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r1, r12)
            r0.sendEmptyMessage(r2)
            goto L_0x05b1
        L_0x032a:
            java.lang.String r1 = com.inmobi.media.K2.f()
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r1, r12)
            r0.sendEmptyMessage(r2)
            goto L_0x05b1
        L_0x0336:
            java.lang.String r1 = com.inmobi.media.K2.f()
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r1, r12)
            java.util.ArrayList r1 = r0.a
            java.util.Iterator r1 = r1.iterator()
        L_0x0343:
            boolean r2 = r1.hasNext()
            if (r2 == 0) goto L_0x0389
            java.lang.Object r2 = r1.next()
            com.inmobi.commons.core.configs.Config r2 = (com.inmobi.commons.core.configs.Config) r2
            java.lang.String r3 = r2.getAccountId$media_release()
            if (r3 == 0) goto L_0x0343
            java.util.LinkedHashMap r4 = com.inmobi.media.K2.a
            com.inmobi.commons.core.configs.Config r4 = com.inmobi.media.I2.a((java.lang.String) r3)
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0O(r4, r7)
            com.inmobi.commons.core.configs.RootConfig r4 = (com.inmobi.commons.core.configs.RootConfig) r4
            com.inmobi.media.F2 r5 = new com.inmobi.media.F2
            java.lang.String r6 = r2.getType()
            java.lang.String r4 = r4.getUrlForType(r6)
            r5.<init>(r4, r3)
            java.util.LinkedHashMap r3 = r0.f4344b
            java.lang.Object r3 = r3.get(r5)
            java.util.Map r3 = (java.util.Map) r3
            if (r3 != 0) goto L_0x0381
            java.util.HashMap r3 = new java.util.HashMap
            r3.<init>()
            java.util.LinkedHashMap r4 = r0.f4344b
            r4.put(r5, r3)
        L_0x0381:
            java.lang.String r4 = r2.getType()
            r3.put(r4, r2)
            goto L_0x0343
        L_0x0389:
            java.util.ArrayList r1 = r0.a
            r1.clear()
            java.util.concurrent.ThreadPoolExecutor r1 = r0.d
            if (r1 == 0) goto L_0x039b
            boolean r1 = r1.isShutdown()
            if (r1 != r11) goto L_0x039b
            r0.d = r9
            goto L_0x039d
        L_0x039b:
            java.util.concurrent.ThreadPoolExecutor r9 = r0.d
        L_0x039d:
            if (r9 != 0) goto L_0x05b1
            java.lang.String r1 = com.inmobi.media.K2.f()
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r1, r12)
            java.util.concurrent.ThreadPoolExecutor r1 = new java.util.concurrent.ThreadPoolExecutor
            int r2 = com.inmobi.media.C5914m4.a
            java.util.concurrent.TimeUnit r7 = java.util.concurrent.TimeUnit.SECONDS
            java.util.concurrent.LinkedBlockingDeque r8 = new java.util.concurrent.LinkedBlockingDeque
            r8.<init>()
            com.inmobi.media.p5 r9 = new com.inmobi.media.p5
            java.lang.String r2 = com.inmobi.media.K2.f()
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r2, r12)
            r9.<init>(r2)
            r4 = 1
            r5 = 5
            r3 = 1
            r2 = r1
            r2.<init>(r3, r4, r5, r7, r8, r9)
            r1.allowCoreThreadTimeOut(r11)
            r0.d = r1
            r1 = 4
            r0.sendEmptyMessage(r1)
            goto L_0x05b1
        L_0x03d0:
            java.lang.Object r1 = r1.obj
            java.lang.String r2 = "null cannot be cast to non-null type kotlin.String"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0O(r1, r2)
            java.lang.String r1 = (java.lang.String) r1
            com.inmobi.commons.core.configs.Config r1 = com.inmobi.media.I2.a((java.lang.String) r1)
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0O(r1, r7)
            com.inmobi.commons.core.configs.RootConfig r1 = (com.inmobi.commons.core.configs.RootConfig) r1
            java.lang.String r2 = com.inmobi.media.K2.f()
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r2, r12)
            int r1 = r1.getWaitTime()
            int r1 = r1 * r3
            long r1 = (long) r1
            r0.sendEmptyMessageDelayed(r4, r1)
            goto L_0x05b1
        L_0x03f4:
            java.lang.String r2 = com.inmobi.media.K2.f()
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r2, r12)
            java.lang.Object r1 = r1.obj
            java.lang.String r2 = "null cannot be cast to non-null type com.inmobi.commons.core.configs.Config"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0O(r1, r2)
            com.inmobi.commons.core.configs.Config r1 = (com.inmobi.commons.core.configs.Config) r1
            java.lang.String r2 = r1.getAccountId$media_release()
            if (r2 == 0) goto L_0x0474
            java.lang.String r3 = r1.getType()
            java.lang.String r4 = com.inmobi.media.K2.f()
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r4, r12)
            com.inmobi.commons.core.configs.Config r4 = com.inmobi.media.I2.a((java.lang.String) r2)
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0O(r4, r7)
            com.inmobi.commons.core.configs.RootConfig r4 = (com.inmobi.commons.core.configs.RootConfig) r4
            com.inmobi.media.F2 r5 = new com.inmobi.media.F2
            java.lang.String r4 = r4.getUrlForType(r3)
            r5.<init>(r4, r2)
            java.util.LinkedHashMap r4 = r0.f4344b
            java.lang.Object r4 = r4.get(r5)
            java.util.Map r4 = (java.util.Map) r4
            if (r4 == 0) goto L_0x0438
            boolean r4 = r4.containsKey(r3)
            if (r4 != r11) goto L_0x0438
            r8 = r11
        L_0x0438:
            java.util.Map r4 = r0.c
            if (r4 == 0) goto L_0x0443
            boolean r3 = r4.containsKey(r3)
            if (r3 != r11) goto L_0x0443
            goto L_0x0444
        L_0x0443:
            r11 = r8
        L_0x0444:
            java.lang.String r3 = com.inmobi.media.K2.f()
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r3, r12)
            r1.getType()
            if (r11 != 0) goto L_0x0468
            java.util.ArrayList r3 = r0.a
            r3.add(r1)
            r3 = 2
            boolean r4 = r0.hasMessages(r3)
            if (r4 != 0) goto L_0x0472
            android.os.Message r4 = android.os.Message.obtain()
            r4.what = r3
            r4.obj = r2
            r0.sendMessage(r4)
            goto L_0x0472
        L_0x0468:
            java.lang.String r2 = com.inmobi.media.K2.f()
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r2, r12)
            r1.getType()
        L_0x0472:
            kotlin.Unit r9 = kotlin.Unit.INSTANCE
        L_0x0474:
            if (r9 != 0) goto L_0x05b1
            java.lang.String r2 = com.inmobi.media.K2.f()
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r2, r12)
            r1.getType()
            return
        L_0x0481:
            java.lang.String r2 = com.inmobi.media.K2.f()
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r2, r12)
            java.lang.Object r1 = r1.obj
            java.lang.String r2 = "null cannot be cast to non-null type com.inmobi.commons.core.configs.ConfigFetchInputs"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0O(r1, r2)
            com.inmobi.media.O2 r1 = (com.inmobi.media.O2) r1
            com.inmobi.commons.core.configs.Config r2 = r1.a
            com.inmobi.media.J2 r1 = r1.f4396b
            if (r1 == 0) goto L_0x04c1
            java.lang.String r4 = com.inmobi.media.K2.f()
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r4, r12)
            r1.toString()
            java.util.Map r4 = com.inmobi.media.K2.a
            java.lang.Object r4 = r4.get(r2)
            java.util.ArrayList r4 = (java.util.ArrayList) r4
            if (r4 != 0) goto L_0x04b2
            java.util.ArrayList r4 = new java.util.ArrayList
            r4.<init>()
        L_0x04b2:
            java.lang.ref.WeakReference r5 = new java.lang.ref.WeakReference
            r5.<init>(r1)
            r4.add(r5)
            java.util.Map r1 = com.inmobi.media.K2.a
            r1.put(r2, r4)
        L_0x04c1:
            java.util.concurrent.atomic.AtomicBoolean r1 = com.inmobi.media.K2.c
            boolean r1 = r1.get()
            if (r1 != 0) goto L_0x04d4
            java.lang.String r1 = com.inmobi.media.K2.f()
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r1, r12)
            r2.getType()
            return
        L_0x04d4:
            java.lang.String r1 = r2.getAccountId$media_release()
            if (r1 == 0) goto L_0x05a5
            java.lang.String r4 = r2.getType()
            java.lang.String r5 = com.inmobi.media.K2.f()
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r5, r12)
            com.inmobi.commons.core.configs.Config r5 = com.inmobi.media.C6084y3.a(r1, r4)
            oOOO0O0O.oO0oO00o.SJowARcXwM r6 = com.inmobi.media.K2.f
            java.lang.Object r6 = r6.getValue()
            com.inmobi.media.M2 r6 = (com.inmobi.media.M2) r6
            boolean r6 = r6.b(r10, r1)
            if (r6 == 0) goto L_0x0509
            java.lang.String r3 = com.inmobi.media.K2.f()
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r3, r12)
            com.inmobi.commons.core.configs.Config r1 = com.inmobi.media.C6084y3.a(r1, r10)
            com.inmobi.media.I2.a((com.inmobi.commons.core.configs.Config) r1)
            goto L_0x05a3
        L_0x0509:
            com.inmobi.commons.core.configs.Config r6 = com.inmobi.media.I2.a((java.lang.String) r1)
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0O(r6, r7)
            com.inmobi.commons.core.configs.RootConfig r6 = (com.inmobi.commons.core.configs.RootConfig) r6
            long r13 = r6.getLastUpdateTimeStamp()
            java.lang.String r7 = r6.getType()
            long r15 = r6.getExpiryForType(r7)
            java.lang.String r7 = com.inmobi.media.K2.f()
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r7, r12)
            long r17 = java.lang.System.currentTimeMillis()
            long r17 = r17 - r13
            long r13 = (long) r3
            long r15 = r15 * r13
            int r3 = (r17 > r15 ? 1 : (r17 == r15 ? 0 : -1))
            if (r3 <= 0) goto L_0x0533
            r3 = r11
            goto L_0x0534
        L_0x0533:
            r3 = r8
        L_0x0534:
            java.lang.String r7 = com.inmobi.media.K2.f()
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r7, r12)
            if (r3 == 0) goto L_0x054b
            java.lang.String r3 = com.inmobi.media.K2.f()
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r3, r12)
            com.inmobi.commons.core.configs.Config r3 = com.inmobi.media.C6084y3.a(r1, r10)
            com.inmobi.media.I2.a((com.inmobi.commons.core.configs.Config) r3)
        L_0x054b:
            boolean r3 = r10.equals(r4)
            if (r3 == 0) goto L_0x0552
            goto L_0x05a3
        L_0x0552:
            oOOO0O0O.oO0oO00o.SJowARcXwM r3 = com.inmobi.media.K2.f
            java.lang.Object r3 = r3.getValue()
            com.inmobi.media.M2 r3 = (com.inmobi.media.M2) r3
            boolean r3 = r3.b(r4, r1)
            if (r3 == 0) goto L_0x056d
            java.lang.String r1 = com.inmobi.media.K2.f()
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r1, r12)
            com.inmobi.media.I2.a((com.inmobi.commons.core.configs.Config) r5)
            goto L_0x05a3
        L_0x056d:
            com.inmobi.commons.core.configs.Config r1 = com.inmobi.media.I2.a(r1, r4)
            if (r1 == 0) goto L_0x0578
            long r9 = r1.getLastUpdateTimeStamp()
            goto L_0x057a
        L_0x0578:
            r9 = 0
        L_0x057a:
            long r3 = r6.getExpiryForType(r4)
            java.lang.String r1 = com.inmobi.media.K2.f()
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r1, r12)
            long r6 = java.lang.System.currentTimeMillis()
            long r6 = r6 - r9
            long r3 = r3 * r13
            int r1 = (r6 > r3 ? 1 : (r6 == r3 ? 0 : -1))
            if (r1 <= 0) goto L_0x0590
            r8 = r11
        L_0x0590:
            java.lang.String r1 = com.inmobi.media.K2.f()
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r1, r12)
            if (r8 == 0) goto L_0x05a3
            java.lang.String r1 = com.inmobi.media.K2.f()
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r1, r12)
            com.inmobi.media.I2.a((com.inmobi.commons.core.configs.Config) r5)
        L_0x05a3:
            kotlin.Unit r9 = kotlin.Unit.INSTANCE
        L_0x05a5:
            if (r9 != 0) goto L_0x05b1
            java.lang.String r1 = com.inmobi.media.K2.f()
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r1, r12)
            r2.getType()
        L_0x05b1:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.inmobi.media.E2.handleMessage(android.os.Message):void");
    }
}
