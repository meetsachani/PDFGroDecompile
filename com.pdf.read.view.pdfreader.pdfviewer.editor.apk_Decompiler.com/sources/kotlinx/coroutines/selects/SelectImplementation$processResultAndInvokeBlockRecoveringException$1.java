package kotlinx.coroutines.selects;

import kotlin.Wja3o2vx62;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import oOOO0O0O.oO0oO0Oo.C8241eyd3OXAZgV;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@C8241eyd3OXAZgV(c = "kotlinx.coroutines.selects.SelectImplementation", f = "Select.kt", l = {712}, m = "processResultAndInvokeBlockRecoveringException")
final class SelectImplementation$processResultAndInvokeBlockRecoveringException$1 extends ContinuationImpl {
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ Wja3o2vx62 this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public SelectImplementation$processResultAndInvokeBlockRecoveringException$1(Wja3o2vx62 wja3o2vx62, C9872eyd3OXAZgV<? super SelectImplementation$processResultAndInvokeBlockRecoveringException$1> eyd3oxazgv) {
        super(eyd3oxazgv);
        this.this$0 = wja3o2vx62;
    }

    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        SelectImplementation$processResultAndInvokeBlockRecoveringException$1 selectImplementation$processResultAndInvokeBlockRecoveringException$1;
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        Wja3o2vx62 wja3o2vx62 = this.this$0;
        int i = Wja3o2vx62.o0000OO0;
        wja3o2vx62.getClass();
        int i2 = this.label;
        if ((i2 & Integer.MIN_VALUE) != 0) {
            this.label = i2 - Integer.MIN_VALUE;
            selectImplementation$processResultAndInvokeBlockRecoveringException$1 = this;
        } else {
            selectImplementation$processResultAndInvokeBlockRecoveringException$1 = new SelectImplementation$processResultAndInvokeBlockRecoveringException$1(wja3o2vx62, this);
        }
        Object obj2 = selectImplementation$processResultAndInvokeBlockRecoveringException$1.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = selectImplementation$processResultAndInvokeBlockRecoveringException$1.label;
        if (i3 == 0) {
            Wja3o2vx62.Wja3o2vx62(obj2);
            throw null;
        } else if (i3 == 1) {
            Wja3o2vx62.Wja3o2vx62(obj2);
            return obj2;
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }
}
