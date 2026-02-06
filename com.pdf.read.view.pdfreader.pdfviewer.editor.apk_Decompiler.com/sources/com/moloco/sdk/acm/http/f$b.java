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

@C8241eyd3OXAZgV(c = "com.moloco.sdk.acm.http.PostMetricsRequestImpl", f = "PostMetricsRequest.kt", l = {133, 82}, m = "makeMetricsRequest-BWLJW6A")
public final class f$b extends ContinuationImpl {
    public Object a;

    /* renamed from: b  reason: collision with root package name */
    public Object f4154b;
    public /* synthetic */ Object c;
    public final /* synthetic */ eyd3OXAZgV d;
    public int e;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public f$b(eyd3OXAZgV eyd3oxazgv, C9872eyd3OXAZgV<? super f$b> eyd3oxazgv2) {
        super(eyd3oxazgv2);
        this.d = eyd3oxazgv;
    }

    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.c = obj;
        this.e |= Integer.MIN_VALUE;
        Object HISPj7KHQ7 = this.d.HISPj7KHQ7(0, (Wja3o2vx62) null, (Function1) null, this);
        return HISPj7KHQ7 == CoroutineSingletons.COROUTINE_SUSPENDED ? HISPj7KHQ7 : Result.m4390boximpl(HISPj7KHQ7);
    }
}
