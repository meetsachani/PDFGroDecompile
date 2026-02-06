package kotlin.coroutines.intrinsics;

import kotlin.Wja3o2vx62;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function1;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oOo00OoO.C9869SJowARcXwM;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;

public final class IntrinsicsKt__IntrinsicsJvmKt$createCoroutineFromSuspendFunction$2 extends ContinuationImpl {
    final /* synthetic */ Function1<C9872eyd3OXAZgV<Object>, Object> $block;
    private int label;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public IntrinsicsKt__IntrinsicsJvmKt$createCoroutineFromSuspendFunction$2(C9872eyd3OXAZgV<Object> eyd3oxazgv, C9869SJowARcXwM sJowARcXwM, Function1<? super C9872eyd3OXAZgV<Object>, ? extends Object> function1) {
        super(eyd3oxazgv, sJowARcXwM);
        this.$block = function1;
        C8255OooO0o0.OooOO0O(eyd3oxazgv, "null cannot be cast to non-null type kotlin.coroutines.Continuation<kotlin.Any?>");
    }

    public Object invokeSuspend(Object obj) {
        int i = this.label;
        if (i == 0) {
            this.label = 1;
            Wja3o2vx62.Wja3o2vx62(obj);
            return this.$block.invoke(this);
        } else if (i == 1) {
            this.label = 2;
            Wja3o2vx62.Wja3o2vx62(obj);
            return obj;
        } else {
            throw new IllegalStateException("This coroutine had already completed".toString());
        }
    }
}
