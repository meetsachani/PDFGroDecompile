package com.inmobi.media;

import android.content.Context;
import android.graphics.Rect;
import android.graphics.RectF;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import java.util.ArrayList;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.atomic.AtomicBoolean;
import oOOO0O0O.oO0oO0.C8181OooOO0o;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.json.JSONArray;

public final class I {
    public final Ya a;

    /* renamed from: b  reason: collision with root package name */
    public final long f4362b;
    public final Qa c;
    public final C5810f5 d;
    public final Context e;
    public B f;
    public C5929n4 g;
    public final ScheduledThreadPoolExecutor h = ((ScheduledThreadPoolExecutor) C5914m4.c.getValue());
    public final AtomicBoolean i = new AtomicBoolean(false);
    public ScheduledFuture j;
    public Pd k;
    public final H l = new H(this);

    public I(Ya ya, long j2, Qa qa, C5810f5 f5Var) {
        C8255OooO0o0.OooOOO0(ya, "adView");
        C8255OooO0o0.OooOOO0(qa, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        this.a = ya;
        this.f4362b = j2;
        this.c = qa;
        this.d = f5Var;
        this.e = ya.getContext();
    }

    /*  JADX ERROR: IndexOutOfBoundsException in pass: RegionMakerVisitor
        java.lang.IndexOutOfBoundsException: Index: 0, Size: 0
        	at java.util.ArrayList.rangeCheck(ArrayList.java:659)
        	at java.util.ArrayList.get(ArrayList.java:435)
        	at jadx.core.dex.nodes.InsnNode.getArg(InsnNode.java:101)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverseMonitorExits(RegionMaker.java:611)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverseMonitorExits(RegionMaker.java:619)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverseMonitorExits(RegionMaker.java:619)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverseMonitorExits(RegionMaker.java:619)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverseMonitorExits(RegionMaker.java:619)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverseMonitorExits(RegionMaker.java:619)
        	at jadx.core.dex.visitors.regions.RegionMaker.processMonitorEnter(RegionMaker.java:561)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverse(RegionMaker.java:133)
        	at jadx.core.dex.visitors.regions.RegionMaker.makeRegion(RegionMaker.java:86)
        	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:49)
        */
    /* JADX WARNING: Removed duplicated region for block: B:124:0x02df  */
    /* JADX WARNING: Removed duplicated region for block: B:125:0x02e0  */
    public static final void a(com.inmobi.media.I r15) {
        /*
            r15.getClass()
            android.graphics.Rect r0 = new android.graphics.Rect
            r0.<init>()
            com.inmobi.media.Ya r1 = r15.a
            android.view.View r1 = r1.getRootView()
            r2 = 1
            r3 = 0
            r4 = 0
            java.lang.Integer r5 = java.lang.Integer.valueOf(r4)
            if (r1 != 0) goto L_0x0019
            goto L_0x01a7
        L_0x0019:
            com.inmobi.media.Ya r1 = r15.a
            int r1 = r1.getVisibility()
            if (r1 == 0) goto L_0x0023
            goto L_0x01a7
        L_0x0023:
            boolean r1 = com.inmobi.media.Kb.m()
            if (r1 != 0) goto L_0x002b
            goto L_0x01a7
        L_0x002b:
            com.inmobi.media.Ya r1 = r15.a
            boolean r1 = r1.getGlobalVisibleRect(r0)
            if (r1 != 0) goto L_0x0035
            goto L_0x01a7
        L_0x0035:
            android.content.Context r1 = r15.e
            java.lang.String r6 = "context"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r1, r6)
            android.content.res.Resources r1 = r1.getResources()     // Catch:{ Exception -> 0x0056 }
            android.util.DisplayMetrics r1 = r1.getDisplayMetrics()     // Catch:{ Exception -> 0x0056 }
            kotlin.Pair r6 = new kotlin.Pair     // Catch:{ Exception -> 0x0056 }
            int r7 = r1.widthPixels     // Catch:{ Exception -> 0x0056 }
            java.lang.Integer r7 = java.lang.Integer.valueOf(r7)     // Catch:{ Exception -> 0x0056 }
            int r1 = r1.heightPixels     // Catch:{ Exception -> 0x0056 }
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)     // Catch:{ Exception -> 0x0056 }
            r6.<init>(r7, r1)     // Catch:{ Exception -> 0x0056 }
            goto L_0x005b
        L_0x0056:
            kotlin.Pair r6 = new kotlin.Pair
            r6.<init>(r5, r5)
        L_0x005b:
            java.lang.Object r1 = r6.component1()
            java.lang.Number r1 = (java.lang.Number) r1
            int r1 = r1.intValue()
            java.lang.Object r5 = r6.component2()
            java.lang.Number r5 = (java.lang.Number) r5
            int r5 = r5.intValue()
            android.graphics.Rect r6 = new android.graphics.Rect
            r6.<init>()
            com.inmobi.media.Ya r7 = r15.a
            boolean r7 = r7.getLocalVisibleRect(r6)
            if (r7 == 0) goto L_0x01a7
            boolean r7 = r6.isEmpty()
            if (r7 == 0) goto L_0x0084
            goto L_0x01a7
        L_0x0084:
            java.util.ArrayList r7 = new java.util.ArrayList
            r7.<init>()
            com.inmobi.media.Ya r8 = r15.a
            android.view.View r8 = r8.getRootView()
            boolean r9 = r8 instanceof android.view.ViewGroup
            if (r9 == 0) goto L_0x019c
            java.util.ArrayList r9 = new java.util.ArrayList
            r9.<init>()
            java.util.ArrayDeque r10 = new java.util.ArrayDeque
            r10.<init>()
            r10.push(r8)
            r8 = r4
        L_0x00a1:
            boolean r11 = r10.isEmpty()
            if (r11 != 0) goto L_0x0127
            java.lang.Object r11 = r10.pop()
            android.view.View r11 = (android.view.View) r11
            int r12 = r11.getVisibility()
            if (r12 != 0) goto L_0x00a1
            com.inmobi.media.Ya r12 = r15.a
            boolean r12 = r11.equals(r12)
            if (r12 == 0) goto L_0x00bd
            r8 = r2
            goto L_0x00a1
        L_0x00bd:
            android.graphics.Rect r12 = new android.graphics.Rect
            r12.<init>()
            boolean r13 = r11.getLocalVisibleRect(r12)
            if (r13 == 0) goto L_0x00a1
            boolean r12 = r12.isEmpty()
            if (r12 == 0) goto L_0x00cf
            goto L_0x00a1
        L_0x00cf:
            android.graphics.Rect r12 = new android.graphics.Rect
            r12.<init>()
            boolean r13 = r11.getGlobalVisibleRect(r12)
            com.inmobi.media.Ya r14 = r15.a
            boolean r14 = r11.equals(r14)
            if (r14 != 0) goto L_0x00e9
            if (r13 == 0) goto L_0x00a1
            boolean r13 = r12.intersect(r0)
            if (r13 != 0) goto L_0x00e9
            goto L_0x00a1
        L_0x00e9:
            boolean r13 = r11 instanceof com.inmobi.media.C6014t3
            if (r13 == 0) goto L_0x00ee
            goto L_0x00a1
        L_0x00ee:
            com.inmobi.media.E3 r13 = com.inmobi.media.E3.a
            boolean r13 = r13.H()
            if (r13 == 0) goto L_0x0107
            float r13 = r11.getZ()
            com.inmobi.media.Ya r14 = r15.a
            float r14 = r14.getZ()
            int r13 = (r13 > r14 ? 1 : (r13 == r14 ? 0 : -1))
            if (r13 < 0) goto L_0x0105
            goto L_0x0107
        L_0x0105:
            r13 = r4
            goto L_0x0108
        L_0x0107:
            r13 = r2
        L_0x0108:
            if (r8 == 0) goto L_0x010f
            if (r13 == 0) goto L_0x010f
            r9.add(r12)
        L_0x010f:
            boolean r12 = r11 instanceof android.view.ViewGroup
            if (r12 == 0) goto L_0x00a1
            android.view.ViewGroup r11 = (android.view.ViewGroup) r11
            int r12 = r11.getChildCount()
            int r12 = r12 - r2
        L_0x011a:
            r13 = -1
            if (r13 >= r12) goto L_0x00a1
            android.view.View r13 = r11.getChildAt(r12)
            r10.push(r13)
            int r12 = r12 + -1
            goto L_0x011a
        L_0x0127:
            com.inmobi.media.B r8 = r15.f
            if (r8 == 0) goto L_0x0132
            android.graphics.RectF r8 = r8.f4331b
            if (r8 == 0) goto L_0x0132
            a(r0, r9, r8)
        L_0x0132:
            com.inmobi.media.B r8 = r15.f
            if (r8 == 0) goto L_0x013d
            android.graphics.RectF r8 = r8.f4331b
            if (r8 == 0) goto L_0x013d
            a(r0, r9, r8)
        L_0x013d:
            com.inmobi.media.B r8 = r15.f
            if (r8 == 0) goto L_0x0148
            android.graphics.RectF r8 = r8.c
            if (r8 == 0) goto L_0x0148
            a(r0, r9, r8)
        L_0x0148:
            com.inmobi.media.B r8 = r15.f
            if (r8 == 0) goto L_0x0153
            android.graphics.RectF r8 = r8.d
            if (r8 == 0) goto L_0x0153
            a(r0, r9, r8)
        L_0x0153:
            int r0 = r9.size()
            if (r0 != r2) goto L_0x0168
            java.lang.Object r0 = r9.get(r4)
            android.graphics.Rect r0 = (android.graphics.Rect) r0
            android.graphics.RectF r8 = new android.graphics.RectF
            r8.<init>(r0)
            r7.add(r8)
            goto L_0x019c
        L_0x0168:
            android.graphics.Region r0 = new android.graphics.Region
            r0.<init>()
            java.util.Iterator r8 = r9.iterator()
        L_0x0171:
            boolean r9 = r8.hasNext()
            if (r9 == 0) goto L_0x0183
            java.lang.Object r9 = r8.next()
            android.graphics.Rect r9 = (android.graphics.Rect) r9
            android.graphics.Region$Op r10 = android.graphics.Region.Op.UNION
            r0.op(r9, r10)
            goto L_0x0171
        L_0x0183:
            android.graphics.RegionIterator r8 = new android.graphics.RegionIterator
            r8.<init>(r0)
            android.graphics.Rect r0 = new android.graphics.Rect
            r0.<init>()
        L_0x018d:
            boolean r9 = r8.next(r0)
            if (r9 == 0) goto L_0x019c
            android.graphics.RectF r9 = new android.graphics.RectF
            r9.<init>(r0)
            r7.add(r9)
            goto L_0x018d
        L_0x019c:
            com.inmobi.media.C r0 = new com.inmobi.media.C
            android.graphics.RectF r8 = new android.graphics.RectF
            r8.<init>(r6)
            r0.<init>(r8, r7, r1, r5)
            goto L_0x01a8
        L_0x01a7:
            r0 = r3
        L_0x01a8:
            monitor-enter(r15)
            r1 = 0
            if (r0 != 0) goto L_0x01b7
            com.inmobi.media.n4 r0 = new com.inmobi.media.n4     // Catch:{ all -> 0x01b4 }
            r0.<init>(r1, r3, r3)     // Catch:{ all -> 0x01b4 }
            monitor-exit(r15)
            goto L_0x035e
        L_0x01b4:
            r0 = move-exception
            goto L_0x0362
        L_0x01b7:
            android.graphics.RectF r5 = r0.a     // Catch:{ all -> 0x01b4 }
            boolean r6 = r5.isEmpty()     // Catch:{ all -> 0x01b4 }
            if (r6 == 0) goto L_0x01c7
            com.inmobi.media.n4 r0 = new com.inmobi.media.n4     // Catch:{ all -> 0x01b4 }
            r0.<init>(r1, r3, r3)     // Catch:{ all -> 0x01b4 }
            monitor-exit(r15)
            goto L_0x035e
        L_0x01c7:
            com.inmobi.media.Ya r6 = r15.a     // Catch:{ all -> 0x01b4 }
            int r6 = r6.getMeasuredWidth()     // Catch:{ all -> 0x01b4 }
            com.inmobi.media.Ya r7 = r15.a     // Catch:{ all -> 0x01b4 }
            int r7 = r7.getMeasuredHeight()     // Catch:{ all -> 0x01b4 }
            int r7 = r7 * r6
            float r6 = (float) r7     // Catch:{ all -> 0x01b4 }
            int r7 = (r6 > r1 ? 1 : (r6 == r1 ? 0 : -1))
            if (r7 > 0) goto L_0x01e1
            com.inmobi.media.n4 r0 = new com.inmobi.media.n4     // Catch:{ all -> 0x01b4 }
            r0.<init>(r1, r3, r3)     // Catch:{ all -> 0x01b4 }
            monitor-exit(r15)
            goto L_0x035e
        L_0x01e1:
            java.util.ArrayList r7 = new java.util.ArrayList     // Catch:{ all -> 0x01b4 }
            r7.<init>()     // Catch:{ all -> 0x01b4 }
            com.inmobi.media.Ya r8 = r15.a     // Catch:{ all -> 0x01b4 }
            r9 = 2
            int[] r9 = new int[r9]     // Catch:{ all -> 0x01b4 }
            r8.getLocationInWindow(r9)     // Catch:{ all -> 0x01b4 }
            r8 = r9[r4]     // Catch:{ all -> 0x01b4 }
            float r8 = (float) r8     // Catch:{ all -> 0x01b4 }
            r2 = r9[r2]     // Catch:{ all -> 0x01b4 }
            float r2 = (float) r2     // Catch:{ all -> 0x01b4 }
            kotlin.Pair r9 = new kotlin.Pair     // Catch:{ all -> 0x01b4 }
            java.lang.Float r8 = java.lang.Float.valueOf(r8)     // Catch:{ all -> 0x01b4 }
            java.lang.Float r2 = java.lang.Float.valueOf(r2)     // Catch:{ all -> 0x01b4 }
            r9.<init>(r8, r2)     // Catch:{ all -> 0x01b4 }
            java.lang.Object r2 = r9.component1()     // Catch:{ all -> 0x01b4 }
            java.lang.Number r2 = (java.lang.Number) r2     // Catch:{ all -> 0x01b4 }
            float r2 = r2.floatValue()     // Catch:{ all -> 0x01b4 }
            java.lang.Object r8 = r9.component2()     // Catch:{ all -> 0x01b4 }
            java.lang.Number r8 = (java.lang.Number) r8     // Catch:{ all -> 0x01b4 }
            float r8 = r8.floatValue()     // Catch:{ all -> 0x01b4 }
            java.util.ArrayList r9 = r0.f4336b     // Catch:{ all -> 0x01b4 }
            java.util.Iterator r9 = r9.iterator()     // Catch:{ all -> 0x01b4 }
        L_0x021b:
            boolean r10 = r9.hasNext()     // Catch:{ all -> 0x01b4 }
            if (r10 == 0) goto L_0x023c
            java.lang.Object r10 = r9.next()     // Catch:{ all -> 0x01b4 }
            android.graphics.RectF r10 = (android.graphics.RectF) r10     // Catch:{ all -> 0x01b4 }
            android.graphics.RectF r11 = new android.graphics.RectF     // Catch:{ all -> 0x01b4 }
            float r12 = r10.left     // Catch:{ all -> 0x01b4 }
            float r12 = r12 - r2
            float r13 = r10.top     // Catch:{ all -> 0x01b4 }
            float r13 = r13 - r8
            float r14 = r10.right     // Catch:{ all -> 0x01b4 }
            float r14 = r14 - r2
            float r10 = r10.bottom     // Catch:{ all -> 0x01b4 }
            float r10 = r10 - r8
            r11.<init>(r12, r13, r14, r10)     // Catch:{ all -> 0x01b4 }
            r7.add(r11)     // Catch:{ all -> 0x01b4 }
            goto L_0x021b
        L_0x023c:
            java.util.ArrayList r0 = r0.f4336b     // Catch:{ all -> 0x01b4 }
            boolean r2 = r0.isEmpty()     // Catch:{ all -> 0x01b4 }
            if (r2 == 0) goto L_0x0246
            r2 = r1
            goto L_0x0262
        L_0x0246:
            java.util.Iterator r0 = r0.iterator()     // Catch:{ all -> 0x01b4 }
            r2 = r1
        L_0x024b:
            boolean r8 = r0.hasNext()     // Catch:{ all -> 0x01b4 }
            if (r8 == 0) goto L_0x0262
            java.lang.Object r8 = r0.next()     // Catch:{ all -> 0x01b4 }
            android.graphics.RectF r8 = (android.graphics.RectF) r8     // Catch:{ all -> 0x01b4 }
            float r9 = r8.width()     // Catch:{ all -> 0x01b4 }
            float r8 = r8.height()     // Catch:{ all -> 0x01b4 }
            float r8 = r8 * r9
            float r2 = r2 + r8
            goto L_0x024b
        L_0x0262:
            float r0 = java.lang.Math.min(r2, r6)     // Catch:{ all -> 0x01b4 }
            android.graphics.RectF r2 = new android.graphics.RectF     // Catch:{ all -> 0x01b4 }
            r2.<init>(r5)     // Catch:{ all -> 0x01b4 }
            float r8 = r2.width()     // Catch:{ all -> 0x01b4 }
            float r2 = r2.height()     // Catch:{ all -> 0x01b4 }
            int r9 = (r8 > r1 ? 1 : (r8 == r1 ? 0 : -1))
            if (r9 <= 0) goto L_0x0282
            int r9 = (r2 > r1 ? 1 : (r2 == r1 ? 0 : -1))
            if (r9 > 0) goto L_0x027c
            goto L_0x0282
        L_0x027c:
            float r8 = r8 * r2
            float r2 = java.lang.Math.max(r1, r8)     // Catch:{ all -> 0x01b4 }
            goto L_0x0283
        L_0x0282:
            r2 = r1
        L_0x0283:
            float r2 = r2 - r0
            float r0 = java.lang.Math.max(r1, r2)     // Catch:{ all -> 0x01b4 }
            float r0 = r0 / r6
            r2 = 1120403456(0x42c80000, float:100.0)
            float r0 = r0 * r2
            float r0 = java.lang.Math.min(r0, r2)     // Catch:{ all -> 0x01b4 }
            float r0 = com.inmobi.media.C6083y2.a((float) r0)     // Catch:{ all -> 0x01b4 }
            com.inmobi.media.o4 r2 = new com.inmobi.media.o4     // Catch:{ all -> 0x01b4 }
            float r6 = r5.left     // Catch:{ all -> 0x01b4 }
            float r8 = com.inmobi.media.N3.b()     // Catch:{ all -> 0x01b4 }
            float r6 = r6 / r8
            float r6 = com.inmobi.media.C6083y2.a((float) r6)     // Catch:{ all -> 0x01b4 }
            float r6 = java.lang.Math.max(r1, r6)     // Catch:{ all -> 0x01b4 }
            float r8 = r5.top     // Catch:{ all -> 0x01b4 }
            float r9 = com.inmobi.media.N3.b()     // Catch:{ all -> 0x01b4 }
            float r8 = r8 / r9
            float r8 = com.inmobi.media.C6083y2.a((float) r8)     // Catch:{ all -> 0x01b4 }
            float r8 = java.lang.Math.max(r1, r8)     // Catch:{ all -> 0x01b4 }
            float r9 = r5.width()     // Catch:{ all -> 0x01b4 }
            float r10 = com.inmobi.media.N3.b()     // Catch:{ all -> 0x01b4 }
            float r9 = r9 / r10
            int r9 = com.inmobi.media.C6083y2.b(r9)     // Catch:{ all -> 0x01b4 }
            int r9 = java.lang.Math.max(r4, r9)     // Catch:{ all -> 0x01b4 }
            float r5 = r5.height()     // Catch:{ all -> 0x01b4 }
            float r10 = com.inmobi.media.N3.b()     // Catch:{ all -> 0x01b4 }
            float r5 = r5 / r10
            int r5 = com.inmobi.media.C6083y2.b(r5)     // Catch:{ all -> 0x01b4 }
            int r5 = java.lang.Math.max(r4, r5)     // Catch:{ all -> 0x01b4 }
            r2.<init>(r6, r8, r9, r5)     // Catch:{ all -> 0x01b4 }
            boolean r5 = r7.isEmpty()     // Catch:{ all -> 0x01b4 }
            if (r5 == 0) goto L_0x02e0
            goto L_0x0357
        L_0x02e0:
            java.util.ArrayList r3 = new java.util.ArrayList     // Catch:{ all -> 0x01b4 }
            r5 = 10
            int r5 = oOOO0O0O.oO0oO0.C8181OooOO0o.o0ooOO0(r7, r5)     // Catch:{ all -> 0x01b4 }
            r3.<init>(r5)     // Catch:{ all -> 0x01b4 }
            java.util.Iterator r5 = r7.iterator()     // Catch:{ all -> 0x01b4 }
        L_0x02ef:
            boolean r6 = r5.hasNext()     // Catch:{ all -> 0x01b4 }
            if (r6 == 0) goto L_0x0349
            java.lang.Object r6 = r5.next()     // Catch:{ all -> 0x01b4 }
            android.graphics.RectF r6 = (android.graphics.RectF) r6     // Catch:{ all -> 0x01b4 }
            com.inmobi.media.o4 r7 = new com.inmobi.media.o4     // Catch:{ all -> 0x01b4 }
            float r8 = r6.left     // Catch:{ all -> 0x01b4 }
            float r9 = com.inmobi.media.N3.b()     // Catch:{ all -> 0x01b4 }
            float r8 = r8 / r9
            float r8 = com.inmobi.media.C6083y2.a((float) r8)     // Catch:{ all -> 0x01b4 }
            float r8 = java.lang.Math.max(r1, r8)     // Catch:{ all -> 0x01b4 }
            float r9 = r6.top     // Catch:{ all -> 0x01b4 }
            float r10 = com.inmobi.media.N3.b()     // Catch:{ all -> 0x01b4 }
            float r9 = r9 / r10
            float r9 = com.inmobi.media.C6083y2.a((float) r9)     // Catch:{ all -> 0x01b4 }
            float r9 = java.lang.Math.max(r1, r9)     // Catch:{ all -> 0x01b4 }
            float r10 = r6.width()     // Catch:{ all -> 0x01b4 }
            float r11 = com.inmobi.media.N3.b()     // Catch:{ all -> 0x01b4 }
            float r10 = r10 / r11
            int r10 = com.inmobi.media.C6083y2.b(r10)     // Catch:{ all -> 0x01b4 }
            int r10 = java.lang.Math.max(r4, r10)     // Catch:{ all -> 0x01b4 }
            float r6 = r6.height()     // Catch:{ all -> 0x01b4 }
            int r6 = com.inmobi.media.C6083y2.b(r6)     // Catch:{ all -> 0x01b4 }
            float r6 = (float) r6     // Catch:{ all -> 0x01b4 }
            float r11 = com.inmobi.media.N3.b()     // Catch:{ all -> 0x01b4 }
            float r6 = r6 / r11
            int r6 = com.inmobi.media.C6083y2.b(r6)     // Catch:{ all -> 0x01b4 }
            int r6 = java.lang.Math.max(r4, r6)     // Catch:{ all -> 0x01b4 }
            r7.<init>(r8, r9, r10, r6)     // Catch:{ all -> 0x01b4 }
            r3.add(r7)     // Catch:{ all -> 0x01b4 }
            goto L_0x02ef
        L_0x0349:
            com.inmobi.media.D r1 = new com.inmobi.media.D     // Catch:{ all -> 0x01b4 }
            r1.<init>()     // Catch:{ all -> 0x01b4 }
            java.util.List r1 = oOOO0O0O.oO0oO0.OooOO0.o0000o0o(r3, r1)     // Catch:{ all -> 0x01b4 }
            java.util.ArrayList r3 = new java.util.ArrayList     // Catch:{ all -> 0x01b4 }
            r3.<init>(r1)     // Catch:{ all -> 0x01b4 }
        L_0x0357:
            com.inmobi.media.n4 r1 = new com.inmobi.media.n4     // Catch:{ all -> 0x01b4 }
            r1.<init>(r0, r2, r3)     // Catch:{ all -> 0x01b4 }
            monitor-exit(r15)
            r0 = r1
        L_0x035e:
            r15.a((com.inmobi.media.C5929n4) r0)
            return
        L_0x0362:
            monitor-exit(r15)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.inmobi.media.I.a(com.inmobi.media.I):void");
    }

    public final void a(C5929n4 n4Var) {
        if (!C8255OooO0o0.OooO0o(n4Var, this.g)) {
            Qa qa = this.c;
            qa.getClass();
            C8255OooO0o0.OooOOO0(n4Var, "metrics");
            Ya ya = qa.a;
            StringBuilder sb = new StringBuilder("window.mraidview.broadcastEvent('exposureChange', ");
            sb.append(n4Var.a);
            sb.append(", ");
            C5944o4 o4Var = n4Var.f4541b;
            Object obj = "null";
            sb.append(o4Var != null ? C5959p4.a(o4Var) : obj);
            sb.append(", ");
            ArrayList<C5944o4> arrayList = n4Var.c;
            if (arrayList != null) {
                ArrayList arrayList2 = new ArrayList(C8181OooOO0o.o0ooOO0(arrayList, 10));
                for (C5944o4 a2 : arrayList) {
                    arrayList2.add(C5959p4.a(a2));
                }
                obj = new JSONArray(arrayList2);
            }
            sb.append(obj);
            sb.append(");");
            ya.b(sb.toString());
            this.g = n4Var;
        }
    }

    public static final void a(Rect rect, ArrayList arrayList, RectF rectF) {
        if (rectF.intersect(new RectF(rect))) {
            arrayList.add(new Rect(C6083y2.b(rectF.left), C6083y2.b(rectF.top), C6083y2.b(rectF.right), C6083y2.b(rectF.bottom)));
        }
    }
}
