package com.inmobi.media;

import android.content.Context;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import oOOO0O0O.o0oo0OOO.C6573cWbN6pumKk;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

public final class Z2 {
    public final C5834h a;

    /* renamed from: b  reason: collision with root package name */
    public final long f4450b;
    public final String c = "Z2";
    public final C5778d3 d = new C5778d3();
    public long e = -1;
    public final AtomicBoolean f = new AtomicBoolean();
    public final AtomicBoolean g = new AtomicBoolean();

    public Z2(C5834h hVar, long j) {
        this.a = hVar;
        this.f4450b = j;
    }

    public final void a() {
        C5834h hVar;
        C5834h hVar2;
        Long m;
        String h;
        Boolean C;
        C8255OooO0o0.OooOO0(this.c);
        C5834h hVar3 = this.a;
        if (!(hVar3 == null || (C = hVar3.C()) == null)) {
            boolean booleanValue = C.booleanValue();
            C5763c3 c3Var = C5763c3.a;
            Context d2 = Kb.d();
            if (!(d2 == null || booleanValue == C5763c3.d())) {
                ConcurrentHashMap concurrentHashMap = C5796e6.f4488b;
                C5796e6.a(C5781d6.a(d2, "c_data_store"), "isEnabled", booleanValue, false, 4, (Object) null);
                if (!booleanValue) {
                    c3Var.e();
                }
            }
        }
        if (C5763c3.d() && !this.f.getAndSet(true)) {
            this.e = System.currentTimeMillis();
            if (!this.g.get()) {
                C5834h hVar4 = this.a;
                if (!((hVar4 != null ? hVar4.h() : null) == null || (h = this.a.h()) == null)) {
                    C5778d3 d3Var = this.d;
                    d3Var.getClass();
                    d3Var.a = h;
                    C8255OooO0o0.OooOO0(this.c);
                }
            }
            if (!(this.g.get() || (hVar2 = this.a) == null || (m = hVar2.m()) == null)) {
                this.d.f4478b = m.longValue();
                C8255OooO0o0.OooOO0(this.c);
            }
            if (!this.g.get()) {
                this.d.e = this.f4450b;
                C8255OooO0o0.OooOO0(this.c);
            }
            if (!this.g.get() && (hVar = this.a) != null) {
                this.d.f = hVar.n();
                C8255OooO0o0.OooOO0(this.c);
            }
            long j = this.e / ((long) 1000);
            if (!this.g.get()) {
                this.d.c = j;
                C8255OooO0o0.OooOO0(this.c);
            }
        }
    }

