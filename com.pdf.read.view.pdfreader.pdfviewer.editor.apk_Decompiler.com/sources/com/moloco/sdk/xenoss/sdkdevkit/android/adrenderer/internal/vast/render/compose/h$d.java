package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.compose;

import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.C6955OooO0oO;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.linear.OyIbF7L6XB;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.o00oO0o.C3036Oooo0oO;

public final class h$d extends Lambda implements Function1<C6955OooO0oO, Unit> {
    public final /* synthetic */ OyIbF7L6XB a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ C3036Oooo0oO f6711b;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public h$d(OyIbF7L6XB oyIbF7L6XB, C3036Oooo0oO oooo0oO) {
        super(1);
        this.a = oyIbF7L6XB;
        this.f6711b = oooo0oO;
    }

    /* JADX WARNING: type inference failed for: r7v6, types: [oOOO0O0O.oO0oOOoO.SJowARcXwM, oOOO0O0O.oO0oOOoO.R7N8DF4OVS] */
    /* JADX WARNING: Code restructure failed: missing block: B:85:0x0265, code lost:
        if (r5 >= r6) goto L_0x0277;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:89:0x0275, code lost:
        if (r11 <= r8) goto L_0x0277;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void a(@org.jetbrains.annotations.NotNull com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.C6955OooO0oO r24) {
        /*
            r23 = this;
            r0 = r23
            r1 = r24
            java.lang.String r2 = "it"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r1, r2)
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.linear.OyIbF7L6XB r2 = r0.a
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.linear.BsUTWEAMAI r2 = (com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.linear.BsUTWEAMAI) r2
            r2.getClass()
            boolean r3 = r1 instanceof com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.OooO0OO
            r4 = 0
            if (r3 == 0) goto L_0x0029
            r5 = r1
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.OooO0OO r5 = (com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.OooO0OO) r5
            long r5 = r5.HISPj7KHQ7
            int r5 = (int) r5
            java.lang.Integer r6 = java.lang.Integer.valueOf(r5)
            java.lang.Integer r5 = java.lang.Integer.valueOf(r5)
            kotlin.Pair r7 = new kotlin.Pair
            r7.<init>(r6, r5)
            goto L_0x005b
        L_0x0029:
            boolean r5 = r1 instanceof com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.C6954OooO0o0
            if (r5 == 0) goto L_0x0044
            r5 = r1
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.OooO0o0 r5 = (com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.C6954OooO0o0) r5
            long r6 = r5.HISPj7KHQ7
            int r6 = (int) r6
            java.lang.Integer r6 = java.lang.Integer.valueOf(r6)
            long r7 = r5.Wja3o2vx62
            int r5 = (int) r7
            java.lang.Integer r5 = java.lang.Integer.valueOf(r5)
            kotlin.Pair r7 = new kotlin.Pair
            r7.<init>(r6, r5)
            goto L_0x005b
        L_0x0044:
            boolean r5 = r1 instanceof com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.OooO0o
            if (r5 == 0) goto L_0x0286
            java.lang.Integer r5 = java.lang.Integer.valueOf(r4)
            r6 = r1
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.OooO0o r6 = (com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.OooO0o) r6
            long r6 = r6.HISPj7KHQ7
            int r6 = (int) r6
            java.lang.Integer r6 = java.lang.Integer.valueOf(r6)
            kotlin.Pair r7 = new kotlin.Pair
            r7.<init>(r5, r6)
        L_0x005b:
            java.lang.Object r5 = r7.component1()
            java.lang.Number r5 = (java.lang.Number) r5
            int r5 = r5.intValue()
            java.lang.Object r6 = r7.component2()
            java.lang.Number r6 = (java.lang.Number) r6
            int r6 = r6.intValue()
            r2.o000O00O = r5
            boolean r7 = r2.o000O00
            r8 = 100
            if (r7 != 0) goto L_0x0151
            boolean r7 = r1 instanceof com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.OooO0o
            if (r7 != 0) goto L_0x0151
            double r10 = (double) r5
            double r12 = (double) r6
            double r10 = r10 / r12
            double r12 = (double) r8
            double r10 = r10 * r12
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.linear.SJowARcXwM r7 = r2.o000O0O
            java.util.ArrayList r12 = r7.OooO0o0
            int r13 = r7.OooO0o
            int r14 = r12.size()
            java.util.List r12 = r12.subList(r13, r14)
            java.util.ArrayList r13 = new java.util.ArrayList
            r13.<init>()
            java.util.Iterator r12 = r12.iterator()
        L_0x0097:
            boolean r14 = r12.hasNext()
            if (r14 == 0) goto L_0x00b1
            java.lang.Object r14 = r12.next()
            r15 = r14
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.linear.OooO00o r15 = (com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.linear.OooO00o) r15
            int r15 = r15.Wja3o2vx62
            double r8 = (double) r15
            int r8 = (r8 > r10 ? 1 : (r8 == r10 ? 0 : -1))
            if (r8 > 0) goto L_0x00b1
            r13.add(r14)
            r8 = 100
            goto L_0x0097
        L_0x00b1:
            java.util.ArrayList r8 = new java.util.ArrayList
            r9 = 10
            int r10 = oOOO0O0O.oO0oO0.C8181OooOO0o.o0ooOO0(r13, r9)
            r8.<init>(r10)
            java.util.Iterator r10 = r13.iterator()
        L_0x00c0:
            boolean r11 = r10.hasNext()
            if (r11 == 0) goto L_0x00d2
            java.lang.Object r11 = r10.next()
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.linear.OooO00o r11 = (com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.linear.OooO00o) r11
            java.lang.String r11 = r11.HISPj7KHQ7
            r8.add(r11)
            goto L_0x00c0
        L_0x00d2:
            java.lang.Integer r10 = java.lang.Integer.valueOf(r5)
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.OooO0oo r11 = r7.OooO0O0
            java.lang.String r12 = r2.o0000o0
            r14 = 0
            r11.HISPj7KHQ7(r8, r14, r10, r12)
            int r8 = r7.OooO0o
            int r10 = r13.size()
            int r10 = r10 + r8
            r7.OooO0o = r10
            java.util.ArrayList r8 = r7.OooO0OO
            int r10 = r7.OooO0Oo
            int r13 = r8.size()
            java.util.List r8 = r8.subList(r10, r13)
            java.util.ArrayList r10 = new java.util.ArrayList
            r10.<init>()
            java.util.Iterator r8 = r8.iterator()
        L_0x00fc:
            boolean r13 = r8.hasNext()
            if (r13 == 0) goto L_0x011e
            java.lang.Object r13 = r8.next()
            r14 = r13
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.linear.HISPj7KHQ7 r14 = (com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.linear.HISPj7KHQ7) r14
            long r14 = r14.Wja3o2vx62
            r17 = r10
            long r9 = (long) r5
            int r9 = (r14 > r9 ? 1 : (r14 == r9 ? 0 : -1))
            if (r9 > 0) goto L_0x011b
            r9 = r17
            r9.add(r13)
            r10 = r9
            r9 = 10
            goto L_0x00fc
        L_0x011b:
            r9 = r17
            goto L_0x011f
        L_0x011e:
            r9 = r10
        L_0x011f:
            java.util.ArrayList r8 = new java.util.ArrayList
            r10 = 10
            int r10 = oOOO0O0O.oO0oO0.C8181OooOO0o.o0ooOO0(r9, r10)
            r8.<init>(r10)
            java.util.Iterator r10 = r9.iterator()
        L_0x012e:
            boolean r13 = r10.hasNext()
            if (r13 == 0) goto L_0x0140
            java.lang.Object r13 = r10.next()
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.linear.HISPj7KHQ7 r13 = (com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.linear.HISPj7KHQ7) r13
            java.lang.String r13 = r13.HISPj7KHQ7
            r8.add(r13)
            goto L_0x012e
        L_0x0140:
            java.lang.Integer r10 = java.lang.Integer.valueOf(r5)
            r13 = 0
            r11.HISPj7KHQ7(r8, r13, r10, r12)
            int r8 = r7.OooO0Oo
            int r9 = r9.size()
            int r9 = r9 + r8
            r7.OooO0Oo = r9
        L_0x0151:
            if (r3 == 0) goto L_0x0167
            boolean r3 = r2.o000O00
            if (r3 != 0) goto L_0x0165
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.linear.Wja3o2vx62 r3 = com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.linear.Wja3o2vx62.Wja3o2vx62
            r2.eyd3OXAZgV(r3)
            boolean r3 = r2.o0000OOO
            if (r3 == 0) goto L_0x0165
            com.moloco.sdk.xenoss.sdkdevkit.android.core.services.R7N8DF4OVS r3 = com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.linear.R7N8DF4OVS.HISPj7KHQ7
            r2.DxDJysLV5r(r4, r3)
        L_0x0165:
            r2.o000O00 = r4
        L_0x0167:
            double r7 = (double) r5
            double r9 = (double) r6
            double r7 = r7 / r9
            r3 = 100
            double r9 = (double) r3
            double r7 = r7 * r9
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.linear.cWbN6pumKk r3 = r2.o000Oo0
            kotlinx.coroutines.flow.OooOo0o r9 = r3.o0000Oo
            r10 = 1
            if (r5 < r6) goto L_0x0180
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.eyd3OXAZgV r3 = com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.eyd3OXAZgV.HISPj7KHQ7
            r9.getClass()
            r11 = 0
            r9.OooO0o0(r11, r3)
            goto L_0x0238
        L_0x0180:
            r11 = 0
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.model.OooOOOO r12 = r3.o0000OO0
            if (r12 != 0) goto L_0x018f
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.BsUTWEAMAI r3 = com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.BsUTWEAMAI.HISPj7KHQ7
            r9.getClass()
            r9.OooO0o0(r11, r3)
            goto L_0x0238
        L_0x018f:
            oOOO0O0O.oO0oOoO0.o0ooOOo r9 = r3.o0000OOo
            if (r9 != 0) goto L_0x0238
            com.moloco.sdk.internal.MolocoLogger r9 = com.moloco.sdk.internal.MolocoLogger.INSTANCE
            r19 = 0
            r20 = 0
            java.lang.String r17 = "LinearGoNextActionImpl"
            java.lang.String r18 = "Starting timer"
            r21 = 12
            r22 = 0
            r16 = r9
            com.moloco.sdk.internal.MolocoLogger.info$default(r16, r17, r18, r19, r20, r21, r22)
            boolean r11 = r12 instanceof com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.model.OooOOO0
            if (r11 == 0) goto L_0x0219
            r19 = 0
            r20 = 0
            java.lang.String r17 = "LinearGoNextActionImpl"
            java.lang.String r18 = "Offset Percents detected"
            r21 = 12
            r22 = 0
            r16 = r9
            com.moloco.sdk.internal.MolocoLogger.info$default(r16, r17, r18, r19, r20, r21, r22)
            oOOO0O0O.oO0oOOoO.SJowARcXwM r9 = new oOOO0O0O.oO0oOOoO.SJowARcXwM
            int r7 = (int) r7
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.model.OooOOO0 r12 = (com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.model.OooOOO0) r12
            int r8 = r12.HISPj7KHQ7
            r9.<init>(r7, r8, r10)
            int r7 = r9.DxDJysLV5r()
            int r8 = r9.HISPj7KHQ7()
            int r7 = r7 - r8
            if (r7 >= 0) goto L_0x01d1
            r7 = r4
        L_0x01d1:
            int r7 = r7 * r6
            double r7 = (double) r7
            r11 = 4636737291354636288(0x4059000000000000, double:100.0)
            double r7 = r7 / r11
            r9 = 1000(0x3e8, float:1.401E-42)
            double r11 = (double) r9
            double r7 = r7 / r11
            r11 = 0
            int r9 = (r7 > r11 ? 1 : (r7 == r11 ? 0 : -1))
            if (r9 >= 0) goto L_0x01e1
            r7 = r11
        L_0x01e1:
            boolean r9 = java.lang.Double.isNaN(r7)
            if (r9 == 0) goto L_0x01e9
        L_0x01e7:
            r9 = r4
            goto L_0x020e
        L_0x01e9:
            double r11 = oOOO0O0O.HISPj7KHQ7.Wja3o2vx62.OoooOoO(r4)
            int r9 = (r7 > r11 ? 1 : (r7 == r11 ? 0 : -1))
            if (r9 > 0) goto L_0x01f2
            goto L_0x01e7
        L_0x01f2:
            r9 = -1
            double r11 = oOOO0O0O.HISPj7KHQ7.Wja3o2vx62.OoooOoO(r9)
            int r11 = (r7 > r11 ? 1 : (r7 == r11 ? 0 : -1))
            if (r11 < 0) goto L_0x01fc
            goto L_0x020e
        L_0x01fc:
            r11 = 4746794007244308480(0x41dfffffffc00000, double:2.147483647E9)
            int r9 = (r7 > r11 ? 1 : (r7 == r11 ? 0 : -1))
            if (r9 > 0) goto L_0x0207
            int r9 = (int) r7
            goto L_0x020e
        L_0x0207:
            r9 = 2147483647(0x7fffffff, float:NaN)
            double r11 = (double) r9
            double r7 = r7 - r11
            int r7 = (int) r7
            int r9 = r9 + r7
        L_0x020e:
            long r7 = (long) r9
            r11 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r7 = r7 & r11
            r3.HISPj7KHQ7(r7)
            goto L_0x0238
        L_0x0219:
            boolean r7 = r12 instanceof com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.model.OooOOO
            if (r7 == 0) goto L_0x0238
            r19 = 0
            r20 = 0
            java.lang.String r17 = "LinearGoNextActionImpl"
            java.lang.String r18 = "Offset Millis detected"
            r21 = 12
            r22 = 0
            r16 = r9
            com.moloco.sdk.internal.MolocoLogger.info$default(r16, r17, r18, r19, r20, r21, r22)
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.model.OooOOO r12 = (com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.model.OooOOO) r12
            r7 = 1000(0x3e8, double:4.94E-321)
            long r11 = r12.HISPj7KHQ7
            long r11 = r11 / r7
            r3.HISPj7KHQ7(r11)
        L_0x0238:
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.OyIbF7L6XB r3 = r2.o0000OO0
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.SJowARcXwM r3 = r3.cWbN6pumKk
            if (r3 != 0) goto L_0x023f
            goto L_0x028e
        L_0x023f:
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.model.OooOOOO r7 = r3.SJowARcXwM
            boolean r8 = r7 instanceof com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.model.OooOOO0
            if (r8 == 0) goto L_0x024d
            int r8 = r6 / 100
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.model.OooOOO0 r7 = (com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.model.OooOOO0) r7
            int r7 = r7.HISPj7KHQ7
            int r8 = r8 * r7
            goto L_0x0258
        L_0x024d:
            boolean r8 = r7 instanceof com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.model.OooOOO
            if (r8 == 0) goto L_0x0257
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.model.OooOOO r7 = (com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.model.OooOOO) r7
            long r7 = r7.HISPj7KHQ7
            int r8 = (int) r7
            goto L_0x0258
        L_0x0257:
            r8 = r4
        L_0x0258:
            oOOO0O0O.oO0oOOoO.SJowARcXwM r7 = new oOOO0O0O.oO0oOOoO.SJowARcXwM
            r7.<init>(r4, r6, r10)
            int r6 = oOOO0O0O.o0ooO00o.C6676OooO0o.OoooO0(r8, r7)
            java.lang.Long r3 = r3.cWbN6pumKk
            if (r3 != 0) goto L_0x0268
            if (r5 < r6) goto L_0x0278
            goto L_0x0277
        L_0x0268:
            long r6 = (long) r6
            long r8 = r3.longValue()
            long r8 = r8 + r6
            long r11 = (long) r5
            int r3 = (r6 > r11 ? 1 : (r6 == r11 ? 0 : -1))
            if (r3 > 0) goto L_0x0278
            int r3 = (r11 > r8 ? 1 : (r11 == r8 ? 0 : -1))
            if (r3 > 0) goto L_0x0278
        L_0x0277:
            r4 = r10
        L_0x0278:
            java.lang.Boolean r3 = java.lang.Boolean.valueOf(r4)
            kotlinx.coroutines.flow.OooOo0o r2 = r2.o000O000
            r2.getClass()
            r4 = 0
            r2.OooO0o0(r4, r3)
            goto L_0x028e
        L_0x0286:
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.OooO0Oo r2 = com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.C6953OooO0Oo.HISPj7KHQ7
            boolean r2 = r1.equals(r2)
            if (r2 == 0) goto L_0x0294
        L_0x028e:
            oOOO0O0O.o00oO0o.Oooo0oO r2 = r0.f6711b
            r2.setValue(r1)
            return
        L_0x0294:
            kotlin.NoWhenBranchMatchedException r1 = new kotlin.NoWhenBranchMatchedException
            r1.<init>()
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.compose.h$d.a(com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.OooO0oO):void");
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        a((C6955OooO0oO) obj);
        return Unit.INSTANCE;
    }
}
