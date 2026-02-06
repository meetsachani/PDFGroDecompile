package com.inmobi.media;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* renamed from: com.inmobi.media.hc  reason: case insensitive filesystem */
public final class C5847hc extends Lambda implements Function1 {
    public static final C5847hc a = new C5847hc();

    public C5847hc() {
        super(1);
    }

    /* JADX WARNING: type inference failed for: r2v13, types: [com.inmobi.media.zd] */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object invoke(java.lang.Object r8) {
        /*
            r7 = this;
            com.inmobi.media.b2 r8 = (com.inmobi.media.C5747b2) r8
            java.lang.String r0 = "it"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r8, r0)
            int r0 = r8.a
            r1 = 0
            r2 = 0
            r3 = 1
            if (r0 == r3) goto L_0x0149
            r4 = 2
            if (r0 == r4) goto L_0x0149
            java.lang.String r3 = "data"
            switch(r0) {
                case 150: goto L_0x0060;
                case 151: goto L_0x0034;
                case 152: goto L_0x001a;
                default: goto L_0x0016;
            }
        L_0x0016:
            com.inmobi.media.ic r8 = com.inmobi.media.C5862ic.a
            goto L_0x0179
        L_0x001a:
            com.inmobi.media.qc r0 = com.inmobi.media.C5862ic.i
            if (r0 == 0) goto L_0x0179
            java.util.Map r8 = r8.c
            if (r8 == 0) goto L_0x0027
            java.lang.Object r8 = r8.get(r3)
            goto L_0x0028
        L_0x0027:
            r8 = r2
        L_0x0028:
            boolean r1 = r8 instanceof com.inmobi.media.C5746b1
            if (r1 == 0) goto L_0x002f
            r2 = r8
            com.inmobi.media.b1 r2 = (com.inmobi.media.C5746b1) r2
        L_0x002f:
            r0.a(r2)
            goto L_0x0179
        L_0x0034:
            com.inmobi.media.qc r0 = com.inmobi.media.C5862ic.i
            if (r0 == 0) goto L_0x0179
            java.util.Map r8 = r8.c
            if (r8 == 0) goto L_0x0041
            java.lang.Object r8 = r8.get(r3)
            goto L_0x0042
        L_0x0041:
            r8 = r2
        L_0x0042:
            boolean r1 = r8 instanceof com.inmobi.media.zd
            if (r1 == 0) goto L_0x0049
            r2 = r8
            com.inmobi.media.zd r2 = (com.inmobi.media.zd) r2
        L_0x0049:
            if (r2 == 0) goto L_0x0179
            boolean r8 = com.inmobi.media.Xc.a((com.inmobi.media.C6072x5) r2)
            if (r8 == 0) goto L_0x0179
            com.inmobi.media.E3 r8 = com.inmobi.media.E3.a
            boolean r8 = r8.z()
            if (r8 != 0) goto L_0x0179
            java.lang.String r8 = "MainThreadBlockedEvent"
            r0.a(r8, r2)
            goto L_0x0179
        L_0x0060:
            com.inmobi.media.qc r0 = com.inmobi.media.C5862ic.i
            if (r0 == 0) goto L_0x0179
            java.util.Map r8 = r8.c
            if (r8 == 0) goto L_0x006d
            java.lang.Object r8 = r8.get(r3)
            goto L_0x006e
        L_0x006d:
            r8 = r2
        L_0x006e:
            boolean r3 = r8 instanceof com.inmobi.media.C5838h3
            if (r3 == 0) goto L_0x0075
            com.inmobi.media.h3 r8 = (com.inmobi.media.C5838h3) r8
            goto L_0x0076
        L_0x0075:
            r8 = r2
        L_0x0076:
            java.lang.String r3 = "CrashEventOccurred"
            r0.a(r3, r8)
            if (r8 == 0) goto L_0x0179
            org.json.JSONObject r0 = new org.json.JSONObject
            java.lang.String r3 = r8.a()
            r0.<init>(r3)
            java.lang.String r3 = "name"
            java.lang.String r4 = ""
            java.lang.String r0 = r0.optString(r3, r4)
            java.lang.String r3 = "OutOfMemoryError"
            boolean r0 = oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooO0o(r0, r3)
            if (r0 == 0) goto L_0x0179
            java.lang.StackTraceElement[] r8 = r8.g
            if (r8 == 0) goto L_0x0143
            java.util.LinkedHashMap r0 = new java.util.LinkedHashMap
            r0.<init>()
            com.inmobi.media.E3 r2 = com.inmobi.media.E3.a
            java.lang.String r3 = r2.l()
            java.lang.String r4 = "manufacturer"
            r0.put(r4, r3)
            java.lang.String r3 = r2.n()
            java.lang.String r4 = "modelName"
            r0.put(r4, r3)
            java.lang.String r3 = r2.s()
            java.lang.String r4 = "osVersion"
            r0.put(r4, r3)
            com.inmobi.media.B3 r2 = r2.a()
            long r3 = r2.a
            java.lang.Long r3 = java.lang.Long.valueOf(r3)
            java.lang.String r4 = "maxHeapSize"
            r0.put(r4, r3)
            long r3 = r2.f4333b
            java.lang.Long r3 = java.lang.Long.valueOf(r3)
            java.lang.String r4 = "freeHeapSize"
            r0.put(r4, r3)
            long r2 = r2.c
            java.lang.Long r2 = java.lang.Long.valueOf(r2)
            java.lang.String r3 = "currentHeapSize"
            r0.put(r3, r2)
            int r2 = java.lang.Thread.activeCount()
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            java.lang.String r3 = "activeThreads"
            r0.put(r3, r2)
            java.util.Map r2 = java.lang.Thread.getAllStackTraces()
            java.util.Set r2 = r2.keySet()
            java.util.ArrayList r3 = new java.util.ArrayList
            r3.<init>()
            java.util.Iterator r2 = r2.iterator()
        L_0x00ff:
            boolean r4 = r2.hasNext()
            if (r4 == 0) goto L_0x0121
            java.lang.Object r4 = r2.next()
            r5 = r4
            java.lang.Thread r5 = (java.lang.Thread) r5
            java.lang.String r5 = r5.getName()
            java.lang.String r6 = "getName(...)"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r5, r6)
            java.lang.String r6 = "TIM-"
            boolean r5 = oOOO0O0O.oO0oOo00.OooOO0.o0Oo0oo(r5, r6, r1)
            if (r5 == 0) goto L_0x00ff
            r3.add(r4)
            goto L_0x00ff
        L_0x0121:
            int r1 = r3.size()
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            java.lang.String r2 = "inmobiThreadCount"
            r0.put(r2, r1)
            boolean r8 = com.inmobi.media.Xc.b(r8)
            java.lang.Boolean r8 = java.lang.Boolean.valueOf(r8)
            java.lang.String r1 = "isSdkInvolved"
            r0.put(r1, r8)
            com.inmobi.media.mc r8 = com.inmobi.media.C5922mc.SDK
            java.lang.String r1 = "OutOfMemoryEvent"
            com.inmobi.media.C5862ic.b(r1, r0, r8)
            goto L_0x0179
        L_0x0143:
            java.lang.String r8 = "stackTrace"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.Ooooo00(r8)
            throw r2
        L_0x0149:
            java.util.concurrent.atomic.AtomicBoolean r8 = com.inmobi.media.C5862ic.d
            r8.set(r1)
            com.inmobi.media.g4 r8 = com.inmobi.media.C5862ic.f
            if (r8 == 0) goto L_0x016c
            java.util.concurrent.ScheduledExecutorService r0 = r8.h
            if (r0 == 0) goto L_0x0159
            r0.shutdownNow()
        L_0x0159:
            r8.h = r2
            java.util.concurrent.atomic.AtomicBoolean r0 = r8.e
            r0.set(r1)
            java.util.concurrent.atomic.AtomicBoolean r0 = r8.f
            r0.set(r3)
            java.util.LinkedList r0 = r8.g
            r0.clear()
            r8.i = r2
        L_0x016c:
            com.inmobi.media.C5862ic.f = r2
            com.inmobi.media.C5862ic.i = r2
            com.inmobi.media.h7 r8 = com.inmobi.media.Kb.f()
            com.inmobi.media.hc r0 = com.inmobi.media.C5862ic.h
            r8.a((kotlin.jvm.functions.Function1) r0)
        L_0x0179:
            kotlin.Unit r8 = kotlin.Unit.INSTANCE
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.inmobi.media.C5847hc.invoke(java.lang.Object):java.lang.Object");
    }
}
