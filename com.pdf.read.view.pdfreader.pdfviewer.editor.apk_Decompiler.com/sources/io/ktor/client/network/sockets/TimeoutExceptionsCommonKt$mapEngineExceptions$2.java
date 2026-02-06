package io.ktor.client.network.sockets;

import io.ktor.utils.io.DxDJysLV5r;
import kotlin.Unit;
import kotlin.Wja3o2vx62;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import oOOO0O0O.oO0O0oo0.C7736Wja3o2vx62;
import oOOO0O0O.oO0O0oo0.OooOO0;
import oOOO0O0O.oO0O0oo0.cWbN6pumKk;
import oOOO0O0O.oO0oO0Oo.C8241eyd3OXAZgV;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@C8241eyd3OXAZgV(c = "io.ktor.client.network.sockets.TimeoutExceptionsCommonKt$mapEngineExceptions$2", f = "TimeoutExceptionsCommon.kt", l = {63}, m = "invokeSuspend")
final class TimeoutExceptionsCommonKt$mapEngineExceptions$2 extends SuspendLambda implements Function2<OooOO0, C9872eyd3OXAZgV<? super Unit>, Object> {
    final /* synthetic */ cWbN6pumKk $output;
    final /* synthetic */ C7736Wja3o2vx62 $replacementChannel;
    int label;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public TimeoutExceptionsCommonKt$mapEngineExceptions$2(C7736Wja3o2vx62 wja3o2vx62, cWbN6pumKk cwbn6pumkk, C9872eyd3OXAZgV<? super TimeoutExceptionsCommonKt$mapEngineExceptions$2> eyd3oxazgv) {
        super(2, eyd3oxazgv);
        this.$replacementChannel = wja3o2vx62;
        this.$output = cwbn6pumkk;
    }

    @NotNull
    public final C9872eyd3OXAZgV<Unit> create(@Nullable Object obj, @NotNull C9872eyd3OXAZgV<?> eyd3oxazgv) {
        return new TimeoutExceptionsCommonKt$mapEngineExceptions$2(this.$replacementChannel, this.$output, eyd3oxazgv);
    }

    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        if (i == 0) {
            Wja3o2vx62.Wja3o2vx62(obj);
            C7736Wja3o2vx62 wja3o2vx62 = this.$replacementChannel;
            cWbN6pumKk cwbn6pumkk = this.$output;
            this.label = 1;
            if (DxDJysLV5r.DxDJysLV5r(wja3o2vx62, cwbn6pumkk, Long.MAX_VALUE, this) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else if (i == 1) {
            try {
                Wja3o2vx62.Wja3o2vx62(obj);
            } catch (Throwable th) {
                this.$replacementChannel.BsUTWEAMAI(th);
            }
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        return Unit.INSTANCE;
    }

    @Nullable
    public final Object invoke(@NotNull OooOO0 oooOO0, @Nullable C9872eyd3OXAZgV<? super Unit> eyd3oxazgv) {
        return ((TimeoutExceptionsCommonKt$mapEngineExceptions$2) create(oooOO0, eyd3oxazgv)).invokeSuspend(Unit.INSTANCE);
    }
}
