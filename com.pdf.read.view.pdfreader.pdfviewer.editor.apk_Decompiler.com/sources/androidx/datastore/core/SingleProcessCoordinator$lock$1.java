package androidx.datastore.core;

import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function1;
import oOOO0O0O.oO0oO0Oo.C8241eyd3OXAZgV;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;

@C8241eyd3OXAZgV(c = "androidx.datastore.core.SingleProcessCoordinator", f = "SingleProcessCoordinator.kt", l = {66, 41}, m = "lock")
final class SingleProcessCoordinator$lock$1<T> extends ContinuationImpl {
    Object L$0;
    Object L$1;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ OooO0O0 this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public SingleProcessCoordinator$lock$1(OooO0O0 oooO0O0, C9872eyd3OXAZgV<? super SingleProcessCoordinator$lock$1> eyd3oxazgv) {
        super(eyd3oxazgv);
        this.this$0 = oooO0O0;
    }

    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.HISPj7KHQ7((Function1) null, this);
    }
}
