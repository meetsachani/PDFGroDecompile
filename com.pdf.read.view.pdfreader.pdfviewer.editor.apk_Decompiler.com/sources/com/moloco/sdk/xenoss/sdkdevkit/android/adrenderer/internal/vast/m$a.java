package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast;

import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.model.x;
import com.moloco.sdk.xenoss.sdkdevkit.android.core.services.OyIbF7L6XB;
import com.moloco.sdk.xenoss.sdkdevkit.android.core.services.R7N8DF4OVS;
import com.moloco.sdk.xenoss.sdkdevkit.android.core.services.eyd3OXAZgV;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import oOOO0O0O.oO0oO0Oo.C8241eyd3OXAZgV;
import oOOO0O0O.oO0oOoO0.C8365OooOo0;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@C8241eyd3OXAZgV(c = "com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.VastTrackerImpl$track$1", f = "VastTracker.kt", l = {105}, m = "invokeSuspend")
public final class m$a extends SuspendLambda implements Function2<C8365OooOo0, C9872eyd3OXAZgV<? super Unit>, Object> {
    public Object a;

    /* renamed from: b  reason: collision with root package name */
    public Object f6677b;
    public Object c;
    public Object d;
    public Object e;
    public Object f;
    public Object g;
    public Object h;
    public int i;
    public final /* synthetic */ List<String> j;
    public final /* synthetic */ OyIbF7L6XB k;
    public final /* synthetic */ R7N8DF4OVS l;
    public final /* synthetic */ C6940OooO0oo m;
    public final /* synthetic */ List<eyd3OXAZgV> n;
    public final /* synthetic */ x o;
    public final /* synthetic */ Integer p;
    public final /* synthetic */ String q;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public m$a(List<String> list, OyIbF7L6XB oyIbF7L6XB, R7N8DF4OVS r7n8df4ovs, C6940OooO0oo oooO0oo, List<eyd3OXAZgV> list2, x xVar, Integer num, String str, C9872eyd3OXAZgV<? super m$a> eyd3oxazgv) {
        super(2, eyd3oxazgv);
        this.j = list;
        this.k = oyIbF7L6XB;
        this.l = r7n8df4ovs;
        this.m = oooO0oo;
        this.n = list2;
        this.o = xVar;
        this.p = num;
        this.q = str;
    }

    @Nullable
    /* renamed from: a */
    public final Object invoke(@NotNull C8365OooOo0 oooOo0, @Nullable C9872eyd3OXAZgV<? super Unit> eyd3oxazgv) {
        return ((m$a) create(oooOo0, eyd3oxazgv)).invokeSuspend(Unit.INSTANCE);
    }

    @NotNull
    public final C9872eyd3OXAZgV<Unit> create(@Nullable Object obj, @NotNull C9872eyd3OXAZgV<?> eyd3oxazgv) {
        return new m$a(this.j, this.k, this.l, this.m, this.n, this.o, this.p, this.q, eyd3oxazgv);
    }

