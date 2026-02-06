package androidx.datastore.core;

import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function2;
import oOOO0O0O.oO0oO0Oo.C8241eyd3OXAZgV;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;

@C8241eyd3OXAZgV(c = "androidx.datastore.core.SingleProcessCoordinator", f = "SingleProcessCoordinator.kt", l = {50}, m = "tryLock")
final class SingleProcessCoordinator$tryLock$1<T> extends ContinuationImpl {
    Object L$0;
    boolean Z$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ OooO0O0 this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public SingleProcessCoordinator$tryLock$1(OooO0O0 oooO0O0, C9872eyd3OXAZgV<? super SingleProcessCoordinator$tryLock$1> eyd3oxazgv) {
        super(eyd3oxazgv);
        this.this$0 = oooO0O0;
    }

    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.BsUTWEAMAI((Function2) null, this);
    }
}
