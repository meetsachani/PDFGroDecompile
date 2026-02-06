package androidx.compose.runtime;

import kotlin.coroutines.jvm.internal.ContinuationImpl;
import oOOO0O0O.o00oO0o.Oooo0;
import oOOO0O0O.o00oO0o.o000oOoO;
import oOOO0O0O.oO0oO0Oo.C8241eyd3OXAZgV;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;

@C8241eyd3OXAZgV(c = "androidx.compose.runtime.Recomposer", f = "Recomposer.kt", l = {921, 928}, m = "runFrameLoop")
final class Recomposer$runFrameLoop$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ C0347OooO0o0 this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public Recomposer$runFrameLoop$1(C0347OooO0o0 oooO0o0, C9872eyd3OXAZgV<? super Recomposer$runFrameLoop$1> eyd3oxazgv) {
        super(eyd3oxazgv);
        this.this$0 = oooO0o0;
    }

    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return C0347OooO0o0.OooOooo(this.this$0, (Oooo0) null, (o000oOoO) null, this);
    }
}
