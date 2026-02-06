package com.moloco.sdk.internal.publisher;

import kotlin.coroutines.jvm.internal.ContinuationImpl;
import oOOO0O0O.oO0oO0Oo.C8241eyd3OXAZgV;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@C8241eyd3OXAZgV(c = "com.moloco.sdk.internal.publisher.BidLoader", f = "BidLoader.kt", l = {71}, m = "parseBidResponse")
public final class o$c extends ContinuationImpl {
    public Object a;

    /* renamed from: b  reason: collision with root package name */
    public /* synthetic */ Object f6346b;
    public final /* synthetic */ OooOOO c;
    public int d;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public o$c(OooOOO oooOOO, C9872eyd3OXAZgV<? super o$c> eyd3oxazgv) {
        super(eyd3oxazgv);
        this.c = oooOOO;
    }

    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.f6346b = obj;
        this.d |= Integer.MIN_VALUE;
        return this.c.eyd3OXAZgV((String) null, (String) null, this);
    }
}
