package com.moloco.sdk.internal.publisher;

import com.moloco.sdk.internal.ortb.model.C6877OooOo0o;
import com.moloco.sdk.publisher.AdShowListener;
import kotlin.Unit;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.oO0oO0Oo.C8241eyd3OXAZgV;
import oOOO0O0O.oO0oOoO0.C8365OooOo0;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@C8241eyd3OXAZgV(c = "com.moloco.sdk.internal.publisher.FullscreenAdImpl$show$2", f = "FullscreenAdImpl.kt", l = {}, m = "invokeSuspend")
public final class u$g extends SuspendLambda implements Function2<C8365OooOo0, C9872eyd3OXAZgV<? super Unit>, Object> {
    public int a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ AdShowListener f6353b;
    public final /* synthetic */ C6892OooOOoo c;

    public static final class a extends Lambda implements Function0<C6877OooOo0o> {
        public final /* synthetic */ C6892OooOOoo a;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public a(C6892OooOOoo oooOOoo) {
            super(0);
            this.a = oooOOoo;
        }

        @Nullable
        /* renamed from: a */
        public final C6877OooOo0o invoke() {
            return (C6877OooOo0o) this.a.o0000o0.Wja3o2vx62;
        }
    }

    public static final class b extends Lambda implements Function0<C6885OooO0o0> {
        public final /* synthetic */ C6892OooOOoo a;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public b(C6892OooOOoo oooOOoo) {
            super(0);
            this.a = oooOOoo;
        }

        @Nullable
        /* renamed from: a */
        public final C6885OooO0o0 invoke() {
            return (C6885OooO0o0) this.a.o0000o0.eyd3OXAZgV;
        }
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public u$g(AdShowListener adShowListener, C6892OooOOoo oooOOoo, C9872eyd3OXAZgV<? super u$g> eyd3oxazgv) {
        super(2, eyd3oxazgv);
        this.f6353b = adShowListener;
        this.c = oooOOoo;
    }

    @Nullable
    /* renamed from: a */
    public final Object invoke(@NotNull C8365OooOo0 oooOo0, @Nullable C9872eyd3OXAZgV<? super Unit> eyd3oxazgv) {
        return ((u$g) create(oooOo0, eyd3oxazgv)).invokeSuspend(Unit.INSTANCE);
    }

    @NotNull
    public final C9872eyd3OXAZgV<Unit> create(@Nullable Object obj, @NotNull C9872eyd3OXAZgV<?> eyd3oxazgv) {
        return new u$g(this.f6353b, this.c, eyd3oxazgv);
    }