    /* JADX WARNING: type inference failed for: r8v0 */
    /* JADX WARNING: type inference failed for: r8v2 */
    /* JADX WARNING: type inference failed for: r8v5 */
    /* JADX WARNING: type inference failed for: r8v6, types: [com.moloco.sdk.xenoss.sdkdevkit.android.core.services.R7N8DF4OVS, com.moloco.sdk.xenoss.sdkdevkit.android.core.services.cWbN6pumKk] */
    /* JADX WARNING: type inference failed for: r8v9 */
    /* JADX WARNING: Removed duplicated region for block: B:19:0x00c0  */
    /* JADX WARNING: Removed duplicated region for block: B:20:0x00ca  */
    /* JADX WARNING: Removed duplicated region for block: B:23:0x00ea  */
    /* JADX WARNING: Removed duplicated region for block: B:25:0x00f6  */
    /* JADX WARNING: Removed duplicated region for block: B:28:0x011e  */
    /* JADX WARNING: Removed duplicated region for block: B:9:0x0062  */
    @org.jetbrains.annotations.Nullable
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r20) {
        /*
            r19 = this;
            r6 = r19
            kotlin.coroutines.intrinsics.CoroutineSingletons r7 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r0 = r6.i
            r8 = 0
            r9 = 1
            if (r0 == 0) goto L_0x003e
            if (r0 != r9) goto L_0x0036
            java.lang.Object r0 = r6.h
            java.util.Iterator r0 = (java.util.Iterator) r0
            java.lang.Object r1 = r6.g
            java.lang.String r1 = (java.lang.String) r1
            java.lang.Object r2 = r6.f
            java.lang.Integer r2 = (java.lang.Integer) r2
            java.lang.Object r3 = r6.e
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.model.x r3 = (com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.model.x) r3
            java.lang.Object r4 = r6.d
            java.util.List r4 = (java.util.List) r4
            java.lang.Object r5 = r6.c
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.OooO0oo r5 = (com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.C6940OooO0oo) r5
            java.lang.Object r10 = r6.f6677b
            com.moloco.sdk.xenoss.sdkdevkit.android.core.services.R7N8DF4OVS r10 = (com.moloco.sdk.xenoss.sdkdevkit.android.core.services.R7N8DF4OVS) r10
            java.lang.Object r11 = r6.a
            com.moloco.sdk.xenoss.sdkdevkit.android.core.services.OyIbF7L6XB r11 = (com.moloco.sdk.xenoss.sdkdevkit.android.core.services.OyIbF7L6XB) r11
            kotlin.Wja3o2vx62.Wja3o2vx62(r20)
            r18 = r10
            r10 = r0
            r0 = r20
            goto L_0x00a5
        L_0x0036:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r1)
            throw r0
        L_0x003e:
            kotlin.Wja3o2vx62.Wja3o2vx62(r20)
            java.util.List<java.lang.String> r0 = r6.j
            com.moloco.sdk.xenoss.sdkdevkit.android.core.services.OyIbF7L6XB r1 = r6.k
            com.moloco.sdk.xenoss.sdkdevkit.android.core.services.R7N8DF4OVS r2 = r6.l
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.OooO0oo r3 = r6.m
            java.util.List<com.moloco.sdk.xenoss.sdkdevkit.android.core.services.eyd3OXAZgV> r4 = r6.n
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.model.x r5 = r6.o
            java.lang.Integer r10 = r6.p
            java.lang.String r11 = r6.q
            java.util.Iterator r0 = r0.iterator()
            r15 = r3
            r14 = r4
            r13 = r5
            r12 = r10
            r10 = r0
            r4 = r1
            r5 = r2
        L_0x005c:
            boolean r0 = r10.hasNext()
            if (r0 == 0) goto L_0x0147
            java.lang.Object r0 = r10.next()
            r16 = r0
            java.lang.String r16 = (java.lang.String) r16
            if (r4 == 0) goto L_0x00b4
            if (r5 == 0) goto L_0x00b4
            long r1 = java.lang.System.currentTimeMillis()
            r6.a = r4
            r6.f6677b = r5
            r6.c = r15
            r6.d = r14
            r6.e = r13
            r6.f = r12
            r6.g = r11
            r6.h = r10
            r6.i = r9
            r15.getClass()
            com.moloco.sdk.xenoss.sdkdevkit.android.core.services.DxDJysLV5r r3 = new com.moloco.sdk.xenoss.sdkdevkit.android.core.services.DxDJysLV5r
            r3.<init>(r5, r8, r8, r14)
            r0 = r4
            com.moloco.sdk.internal.services.events.HISPj7KHQ7 r0 = (com.moloco.sdk.internal.services.events.HISPj7KHQ7) r0
            r17 = r4
            r4 = r16
            r18 = r5
            r5 = r19
            java.lang.Object r0 = r0.HISPj7KHQ7(r1, r3, r4, r5)
            if (r0 != r7) goto L_0x009e
            return r7
        L_0x009e:
            r1 = r11
            r2 = r12
            r3 = r13
            r4 = r14
            r5 = r15
            r11 = r17
        L_0x00a5:
            r16 = r0
            java.lang.String r16 = (java.lang.String) r16
            r12 = r2
            r13 = r3
            r14 = r4
            r15 = r5
            r4 = r11
            r0 = r16
            r5 = r18
            r11 = r1
            goto L_0x00be
        L_0x00b4:
            r17 = r4
            r18 = r5
            r0 = r16
            r4 = r17
            r5 = r18
        L_0x00be:
            if (r13 == 0) goto L_0x00ca
            int r1 = r13.b()
            java.lang.Integer r2 = new java.lang.Integer
            r2.<init>(r1)
            goto L_0x00cb
        L_0x00ca:
            r2 = r8
        L_0x00cb:
            oOOO0O0O.oO0oO00o.SJowARcXwM r1 = com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.OooO.HISPj7KHQ7
            kotlin.random.Random$Default r1 = kotlin.random.HISPj7KHQ7.Default
            r3 = 99999999(0x5f5e0ff, float:2.312234E-35)
            int r1 = r1.nextInt(r9, r3)
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            java.lang.Object[] r1 = new java.lang.Object[]{r1}
            java.lang.Object[] r1 = java.util.Arrays.copyOf(r1, r9)
            java.lang.String r3 = "%08d"
            java.lang.String r1 = java.lang.String.format(r3, r1)
            if (r2 == 0) goto L_0x00f4
            kotlin.text.Regex r3 = com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.OooO.Wja3o2vx62
            java.lang.String r2 = r2.toString()
            java.lang.String r0 = r3.replace((java.lang.CharSequence) r0, (java.lang.String) r2)
        L_0x00f4:
            if (r12 == 0) goto L_0x011a
            int r2 = r12.intValue()
            java.lang.String r2 = com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.OooO.Wja3o2vx62(r2)
            kotlin.text.Regex r3 = com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.OooO.eyd3OXAZgV
            java.lang.String r0 = r3.replace((java.lang.CharSequence) r0, (java.lang.String) r2)
            int r2 = r12.intValue()
            java.lang.String r2 = com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.OooO.Wja3o2vx62(r2)
            kotlin.text.Regex r3 = com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.OooO.SJowARcXwM
            java.lang.String r0 = r3.replace((java.lang.CharSequence) r0, (java.lang.String) r2)
            kotlin.text.Regex r2 = com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.OooO.cWbN6pumKk
            java.lang.String r3 = "-1"
            java.lang.String r0 = r2.replace((java.lang.CharSequence) r0, (java.lang.String) r3)
        L_0x011a:
            java.lang.String r2 = ""
            if (r11 == 0) goto L_0x0131
            java.lang.String r3 = "UTF-8"
            java.lang.String r3 = java.net.URLEncoder.encode(r11, r3)     // Catch:{ Exception -> 0x012a }
            java.lang.String r8 = "{\n        URLEncoder.encode(this, \"UTF-8\")\n    }"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r3, r8)     // Catch:{ Exception -> 0x012a }
            goto L_0x012b
        L_0x012a:
            r3 = r2
        L_0x012b:
            kotlin.text.Regex r8 = com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.OooO.BsUTWEAMAI
            java.lang.String r0 = r8.replace((java.lang.CharSequence) r0, (java.lang.String) r3)
        L_0x0131:
            kotlin.text.Regex r3 = com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.OooO.DxDJysLV5r
            java.lang.String r0 = r3.replace((java.lang.CharSequence) r0, (java.lang.String) r1)
            kotlin.text.Regex r1 = com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.OooO.R7N8DF4OVS
            java.lang.String r0 = r1.replace((java.lang.CharSequence) r0, (java.lang.String) r2)
            com.moloco.sdk.xenoss.sdkdevkit.android.persistenttransport.R7N8DF4OVS r1 = r15.HISPj7KHQ7
            com.moloco.sdk.xenoss.sdkdevkit.android.persistenttransport.cWbN6pumKk r1 = (com.moloco.sdk.xenoss.sdkdevkit.android.persistenttransport.cWbN6pumKk) r1
            r1.a(r0)
            r8 = 0
            goto L_0x005c
        L_0x0147:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.m$a.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
