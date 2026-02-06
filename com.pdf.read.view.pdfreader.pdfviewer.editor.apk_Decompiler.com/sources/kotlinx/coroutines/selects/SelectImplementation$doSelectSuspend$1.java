package kotlinx.coroutines.selects;

import kotlin.coroutines.jvm.internal.ContinuationImpl;
import oOOO0O0O.oO0oO0Oo.C8241eyd3OXAZgV;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@C8241eyd3OXAZgV(c = "kotlinx.coroutines.selects.SelectImplementation", f = "Select.kt", l = {438, 441}, m = "doSelectSuspend")
final class SelectImplementation$doSelectSuspend$1 extends ContinuationImpl {
    Object L$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ Wja3o2vx62 this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public SelectImplementation$doSelectSuspend$1(Wja3o2vx62 wja3o2vx62, C9872eyd3OXAZgV<? super SelectImplementation$doSelectSuspend$1> eyd3oxazgv) {
        super(eyd3oxazgv);
        this.this$0 = wja3o2vx62;
    }

    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        Wja3o2vx62 wja3o2vx62 = this.this$0;
        int i = Wja3o2vx62.o0000OO0;
        return wja3o2vx62.OyIbF7L6XB(this);
    }
}
