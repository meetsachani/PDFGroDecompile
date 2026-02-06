package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal;

import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.DxDJysLV5r;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.eyd3OXAZgV;
import com.moloco.sdk.xenoss.sdkdevkit.android.core.services.OyIbF7L6XB;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.HISPj7KHQ7;
import kotlinx.coroutines.flow.BsUTWEAMAI;
import kotlinx.coroutines.flow.C7031OooOo0o;
import oOOO0O0O.oO0oOoo0.C8492OoooOOO;
import oOOO0O0O.oO0oOoo0.C8501OooooOo;
import oOOO0O0O.oO0oOoo0.C8503Oooooo0;
import oOOO0O0O.oOo00OoO.C9869SJowARcXwM;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;

public final class cWbN6pumKk implements DxDJysLV5r {
    public final C8492OoooOOO o0000OO;
    public final C7031OooOo0o o0000OO0;
    public final /* synthetic */ SJowARcXwM o0000OOO;
    public final /* synthetic */ OyIbF7L6XB o0000OOo;

    public cWbN6pumKk(SJowARcXwM sJowARcXwM, OyIbF7L6XB oyIbF7L6XB) {
        this.o0000OOO = sJowARcXwM;
        this.o0000OOo = oyIbF7L6XB;
        C7031OooOo0o HISPj7KHQ7 = C8503Oooooo0.HISPj7KHQ7(Boolean.FALSE);
        this.o0000OO0 = HISPj7KHQ7;
        this.o0000OO = BsUTWEAMAI.eyd3OXAZgV(HISPj7KHQ7);
    }

