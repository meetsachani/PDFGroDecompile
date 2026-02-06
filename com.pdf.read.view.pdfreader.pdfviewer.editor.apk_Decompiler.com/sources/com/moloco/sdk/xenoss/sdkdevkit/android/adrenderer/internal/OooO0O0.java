package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal;

import android.content.Context;
import com.moloco.sdk.acm.db.HISPj7KHQ7;
import com.moloco.sdk.internal.ortb.model.R7N8DF4OVS;
import com.moloco.sdk.internal.publisher.C6887OooO0oo;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.C6914OooO0oO;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.OooO0OO;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.eyd3OXAZgV;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.i;
import com.moloco.sdk.xenoss.sdkdevkit.android.core.services.OyIbF7L6XB;
import java.util.concurrent.CancellationException;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.flow.C7031OooOo0o;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOoO0.C8374OooOooO;
import oOOO0O0O.oO0oOoo0.C8501OooooOo;
import oOOO0O0O.oO0oOoo0.C8503Oooooo0;
import oOOO0O0O.oO0oo00O.C8562OooO0oo;
import oOOO0O0O.oO0oo00O.C8577R7N8DF4OVS;
import oOOO0O0O.oOo00OoO.C9869SJowARcXwM;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;

public final class OooO0O0 implements OooO0OO {
    public final C7031OooOo0o o000;
    public final OyIbF7L6XB o0000OO;
    public final Context o0000OO0;
    public final R7N8DF4OVS o0000OOO;
    public final OooOOOO o0000OOo;
    public i o0000Oo;
    public final C6914OooO0oO o0000Oo0;
    public final C8577R7N8DF4OVS o0000OoO = C6887OooO0oo.HISPj7KHQ7(C8562OooO0oo.HISPj7KHQ7);
    public final HISPj7KHQ7 o0000o = new HISPj7KHQ7(9);
    public OooOO0 o0000o0;
    public OooOo00 o0000o0O;
    public DxDJysLV5r o0000o0o;
    public final C7031OooOo0o o0000oO0;
    public final C7031OooOo0o o0000oOO;
    public final C7031OooOo0o o0000oOo;
    public final C7031OooOo0o o0000oo0;
    public final C7031OooOo0o o0000ooO;

