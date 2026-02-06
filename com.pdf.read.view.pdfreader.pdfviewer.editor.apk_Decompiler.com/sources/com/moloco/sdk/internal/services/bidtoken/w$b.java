package com.moloco.sdk.internal.services.bidtoken;

import kotlin.coroutines.jvm.internal.ContinuationImpl;
import oOOO0O0O.oO0oO0Oo.C8241eyd3OXAZgV;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@C8241eyd3OXAZgV(c = "com.moloco.sdk.internal.services.bidtoken.ServerBidTokenCacheImpl", f = "ServerBidTokenCache.kt", l = {62}, m = "tokenStatus")
public final class w$b extends ContinuationImpl {
    public Object a;

    /* renamed from: b  reason: collision with root package name */
    public /* synthetic */ Object f6371b;
    public final /* synthetic */ OooO c;
    public int d;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public w$b(OooO oooO, C9872eyd3OXAZgV<? super w$b> eyd3oxazgv) {
        super(eyd3oxazgv);
        this.c = oooO;
    }

    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.f6371b = obj;
        this.d |= Integer.MIN_VALUE;
        return this.c.HISPj7KHQ7(this);
    }
}
