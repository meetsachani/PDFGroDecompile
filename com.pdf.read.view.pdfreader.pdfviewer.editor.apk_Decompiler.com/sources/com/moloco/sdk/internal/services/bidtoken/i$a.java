package com.moloco.sdk.internal.services.bidtoken;

import com.moloco.sdk.publisher.MolocoBidTokenListener;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import oOOO0O0O.oO0oO0Oo.C8241eyd3OXAZgV;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@C8241eyd3OXAZgV(c = "com.moloco.sdk.internal.services.bidtoken.BidTokenHandlerImpl", f = "BidTokenHandler.kt", l = {59}, m = "handleBidTokenRequest")
public final class i$a extends ContinuationImpl {
    public Object a;

    /* renamed from: b  reason: collision with root package name */
    public Object f6368b;
    public long c;
    public /* synthetic */ Object d;
    public final /* synthetic */ cWbN6pumKk e;
    public int f;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public i$a(cWbN6pumKk cwbn6pumkk, C9872eyd3OXAZgV<? super i$a> eyd3oxazgv) {
        super(eyd3oxazgv);
        this.e = cwbn6pumkk;
    }

    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.d = obj;
        this.f |= Integer.MIN_VALUE;
        return this.e.HISPj7KHQ7((MolocoBidTokenListener) null, this);
    }
}
