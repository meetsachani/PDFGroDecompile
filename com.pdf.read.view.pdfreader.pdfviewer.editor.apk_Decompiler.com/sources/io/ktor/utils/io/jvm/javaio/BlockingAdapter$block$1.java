package io.ktor.utils.io.jvm.javaio;

import kotlin.Unit;
import kotlin.Wja3o2vx62;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import oOOO0O0O.oO0oO0Oo.C8241eyd3OXAZgV;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@C8241eyd3OXAZgV(c = "io.ktor.utils.io.jvm.javaio.BlockingAdapter$block$1", f = "Blocking.kt", l = {186}, m = "invokeSuspend")
final class BlockingAdapter$block$1 extends SuspendLambda implements Function1<C9872eyd3OXAZgV<? super Unit>, Object> {
    int label;
    final /* synthetic */ Wja3o2vx62 this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public BlockingAdapter$block$1(Wja3o2vx62 wja3o2vx62, C9872eyd3OXAZgV<? super BlockingAdapter$block$1> eyd3oxazgv) {
        super(1, eyd3oxazgv);
        this.this$0 = wja3o2vx62;
    }

    @NotNull
    public final C9872eyd3OXAZgV<Unit> create(@NotNull C9872eyd3OXAZgV<?> eyd3oxazgv) {
        return new BlockingAdapter$block$1(this.this$0, eyd3oxazgv);
    }

    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        if (i == 0) {
            Wja3o2vx62.Wja3o2vx62(obj);
            Wja3o2vx62 wja3o2vx62 = this.this$0;
            this.label = 1;
            if (wja3o2vx62.cWbN6pumKk(this) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else if (i == 1) {
            Wja3o2vx62.Wja3o2vx62(obj);
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        return Unit.INSTANCE;
    }

    @Nullable
    public final Object invoke(@Nullable C9872eyd3OXAZgV<? super Unit> eyd3oxazgv) {
        return ((BlockingAdapter$block$1) create(eyd3oxazgv)).invokeSuspend(Unit.INSTANCE);
    }
}
