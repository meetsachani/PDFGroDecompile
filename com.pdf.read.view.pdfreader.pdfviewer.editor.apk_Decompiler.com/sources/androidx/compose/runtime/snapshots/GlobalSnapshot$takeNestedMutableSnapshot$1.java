package androidx.compose.runtime.snapshots;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.o000000.Wja3o2vx62;

final class GlobalSnapshot$takeNestedMutableSnapshot$1 extends Lambda implements Function1<Wja3o2vx62, Wja3o2vx62> {
    final /* synthetic */ Function1<Object, Unit> $readObserver;
    final /* synthetic */ Function1<Object, Unit> $writeObserver;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public GlobalSnapshot$takeNestedMutableSnapshot$1(Function1<Object, Unit> function1, Function1<Object, Unit> function12) {
        super(1);
        this.$readObserver = function1;
        this.$writeObserver = function12;
    }

    public final Wja3o2vx62 invoke(Wja3o2vx62 wja3o2vx62) {
        int R7N8DF4OVS;
        synchronized (eyd3OXAZgV.OooOOO()) {
            R7N8DF4OVS = eyd3OXAZgV.nextSnapshotId;
            eyd3OXAZgV.nextSnapshotId = R7N8DF4OVS + 1;
        }
        return new Wja3o2vx62(R7N8DF4OVS, wja3o2vx62, this.$readObserver, this.$writeObserver);
    }
}
