package kotlinx.coroutines;

import java.util.concurrent.CancellationException;
import kotlin.Unit;
import kotlin.Wja3o2vx62;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import oOOO0O0O.o00O0O.SJowARcXwM;
import oOOO0O0O.oO0oO0Oo.C8241eyd3OXAZgV;
import oOOO0O0O.oO0oOoO0.C8365OooOo0;
import oOOO0O0O.oO0oOoO0.o0OO00O;
import oOOO0O0O.oOo00OoO.C9869SJowARcXwM;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@C8241eyd3OXAZgV(c = "kotlinx.coroutines.InterruptibleKt$runInterruptible$2", f = "Interruptible.kt", l = {}, m = "invokeSuspend")
final class InterruptibleKt$runInterruptible$2 extends SuspendLambda implements Function2<C8365OooOo0, C9872eyd3OXAZgV<Object>, Object> {
    final /* synthetic */ Function0<Object> $block;
    private /* synthetic */ Object L$0;
    int label;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public InterruptibleKt$runInterruptible$2(Function0<Object> function0, C9872eyd3OXAZgV<? super InterruptibleKt$runInterruptible$2> eyd3oxazgv) {
        super(2, eyd3oxazgv);
        this.$block = function0;
    }

    @NotNull
    public final C9872eyd3OXAZgV<Unit> create(@Nullable Object obj, @NotNull C9872eyd3OXAZgV<?> eyd3oxazgv) {
        InterruptibleKt$runInterruptible$2 interruptibleKt$runInterruptible$2 = new InterruptibleKt$runInterruptible$2(this.$block, eyd3oxazgv);
        interruptibleKt$runInterruptible$2.L$0 = obj;
        return interruptibleKt$runInterruptible$2;
    }

    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        o0OO00O o0oo00o;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (this.label == 0) {
            Wja3o2vx62.Wja3o2vx62(obj);
            C9869SJowARcXwM coroutineContext = ((C8365OooOo0) this.L$0).getCoroutineContext();
            Function0<Object> function0 = this.$block;
            try {
                o0oo00o = new o0OO00O(SJowARcXwM.OooOOOO(coroutineContext));
                o0oo00o.eyd3OXAZgV();
                Object invoke = function0.invoke();
                o0oo00o.HISPj7KHQ7();
                return invoke;
            } catch (InterruptedException e) {
                throw new CancellationException("Blocking call was interrupted due to parent cancellation").initCause(e);
            } catch (Throwable th) {
                o0oo00o.HISPj7KHQ7();
                throw th;
            }
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    @Nullable
    public final Object invoke(@NotNull C8365OooOo0 oooOo0, @Nullable C9872eyd3OXAZgV<Object> eyd3oxazgv) {
        return ((InterruptibleKt$runInterruptible$2) create(oooOo0, eyd3oxazgv)).invokeSuspend(Unit.INSTANCE);
    }
}