    public OooO0O0(Context context, OyIbF7L6XB oyIbF7L6XB, i iVar, R7N8DF4OVS r7n8df4ovs, C6920OooOOOo oooOOOo, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.HISPj7KHQ7 hISPj7KHQ7) {
        C8255OooO0o0.OooOOO0(oyIbF7L6XB, "customUserEventBuilderService");
        C8255OooO0o0.OooOOO0(r7n8df4ovs, "bid");
        this.o0000OO0 = context;
        this.o0000OO = oyIbF7L6XB;
        this.o0000OOO = r7n8df4ovs;
        this.o0000OOo = oooOOOo;
        this.o0000Oo0 = hISPj7KHQ7;
        this.o0000Oo = iVar;
        int i = C8374OooOooO.HISPj7KHQ7;
        Boolean bool = Boolean.FALSE;
        C7031OooOo0o HISPj7KHQ7 = C8503Oooooo0.HISPj7KHQ7(bool);
        this.o0000oO0 = HISPj7KHQ7;
        this.o0000oOO = HISPj7KHQ7;
        C7031OooOo0o HISPj7KHQ72 = C8503Oooooo0.HISPj7KHQ7(bool);
        this.o0000oOo = HISPj7KHQ72;
        this.o0000oo0 = HISPj7KHQ72;
        C7031OooOo0o HISPj7KHQ73 = C8503Oooooo0.HISPj7KHQ7(bool);
        this.o0000ooO = HISPj7KHQ73;
        this.o000 = HISPj7KHQ73;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:26:0x00af, code lost:
        r8 = r8.DxDJysLV5r;
     */
    /* JADX WARNING: Removed duplicated region for block: B:12:0x003b  */
    /* JADX WARNING: Removed duplicated region for block: B:19:0x0067  */
    /* JADX WARNING: Removed duplicated region for block: B:33:0x011f  */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0029  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final java.lang.Object Wja3o2vx62(com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.OooO0O0 r16, oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV r17) {
        /*
            r0 = r16
            r1 = r17
            r2 = 1
            r16.getClass()
            boolean r3 = r1 instanceof com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.c$c
            if (r3 == 0) goto L_0x001b
            r3 = r1
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.c$c r3 = (com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.c$c) r3
            int r4 = r3.d
            r5 = -2147483648(0xffffffff80000000, float:-0.0)
            r6 = r4 & r5
            if (r6 == 0) goto L_0x001b
            int r4 = r4 - r5
            r3.d = r4
            goto L_0x0020
        L_0x001b:
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.c$c r3 = new com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.c$c
            r3.<init>(r0, r1)
        L_0x0020:
            java.lang.Object r1 = r3.f6444b
            kotlin.coroutines.intrinsics.CoroutineSingletons r4 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r5 = r3.d
            r6 = 0
            if (r5 == 0) goto L_0x003b
            if (r5 != r2) goto L_0x0033
            java.lang.Object r0 = r3.a
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.OooO0O0 r0 = (com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.OooO0O0) r0
            kotlin.Wja3o2vx62.Wja3o2vx62(r1)
            goto L_0x0057
        L_0x0033:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r1)
            throw r0
        L_0x003b:
            kotlin.Wja3o2vx62.Wja3o2vx62(r1)
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.i r1 = r0.o0000Oo
            if (r1 != 0) goto L_0x0059
            kotlinx.coroutines.eyd3OXAZgV r1 = oOOO0O0O.oO0oOoO0.C8374OooOooO.HISPj7KHQ7()
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.c$g r5 = new com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.c$g
            r5.<init>(r0, r6)
            r3.a = r0
            r3.d = r2
            java.lang.Object r1 = kotlinx.coroutines.HISPj7KHQ7.OooO0Oo(r1, r5, r3)
            if (r1 != r4) goto L_0x0057
            goto L_0x01a6
        L_0x0057:
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.i r1 = (com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.i) r1
        L_0x0059:
            int[] r3 = com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.OyIbF7L6XB.HISPj7KHQ7
            int r1 = r1.ordinal()
            r1 = r3[r1]
            java.lang.String r3 = "watermark"
            java.lang.String r4 = "context"
            if (r1 == r2) goto L_0x011f
            r5 = 2
            java.lang.String r7 = "externalLinkHandler"
            if (r1 == r5) goto L_0x00a5
            r5 = 3
            if (r1 == r5) goto L_0x0071
            goto L_0x0154
        L_0x0071:
            com.moloco.sdk.acm.db.HISPj7KHQ7 r1 = r0.o0000o
            com.moloco.sdk.internal.ortb.model.R7N8DF4OVS r5 = r0.o0000OOO
            java.lang.String r11 = r5.HISPj7KHQ7
            r1.getClass()
            android.content.Context r9 = r0.o0000OO0
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r9, r4)
            java.lang.String r1 = "customUserEventBuilderService"
            com.moloco.sdk.xenoss.sdkdevkit.android.core.services.OyIbF7L6XB r10 = r0.o0000OO
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r10, r1)
            java.lang.String r1 = "adm"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r11, r1)
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.OooOOOO r1 = r0.o0000OOo
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r1, r7)
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.OooO0oO r4 = r0.o0000Oo0
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r4, r3)
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.DxDJysLV5r r3 = new com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.DxDJysLV5r
            r12 = r1
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.OooOOOo r12 = (com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.C6920OooOOOo) r12
            r13 = r4
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.HISPj7KHQ7 r13 = (com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.HISPj7KHQ7) r13
            r8 = r3
            r8.<init>(r9, r10, r11, r12, r13)
            r0.o0000o0o = r3
            goto L_0x0154
        L_0x00a5:
            com.moloco.sdk.acm.db.HISPj7KHQ7 r1 = r0.o0000o
            com.moloco.sdk.internal.ortb.model.R7N8DF4OVS r5 = r0.o0000OOO
            com.moloco.sdk.internal.ortb.model.SJowARcXwM r8 = r5.DxDJysLV5r
            com.moloco.sdk.internal.ortb.model.OooOOoo r8 = r8.HISPj7KHQ7
            if (r8 == 0) goto L_0x00b9
            com.moloco.sdk.internal.ortb.model.OooOOo0 r8 = r8.DxDJysLV5r
            if (r8 == 0) goto L_0x00b9
            boolean r8 = r8.HISPj7KHQ7
            if (r8 == 0) goto L_0x00b9
            r8 = r2
            goto L_0x00ba
        L_0x00b9:
            r8 = 0
        L_0x00ba:
            r1.getClass()
            android.content.Context r1 = r0.o0000OO0
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r1, r4)
            java.lang.String r4 = "scope"
            oOOO0O0O.oO0oo00O.R7N8DF4OVS r15 = r0.o0000OoO
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r15, r4)
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.OooOOOO r4 = r0.o0000OOo
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r4, r7)
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.OooO0oO r7 = r0.o0000Oo0
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r7, r3)
            java.lang.String r3 = "isAdDisplaying"
            kotlinx.coroutines.flow.OooOo0o r13 = r0.o0000oOo
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r13, r3)
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.mraid.R7N8DF4OVS r3 = new com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.mraid.R7N8DF4OVS
            r3.<init>(r1, r15, r8)
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.mraid.r r8 = com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.mraid.r.Interstitial
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.OooOOo0 r14 = new com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.OooOOo0
            java.lang.String r12 = r5.HISPj7KHQ7
            r11 = r4
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.OooOOOo r11 = (com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.C6920OooOOOo) r11
            r9 = r14
            r10 = r1
            r4 = r12
            r12 = r3
            r2 = r14
            r14 = r4
            r4 = r15
            r15 = r8
            r9.<init>(r10, r11, r12, r13, r14, r15)
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.mraid.OooO00o r14 = new com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.mraid.OooO00o
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.q$c r8 = new com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.q$c
            r8.<init>(r2)
            kotlinx.coroutines.flow.OooOOoo r9 = r3.o0000OOo
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.mraid.OooOOOO r3 = r3.o0000Oo
            r14.<init>(r8, r4, r3, r9)
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.OooOOo r12 = new com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.OooOOo
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.OooOOO0 r3 = com.moloco.sdk.service_locator.HISPj7KHQ7.HISPj7KHQ7()
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.q$a r8 = new com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.q$a
            r8.<init>(r2)
            r12.<init>(r4, r5, r3, r8)
            com.moloco.sdk.acm.db.HISPj7KHQ7 r3 = com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.mraid.MraidActivity.o0000OoO
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.OooOo00 r3 = new com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.OooOo00
            r11 = r7
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.HISPj7KHQ7 r11 = (com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.HISPj7KHQ7) r11
            r9 = r3
            r10 = r1
            r13 = r2
            r9.<init>(r10, r11, r12, r13, r14)
            r0.o0000o0O = r3
            goto L_0x0154
        L_0x011f:
            com.moloco.sdk.acm.db.HISPj7KHQ7 r1 = r0.o0000o
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.OyIbF7L6XB r2 = com.moloco.sdk.service_locator.cWbN6pumKk.HISPj7KHQ7()
            boolean r2 = r2.Wja3o2vx62
            r1.getClass()
            android.content.Context r8 = r0.o0000OO0
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r8, r4)
            java.lang.String r1 = "bid"
            com.moloco.sdk.internal.ortb.model.R7N8DF4OVS r9 = r0.o0000OOO
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r9, r1)
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.OooO0oO r1 = r0.o0000Oo0
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r1, r3)
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.OyIbF7L6XB r2 = com.moloco.sdk.service_locator.cWbN6pumKk.HISPj7KHQ7()
            boolean r12 = r2.Wja3o2vx62
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.OooO0OO r10 = com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.C6938OooO0o0.eyd3OXAZgV(r8)
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.OooOOO0 r11 = com.moloco.sdk.service_locator.HISPj7KHQ7.HISPj7KHQ7()
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.OooOO0 r2 = new com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.OooOO0
            r13 = r1
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.HISPj7KHQ7 r13 = (com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.HISPj7KHQ7) r13
            r7 = r2
            r7.<init>(r8, r9, r10, r11, r12, r13)
            r0.o0000o0 = r2
        L_0x0154:
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.OooO0OO r1 = r0.eyd3OXAZgV()
            oOOO0O0O.oO0oo00O.R7N8DF4OVS r2 = r0.o0000OoO
            if (r1 == 0) goto L_0x0170
            oOOO0O0O.oO0oOoo0.OooooOo r1 = r1.isLoaded()
            if (r1 == 0) goto L_0x0170
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.c$d r3 = new com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.c$d
            r3.<init>(r0, r6)
            oOOO0O0O.oO0oOoo0.OooOOo0 r4 = new oOOO0O0O.oO0oOoo0.OooOOo0
            r5 = 1
            r4.<init>(r1, r3, r5)
            kotlinx.coroutines.flow.BsUTWEAMAI.OooO0o(r4, r2)
        L_0x0170:
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.OooO0OO r1 = r0.eyd3OXAZgV()
            if (r1 == 0) goto L_0x018a
            oOOO0O0O.oO0oOoo0.OooooOo r1 = r1.m()
            if (r1 == 0) goto L_0x018a
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.c$e r3 = new com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.c$e
            r3.<init>(r0, r6)
            oOOO0O0O.oO0oOoo0.OooOOo0 r4 = new oOOO0O0O.oO0oOoo0.OooOOo0
            r5 = 1
            r4.<init>(r1, r3, r5)
            kotlinx.coroutines.flow.BsUTWEAMAI.OooO0o(r4, r2)
        L_0x018a:
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.OooO0OO r1 = r0.eyd3OXAZgV()
            if (r1 == 0) goto L_0x01a4
            oOOO0O0O.oO0oOoo0.OooooOo r1 = r1.k()
            if (r1 == 0) goto L_0x01a4
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.c$f r3 = new com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.c$f
            r3.<init>(r0, r6)
            oOOO0O0O.oO0oOoo0.OooOOo0 r0 = new oOOO0O0O.oO0oOoo0.OooOOo0
            r4 = 1
            r0.<init>(r1, r3, r4)
            kotlinx.coroutines.flow.BsUTWEAMAI.OooO0o(r0, r2)
        L_0x01a4:
            kotlin.Unit r4 = kotlin.Unit.INSTANCE
        L_0x01a6:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.OooO0O0.Wja3o2vx62(com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.OooO0O0, oOOO0O0O.oOo00OoO.eyd3OXAZgV):java.lang.Object");
    }

    public final void HISPj7KHQ7(long j, eyd3OXAZgV eyd3oxazgv) {
        kotlinx.coroutines.HISPj7KHQ7.SJowARcXwM(this.o0000OoO, (C9869SJowARcXwM) null, (CoroutineStart) null, new c$b(this, j, eyd3oxazgv, (C9872eyd3OXAZgV<? super c$b>) null), 3);
    }

    public final void destroy() {
        C6887OooO0oo.OooO0oo(this.o0000OoO, (CancellationException) null);
        OooO0OO eyd3OXAZgV = eyd3OXAZgV();
        if (eyd3OXAZgV != null) {
            eyd3OXAZgV.destroy();
        }
    }

    public final OooO0OO eyd3OXAZgV() {
        OooOO0 oooOO0 = this.o0000o0;
        if (oooOO0 != null) {
            return oooOO0;
        }
        OooOo00 oooOo00 = this.o0000o0O;
        return oooOo00 == null ? this.o0000o0o : oooOo00;
    }

    public final i getCreativeType() {
        return this.o0000Oo;
    }

    public final C8501OooooOo isLoaded() {
        return this.o0000oOO;
    }

    public final C8501OooooOo k() {
        return this.o000;
    }

    public final C8501OooooOo m() {
        return this.o0000oo0;
    }
}