    /* JADX WARNING: Removed duplicated region for block: B:18:0x005e  */
    /* JADX WARNING: Removed duplicated region for block: B:56:0x01ff  */
    @org.jetbrains.annotations.Nullable
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r11) {
        /*
            r10 = this;
            kotlin.coroutines.intrinsics.CoroutineSingletons r0 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r0 = r10.a
            if (r0 != 0) goto L_0x0211
            kotlin.Wja3o2vx62.Wja3o2vx62(r11)
            com.moloco.sdk.publisher.AdShowListener r2 = r10.f6353b
            r11 = 0
            if (r2 == 0) goto L_0x002f
            com.moloco.sdk.internal.publisher.OooOOoo r0 = r10.c
            com.moloco.sdk.internal.publisher.OooOOOo r8 = r0.o0000o0
            com.moloco.sdk.acm.eventprocessing.Wja3o2vx62 r9 = new com.moloco.sdk.acm.eventprocessing.Wja3o2vx62
            com.moloco.sdk.internal.publisher.u$g$a r5 = new com.moloco.sdk.internal.publisher.u$g$a
            r5.<init>(r0)
            com.moloco.sdk.internal.publisher.u$g$b r6 = new com.moloco.sdk.internal.publisher.u$g$b
            com.moloco.sdk.internal.publisher.OooOOoo r1 = r10.c
            r6.<init>(r1)
            com.moloco.sdk.internal.publisher.OooOOoo r1 = r10.c
            com.moloco.sdk.publisher.AdFormatType r7 = r1.o0000o0O
            com.moloco.sdk.internal.services.OooO0Oo r3 = r0.o0000OO
            com.moloco.sdk.xenoss.sdkdevkit.android.core.services.OyIbF7L6XB r4 = r0.o0000OOO
            r1 = r9
            r1.<init>((com.moloco.sdk.publisher.AdShowListener) r2, (com.moloco.sdk.internal.services.C6898OooO0Oo) r3, (com.moloco.sdk.xenoss.sdkdevkit.android.core.services.OyIbF7L6XB) r4, (com.moloco.sdk.internal.publisher.u$g.a) r5, (com.moloco.sdk.internal.publisher.u$g.b) r6, (com.moloco.sdk.publisher.AdFormatType) r7)
            r8.BsUTWEAMAI = r9
            goto L_0x0035
        L_0x002f:
            com.moloco.sdk.internal.publisher.OooOOoo r0 = r10.c
            com.moloco.sdk.internal.publisher.OooOOOo r0 = r0.o0000o0
            r0.BsUTWEAMAI = r11
        L_0x0035:
            com.moloco.sdk.internal.publisher.OooOOoo r0 = r10.c
            com.moloco.sdk.internal.publisher.OooOOOo r1 = r0.o0000o0
            java.lang.Object r2 = r1.BsUTWEAMAI
            com.moloco.sdk.internal.publisher.OooOo0O r2 = (com.moloco.sdk.internal.publisher.C6894OooOo0O) r2
            java.lang.Object r1 = r1.HISPj7KHQ7
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.OooO0OO r1 = (com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.OooO0OO) r1
            boolean r3 = r1 instanceof com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.C6915OooO0Oo
            if (r3 == 0) goto L_0x004c
            boolean r3 = r1 instanceof com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.C6915OooO0Oo
            if (r3 == 0) goto L_0x0053
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.OooO0Oo r1 = (com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.C6915OooO0Oo) r1
            goto L_0x0054
        L_0x004c:
            boolean r3 = r1 instanceof com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.OooO0O0
            if (r3 == 0) goto L_0x0053
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.OooO0O0 r1 = (com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.OooO0O0) r1
            goto L_0x0054
        L_0x0053:
            r1 = r11
        L_0x0054:
            if (r1 == 0) goto L_0x01ff
            com.moloco.sdk.internal.publisher.SJowARcXwM r3 = r0.o0000oo0
            boolean r3 = r3.o0000o0O
            if (r3 != 0) goto L_0x005e
            goto L_0x01ff
        L_0x005e:
            oOOO0O0O.oO0oOoo0.OooooOo r0 = r1.m()
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto L_0x0082
            if (r2 == 0) goto L_0x007f
            com.moloco.sdk.internal.publisher.OooOOoo r11 = r10.c
            java.lang.String r11 = r11.o0000OOo
            com.moloco.sdk.publisher.MolocoAdError$ErrorType r0 = com.moloco.sdk.publisher.MolocoAdError.ErrorType.AD_SHOW_ERROR_ALREADY_DISPLAYING
            com.moloco.sdk.internal.o r1 = com.moloco.sdk.internal.o.AD_SHOW_ERROR_ALREADY_DISPLAYING
            com.moloco.sdk.internal.OooO0oo r11 = com.moloco.sdk.internal.OooO.HISPj7KHQ7(r11, r0, r1)
            r2.SJowARcXwM(r11)
        L_0x007f:
            kotlin.Unit r11 = kotlin.Unit.INSTANCE
            return r11
        L_0x0082:
            com.moloco.sdk.internal.publisher.OooOOoo r0 = r10.c
            com.moloco.sdk.internal.publisher.OooOOOo r3 = r0.o0000o0
            java.lang.Object r4 = r3.DxDJysLV5r
            oOOO0O0O.oO0oOoO0.OoooOoO r4 = (oOOO0O0O.oO0oOoO0.C8395OoooOoO) r4
            if (r4 == 0) goto L_0x008f
            r4.Wja3o2vx62(r11)
        L_0x008f:
            com.moloco.sdk.internal.publisher.u$c r4 = new com.moloco.sdk.internal.publisher.u$c
            r4.<init>(r1, r2, r0, r11)
            oOOO0O0O.oO0oo00O.R7N8DF4OVS r0 = r0.o0000oO0
            r5 = 3
            oOOO0O0O.oO0oOoO0.o0ooOOo r0 = kotlinx.coroutines.HISPj7KHQ7.SJowARcXwM(r0, r11, r11, r4, r5)
            r3.DxDJysLV5r = r0
            boolean r0 = r1 instanceof com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.C6915OooO0Oo
            r3 = 268435456(0x10000000, float:2.5243549E-29)
            java.lang.String r4 = "context"
            if (r0 == 0) goto L_0x0104
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.OooO0Oo r1 = (com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.C6915OooO0Oo) r1
            com.moloco.sdk.internal.publisher.OooOOoo r0 = r10.c
            r0.getClass()
            com.moloco.sdk.internal.publisher.OooOOo r6 = new com.moloco.sdk.internal.publisher.OooOOo
            r6.<init>(r0, r2)
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.OooO0OO r0 = new com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.OooO0OO
            r0.<init>(r6, r1)
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.ad.HISPj7KHQ7 r2 = r1.o0000Oo
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.renderer.DxDJysLV5r r6 = r2.o0000OOO
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.OooO0oO r7 = r1.o0000OO
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.HISPj7KHQ7 r7 = (com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.HISPj7KHQ7) r7
            r7.HISPj7KHQ7(r6)
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.ad.a$d r6 = new com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.ad.a$d
            r6.<init>(r2, r0, r11)
            oOOO0O0O.oO0oo00O.R7N8DF4OVS r7 = r2.o0000OO0
            kotlinx.coroutines.HISPj7KHQ7.SJowARcXwM(r7, r11, r11, r6, r5)
            java.lang.ref.WeakReference r6 = com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.renderer.fullscreen.FullscreenWebviewActivity.o0000OOO
            android.content.Context r6 = r1.o0000OO0
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r6, r4)
            kotlinx.coroutines.flow.OooOo0o r4 = r1.o0000OoO
            java.lang.String r7 = "isAdDisplayingEvent"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r4, r7)
            kotlinx.coroutines.flow.OooOo0o r7 = r1.o0000o0O
            java.lang.String r8 = "isAdForciblyClosed"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r7, r8)
            java.lang.ref.WeakReference r8 = new java.lang.ref.WeakReference
            r8.<init>(r2)
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.renderer.fullscreen.FullscreenWebviewActivity.o0000OOO = r8
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.renderer.fullscreen.FullscreenWebviewActivity.o0000Oo0 = r4
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.renderer.fullscreen.FullscreenWebviewActivity.o0000Oo = r7
            android.content.Intent r2 = new android.content.Intent
            java.lang.Class<com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.renderer.fullscreen.FullscreenWebviewActivity> r4 = com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.renderer.fullscreen.FullscreenWebviewActivity.class
            r2.<init>(r6, r4)
            r2.setFlags(r3)
            r6.startActivity(r2)
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.d0$c r2 = new com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.d0$c
            r2.<init>(r1, r0, r11)
            oOOO0O0O.oO0oo00O.R7N8DF4OVS r0 = r1.o0000OOO
            kotlinx.coroutines.HISPj7KHQ7.SJowARcXwM(r0, r11, r11, r2, r5)
            goto L_0x01fc
        L_0x0104:
            boolean r0 = r1 instanceof com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.OooO0O0
            if (r0 == 0) goto L_0x01fc
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.OooO0O0 r1 = (com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.OooO0O0) r1
            com.moloco.sdk.internal.publisher.OooOOoo r0 = r10.c
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.OyIbF7L6XB r6 = r0.o0000ooO
            com.moloco.sdk.internal.publisher.OooOOo0 r7 = new com.moloco.sdk.internal.publisher.OooOOo0
            r7.<init>(r0, r2)
            java.lang.String r0 = "options"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r6, r0)
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.OooOO0 r2 = r1.o0000o0
            if (r2 == 0) goto L_0x012f
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.OooO0o r1 = r6.HISPj7KHQ7
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r1, r0)
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.i0$a r0 = new com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.i0$a
            r0.<init>(r2, r7, r1, r11)
            oOOO0O0O.oO0oo00O.R7N8DF4OVS r1 = r2.o0000OOo
            kotlinx.coroutines.HISPj7KHQ7.SJowARcXwM(r1, r11, r11, r0, r5)
            kotlin.Unit r11 = kotlin.Unit.INSTANCE
            goto L_0x01fc
        L_0x012f:
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.OooOo00 r2 = r1.o0000o0O
            if (r2 == 0) goto L_0x01de
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.cWbN6pumKk r1 = r6.Wja3o2vx62
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r1, r0)
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.u$b r0 = new com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.u$b
            r0.<init>(r7)
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.mraid.BsUTWEAMAI r5 = r2.o0000OOo
            r5.getClass()
            r5.o0000OOO = r0
            r2.o0000o0o = r7
            r0 = 1
            r2.o0000o = r0
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.OooOOo r0 = r2.o0000OOO
            com.moloco.sdk.internal.OooOOO0 r0 = r0.o0000OoO
            boolean r5 = r0 instanceof com.moloco.sdk.internal.OooOO0O
            if (r5 == 0) goto L_0x015c
            com.moloco.sdk.internal.OooOO0O r0 = (com.moloco.sdk.internal.OooOO0O) r0
            java.lang.Object r11 = r0.HISPj7KHQ7
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.errors.d r11 = (com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.errors.d) r11
            r7.HISPj7KHQ7(r11)
            goto L_0x01d5
        L_0x015c:
            boolean r5 = r0 instanceof com.moloco.sdk.internal.C6861OooOO0o
            if (r5 == 0) goto L_0x01d8
            com.moloco.sdk.internal.OooOO0o r0 = (com.moloco.sdk.internal.C6861OooOO0o) r0
            java.lang.Object r0 = r0.HISPj7KHQ7
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.mraid.eyd3OXAZgV r0 = (com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.mraid.eyd3OXAZgV) r0
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.u$c r5 = new com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.u$c
            r5.<init>(r2)
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.u$d r6 = new com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.u$d
            r6.<init>(r2)
            com.moloco.sdk.acm.db.HISPj7KHQ7 r8 = r2.o0000Oo
            r8.getClass()
            java.lang.String r8 = "adData"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r0, r8)
            java.lang.String r8 = "controller"
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.mraid.cWbN6pumKk r9 = r2.o0000Oo0
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r9, r8)
            android.content.Context r8 = r2.o0000OO0
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r8, r4)
            boolean r4 = com.moloco.sdk.acm.db.HISPj7KHQ7.SJowARcXwM(r9)
            if (r4 != 0) goto L_0x0192
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.errors.d r11 = com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.errors.d.MRAID_FULLSCREEN_AD_ACTIVITY_SHOW_FAILED_ERROR
            r7.HISPj7KHQ7(r11)
            goto L_0x01d5
        L_0x0192:
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.mraid.Wja3o2vx62.R7N8DF4OVS = r0
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.OooO0oO r0 = r2.o0000OO
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.mraid.Wja3o2vx62.cWbN6pumKk = r0
            kotlin.jvm.functions.Function9 r0 = r1.Wja3o2vx62
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.mraid.Wja3o2vx62.eyd3OXAZgV = r0
            kotlin.jvm.functions.Function2 r0 = r1.DxDJysLV5r
            java.lang.String r4 = "<set-?>"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r0, r4)
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.mraid.Wja3o2vx62.DxDJysLV5r = r0
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.mraid.Wja3o2vx62.BsUTWEAMAI = r5
            java.lang.ref.WeakReference r0 = new java.lang.ref.WeakReference
            r0.<init>(r9)
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.mraid.Wja3o2vx62.HISPj7KHQ7 = r0
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.mraid.Wja3o2vx62.SJowARcXwM = r6
            android.content.Intent r0 = new android.content.Intent
            java.lang.Class<com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.mraid.MraidActivity> r4 = com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.mraid.MraidActivity.class
            r0.<init>(r8, r4)
            java.lang.String r4 = "CLOSE_DELAY_SECONDS"
            int r5 = r1.HISPj7KHQ7
            r0.putExtra(r4, r5)
            java.lang.String r4 = "DEC_DELAY_SECONDS"
            int r1 = r1.eyd3OXAZgV
            r0.putExtra(r4, r1)
            r0.setFlags(r3)
            r8.startActivity(r0)
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            kotlinx.coroutines.flow.OooOo0o r1 = r2.o0000oO0
            r1.getClass()
            r1.OooO0o0(r11, r0)
        L_0x01d5:
            kotlin.Unit r11 = kotlin.Unit.INSTANCE
            goto L_0x01fc
        L_0x01d8:
            kotlin.NoWhenBranchMatchedException r11 = new kotlin.NoWhenBranchMatchedException
            r11.<init>()
            throw r11
        L_0x01de:
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.DxDJysLV5r r1 = r1.o0000o0o
            if (r1 == 0) goto L_0x01f3
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.cWbN6pumKk r2 = r6.eyd3OXAZgV
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r2, r0)
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.a0$b r0 = new com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.a0$b
            r0.<init>(r1, r2, r7, r11)
            oOOO0O0O.oO0oo00O.R7N8DF4OVS r1 = r1.o0000OOo
            kotlinx.coroutines.HISPj7KHQ7.SJowARcXwM(r1, r11, r11, r0, r5)
            kotlin.Unit r11 = kotlin.Unit.INSTANCE
        L_0x01f3:
            if (r11 != 0) goto L_0x01fc
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.errors.b r11 = com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.errors.b.FULLSCREEN_AD_SHOW_FAILED_NO_SUPPORTED_TYPE
            r7.HISPj7KHQ7(r11)
            kotlin.Unit r11 = kotlin.Unit.INSTANCE
        L_0x01fc:
            kotlin.Unit r11 = kotlin.Unit.INSTANCE
            return r11
        L_0x01ff:
            if (r2 == 0) goto L_0x020e
            java.lang.String r11 = r0.o0000OOo
            com.moloco.sdk.publisher.MolocoAdError$ErrorType r0 = com.moloco.sdk.publisher.MolocoAdError.ErrorType.AD_SHOW_ERROR_NOT_LOADED
            com.moloco.sdk.internal.o r1 = com.moloco.sdk.internal.o.AD_SHOW_ERROR_NOT_LOADED
            com.moloco.sdk.internal.OooO0oo r11 = com.moloco.sdk.internal.OooO.HISPj7KHQ7(r11, r0, r1)
            r2.SJowARcXwM(r11)
        L_0x020e:
            kotlin.Unit r11 = kotlin.Unit.INSTANCE
            return r11
        L_0x0211:
            java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r11.<init>(r0)
            throw r11
        */
        throw new UnsupportedOperationException("Method not decompiled: com.moloco.sdk.internal.publisher.u$g.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
