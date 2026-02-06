package com.moloco.sdk.internal.publisher;

import com.moloco.sdk.internal.ortb.model.R7N8DF4OVS;
import kotlin.Unit;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import oOOO0O0O.oO0oO0Oo.C8241eyd3OXAZgV;
import oOOO0O0O.oO0oOoO0.C8365OooOo0;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@C8241eyd3OXAZgV(c = "com.moloco.sdk.internal.publisher.AdLoadImpl$startLoadJob$1$2$onLoad$1", f = "AdLoad.kt", l = {}, m = "invokeSuspend")
public final class d$d$a$a extends SuspendLambda implements Function2<C8365OooOo0, C9872eyd3OXAZgV<? super Unit>, Object> {
    public int a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ SJowARcXwM f6313b;
    public final /* synthetic */ C6893OooOo0 c;
    public final /* synthetic */ R7N8DF4OVS d;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public d$d$a$a(SJowARcXwM sJowARcXwM, C6893OooOo0 oooOo0, R7N8DF4OVS r7n8df4ovs, C9872eyd3OXAZgV<? super d$d$a$a> eyd3oxazgv) {
        super(2, eyd3oxazgv);
        this.f6313b = sJowARcXwM;
        this.c = oooOo0;
        this.d = r7n8df4ovs;
    }

    @Nullable
    /* renamed from: a */
    public final Object invoke(@NotNull C8365OooOo0 oooOo0, @Nullable C9872eyd3OXAZgV<? super Unit> eyd3oxazgv) {
        return ((d$d$a$a) create(oooOo0, eyd3oxazgv)).invokeSuspend(Unit.INSTANCE);
    }

    @NotNull
    public final C9872eyd3OXAZgV<Unit> create(@Nullable Object obj, @NotNull C9872eyd3OXAZgV<?> eyd3oxazgv) {
        return new d$d$a$a(this.f6313b, this.c, this.d, eyd3oxazgv);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:4:0x0029, code lost:
        r1 = r1.DxDJysLV5r;
     */
    @org.jetbrains.annotations.Nullable
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r4) {
        /*
            r3 = this;
            kotlin.coroutines.intrinsics.CoroutineSingletons r0 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r0 = r3.a
            if (r0 != 0) goto L_0x0039
            kotlin.Wja3o2vx62.Wja3o2vx62(r4)
            com.moloco.sdk.internal.publisher.SJowARcXwM r4 = r3.f6313b
            r0 = 1
            r4.o0000o0O = r0
            com.moloco.sdk.internal.publisher.OooOo0 r0 = r3.c
            java.lang.String r4 = r4.o0000OO
            com.moloco.sdk.internal.ortb.model.R7N8DF4OVS r1 = r3.d
            float r1 = r1.Wja3o2vx62
            java.lang.Float r2 = new java.lang.Float
            r2.<init>(r1)
            com.moloco.sdk.publisher.MolocoAd r4 = com.moloco.sdk.publisher.MolocoAdKt.createAdInfo(r4, r2)
            com.moloco.sdk.internal.publisher.SJowARcXwM r1 = r3.f6313b
            com.moloco.sdk.internal.ortb.model.OooO00o r2 = r1.o0000o
            com.moloco.sdk.internal.ortb.model.R7N8DF4OVS r1 = com.moloco.sdk.internal.publisher.SJowARcXwM.HISPj7KHQ7(r1, r2)
            if (r1 == 0) goto L_0x0030
            com.moloco.sdk.internal.ortb.model.SJowARcXwM r1 = r1.DxDJysLV5r
            if (r1 == 0) goto L_0x0030
            com.moloco.sdk.internal.ortb.model.OooOo0o r1 = r1.DxDJysLV5r
            goto L_0x0031
        L_0x0030:
            r1 = 0
        L_0x0031:
            com.moloco.sdk.internal.publisher.OooO0O0 r0 = (com.moloco.sdk.internal.publisher.OooO0O0) r0
            r0.eyd3OXAZgV(r4, r1)
            kotlin.Unit r4 = kotlin.Unit.INSTANCE
            return r4
        L_0x0039:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r0)
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.moloco.sdk.internal.publisher.d$d$a$a.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
