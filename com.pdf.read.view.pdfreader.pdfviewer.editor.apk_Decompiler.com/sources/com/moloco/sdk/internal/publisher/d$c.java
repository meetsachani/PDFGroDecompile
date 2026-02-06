package com.moloco.sdk.internal.publisher;

import kotlin.coroutines.jvm.internal.ContinuationImpl;
import oOOO0O0O.oO0oO0Oo.C8241eyd3OXAZgV;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@C8241eyd3OXAZgV(c = "com.moloco.sdk.internal.publisher.AdLoadImpl", f = "AdLoad.kt", l = {158}, m = "processBidResponse")
public final class d$c extends ContinuationImpl {
    public Object a;

    /* renamed from: b  reason: collision with root package name */
    public /* synthetic */ Object f6311b;
    public final /* synthetic */ SJowARcXwM c;
    public int d;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public d$c(SJowARcXwM sJowARcXwM, C9872eyd3OXAZgV<? super d$c> eyd3oxazgv) {
        super(eyd3oxazgv);
        this.c = sJowARcXwM;
    }

    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.f6311b = obj;
        this.d |= Integer.MIN_VALUE;
        return SJowARcXwM.Wja3o2vx62(this.c, (String) null, this);
    }
}
