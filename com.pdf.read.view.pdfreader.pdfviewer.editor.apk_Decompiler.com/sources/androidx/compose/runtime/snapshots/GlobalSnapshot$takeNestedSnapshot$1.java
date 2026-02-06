package androidx.compose.runtime.snapshots;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.o000000.R7N8DF4OVS;

final class GlobalSnapshot$takeNestedSnapshot$1 extends Lambda implements Function1<Wja3o2vx62, R7N8DF4OVS> {
    final /* synthetic */ Function1<Object, Unit> $readObserver;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public GlobalSnapshot$takeNestedSnapshot$1(Function1<Object, Unit> function1) {
        super(1);
        this.$readObserver = function1;
    }

    public final R7N8DF4OVS invoke(Wja3o2vx62 wja3o2vx62) {
        int R7N8DF4OVS;
        synchronized (eyd3OXAZgV.OooOOO()) {
            R7N8DF4OVS = eyd3OXAZgV.nextSnapshotId;
            eyd3OXAZgV.nextSnapshotId = R7N8DF4OVS + 1;
        }
        return new R7N8DF4OVS(R7N8DF4OVS, wja3o2vx62, this.$readObserver);
    }
}
