package androidx.compose.runtime;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.o00oO0o.o0ooOOo;

final class SnapshotMutableIntStateImpl$component2$1 extends Lambda implements Function1<Integer, Unit> {
    final /* synthetic */ o0ooOOo this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public SnapshotMutableIntStateImpl$component2$1(o0ooOOo o0ooooo) {
        super(1);
        this.this$0 = o0ooooo;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke(((Number) obj).intValue());
        return Unit.INSTANCE;
    }

    public final void invoke(int i) {
        this.this$0.OooO0OO(i);
    }
}
