package kotlinx.coroutines.flow;

import kotlin.Wja3o2vx62;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.Ref$IntRef;
import oOOO0O0O.oO0oO0Oo.C8241eyd3OXAZgV;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@C8241eyd3OXAZgV(c = "kotlinx.coroutines.flow.FlowKt__CountKt", f = "Count.kt", l = {25}, m = "count")
final class FlowKt__CountKt$count$3<T> extends ContinuationImpl {
    Object L$0;
    int label;
    /* synthetic */ Object result;

    public FlowKt__CountKt$count$3(C9872eyd3OXAZgV<? super FlowKt__CountKt$count$3> eyd3oxazgv) {
        super(eyd3oxazgv);
    }

    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        FlowKt__CountKt$count$3 flowKt__CountKt$count$3;
        this.result = obj;
        int i = this.label | Integer.MIN_VALUE;
        this.label = i;
        if ((i & Integer.MIN_VALUE) != 0) {
            this.label = i - Integer.MIN_VALUE;
            flowKt__CountKt$count$3 = this;
        } else {
            flowKt__CountKt$count$3 = new FlowKt__CountKt$count$3(this);
        }
        Object obj2 = flowKt__CountKt$count$3.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = flowKt__CountKt$count$3.label;
        if (i2 == 0) {
            Wja3o2vx62.Wja3o2vx62(obj2);
            flowKt__CountKt$count$3.L$0 = new Ref$IntRef();
            flowKt__CountKt$count$3.label = 1;
            throw null;
        } else if (i2 == 1) {
            Wja3o2vx62.Wja3o2vx62(obj2);
            return new Integer(((Ref$IntRef) flowKt__CountKt$count$3.L$0).element);
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }
}
