package androidx.compose.runtime;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.o00oO0o.oo000o;

final class SnapshotMutableDoubleStateImpl$component2$1 extends Lambda implements Function1<Double, Unit> {
    final /* synthetic */ oo000o this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public SnapshotMutableDoubleStateImpl$component2$1(oo000o oo000o) {
        super(1);
        this.this$0 = oo000o;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke(((Number) obj).doubleValue());
        return Unit.INSTANCE;
    }

    public final void invoke(double d) {
        this.this$0.OooO0OO(d);
    }
}
