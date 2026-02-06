package com.moloco.sdk.acm.http;

import com.moloco.sdk.acm.eventprocessing.Wja3o2vx62;
import kotlin.Result;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function1;
import oOOO0O0O.oO0oO0Oo.C8241eyd3OXAZgV;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@C8241eyd3OXAZgV(c = "com.moloco.sdk.acm.http.PostMetricsRequestImpl", f = "PostMetricsRequest.kt", l = {54}, m = "execute-0E7RQCE")
public final class f$a extends ContinuationImpl {
    public /* synthetic */ Object a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ eyd3OXAZgV f4153b;
    public int c;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public f$a(eyd3OXAZgV eyd3oxazgv, C9872eyd3OXAZgV<? super f$a> eyd3oxazgv2) {
        super(eyd3oxazgv2);
        this.f4153b = eyd3oxazgv;
    }

    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.a = obj;
        this.c |= Integer.MIN_VALUE;
        Object Wja3o2vx62 = this.f4153b.Wja3o2vx62((Wja3o2vx62) null, (Function1) null, this);
        return Wja3o2vx62 == CoroutineSingletons.COROUTINE_SUSPENDED ? Wja3o2vx62 : Result.m4390boximpl(Wja3o2vx62);
    }
}
