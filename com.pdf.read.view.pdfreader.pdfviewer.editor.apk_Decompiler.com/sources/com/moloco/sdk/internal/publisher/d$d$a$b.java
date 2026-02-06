package com.moloco.sdk.internal.publisher;

import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.errors.HISPj7KHQ7;
import kotlin.Unit;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import oOOO0O0O.oO0oO0Oo.C8241eyd3OXAZgV;
import oOOO0O0O.oO0oOoO0.C8365OooOo0;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@C8241eyd3OXAZgV(c = "com.moloco.sdk.internal.publisher.AdLoadImpl$startLoadJob$1$2$onLoadError$1", f = "AdLoad.kt", l = {}, m = "invokeSuspend")
public final class d$d$a$b extends SuspendLambda implements Function2<C8365OooOo0, C9872eyd3OXAZgV<? super Unit>, Object> {
    public int a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ SJowARcXwM f6314b;
    public final /* synthetic */ C6893OooOo0 c;
    public final /* synthetic */ HISPj7KHQ7 d;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public d$d$a$b(SJowARcXwM sJowARcXwM, C6893OooOo0 oooOo0, HISPj7KHQ7 hISPj7KHQ7, C9872eyd3OXAZgV<? super d$d$a$b> eyd3oxazgv) {
        super(2, eyd3oxazgv);
        this.f6314b = sJowARcXwM;
        this.c = oooOo0;
        this.d = hISPj7KHQ7;
    }

    @Nullable
    /* renamed from: a */
    public final Object invoke(@NotNull C8365OooOo0 oooOo0, @Nullable C9872eyd3OXAZgV<? super Unit> eyd3oxazgv) {
        return ((d$d$a$b) create(oooOo0, eyd3oxazgv)).invokeSuspend(Unit.INSTANCE);
    }

    @NotNull
    public final C9872eyd3OXAZgV<Unit> create(@Nullable Object obj, @NotNull C9872eyd3OXAZgV<?> eyd3oxazgv) {
        return new d$d$a$b(this.f6314b, this.c, this.d, eyd3oxazgv);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:4:0x0024, code lost:
        r1 = r1.DxDJysLV5r;
     */
    @org.jetbrains.annotations.Nullable
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r4) {
        /*
            r3 = this;
            kotlin.coroutines.intrinsics.CoroutineSingletons r0 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r0 = r3.a
            if (r0 != 0) goto L_0x0034
            kotlin.Wja3o2vx62.Wja3o2vx62(r4)
            com.moloco.sdk.internal.publisher.SJowARcXwM r4 = r3.f6314b
            r0 = 0
            r4.o0000o0O = r0
            com.moloco.sdk.internal.publisher.OooOo0 r0 = r3.c
            java.lang.String r4 = r4.o0000OO
            com.moloco.sdk.publisher.MolocoAdError$ErrorType r1 = com.moloco.sdk.publisher.MolocoAdError.ErrorType.AD_LOAD_FAILED
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.errors.HISPj7KHQ7 r2 = r3.d
            com.moloco.sdk.internal.OooO0oo r4 = com.moloco.sdk.internal.OooO.HISPj7KHQ7(r4, r1, r2)
            com.moloco.sdk.internal.publisher.SJowARcXwM r1 = r3.f6314b
            com.moloco.sdk.internal.ortb.model.OooO00o r2 = r1.o0000o
            com.moloco.sdk.internal.ortb.model.R7N8DF4OVS r1 = com.moloco.sdk.internal.publisher.SJowARcXwM.HISPj7KHQ7(r1, r2)
            if (r1 == 0) goto L_0x002b
            com.moloco.sdk.internal.ortb.model.SJowARcXwM r1 = r1.DxDJysLV5r
            if (r1 == 0) goto L_0x002b
            com.moloco.sdk.internal.ortb.model.OooOo0o r1 = r1.DxDJysLV5r
            goto L_0x002c
        L_0x002b:
            r1 = 0
        L_0x002c:
            com.moloco.sdk.internal.publisher.OooO0O0 r0 = (com.moloco.sdk.internal.publisher.OooO0O0) r0
            r0.HISPj7KHQ7(r4, r1)
            kotlin.Unit r4 = kotlin.Unit.INSTANCE
            return r4
        L_0x0034:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r0)
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.moloco.sdk.internal.publisher.d$d$a$b.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