    /* JADX WARNING: Removed duplicated region for block: B:12:0x003b  */
    /* JADX WARNING: Removed duplicated region for block: B:19:0x0075  */
    /* JADX WARNING: Removed duplicated region for block: B:31:0x00d4  */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0029  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final java.lang.Object Wja3o2vx62(com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.cWbN6pumKk r17, oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV r18) {
        /*
            r0 = r17
            r1 = r18
            r2 = 1
            r17.getClass()
            boolean r3 = r1 instanceof com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.b$a$c
            if (r3 == 0) goto L_0x001b
            r3 = r1
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.b$a$c r3 = (com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.b$a$c) r3
            int r4 = r3.d
            r5 = -2147483648(0xffffffff80000000, float:-0.0)
            r6 = r4 & r5
            if (r6 == 0) goto L_0x001b
            int r4 = r4 - r5
            r3.d = r4
            goto L_0x0020
        L_0x001b:
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.b$a$c r3 = new com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.b$a$c
            r3.<init>(r0, r1)
        L_0x0020:
            java.lang.Object r1 = r3.f6438b
            kotlin.coroutines.intrinsics.CoroutineSingletons r4 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r5 = r3.d
            r6 = 0
            if (r5 == 0) goto L_0x003b
            if (r5 != r2) goto L_0x0033
            java.lang.Object r0 = r3.a
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.cWbN6pumKk r0 = (com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.cWbN6pumKk) r0
            kotlin.Wja3o2vx62.Wja3o2vx62(r1)
            goto L_0x0067
        L_0x0033:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r1)
            throw r0
        L_0x003b:
            kotlin.Wja3o2vx62.Wja3o2vx62(r1)
            com.moloco.sdk.internal.MolocoLogger r7 = com.moloco.sdk.internal.MolocoLogger.INSTANCE
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.SJowARcXwM r1 = r0.o0000OOO
            java.lang.String r8 = r1.o0000ooO
            r11 = 4
            r12 = 0
            java.lang.String r9 = "Preparing banner"
            r10 = 0
            com.moloco.sdk.internal.MolocoLogger.debug$default(r7, r8, r9, r10, r11, r12)
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.i r5 = r1.getCreativeType()
            if (r5 != 0) goto L_0x006a
            kotlinx.coroutines.eyd3OXAZgV r5 = oOOO0O0O.oO0oOoO0.C8374OooOooO.HISPj7KHQ7()
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.b$a$f r7 = new com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.b$a$f
            r7.<init>(r1, r6)
            r3.a = r0
            r3.d = r2
            java.lang.Object r1 = kotlinx.coroutines.HISPj7KHQ7.OooO0Oo(r5, r7, r3)
            if (r1 != r4) goto L_0x0067
            goto L_0x015c
        L_0x0067:
            r5 = r1
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.i r5 = (com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.i) r5
        L_0x006a:
            int[] r1 = com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.BsUTWEAMAI.HISPj7KHQ7
            int r3 = r5.ordinal()
            r1 = r1[r3]
            r3 = 3
            if (r1 == r2) goto L_0x00d4
            r4 = 2
            if (r1 == r4) goto L_0x00bb
            if (r1 == r3) goto L_0x007c
            goto L_0x0119
        L_0x007c:
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.staticrenderer.Wja3o2vx62 r1 = new com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.staticrenderer.Wja3o2vx62
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.SJowARcXwM r3 = r0.o0000OOO
            android.content.Context r8 = r3.o0000OoO
            com.moloco.sdk.internal.ortb.model.R7N8DF4OVS r4 = r3.o0000o0
            com.moloco.sdk.internal.ortb.model.SJowARcXwM r4 = r4.DxDJysLV5r
            com.moloco.sdk.internal.ortb.model.OooOOO0 r4 = r4.BsUTWEAMAI
            if (r4 == 0) goto L_0x008d
            com.moloco.sdk.internal.ortb.model.DxDJysLV5r r4 = r4.HISPj7KHQ7
            goto L_0x008e
        L_0x008d:
            r4 = r6
        L_0x008e:
            if (r4 == 0) goto L_0x0092
            r11 = r2
            goto L_0x0094
        L_0x0092:
            r4 = 0
            r11 = r4
        L_0x0094:
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui.cWbN6pumKk r10 = r3.o0000oo0
            r12 = 34
            com.moloco.sdk.internal.services.OooOO0o r9 = r3.o0000oOo
            r7 = r1
            r7.<init>(r8, r9, r10, r11, r12)
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.OooOo0o r3 = new com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.OooOo0o
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.SJowARcXwM r4 = r0.o0000OOO
            android.content.Context r8 = r4.o0000OoO
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.OooOo0O r11 = new com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.OooOo0O
            com.moloco.sdk.internal.ortb.model.R7N8DF4OVS r5 = r4.o0000o0
            java.lang.String r5 = r5.HISPj7KHQ7
            oOOO0O0O.oO0oOoO0.OooOo0 r7 = r4.o0000oOO
            r11.<init>(r5, r7, r1)
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.OooO0oO r9 = r4.o0000o
            oOOO0O0O.oO0oOoO0.OooOo0 r12 = r4.o0000oOO
            r7 = r3
            r10 = r1
            r7.<init>(r8, r9, r10, r11, r12)
            r4.o000Ooo = r3
            goto L_0x0119
        L_0x00bb:
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.SJowARcXwM r1 = r0.o0000OOO
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.OooOOoo r3 = new com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.OooOOoo
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.SJowARcXwM r4 = r0.o0000OOO
            android.content.Context r8 = r4.o0000OoO
            com.moloco.sdk.internal.ortb.model.R7N8DF4OVS r5 = r4.o0000o0
            java.lang.String r9 = r5.HISPj7KHQ7
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.OooO0oO r11 = r4.o0000o
            oOOO0O0O.oO0oOoO0.OooOo0 r12 = r4.o0000oOO
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.OooOOOO r10 = r4.o0000o0o
            r7 = r3
            r7.<init>(r8, r9, r10, r11, r12)
            r1.o000O0o = r3
            goto L_0x0119
        L_0x00d4:
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.SJowARcXwM r1 = r0.o0000OOO
            com.moloco.sdk.internal.DxDJysLV5r r4 = r1.o0000oO0
            com.moloco.sdk.internal.cWbN6pumKk r4 = (com.moloco.sdk.internal.cWbN6pumKk) r4
            r4.getClass()
            com.moloco.sdk.internal.b0$b r5 = new com.moloco.sdk.internal.b0$b
            r5.<init>(r1, r4)
            oOOO0O0O.oO0oo00O.R7N8DF4OVS r1 = com.moloco.sdk.internal.scheduling.Wja3o2vx62.HISPj7KHQ7
            com.moloco.sdk.internal.scheduling.d$a r1 = new com.moloco.sdk.internal.scheduling.d$a
            r1.<init>(r5, r6)
            oOOO0O0O.oO0oo00O.R7N8DF4OVS r4 = com.moloco.sdk.internal.scheduling.Wja3o2vx62.HISPj7KHQ7
            kotlinx.coroutines.HISPj7KHQ7.SJowARcXwM(r4, r6, r6, r1, r3)
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.OooO r1 = new com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.OooO
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.SJowARcXwM r3 = r0.o0000OOO
            android.content.Context r8 = r3.o0000OoO
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.OyIbF7L6XB r4 = r3.o0000o0O
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.OooO0o r10 = r4.HISPj7KHQ7
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.OooO0o r4 = new com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.OooO0o
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.OooO0OO r14 = com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.C6938OooO0o0.eyd3OXAZgV(r8)
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.OooOOO0 r15 = com.moloco.sdk.service_locator.HISPj7KHQ7.HISPj7KHQ7()
            com.moloco.sdk.internal.ortb.model.R7N8DF4OVS r12 = r3.o0000o0
            oOOO0O0O.oO0oOoO0.OooOo0 r5 = r3.o0000oOO
            r16 = 0
            r11 = r4
            r13 = r5
            r11.<init>(r12, r13, r14, r15, r16)
            com.moloco.sdk.xenoss.sdkdevkit.android.core.services.OyIbF7L6XB r9 = r0.o0000OOo
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.OooOOOO r11 = r3.o0000o0o
            r7 = r1
            r12 = r5
            r13 = r4
            r7.<init>(r8, r9, r10, r11, r12, r13)
            r3.o000OoO = r1
        L_0x0119:
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.SJowARcXwM r1 = r0.o0000OOO
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.BsUTWEAMAI r1 = r1.getBannerImpl()
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.SJowARcXwM r3 = r0.o0000OOO
            if (r1 == 0) goto L_0x0138
            oOOO0O0O.oO0oOoo0.OooooOo r1 = r1.isLoaded()
            if (r1 == 0) goto L_0x0138
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.b$a$d r4 = new com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.b$a$d
            r4.<init>(r0, r6)
            oOOO0O0O.oO0oOoo0.OooOOo0 r0 = new oOOO0O0O.oO0oOoo0.OooOOo0
            r0.<init>(r1, r4, r2)
            oOOO0O0O.oO0oOoO0.OooOo0 r1 = r3.o0000oOO
            kotlinx.coroutines.flow.BsUTWEAMAI.OooO0o(r0, r1)
        L_0x0138:
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.BsUTWEAMAI r0 = r3.getBannerImpl()
            if (r0 == 0) goto L_0x0153
            oOOO0O0O.oO0oOoo0.OooooOo r0 = r0.m()
            if (r0 == 0) goto L_0x0153
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.b$a$e r1 = new com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.b$a$e
            r1.<init>(r3, r6)
            oOOO0O0O.oO0oOoo0.OooOOo0 r4 = new oOOO0O0O.oO0oOoo0.OooOOo0
            r4.<init>(r0, r1, r2)
            oOOO0O0O.oO0oOoO0.OooOo0 r0 = r3.o0000oOO
            kotlinx.coroutines.flow.BsUTWEAMAI.OooO0o(r4, r0)
        L_0x0153:
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.SJowARcXwM r0 = r3.getAdShowListener()
            r3.setAdShowListener((com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.SJowARcXwM) r0)
            kotlin.Unit r4 = kotlin.Unit.INSTANCE
        L_0x015c:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.cWbN6pumKk.Wja3o2vx62(com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.cWbN6pumKk, oOOO0O0O.oOo00OoO.eyd3OXAZgV):java.lang.Object");
    }

    public final void HISPj7KHQ7(long j, eyd3OXAZgV eyd3oxazgv) {
        SJowARcXwM sJowARcXwM = this.o0000OOO;
        HISPj7KHQ7.SJowARcXwM(sJowARcXwM.o0000oOO, (C9869SJowARcXwM) null, (CoroutineStart) null, new b$a$b(this, sJowARcXwM, j, eyd3oxazgv, (C9872eyd3OXAZgV<? super b$a$b>) null), 3);
    }

    public final C8501OooooOo isLoaded() {
        return this.o0000OO;
    }
}
