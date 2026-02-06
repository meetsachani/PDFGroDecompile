package androidx.compose.animation;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.o000Ooo.C1492cWbN6pumKk;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

final class ExpandShrinkModifier$measure$offsetDelta$2 extends Lambda implements Function1<EnterExitState, C1492cWbN6pumKk> {
    final /* synthetic */ long $measuredSize;
    final /* synthetic */ SJowARcXwM this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public ExpandShrinkModifier$measure$offsetDelta$2(SJowARcXwM sJowARcXwM, long j) {
        super(1);
        this.this$0 = sJowARcXwM;
        this.$measuredSize = j;
    }

    public /* synthetic */ Object invoke(Object obj) {
        return new C1492cWbN6pumKk(m25invokeBjo55l4((EnterExitState) obj));
    }

    /* renamed from: invoke-Bjo55l4  reason: not valid java name */
    public final long m25invokeBjo55l4(EnterExitState enterExitState) {
        C8255OooO0o0.OooOOO0(enterExitState, "it");
        return this.this$0.OooO0o(enterExitState, this.$measuredSize);
    }
}
