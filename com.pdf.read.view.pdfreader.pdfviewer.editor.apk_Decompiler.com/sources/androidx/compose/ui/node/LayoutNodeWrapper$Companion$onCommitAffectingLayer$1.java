package androidx.compose.ui.node;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.o0000OOo.C1206OooOOoo;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

final class LayoutNodeWrapper$Companion$onCommitAffectingLayer$1 extends Lambda implements Function1<R7N8DF4OVS, Unit> {
    public static final LayoutNodeWrapper$Companion$onCommitAffectingLayer$1 INSTANCE = new LayoutNodeWrapper$Companion$onCommitAffectingLayer$1();

    public LayoutNodeWrapper$Companion$onCommitAffectingLayer$1() {
        super(1);
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke((R7N8DF4OVS) obj);
        return Unit.INSTANCE;
    }

    public final void invoke(R7N8DF4OVS r7n8df4ovs) {
        C8255OooO0o0.OooOOO0(r7n8df4ovs, "wrapper");
        C1206OooOOoo o0ooOO0 = r7n8df4ovs.o0ooOO0();
        if (o0ooOO0 != null) {
            o0ooOO0.invalidate();
        }
    }
}
