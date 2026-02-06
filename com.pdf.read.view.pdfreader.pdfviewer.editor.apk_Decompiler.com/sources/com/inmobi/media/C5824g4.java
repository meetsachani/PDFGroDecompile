package com.inmobi.media;

import android.content.Context;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import oOOO0O0O.o00O00oO.C2023OooOO0O;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: com.inmobi.media.g4  reason: case insensitive filesystem */
public final class C5824g4 {
    public final C5794e4 a;

    /* renamed from: b  reason: collision with root package name */
    public final O9 f4497b;
    public final Fa c;
    public final String d = "g4";
    public final AtomicBoolean e = new AtomicBoolean(false);
    public final AtomicBoolean f = new AtomicBoolean(false);
    public final LinkedList g = new LinkedList();
    public ScheduledExecutorService h;
    public C5779d4 i;

    public C5824g4(C5794e4 e4Var, O9 o9, C5779d4 d4Var, Fa fa) {
        C8255OooO0o0.OooOOO0(e4Var, "mEventDao");
        C8255OooO0o0.OooOOO0(o9, "mPayloadProvider");
        C8255OooO0o0.OooOOO0(d4Var, "eventConfig");
        this.a = e4Var;
        this.f4497b = o9;
        this.c = fa;
        this.i = d4Var;
    }

