package io.ktor.util.pipeline;

import kotlin.Unit;
import kotlin.Wja3o2vx62;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import oOOO0O0O.oO0O0oOo.C7729Wja3o2vx62;
import oOOO0O0O.oO0oO0Oo.C8241eyd3OXAZgV;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@C8241eyd3OXAZgV(c = "io.ktor.util.pipeline.PipelineKt$execute$2", f = "Pipeline.kt", l = {478}, m = "invokeSuspend")
public final class PipelineKt$execute$2 extends SuspendLambda implements Function1<C9872eyd3OXAZgV<? super Unit>, Object> {
    final /* synthetic */ Object $context;
    final /* synthetic */ C7729Wja3o2vx62 $this_execute;
    int label;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public PipelineKt$execute$2(C7729Wja3o2vx62 wja3o2vx62, Object obj, C9872eyd3OXAZgV<? super PipelineKt$execute$2> eyd3oxazgv) {
        super(1, eyd3oxazgv);
        this.$this_execute = wja3o2vx62;
        this.$context = obj;
    }

    @NotNull
    public final C9872eyd3OXAZgV<Unit> create(@NotNull C9872eyd3OXAZgV<?> eyd3oxazgv) {
        return new PipelineKt$execute$2(this.$this_execute, this.$context, eyd3oxazgv);
    }

    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        if (i == 0) {
            Wja3o2vx62.Wja3o2vx62(obj);
            C7729Wja3o2vx62 wja3o2vx62 = this.$this_execute;
            Object obj2 = this.$context;
            Unit unit = Unit.INSTANCE;
            this.label = 1;
            if (wja3o2vx62.HISPj7KHQ7(obj2, unit, this) == coroutineSingletons) {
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
        return ((PipelineKt$execute$2) create(eyd3oxazgv)).invokeSuspend(Unit.INSTANCE);
    }
}
