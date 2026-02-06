package com.moloco.sdk.acm.eventprocessing;

import kotlin.Result;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import oOOO0O0O.oO0oO0Oo.C8241eyd3OXAZgV;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@C8241eyd3OXAZgV(c = "com.moloco.sdk.acm.eventprocessing.RequestAndPurgeDBImpl", f = "RequestAndPurgeDB.kt", l = {38, 48}, m = "invoke-IoAF18A")
public final class k$a extends ContinuationImpl {
    public Object a;

    /* renamed from: b  reason: collision with root package name */
    public /* synthetic */ Object f4147b;
    public final /* synthetic */ R7N8DF4OVS c;
    public int d;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public k$a(R7N8DF4OVS r7n8df4ovs, C9872eyd3OXAZgV<? super k$a> eyd3oxazgv) {
        super(eyd3oxazgv);
        this.c = r7n8df4ovs;
    }

    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.f4147b = obj;
        this.d |= Integer.MIN_VALUE;
        Object HISPj7KHQ7 = this.c.HISPj7KHQ7(this);
        return HISPj7KHQ7 == CoroutineSingletons.COROUTINE_SUSPENDED ? HISPj7KHQ7 : Result.m4390boximpl(HISPj7KHQ7);
    }
}
