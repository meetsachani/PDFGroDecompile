package androidx.compose.runtime;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.o00oO0o.o0OO00O;

final class SnapshotMutableStateImpl$component2$1 extends Lambda implements Function1<Object, Unit> {
    final /* synthetic */ o0OO00O this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public SnapshotMutableStateImpl$component2$1(o0OO00O o0oo00o) {
        super(1);
        this.this$0 = o0oo00o;
    }

    public final void invoke(Object obj) {
        this.this$0.setValue(obj);
    }
}