    public final void b() {
        if (!C5763c3.d()) {
            C8255OooO0o0.OooOO0(this.c);
        } else if (!this.f.get()) {
            C8255OooO0o0.OooOO0(this.c);
        } else {
            int currentTimeMillis = (int) (System.currentTimeMillis() - this.e);
            if (!this.g.get()) {
                this.d.d = currentTimeMillis;
                C8255OooO0o0.OooOO0(this.c);
            }
            if (this.g.getAndSet(true)) {
                C8255OooO0o0.OooOO0(this.c);
                return;
            }
            C8255OooO0o0.OooOO0(this.c);
            Kb.a((Runnable) new C6573cWbN6pumKk(this, 3));
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:5:0x0018, code lost:
        r3 = r3.getContextualData();
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final void a(com.inmobi.media.Z2 r8) {
        /*
            java.lang.String r0 = "this$0"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r8, r0)
            com.inmobi.media.c3 r0 = com.inmobi.media.C5763c3.a
            com.inmobi.media.d3 r8 = r8.d
            java.lang.String r1 = "contextualDataModel"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r8, r1)
            monitor-enter(r0)
            long r1 = java.lang.System.currentTimeMillis()     // Catch:{ all -> 0x0023 }
            com.inmobi.commons.core.configs.AdConfig r3 = com.inmobi.media.C5763c3.e     // Catch:{ all -> 0x0023 }
            r4 = 0
            if (r3 == 0) goto L_0x0026
            com.inmobi.commons.core.configs.AdConfig$ContextualDataConfig r3 = r3.getContextualData()     // Catch:{ all -> 0x0023 }
            if (r3 == 0) goto L_0x0026
            int r3 = r3.getExpiryTime()     // Catch:{ all -> 0x0023 }
            goto L_0x0027
        L_0x0023:
            r8 = move-exception
            goto L_0x00c1
        L_0x0026:
            r3 = r4
        L_0x0027:
            int r3 = r3 * 1000
            long r5 = (long) r3     // Catch:{ all -> 0x0023 }
            long r5 = r1 - r5
            com.inmobi.commons.core.configs.AdConfig r3 = com.inmobi.media.C5763c3.e     // Catch:{ all -> 0x0023 }
            if (r3 == 0) goto L_0x003b
            com.inmobi.commons.core.configs.AdConfig$ContextualDataConfig r3 = r3.getContextualData()     // Catch:{ all -> 0x0023 }
            if (r3 == 0) goto L_0x003b
            int r3 = r3.getMaxAdRecords()     // Catch:{ all -> 0x0023 }
            goto L_0x003c
        L_0x003b:
            r3 = r4
        L_0x003c:
            int r3 = r3 + -1
            com.inmobi.media.C5763c3.a(r5, r3)     // Catch:{ all -> 0x0023 }
            com.inmobi.commons.core.configs.AdConfig r3 = com.inmobi.media.C5763c3.e     // Catch:{ all -> 0x0023 }
            if (r3 == 0) goto L_0x0051
            com.inmobi.commons.core.configs.AdConfig$ContextualDataConfig r3 = r3.getContextualData()     // Catch:{ all -> 0x0023 }
            if (r3 == 0) goto L_0x0051
            java.util.List r3 = r3.getSkipFields()     // Catch:{ all -> 0x0023 }
            if (r3 != 0) goto L_0x0053
        L_0x0051:
            kotlin.collections.EmptyList r3 = kotlin.collections.EmptyList.INSTANCE     // Catch:{ all -> 0x0023 }
        L_0x0053:
            com.inmobi.media.Z3 r7 = new com.inmobi.media.Z3     // Catch:{ all -> 0x0023 }
            org.json.JSONArray r8 = com.inmobi.media.C5793e3.a(r8, r3)     // Catch:{ all -> 0x0023 }
            java.lang.String r8 = r8.toString()     // Catch:{ all -> 0x0023 }
            java.lang.String r3 = "toString(...)"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r8, r3)     // Catch:{ all -> 0x0023 }
            byte[] r3 = com.inmobi.media.C5763c3.f     // Catch:{ all -> 0x0023 }
            java.lang.String r8 = com.inmobi.media.C5734a4.a(r8, r3)     // Catch:{ all -> 0x0023 }
            r7.<init>(r8, r1)     // Catch:{ all -> 0x0023 }
            java.util.LinkedList r8 = com.inmobi.media.C5763c3.f4470b     // Catch:{ all -> 0x0023 }
            r8.add(r7)     // Catch:{ all -> 0x0023 }
            java.util.LinkedList r8 = com.inmobi.media.C5763c3.f4470b     // Catch:{ all -> 0x0023 }
            java.lang.Object r8 = r8.clone()     // Catch:{ all -> 0x0023 }
            java.lang.String r1 = "null cannot be cast to non-null type java.util.LinkedList<com.inmobi.signals.contextualdata.EncryptedContextualData>"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0O(r8, r1)     // Catch:{ all -> 0x0023 }
            java.util.LinkedList r8 = (java.util.LinkedList) r8     // Catch:{ all -> 0x0023 }
            com.inmobi.media.C5763c3.c = r8     // Catch:{ all -> 0x0023 }
            com.inmobi.commons.core.configs.AdConfig r8 = com.inmobi.media.C5763c3.e     // Catch:{ all -> 0x0023 }
            if (r8 == 0) goto L_0x008d
            com.inmobi.commons.core.configs.AdConfig$ContextualDataConfig r8 = r8.getContextualData()     // Catch:{ all -> 0x0023 }
            if (r8 == 0) goto L_0x008d
            int r4 = r8.getMaxAdRecords()     // Catch:{ all -> 0x0023 }
        L_0x008d:
            oOOO0O0O.oO0oO00o.SJowARcXwM r8 = com.inmobi.media.Db.d     // Catch:{ all -> 0x0023 }
            java.lang.Object r8 = r8.getValue()     // Catch:{ all -> 0x0023 }
            com.inmobi.media.Y2 r8 = (com.inmobi.media.Y2) r8     // Catch:{ all -> 0x0023 }
            r8.getClass()     // Catch:{ all -> 0x0023 }
            java.util.Objects.toString(r7)     // Catch:{ all -> 0x0023 }
            r8.a((java.lang.Object) r7)     // Catch:{ all -> 0x0023 }
            java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch:{ all -> 0x0023 }
            java.lang.String r2 = "id NOT IN (SELECT id FROM ( SELECT id FROM c_data WHERE timestamp > "
            r1.<init>(r2)     // Catch:{ all -> 0x0023 }
            r1.append(r5)     // Catch:{ all -> 0x0023 }
            java.lang.String r2 = " ORDER BY timestamp DESC LIMIT "
            r1.append(r2)     // Catch:{ all -> 0x0023 }
            r1.append(r4)     // Catch:{ all -> 0x0023 }
            java.lang.String r2 = ") foo);"
            r1.append(r2)     // Catch:{ all -> 0x0023 }
            java.lang.String r1 = r1.toString()     // Catch:{ all -> 0x0023 }
            r2 = 0
            r8.a(r1, r2)     // Catch:{ all -> 0x0023 }
            kotlin.Unit r8 = kotlin.Unit.INSTANCE     // Catch:{ all -> 0x0023 }
            monitor-exit(r0)
            return
        L_0x00c1:
            monitor-exit(r0)
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.inmobi.media.Z2.a(com.inmobi.media.Z2):void");
    }
}
