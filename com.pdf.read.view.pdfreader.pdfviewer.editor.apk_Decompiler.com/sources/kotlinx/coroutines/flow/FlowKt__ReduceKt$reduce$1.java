package kotlinx.coroutines.flow;

import java.util.NoSuchElementException;
import kotlin.Wja3o2vx62;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.Ref$ObjectRef;
import oOOO0O0O.OoooOoo.C0810OooO0o;
import oOOO0O0O.oO0oO0Oo.C8241eyd3OXAZgV;
import oOOO0O0O.oO0oOoo.C8440Wja3o2vx62;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@C8241eyd3OXAZgV(c = "kotlinx.coroutines.flow.FlowKt__ReduceKt", f = "Reduce.kt", l = {18}, m = "reduce")
final class FlowKt__ReduceKt$reduce$1<S, T extends S> extends ContinuationImpl {
    Object L$0;
    int label;
    /* synthetic */ Object result;

    public FlowKt__ReduceKt$reduce$1(C9872eyd3OXAZgV<? super FlowKt__ReduceKt$reduce$1> eyd3oxazgv) {
        super(eyd3oxazgv);
    }

    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        FlowKt__ReduceKt$reduce$1 flowKt__ReduceKt$reduce$1;
        this.result = obj;
        int i = this.label | Integer.MIN_VALUE;
        this.label = i;
        if ((i & Integer.MIN_VALUE) != 0) {
            this.label = i - Integer.MIN_VALUE;
            flowKt__ReduceKt$reduce$1 = this;
        } else {
            flowKt__ReduceKt$reduce$1 = new FlowKt__ReduceKt$reduce$1(this);
        }
        Object obj2 = flowKt__ReduceKt$reduce$1.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = flowKt__ReduceKt$reduce$1.label;
        T t = C8440Wja3o2vx62.Wja3o2vx62;
        if (i2 == 0) {
            Ref$ObjectRef OooOOOO = C0810OooO0o.OooOOOO(obj2);
            OooOOOO.element = t;
            flowKt__ReduceKt$reduce$1.L$0 = OooOOOO;
            flowKt__ReduceKt$reduce$1.label = 1;
            throw null;
        } else if (i2 == 1) {
            Wja3o2vx62.Wja3o2vx62(obj2);
            T t2 = ((Ref$ObjectRef) flowKt__ReduceKt$reduce$1.L$0).element;
            if (t2 != t) {
                return t2;
            }
            throw new NoSuchElementException("Empty flow can't be reduced");
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }
}
