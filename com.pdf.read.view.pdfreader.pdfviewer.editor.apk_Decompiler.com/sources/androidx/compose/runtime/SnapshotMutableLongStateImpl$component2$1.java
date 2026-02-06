package androidx.compose.runtime;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.o00oO0o.o0OOO0o;

final class SnapshotMutableLongStateImpl$component2$1 extends Lambda implements Function1<Long, Unit> {
    final /* synthetic */ o0OOO0o this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public SnapshotMutableLongStateImpl$component2$1(o0OOO0o o0ooo0o) {
        super(1);
        this.this$0 = o0ooo0o;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke(((Number) obj).longValue());
        return Unit.INSTANCE;
    }

    public final void invoke(long j) {
        this.this$0.OooO0OO(j);
    }
}