    public final void a(long j, boolean z) {
        if (!this.g.contains("default")) {
            this.g.add("default");
            if (this.h == null) {
                String str = this.d;
                C8255OooO0o0.OooOO0o(str, "TAG");
                this.h = Executors.newSingleThreadScheduledExecutor(new C5960p5(str));
            }
            C8255OooO0o0.OooOO0o(this.d, "TAG");
            ScheduledExecutorService scheduledExecutorService = this.h;
            if (scheduledExecutorService != null) {
                C2023OooOO0O oooOO0O = new C2023OooOO0O(9, this, z);
                C5779d4 d4Var = this.i;
                C5794e4 e4Var = this.a;
                e4Var.getClass();
                Context d2 = Kb.d();
                long j2 = -1;
                if (d2 != null) {
                    ConcurrentHashMap concurrentHashMap = C5796e6.f4488b;
                    C5796e6 a2 = C5781d6.a(d2, "batch_processing_info");
                    String concat = e4Var.a.concat("_last_batch_process");
                    C8255OooO0o0.OooOOO0(concat, "key");
                    j2 = a2.a.getLong(concat, -1);
                }
                if (((int) j2) == -1) {
                    this.a.a(System.currentTimeMillis());
                }
                TimeUnit timeUnit = TimeUnit.MILLISECONDS;
                scheduledExecutorService.scheduleAtFixedRate(oooOO0O, Math.max(0, (timeUnit.toSeconds(j2) + (d4Var != null ? d4Var.c : 0)) - timeUnit.toSeconds(System.currentTimeMillis())), j, TimeUnit.SECONDS);
            }
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:29:0x00c1  */
    /* JADX WARNING: Removed duplicated region for block: B:34:0x00db A[ADDED_TO_REGION] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final void a(com.inmobi.media.C5824g4 r16, com.inmobi.media.Kc r17, boolean r18) {
        /*
            r7 = r16
            java.lang.String r0 = "this$0"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r7, r0)
            com.inmobi.media.d4 r0 = r7.i
            java.util.concurrent.atomic.AtomicBoolean r1 = r7.f
            boolean r1 = r1.get()
            if (r1 != 0) goto L_0x0101
            java.util.concurrent.atomic.AtomicBoolean r1 = r7.e
            boolean r1 = r1.get()
            if (r1 != 0) goto L_0x0101
            if (r0 != 0) goto L_0x001d
            goto L_0x0101
        L_0x001d:
            java.lang.String r1 = r7.d
            java.lang.String r2 = "TAG"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r1, r2)
            com.inmobi.media.e4 r1 = r7.a
            long r2 = r0.f4479b
            r1.getClass()
            long r4 = java.lang.System.currentTimeMillis()
            r6 = 1000(0x3e8, float:1.401E-42)
            long r8 = (long) r6
            long r2 = r2 * r8
            long r4 = r4 - r2
            java.lang.String r2 = java.lang.String.valueOf(r4)
            java.lang.String[] r2 = new java.lang.String[]{r2}
            java.lang.String r3 = "ts<?"
            r1.a(r3, r2)
            com.inmobi.media.e4 r1 = r7.a
            r1.getClass()
            int r1 = com.inmobi.media.R1.a((com.inmobi.media.R1) r1)
            com.inmobi.media.E3 r2 = com.inmobi.media.E3.a
            int r2 = r2.p()
            com.inmobi.media.d4 r3 = r7.i
            r4 = 0
            r5 = 1
            if (r3 != 0) goto L_0x0058
            r6 = r4
            goto L_0x0064
        L_0x0058:
            if (r2 == 0) goto L_0x0062
            if (r2 == r5) goto L_0x005f
            int r6 = r3.g
            goto L_0x0064
        L_0x005f:
            int r6 = r3.e
            goto L_0x0064
        L_0x0062:
            int r6 = r3.g
        L_0x0064:
            if (r3 != 0) goto L_0x006a
            r2 = 0
        L_0x0068:
            r8 = r2
            goto L_0x0077
        L_0x006a:
            if (r2 == 0) goto L_0x0074
            if (r2 == r5) goto L_0x0071
            long r2 = r3.j
            goto L_0x0068
        L_0x0071:
            long r2 = r3.i
            goto L_0x0068
        L_0x0074:
            long r2 = r3.j
            goto L_0x0068
        L_0x0077:
            com.inmobi.media.e4 r2 = r7.a
            long r10 = r0.d
            java.util.ArrayList r2 = r2.b(r5)
            boolean r3 = r2.isEmpty()
            if (r3 != 0) goto L_0x00a1
            java.util.concurrent.TimeUnit r3 = java.util.concurrent.TimeUnit.MILLISECONDS
            long r12 = java.lang.System.currentTimeMillis()
            java.lang.Object r2 = r2.get(r4)
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0(r2)
            com.inmobi.media.S1 r2 = (com.inmobi.media.S1) r2
            long r14 = r2.f4420b
            long r12 = r12 - r14
            long r2 = r3.toSeconds(r12)
            int r2 = (r2 > r10 ? 1 : (r2 == r10 ? 0 : -1))
            if (r2 <= 0) goto L_0x00a1
            r2 = r5
            goto L_0x00a2
        L_0x00a1:
            r2 = r4
        L_0x00a2:
            com.inmobi.media.e4 r3 = r7.a
            long r10 = r0.c
            long r12 = r0.d
            r3.getClass()
            java.util.concurrent.TimeUnit r14 = java.util.concurrent.TimeUnit.MILLISECONDS
            long r4 = java.lang.System.currentTimeMillis()
            long r4 = r14.toSeconds(r4)
            long r4 = r4 + r10
            r10 = 1
            java.util.ArrayList r3 = r3.b(r10)
            boolean r10 = r3.isEmpty()
            if (r10 != 0) goto L_0x00d8
            r10 = 0
            java.lang.Object r3 = r3.get(r10)
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0(r3)
            com.inmobi.media.S1 r3 = (com.inmobi.media.S1) r3
            long r10 = r3.f4420b
            long r10 = r14.toSeconds(r10)
            long r4 = r4 - r10
            int r3 = (r4 > r12 ? 1 : (r4 == r12 ? 0 : -1))
            if (r3 < 0) goto L_0x00d8
            r4 = 1
            goto L_0x00d9
        L_0x00d8:
            r4 = 0
        L_0x00d9:
            if (r6 <= r1) goto L_0x00df
            if (r2 != 0) goto L_0x00df
            if (r4 == 0) goto L_0x0101
        L_0x00df:
            com.inmobi.media.O9 r1 = r7.f4497b
            com.inmobi.media.f4 r1 = r1.a()
            if (r1 == 0) goto L_0x0101
            java.util.concurrent.atomic.AtomicBoolean r2 = r7.e
            r3 = 1
            r2.set(r3)
            oOOO0O0O.oO0oO00o.SJowARcXwM r2 = com.inmobi.media.C5854i4.a
            java.lang.String r2 = r0.k
            int r0 = r0.a
            int r3 = r3 + r0
            r0 = r1
            r1 = r2
            r2 = r3
            r4 = r8
            r6 = r17
            r7 = r16
            r8 = r18
            com.inmobi.media.C5854i4.a(r0, r1, r2, r3, r4, r6, r7, r8)
        L_0x0101:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.inmobi.media.C5824g4.a(com.inmobi.media.g4, com.inmobi.media.Kc, boolean):void");
    }

    public final void a(C5809f4 f4Var, boolean z) {
        C8255OooO0o0.OooOOO0(f4Var, "eventPayload");
        C8255OooO0o0.OooOO0o(this.d, "TAG");
        this.a.a(System.currentTimeMillis());
        if (this.c != null) {
            ArrayList arrayList = f4Var.a;
            C8255OooO0o0.OooOOO0(arrayList, "eventIds");
            Integer num = C5937nc.c;
            if (num != null && arrayList.contains(Integer.valueOf(num.intValue()))) {
                C5937nc.c = null;
            }
        }
        this.e.set(false);
    }
}
