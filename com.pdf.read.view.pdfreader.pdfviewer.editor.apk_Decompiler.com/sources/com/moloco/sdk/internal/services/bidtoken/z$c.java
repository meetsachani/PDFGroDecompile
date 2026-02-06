package com.moloco.sdk.internal.services.bidtoken;

import com.moloco.sdk.internal.C6861OooOO0o;
import com.moloco.sdk.internal.OooOOO0;
import kotlin.Unit;
import kotlin.Wja3o2vx62;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import oOOO0O0O.oO0oO0Oo.C8241eyd3OXAZgV;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@C8241eyd3OXAZgV(c = "com.moloco.sdk.internal.services.bidtoken.ServerBidTokenServiceImpl$fetchServerBidToken$bidTokenComponents$1", f = "ServerBidTokenService.kt", l = {174}, m = "invokeSuspend")
public final class z$c extends SuspendLambda implements Function1<C9872eyd3OXAZgV<? super Unit>, Object> {
    public int a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ OooOO0 f6375b;
    public final /* synthetic */ OooOOO0 c;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public z$c(OooOO0 oooOO0, OooOOO0 oooOOO0, C9872eyd3OXAZgV<? super z$c> eyd3oxazgv) {
        super(1, eyd3oxazgv);
        this.f6375b = oooOO0;
        this.c = oooOOO0;
    }

    @Nullable
    /* renamed from: a */
    public final Object invoke(@Nullable C9872eyd3OXAZgV<? super Unit> eyd3oxazgv) {
        return ((z$c) create(eyd3oxazgv)).invokeSuspend(Unit.INSTANCE);
    }

    @NotNull
    public final C9872eyd3OXAZgV<Unit> create(@NotNull C9872eyd3OXAZgV<?> eyd3oxazgv) {
        return new z$c(this.f6375b, this.c, eyd3oxazgv);
    }

    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.a;
        if (i == 0) {
            Wja3o2vx62.Wja3o2vx62(obj);
            this.a = 1;
            if (this.f6375b.eyd3OXAZgV.Wja3o2vx62((OyIbF7L6XB) ((C6861OooOO0o) this.c).HISPj7KHQ7, this) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else if (i == 1) {
            Wja3o2vx62.Wja3o2vx62(obj);
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        return Unit.INSTANCE;
    }
}
