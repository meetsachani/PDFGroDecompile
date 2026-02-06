package com.moloco.sdk.internal.publisher.nativead;

import com.moloco.sdk.acm.SJowARcXwM;
import com.moloco.sdk.internal.ortb.model.R7N8DF4OVS;
import com.moloco.sdk.internal.publisher.C6893OooOo0;
import com.moloco.sdk.internal.publisher.OooO0O0;
import com.moloco.sdk.publisher.MolocoAdKt;
import kotlin.Result;
import kotlin.Unit;
import kotlin.Wja3o2vx62;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import oOOO0O0O.oO0oO0Oo.C8241eyd3OXAZgV;
import oOOO0O0O.oO0oOoO0.C8365OooOo0;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@C8241eyd3OXAZgV(c = "com.moloco.sdk.internal.publisher.nativead.NativeAdLoader$load$2", f = "NativeAdLoader.kt", l = {123, 131, 138, 144}, m = "invokeSuspend")
public final class c$j extends SuspendLambda implements Function2<C8365OooOo0, C9872eyd3OXAZgV<? super Result<? extends eyd3OXAZgV>>, Object> {
    public long a;

    /* renamed from: b  reason: collision with root package name */
    public Object f6331b;
    public Object c;
    public int d;
    public final /* synthetic */ DxDJysLV5r e;
    public final /* synthetic */ SJowARcXwM f;
    public final /* synthetic */ String g;
    public final /* synthetic */ C6893OooOo0 h;

    @C8241eyd3OXAZgV(c = "com.moloco.sdk.internal.publisher.nativead.NativeAdLoader$load$2$2", f = "NativeAdLoader.kt", l = {}, m = "invokeSuspend")
    public static final class a extends SuspendLambda implements Function2<C8365OooOo0, C9872eyd3OXAZgV<? super Unit>, Object> {
        public int a;

        /* renamed from: b  reason: collision with root package name */
        public final /* synthetic */ C6893OooOo0 f6332b;
        public final /* synthetic */ DxDJysLV5r c;
        public final /* synthetic */ R7N8DF4OVS d;
        public final /* synthetic */ long e;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public a(C6893OooOo0 oooOo0, DxDJysLV5r dxDJysLV5r, R7N8DF4OVS r7n8df4ovs, long j, C9872eyd3OXAZgV<? super a> eyd3oxazgv) {
            super(2, eyd3oxazgv);
            this.f6332b = oooOo0;
            this.c = dxDJysLV5r;
            this.d = r7n8df4ovs;
            this.e = j;
        }

        @Nullable
        /* renamed from: a */
        public final Object invoke(@NotNull C8365OooOo0 oooOo0, @Nullable C9872eyd3OXAZgV<? super Unit> eyd3oxazgv) {
            return ((a) create(oooOo0, eyd3oxazgv)).invokeSuspend(Unit.INSTANCE);
        }

