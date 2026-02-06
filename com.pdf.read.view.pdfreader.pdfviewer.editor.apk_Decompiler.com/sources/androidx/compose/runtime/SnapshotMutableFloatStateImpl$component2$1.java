package androidx.compose.runtime;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.o00oO0o.o00oO0O;

final class SnapshotMutableFloatStateImpl$component2$1 extends Lambda implements Function1<Float, Unit> {
    final /* synthetic */ o00oO0O this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public SnapshotMutableFloatStateImpl$component2$1(o00oO0O o00oo0o) {
        super(1);
        this.this$0 = o00oo0o;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke(((Number) obj).floatValue());
        return Unit.INSTANCE;
    }

    public final void invoke(float f) {
        this.this$0.OooO0OO(f);
    }
}
