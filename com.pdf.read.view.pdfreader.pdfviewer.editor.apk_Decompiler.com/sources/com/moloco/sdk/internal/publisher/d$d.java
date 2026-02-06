package com.moloco.sdk.internal.publisher;

import kotlin.Unit;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import oOOO0O0O.oO0oO0Oo.C8241eyd3OXAZgV;
import oOOO0O0O.oO0oOoO0.C8365OooOo0;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@C8241eyd3OXAZgV(c = "com.moloco.sdk.internal.publisher.AdLoadImpl$startLoadJob$1", f = "AdLoad.kt", l = {179}, m = "invokeSuspend")
public final class d$d extends SuspendLambda implements Function2<C8365OooOo0, C9872eyd3OXAZgV<? super Unit>, Object> {
    public int a;

    /* renamed from: b  reason: collision with root package name */
    public /* synthetic */ Object f6312b;
    public final /* synthetic */ SJowARcXwM c;
    public final /* synthetic */ String d;
    public final /* synthetic */ long e;
    public final /* synthetic */ C6893OooOo0 f;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public d$d(SJowARcXwM sJowARcXwM, String str, long j, C6893OooOo0 oooOo0, C9872eyd3OXAZgV<? super d$d> eyd3oxazgv) {
        super(2, eyd3oxazgv);
        this.c = sJowARcXwM;
        this.d = str;
        this.e = j;
        this.f = oooOo0;
    }

    @Nullable
    /* renamed from: a */
    public final Object invoke(@NotNull C8365OooOo0 oooOo0, @Nullable C9872eyd3OXAZgV<? super Unit> eyd3oxazgv) {
        return ((d$d) create(oooOo0, eyd3oxazgv)).invokeSuspend(Unit.INSTANCE);
    }

    @NotNull
    public final C9872eyd3OXAZgV<Unit> create(@Nullable Object obj, @NotNull C9872eyd3OXAZgV<?> eyd3oxazgv) {
        d$d d_d = new d$d(this.c, this.d, this.e, this.f, eyd3oxazgv);
        d_d.f6312b = obj;
        return d_d;
    }

