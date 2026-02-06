package kotlinx.coroutines.channels;

import kotlin.Result;
import kotlin.Unit;
import kotlin.Wja3o2vx62;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import oOOO0O0O.oO0oO0Oo.C8241eyd3OXAZgV;
import oOOO0O0O.oO0oOoO0.C8365OooOo0;
import oOOO0O0O.oO0oOooo.C8526OooO0oo;
import oOOO0O0O.oO0oOooo.C8528OyIbF7L6XB;
import oOOO0O0O.oO0oOooo.C8532cWbN6pumKk;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@C8241eyd3OXAZgV(c = "kotlinx.coroutines.channels.ChannelsKt__ChannelsKt$trySendBlocking$2", f = "Channels.kt", l = {39}, m = "invokeSuspend")
final class ChannelsKt__ChannelsKt$trySendBlocking$2 extends SuspendLambda implements Function2<C8365OooOo0, C9872eyd3OXAZgV<? super C8528OyIbF7L6XB>, Object> {
    final /* synthetic */ Object $element;
    final /* synthetic */ C8526OooO0oo $this_trySendBlocking;
    private /* synthetic */ Object L$0;
    int label;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public ChannelsKt__ChannelsKt$trySendBlocking$2(C8526OooO0oo oooO0oo, Object obj, C9872eyd3OXAZgV<? super ChannelsKt__ChannelsKt$trySendBlocking$2> eyd3oxazgv) {
        super(2, eyd3oxazgv);
        this.$this_trySendBlocking = oooO0oo;
        this.$element = obj;
    }

    @NotNull
    public final C9872eyd3OXAZgV<Unit> create(@Nullable Object obj, @NotNull C9872eyd3OXAZgV<?> eyd3oxazgv) {
        ChannelsKt__ChannelsKt$trySendBlocking$2 channelsKt__ChannelsKt$trySendBlocking$2 = new ChannelsKt__ChannelsKt$trySendBlocking$2(this.$this_trySendBlocking, this.$element, eyd3oxazgv);
        channelsKt__ChannelsKt$trySendBlocking$2.L$0 = obj;
        return channelsKt__ChannelsKt$trySendBlocking$2;
    }

    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        Object obj2;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        if (i == 0) {
            Wja3o2vx62.Wja3o2vx62(obj);
            C8365OooOo0 oooOo0 = (C8365OooOo0) this.L$0;
            C8526OooO0oo oooO0oo = this.$this_trySendBlocking;
            Object obj3 = this.$element;
            this.label = 1;
            if (oooO0oo.OooO0Oo(obj3, this) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else if (i == 1) {
            try {
                Wja3o2vx62.Wja3o2vx62(obj);
            } catch (Throwable th) {
                obj2 = Result.m4391constructorimpl(Wja3o2vx62.HISPj7KHQ7(th));
            }
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        obj2 = Result.m4391constructorimpl(Unit.INSTANCE);
        return new C8528OyIbF7L6XB(Result.m4398isSuccessimpl(obj2) ? Unit.INSTANCE : new C8532cWbN6pumKk(Result.m4394exceptionOrNullimpl(obj2)));
    }

    @Nullable
    public final Object invoke(@NotNull C8365OooOo0 oooOo0, @Nullable C9872eyd3OXAZgV<? super C8528OyIbF7L6XB> eyd3oxazgv) {
        return ((ChannelsKt__ChannelsKt$trySendBlocking$2) create(oooOo0, eyd3oxazgv)).invokeSuspend(Unit.INSTANCE);
    }
}