        @NotNull
        public final C9872eyd3OXAZgV<Unit> create(@Nullable Object obj, @NotNull C9872eyd3OXAZgV<?> eyd3oxazgv) {
            return new a(this.f6332b, this.c, this.d, this.e, eyd3oxazgv);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            if (this.a == 0) {
                Wja3o2vx62.Wja3o2vx62(obj);
                ((OooO0O0) this.f6332b).Wja3o2vx62(MolocoAdKt.createAdInfo(this.c.Wja3o2vx62, new Float(this.d.Wja3o2vx62)), this.e, this.d.DxDJysLV5r.DxDJysLV5r);
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public c$j(DxDJysLV5r dxDJysLV5r, SJowARcXwM sJowARcXwM, String str, C6893OooOo0 oooOo0, C9872eyd3OXAZgV<? super c$j> eyd3oxazgv) {
        super(2, eyd3oxazgv);
        this.e = dxDJysLV5r;
        this.f = sJowARcXwM;
        this.g = str;
        this.h = oooOo0;
    }

    @Nullable
    /* renamed from: a */
    public final Object invoke(@NotNull C8365OooOo0 oooOo0, @Nullable C9872eyd3OXAZgV<? super Result<eyd3OXAZgV>> eyd3oxazgv) {
        return ((c$j) create(oooOo0, eyd3oxazgv)).invokeSuspend(Unit.INSTANCE);
    }

    @NotNull
    public final C9872eyd3OXAZgV<Unit> create(@Nullable Object obj, @NotNull C9872eyd3OXAZgV<?> eyd3oxazgv) {
        return new c$j(this.e, this.f, this.g, this.h, eyd3oxazgv);
    }

    /* JADX WARNING: Removed duplicated region for block: B:28:0x014d A[RETURN] */
    /* JADX WARNING: Removed duplicated region for block: B:29:0x014e  */
    /* JADX WARNING: Removed duplicated region for block: B:32:0x0157  */
    /* JADX WARNING: Removed duplicated region for block: B:38:0x017c  */
    /* JADX WARNING: Removed duplicated region for block: B:40:0x018c  */
    /* JADX WARNING: Removed duplicated region for block: B:42:0x0199  */
    @org.jetbrains.annotations.Nullable
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r18) {
        /*
            r17 = this;
            r7 = r17
            kotlin.coroutines.intrinsics.CoroutineSingletons r8 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r0 = r7.d
            r1 = 4
            r2 = 3
            r3 = 2
            r4 = 1
            if (r0 == 0) goto L_0x0060
            if (r0 == r4) goto L_0x0051
            if (r0 == r3) goto L_0x0046
            if (r0 == r2) goto L_0x0031
            if (r0 != r1) goto L_0x0029
            java.lang.Object r0 = r7.c
            com.moloco.sdk.internal.publisher.nativead.model.SJowARcXwM r0 = (com.moloco.sdk.internal.publisher.nativead.model.SJowARcXwM) r0
            java.lang.Object r1 = r7.f6331b
            com.moloco.sdk.internal.ortb.model.R7N8DF4OVS r1 = (com.moloco.sdk.internal.ortb.model.R7N8DF4OVS) r1
            kotlin.Wja3o2vx62.Wja3o2vx62(r18)
            r2 = r18
            kotlin.Result r2 = (kotlin.Result) r2
            java.lang.Object r2 = r2.m4400unboximpl()
            goto L_0x0176
        L_0x0029:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r1)
            throw r0
        L_0x0031:
            long r2 = r7.a
            java.lang.Object r0 = r7.f6331b
            com.moloco.sdk.internal.ortb.model.R7N8DF4OVS r0 = (com.moloco.sdk.internal.ortb.model.R7N8DF4OVS) r0
            kotlin.Wja3o2vx62.Wja3o2vx62(r18)
            r4 = r18
            kotlin.Result r4 = (kotlin.Result) r4
            java.lang.Object r4 = r4.m4400unboximpl()
            r9 = r0
            r5 = r2
            goto L_0x0151
        L_0x0046:
            long r3 = r7.a
            java.lang.Object r0 = r7.f6331b
            com.moloco.sdk.internal.ortb.model.R7N8DF4OVS r0 = (com.moloco.sdk.internal.ortb.model.R7N8DF4OVS) r0
            kotlin.Wja3o2vx62.Wja3o2vx62(r18)
            goto L_0x0137
        L_0x0051:
            long r4 = r7.a
            kotlin.Wja3o2vx62.Wja3o2vx62(r18)
            r0 = r18
            kotlin.Result r0 = (kotlin.Result) r0
            java.lang.Object r0 = r0.m4400unboximpl()
            goto L_0x0105
        L_0x0060:
            kotlin.Wja3o2vx62.Wja3o2vx62(r18)
            com.moloco.sdk.internal.publisher.nativead.DxDJysLV5r r0 = r7.e
            com.moloco.sdk.internal.services.OooO0oo r0 = r0.cWbN6pumKk
            java.lang.Object r0 = r0.HISPj7KHQ7()
            com.moloco.sdk.internal.publisher.OooOo0 r5 = r7.h
            com.moloco.sdk.internal.publisher.nativead.DxDJysLV5r r6 = r7.e
            java.lang.Throwable r0 = kotlin.Result.m4394exceptionOrNullimpl(r0)
            if (r0 == 0) goto L_0x00a4
            com.moloco.sdk.internal.MolocoLogger r1 = com.moloco.sdk.internal.MolocoLogger.INSTANCE
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "WebView Error: "
            r2.<init>(r3)
            java.lang.String r2 = oOOO0O0O.o000ooo0.OooOOO0.OooO0o0(r0, r2)
            java.lang.String r3 = "NativeAdLoader"
            r1.error(r3, r2, r0, r4)
            java.lang.String r1 = r6.Wja3o2vx62
            com.moloco.sdk.publisher.MolocoAdError$ErrorType r2 = com.moloco.sdk.publisher.MolocoAdError.ErrorType.AD_LOAD_WEBVIEW_FAILED
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.renderer.errors.a r3 = com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.renderer.errors.a.WEBVIEW_NOT_AVAILABLE_ERROR
            com.moloco.sdk.internal.OooO0oo r1 = com.moloco.sdk.internal.OooO.HISPj7KHQ7(r1, r2, r3)
            r2 = 0
            com.moloco.sdk.internal.publisher.OooO0O0 r5 = (com.moloco.sdk.internal.publisher.OooO0O0) r5
            r5.HISPj7KHQ7(r1, r2)
            kotlin.Result$Failure r0 = kotlin.Wja3o2vx62.HISPj7KHQ7(r0)
            java.lang.Object r0 = kotlin.Result.m4391constructorimpl(r0)
            kotlin.Result r0 = kotlin.Result.m4390boximpl(r0)
            return r0
        L_0x00a4:
            com.moloco.sdk.internal.publisher.nativead.DxDJysLV5r r0 = r7.e
            com.moloco.sdk.internal.services.OooO0o r0 = r0.R7N8DF4OVS
            r0.getClass()
            long r5 = java.lang.System.currentTimeMillis()
            com.moloco.sdk.acm.SJowARcXwM r0 = r7.f
            r0.DxDJysLV5r()
            com.moloco.sdk.internal.publisher.nativead.DxDJysLV5r r0 = r7.e
            r0.getClass()
            com.moloco.sdk.acm.HISPj7KHQ7 r0 = com.moloco.sdk.acm.HISPj7KHQ7.HISPj7KHQ7
            com.moloco.sdk.internal.publisher.nativead.DxDJysLV5r r0 = r7.e
            com.moloco.sdk.acm.SJowARcXwM r0 = r0.OyIbF7L6XB
            com.moloco.sdk.acm.HISPj7KHQ7.OooO0oo(r0)
            com.moloco.sdk.internal.publisher.nativead.DxDJysLV5r r0 = r7.e
            r0.getClass()
            com.moloco.sdk.acm.DxDJysLV5r r0 = new com.moloco.sdk.acm.DxDJysLV5r
            com.moloco.sdk.internal.client_metrics_data.a r9 = com.moloco.sdk.internal.client_metrics_data.a.LoadAdAttempt
            java.lang.String r9 = r9.b()
            r0.<init>(r9)
            com.moloco.sdk.internal.client_metrics_data.c r9 = com.moloco.sdk.internal.client_metrics_data.c.AdType
            java.lang.String r9 = r9.b()
            com.moloco.sdk.internal.publisher.nativead.DxDJysLV5r r10 = r7.e
            com.moloco.sdk.publisher.AdFormatType r10 = r10.SJowARcXwM
            java.lang.String r10 = r10.name()
            java.util.Locale r11 = java.util.Locale.ROOT
            java.lang.String r10 = r10.toLowerCase(r11)
            java.lang.String r11 = "this as java.lang.String).toLowerCase(Locale.ROOT)"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r10, r11)
            r0.BsUTWEAMAI(r9, r10)
            com.moloco.sdk.acm.HISPj7KHQ7.OooO0oO(r0)
            com.moloco.sdk.internal.publisher.nativead.DxDJysLV5r r0 = r7.e
            java.lang.String r9 = r7.g
            com.moloco.sdk.acm.SJowARcXwM r10 = r7.f
            com.moloco.sdk.internal.publisher.OooOo0 r11 = r7.h
            r7.a = r5
            r7.d = r4
            java.lang.Object r0 = com.moloco.sdk.internal.publisher.nativead.DxDJysLV5r.Wja3o2vx62(r0, r10, r9, r11, r7)
            if (r0 != r8) goto L_0x0104
            return r8
        L_0x0104:
            r4 = r5
        L_0x0105:
            java.lang.Throwable r6 = kotlin.Result.m4394exceptionOrNullimpl(r0)
            if (r6 != 0) goto L_0x01a6
            com.moloco.sdk.internal.ortb.model.R7N8DF4OVS r0 = (com.moloco.sdk.internal.ortb.model.R7N8DF4OVS) r0
            com.moloco.sdk.internal.publisher.nativead.DxDJysLV5r r6 = r7.e
            com.moloco.sdk.acm.db.HISPj7KHQ7 r6 = r6.OooO00o
            r6.getClass()
            int r6 = oOOO0O0O.oO0oOoO0.C8374OooOooO.HISPj7KHQ7
            oOOO0O0O.oO0oOoO0.o00O0O r6 = oOOO0O0O.oO0oo00O.C8562OooO0oo.HISPj7KHQ7
            com.moloco.sdk.internal.publisher.nativead.c$j$a r15 = new com.moloco.sdk.internal.publisher.nativead.c$j$a
            com.moloco.sdk.internal.publisher.OooOo0 r10 = r7.h
            com.moloco.sdk.internal.publisher.nativead.DxDJysLV5r r11 = r7.e
            r16 = 0
            r9 = r15
            r12 = r0
            r13 = r4
            r1 = r15
            r15 = r16
            r9.<init>(r10, r11, r12, r13, r15)
            r7.f6331b = r0
            r7.a = r4
            r7.d = r3
            java.lang.Object r1 = kotlinx.coroutines.HISPj7KHQ7.OooO0Oo(r6, r1, r7)
            if (r1 != r8) goto L_0x0136
            return r8
        L_0x0136:
            r3 = r4
        L_0x0137:
            com.moloco.sdk.internal.publisher.nativead.DxDJysLV5r r1 = r7.e
            java.lang.String r5 = r0.HISPj7KHQ7
            com.moloco.sdk.internal.ortb.model.SJowARcXwM r6 = r0.DxDJysLV5r
            com.moloco.sdk.internal.ortb.model.OooOo0o r6 = r6.DxDJysLV5r
            com.moloco.sdk.internal.publisher.OooOo0 r9 = r7.h
            r7.f6331b = r0
            r7.a = r3
            r7.d = r2
            java.lang.Object r1 = com.moloco.sdk.internal.publisher.nativead.DxDJysLV5r.DxDJysLV5r(r1, r5, r6, r9, r7)
            if (r1 != r8) goto L_0x014e
            return r8
        L_0x014e:
            r9 = r0
            r5 = r3
            r4 = r1
        L_0x0151:
            java.lang.Throwable r0 = kotlin.Result.m4394exceptionOrNullimpl(r4)
            if (r0 != 0) goto L_0x0199
            r10 = r4
            com.moloco.sdk.internal.publisher.nativead.model.SJowARcXwM r10 = (com.moloco.sdk.internal.publisher.nativead.model.SJowARcXwM) r10
            com.moloco.sdk.internal.publisher.nativead.DxDJysLV5r r0 = r7.e
            com.moloco.sdk.internal.ortb.model.SJowARcXwM r1 = r9.DxDJysLV5r
            com.moloco.sdk.internal.ortb.model.OooOo0o r1 = r1.DxDJysLV5r
            com.moloco.sdk.internal.publisher.OooOo0 r3 = r7.h
            r7.f6331b = r9
            r7.c = r10
            r2 = 4
            r7.d = r2
            r2 = r10
            r4 = r5
            r6 = r17
            java.lang.Object r2 = r0.HISPj7KHQ7(r1, r2, r3, r4, r6)
            if (r2 != r8) goto L_0x0174
            return r8
        L_0x0174:
            r1 = r9
            r0 = r10
        L_0x0176:
            java.lang.Throwable r3 = kotlin.Result.m4394exceptionOrNullimpl(r2)
            if (r3 != 0) goto L_0x018c
            com.moloco.sdk.internal.publisher.nativead.model.OooO0o0 r2 = (com.moloco.sdk.internal.publisher.nativead.model.C6897OooO0o0) r2
            com.moloco.sdk.internal.publisher.nativead.eyd3OXAZgV r3 = new com.moloco.sdk.internal.publisher.nativead.eyd3OXAZgV
            r3.<init>(r1, r0, r2)
            java.lang.Object r0 = kotlin.Result.m4391constructorimpl(r3)
            kotlin.Result r0 = kotlin.Result.m4390boximpl(r0)
            return r0
        L_0x018c:
            kotlin.Result$Failure r0 = kotlin.Wja3o2vx62.HISPj7KHQ7(r3)
            java.lang.Object r0 = kotlin.Result.m4391constructorimpl(r0)
            kotlin.Result r0 = kotlin.Result.m4390boximpl(r0)
            return r0
        L_0x0199:
            kotlin.Result$Failure r0 = kotlin.Wja3o2vx62.HISPj7KHQ7(r0)
            java.lang.Object r0 = kotlin.Result.m4391constructorimpl(r0)
            kotlin.Result r0 = kotlin.Result.m4390boximpl(r0)
            return r0
        L_0x01a6:
            kotlin.Result$Failure r0 = kotlin.Wja3o2vx62.HISPj7KHQ7(r6)
            java.lang.Object r0 = kotlin.Result.m4391constructorimpl(r0)
            kotlin.Result r0 = kotlin.Result.m4390boximpl(r0)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.moloco.sdk.internal.publisher.nativead.c$j.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