    /* JADX WARNING: Removed duplicated region for block: B:30:0x00b4  */
    /* JADX WARNING: Removed duplicated region for block: B:31:0x00bb  */
    /* JADX WARNING: Removed duplicated region for block: B:33:0x00be  */
    /* JADX WARNING: Removed duplicated region for block: B:40:0x00e2  */
    @org.jetbrains.annotations.Nullable
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r11) {
        /*
            r10 = this;
            kotlin.coroutines.intrinsics.CoroutineSingletons r0 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r1 = r10.a
            r2 = 0
            r3 = 1
            if (r1 == 0) goto L_0x001a
            if (r1 != r3) goto L_0x0012
            java.lang.Object r0 = r10.f6312b
            oOOO0O0O.oO0oOoO0.OooOo0 r0 = (oOOO0O0O.oO0oOoO0.C8365OooOo0) r0
            kotlin.Wja3o2vx62.Wja3o2vx62(r11)
            goto L_0x005d
        L_0x0012:
            java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r11.<init>(r0)
            throw r11
        L_0x001a:
            kotlin.Wja3o2vx62.Wja3o2vx62(r11)
            java.lang.Object r11 = r10.f6312b
            oOOO0O0O.oO0oOoO0.OooOo0 r11 = (oOOO0O0O.oO0oOoO0.C8365OooOo0) r11
            com.moloco.sdk.internal.publisher.SJowARcXwM r1 = r10.c
            r4 = 0
            r1.o0000o0O = r4
            java.lang.String r1 = r1.o0000o0o
            java.lang.String r4 = r10.d
            boolean r1 = oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooO0o(r1, r4)
            if (r1 != 0) goto L_0x0038
            com.moloco.sdk.internal.publisher.SJowARcXwM r1 = r10.c
            java.lang.String r4 = r10.d
            r1.o0000o0o = r4
            r1.o0000o = r2
        L_0x0038:
            com.moloco.sdk.internal.publisher.SJowARcXwM r1 = r10.c
            com.moloco.sdk.internal.ortb.model.OooO00o r4 = r1.o0000o
            if (r4 != 0) goto L_0x00b2
            java.lang.String r4 = r10.d
            r10.f6312b = r11
            r10.a = r3
            com.moloco.sdk.internal.ortb.HISPj7KHQ7 r1 = r1.o0000OOo
            com.moloco.sdk.acm.db.HISPj7KHQ7 r3 = r1.Wja3o2vx62
            r3.getClass()
            kotlinx.coroutines.eyd3OXAZgV r3 = oOOO0O0O.oO0oOoO0.C8374OooOooO.Wja3o2vx62()
            com.moloco.sdk.internal.ortb.b$a r5 = new com.moloco.sdk.internal.ortb.b$a
            r5.<init>(r1, r4, r2)
            java.lang.Object r1 = kotlinx.coroutines.HISPj7KHQ7.OooO0Oo(r3, r5, r10)
            if (r1 != r0) goto L_0x005b
            return r0
        L_0x005b:
            r0 = r11
            r11 = r1
        L_0x005d:
            com.moloco.sdk.internal.publisher.SJowARcXwM r1 = r10.c
            com.moloco.sdk.internal.publisher.OooOo0 r3 = r10.f
            long r4 = r10.e
            com.moloco.sdk.internal.OooOOO0 r11 = (com.moloco.sdk.internal.OooOOO0) r11
            com.moloco.sdk.internal.publisher.C6887OooO0oo.OooOo(r0)
            boolean r0 = r11 instanceof com.moloco.sdk.internal.C6861OooOO0o
            if (r0 == 0) goto L_0x0092
            com.moloco.sdk.internal.OooOO0o r11 = (com.moloco.sdk.internal.C6861OooOO0o) r11
            java.lang.Object r11 = r11.HISPj7KHQ7
            com.moloco.sdk.internal.ortb.model.OooO00o r11 = (com.moloco.sdk.internal.ortb.model.OooO00o) r11
            r1.o0000o = r11
            r0 = 2
            java.lang.String r6 = r1.o0000OO
            com.moloco.sdk.publisher.MolocoAd r0 = com.moloco.sdk.publisher.MolocoAdKt.createAdInfo$default(r6, r2, r0, r2)
            com.moloco.sdk.internal.ortb.model.OooO00o r6 = r1.o0000o
            com.moloco.sdk.internal.ortb.model.R7N8DF4OVS r1 = com.moloco.sdk.internal.publisher.SJowARcXwM.HISPj7KHQ7(r1, r6)
            if (r1 == 0) goto L_0x008a
            com.moloco.sdk.internal.ortb.model.SJowARcXwM r1 = r1.DxDJysLV5r
            if (r1 == 0) goto L_0x008a
            com.moloco.sdk.internal.ortb.model.OooOo0o r1 = r1.DxDJysLV5r
            goto L_0x008b
        L_0x008a:
            r1 = r2
        L_0x008b:
            com.moloco.sdk.internal.publisher.OooO0O0 r3 = (com.moloco.sdk.internal.publisher.OooO0O0) r3
            r3.Wja3o2vx62(r0, r4, r1)
            r4 = r11
            goto L_0x00b2
        L_0x0092:
            boolean r0 = r11 instanceof com.moloco.sdk.internal.OooOO0O
            if (r0 == 0) goto L_0x00ac
            com.moloco.sdk.internal.MolocoLogger r3 = com.moloco.sdk.internal.MolocoLogger.INSTANCE
            com.moloco.sdk.internal.OooOO0O r11 = (com.moloco.sdk.internal.OooOO0O) r11
            java.lang.Object r11 = r11.HISPj7KHQ7
            r6 = r11
            java.lang.Throwable r6 = (java.lang.Throwable) r6
            java.lang.String r5 = "startLoadJob failed to parse BID json string."
            r7 = 0
            java.lang.String r4 = "AdLoad"
            r8 = 8
            r9 = 0
            com.moloco.sdk.internal.MolocoLogger.error$default(r3, r4, r5, r6, r7, r8, r9)
            r4 = r2
            goto L_0x00b2
        L_0x00ac:
            kotlin.NoWhenBranchMatchedException r11 = new kotlin.NoWhenBranchMatchedException
            r11.<init>()
            throw r11
        L_0x00b2:
            if (r4 == 0) goto L_0x00bb
            com.moloco.sdk.internal.publisher.SJowARcXwM r11 = r10.c
            com.moloco.sdk.internal.ortb.model.R7N8DF4OVS r11 = com.moloco.sdk.internal.publisher.SJowARcXwM.HISPj7KHQ7(r11, r4)
            goto L_0x00bc
        L_0x00bb:
            r11 = r2
        L_0x00bc:
            if (r11 != 0) goto L_0x00e2
            com.moloco.sdk.internal.publisher.OooOo0 r11 = r10.f
            com.moloco.sdk.internal.publisher.SJowARcXwM r0 = r10.c
            java.lang.String r1 = r0.o0000OO
            com.moloco.sdk.publisher.MolocoAdError$ErrorType r3 = com.moloco.sdk.publisher.MolocoAdError.ErrorType.AD_BID_PARSE_ERROR
            com.moloco.sdk.internal.o r4 = com.moloco.sdk.internal.o.BID_LOAD_ERROR_CANNOT_PARSE_BID_RESPONSE
            com.moloco.sdk.internal.OooO0oo r1 = com.moloco.sdk.internal.OooO.HISPj7KHQ7(r1, r3, r4)
            com.moloco.sdk.internal.ortb.model.OooO00o r3 = r0.o0000o
            com.moloco.sdk.internal.ortb.model.R7N8DF4OVS r0 = com.moloco.sdk.internal.publisher.SJowARcXwM.HISPj7KHQ7(r0, r3)
            if (r0 == 0) goto L_0x00da
            com.moloco.sdk.internal.ortb.model.SJowARcXwM r0 = r0.DxDJysLV5r
            if (r0 == 0) goto L_0x00da
            com.moloco.sdk.internal.ortb.model.OooOo0o r2 = r0.DxDJysLV5r
        L_0x00da:
            com.moloco.sdk.internal.publisher.OooO0O0 r11 = (com.moloco.sdk.internal.publisher.OooO0O0) r11
            r11.HISPj7KHQ7(r1, r2)
            kotlin.Unit r11 = kotlin.Unit.INSTANCE
            return r11
        L_0x00e2:
            com.moloco.sdk.internal.publisher.SJowARcXwM r0 = r10.c
            kotlin.jvm.functions.Function1 r0 = r0.o0000OOO
            java.lang.Object r0 = r0.invoke(r11)
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.DxDJysLV5r r0 = (com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.DxDJysLV5r) r0
            com.moloco.sdk.internal.publisher.SJowARcXwM r1 = r10.c
            kotlin.jvm.functions.Function1 r1 = r1.o0000OO0
            long r2 = r10.e
            java.lang.Long r4 = new java.lang.Long
            r4.<init>(r2)
            java.lang.Object r1 = r1.invoke(r4)
            oOOO0O0O.oO0oOo0.HISPj7KHQ7 r1 = (oOOO0O0O.oO0oOo0.C8326HISPj7KHQ7) r1
            long r1 = r1.OooO0OO()
            com.moloco.sdk.internal.publisher.R7N8DF4OVS r3 = new com.moloco.sdk.internal.publisher.R7N8DF4OVS
            com.moloco.sdk.internal.publisher.SJowARcXwM r4 = r10.c
            com.moloco.sdk.internal.publisher.OooOo0 r5 = r10.f
            r6 = 0
            r3.<init>((java.lang.Object) r4, (int) r6, (java.lang.Object) r5, (java.lang.Object) r11)
            r0.HISPj7KHQ7(r1, r3)
            kotlin.Unit r11 = kotlin.Unit.INSTANCE
            return r11
        */
        throw new UnsupportedOperationException("Method not decompiled: com.moloco.sdk.internal.publisher.d$d.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
