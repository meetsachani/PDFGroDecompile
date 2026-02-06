package com.moloco.sdk.internal.services.bidtoken;

import kotlin.Unit;
import kotlin.Wja3o2vx62;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import oOOO0O0O.oO0oO0Oo.C8241eyd3OXAZgV;
import oOOO0O0O.oO0oOoO0.C8365OooOo0;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@C8241eyd3OXAZgV(c = "com.moloco.sdk.internal.services.bidtoken.ServerBidTokenServiceImpl$refreshTokenAsyncOnExpiry$1", f = "ServerBidTokenService.kt", l = {107}, m = "invokeSuspend")
public final class z$d extends SuspendLambda implements Function2<C8365OooOo0, C9872eyd3OXAZgV<? super Unit>, Object> {
    public int a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ OooOO0 f6376b;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public z$d(OooOO0 oooOO0, C9872eyd3OXAZgV<? super z$d> eyd3oxazgv) {
        super(2, eyd3oxazgv);
        this.f6376b = oooOO0;
    }

    @Nullable
    /* renamed from: a */
    public final Object invoke(@NotNull C8365OooOo0 oooOo0, @Nullable C9872eyd3OXAZgV<? super Unit> eyd3oxazgv) {
        return ((z$d) create(oooOo0, eyd3oxazgv)).invokeSuspend(Unit.INSTANCE);
    }

    @NotNull
    public final C9872eyd3OXAZgV<Unit> create(@Nullable Object obj, @NotNull C9872eyd3OXAZgV<?> eyd3oxazgv) {
        return new z$d(this.f6376b, eyd3oxazgv);
    }

    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.a;
        if (i == 0) {
            Wja3o2vx62.Wja3o2vx62(obj);
            this.f6376b.getClass();
            OooOO0.DxDJysLV5r("[Thread: " + Thread.currentThread().getName() + "] Fetching token from server");
            OooOO0 oooOO0 = this.f6376b;
            OyIbF7L6XB oyIbF7L6XB = eyd3OXAZgV.Wja3o2vx62;
            this.a = 1;
            if (oooOO0.HISPj7KHQ7(oyIbF7L6XB, true, true, this) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else if (i == 1) {
            Wja3o2vx62.Wja3o2vx62(obj);
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        this.f6376b.getClass();
        OooOO0.DxDJysLV5r("[Thread: " + Thread.currentThread().getName() + "] Finished fetching token from server");
        return Unit.INSTANCE;
    }
}
