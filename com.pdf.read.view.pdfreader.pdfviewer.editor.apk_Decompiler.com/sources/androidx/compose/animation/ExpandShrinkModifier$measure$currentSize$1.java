package androidx.compose.animation;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.o000Ooo.C1488OyIbF7L6XB;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

final class ExpandShrinkModifier$measure$currentSize$1 extends Lambda implements Function1<EnterExitState, C1488OyIbF7L6XB> {
    final /* synthetic */ long $measuredSize;
    final /* synthetic */ SJowARcXwM this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public ExpandShrinkModifier$measure$currentSize$1(SJowARcXwM sJowARcXwM, long j) {
        super(1);
        this.this$0 = sJowARcXwM;
        this.$measuredSize = j;
    }

    public /* synthetic */ Object invoke(Object obj) {
        return new C1488OyIbF7L6XB(m24invokeYEO4UFw((EnterExitState) obj));
    }

    /* renamed from: invoke-YEO4UFw  reason: not valid java name */
    public final long m24invokeYEO4UFw(EnterExitState enterExitState) {
        C8255OooO0o0.OooOOO0(enterExitState, "it");
        return this.this$0.OooO0o0(enterExitState, this.$measuredSize);
    }
}
