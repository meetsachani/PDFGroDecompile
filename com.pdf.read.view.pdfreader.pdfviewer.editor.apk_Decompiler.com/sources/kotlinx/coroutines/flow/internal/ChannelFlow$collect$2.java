package kotlinx.coroutines.flow.internal;

import kotlin.Unit;
import kotlin.Wja3o2vx62;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.flow.BsUTWEAMAI;
import oOOO0O0O.oO0oO0Oo.C8241eyd3OXAZgV;
import oOOO0O0O.oO0oOoO0.C8365OooOo0;
import oOOO0O0O.oO0oOoo0.C8510cWbN6pumKk;
import oOOO0O0O.oO0oOooo.C8525OooO0oO;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@C8241eyd3OXAZgV(c = "kotlinx.coroutines.flow.internal.ChannelFlow$collect$2", f = "ChannelFlow.kt", l = {119}, m = "invokeSuspend")
final class ChannelFlow$collect$2 extends SuspendLambda implements Function2<C8365OooOo0, C9872eyd3OXAZgV<? super Unit>, Object> {
    final /* synthetic */ C8510cWbN6pumKk $collector;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ HISPj7KHQ7 this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public ChannelFlow$collect$2(C8510cWbN6pumKk cwbn6pumkk, HISPj7KHQ7 hISPj7KHQ7, C9872eyd3OXAZgV<? super ChannelFlow$collect$2> eyd3oxazgv) {
        super(2, eyd3oxazgv);
        this.$collector = cwbn6pumkk;
        this.this$0 = hISPj7KHQ7;
    }

    @NotNull
    public final C9872eyd3OXAZgV<Unit> create(@Nullable Object obj, @NotNull C9872eyd3OXAZgV<?> eyd3oxazgv) {
        ChannelFlow$collect$2 channelFlow$collect$2 = new ChannelFlow$collect$2(this.$collector, this.this$0, eyd3oxazgv);
        channelFlow$collect$2.L$0 = obj;
        return channelFlow$collect$2;
    }

    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        if (i == 0) {
            Wja3o2vx62.Wja3o2vx62(obj);
            C8510cWbN6pumKk cwbn6pumkk = this.$collector;
            C8525OooO0oO SJowARcXwM = this.this$0.SJowARcXwM((C8365OooOo0) this.L$0);
            this.label = 1;
            Object OyIbF7L6XB = BsUTWEAMAI.OyIbF7L6XB(cwbn6pumkk, SJowARcXwM, true, this);
            if (OyIbF7L6XB != coroutineSingletons) {
                OyIbF7L6XB = Unit.INSTANCE;
            }
            if (OyIbF7L6XB == coroutineSingletons) {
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
    public final Object invoke(@NotNull C8365OooOo0 oooOo0, @Nullable C9872eyd3OXAZgV<? super Unit> eyd3oxazgv) {
        return ((ChannelFlow$collect$2) create(oooOo0, eyd3oxazgv)).invokeSuspend(Unit.INSTANCE);
    }
}
