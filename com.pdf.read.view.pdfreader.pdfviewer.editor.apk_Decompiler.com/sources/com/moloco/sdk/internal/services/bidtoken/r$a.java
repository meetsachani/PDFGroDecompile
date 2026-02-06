package com.moloco.sdk.internal.services.bidtoken;

import kotlin.Result;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import oOOO0O0O.oO0oO0Oo.C8241eyd3OXAZgV;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@C8241eyd3OXAZgV(c = "com.moloco.sdk.internal.services.bidtoken.ClientBidTokenServiceImpl", f = "ClientBidTokenService.kt", l = {190}, m = "bidToken-0E7RQCE")
public final class r$a extends ContinuationImpl {
    public Object a;

    /* renamed from: b  reason: collision with root package name */
    public Object f6370b;
    public Object c;
    public Object d;
    public /* synthetic */ Object e;
    public final /* synthetic */ OooO0o f;
    public int g;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public r$a(OooO0o oooO0o, C9872eyd3OXAZgV<? super r$a> eyd3oxazgv) {
        super(eyd3oxazgv);
        this.f = oooO0o;
    }

    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.e = obj;
        this.g |= Integer.MIN_VALUE;
        Object HISPj7KHQ7 = this.f.HISPj7KHQ7((String) null, (DxDJysLV5r) null, this);
        return HISPj7KHQ7 == CoroutineSingletons.COROUTINE_SUSPENDED ? HISPj7KHQ7 : Result.m4390boximpl(HISPj7KHQ7);
    }
}
