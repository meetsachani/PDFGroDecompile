package androidx.navigation;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref$BooleanRef;
import oOOO0O0O.oO0oO0.OooO0o;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

final class NavController$executePopOperations$1 extends Lambda implements Function1<eyd3OXAZgV, Unit> {
    final /* synthetic */ Ref$BooleanRef $popped;
    final /* synthetic */ Ref$BooleanRef $receivedPop;
    final /* synthetic */ boolean $saveState;
    final /* synthetic */ OooO0o $savedState;
    final /* synthetic */ BsUTWEAMAI this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public NavController$executePopOperations$1(Ref$BooleanRef ref$BooleanRef, Ref$BooleanRef ref$BooleanRef2, BsUTWEAMAI bsUTWEAMAI, boolean z, OooO0o oooO0o) {
        super(1);
        this.$receivedPop = ref$BooleanRef;
        this.$popped = ref$BooleanRef2;
        this.this$0 = bsUTWEAMAI;
        this.$saveState = z;
        this.$savedState = oooO0o;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke((eyd3OXAZgV) obj);
        return Unit.INSTANCE;
    }

    public final void invoke(eyd3OXAZgV eyd3oxazgv) {
        C8255OooO0o0.OooOOO0(eyd3oxazgv, "entry");
        this.$receivedPop.element = true;
        this.$popped.element = true;
        this.this$0.OooOo(eyd3oxazgv, this.$saveState, this.$savedState);
    }
}
