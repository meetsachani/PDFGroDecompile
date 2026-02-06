package kotlinx.coroutines.flow;

import kotlin.coroutines.jvm.internal.ContinuationImpl;
import oOOO0O0O.oO0oO0Oo.C8241eyd3OXAZgV;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@C8241eyd3OXAZgV(c = "kotlinx.coroutines.flow.CancellableFlowImpl$collect$2", f = "Context.kt", l = {271}, m = "emit")
final class CancellableFlowImpl$collect$2$emit$1 extends ContinuationImpl {
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ eyd3OXAZgV this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public CancellableFlowImpl$collect$2$emit$1(eyd3OXAZgV eyd3oxazgv, C9872eyd3OXAZgV<? super CancellableFlowImpl$collect$2$emit$1> eyd3oxazgv2) {
        super(eyd3oxazgv2);
        this.this$0 = eyd3oxazgv;
    }

    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.emit((Object) null, this);
    }
}
