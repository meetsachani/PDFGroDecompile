package androidx.compose.runtime.snapshots;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.o000000.SJowARcXwM;

final class SnapshotKt$takeNewSnapshot$1 extends Lambda implements Function1<Wja3o2vx62, SJowARcXwM> {
    final /* synthetic */ Function1<Wja3o2vx62, SJowARcXwM> $block;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public SnapshotKt$takeNewSnapshot$1(Function1<? super Wja3o2vx62, SJowARcXwM> function1) {
        super(1);
        this.$block = function1;
    }

    public final SJowARcXwM invoke(Wja3o2vx62 wja3o2vx62) {
        SJowARcXwM invoke = this.$block.invoke(wja3o2vx62);
        synchronized (eyd3OXAZgV.OooOOO()) {
            eyd3OXAZgV.openSnapshots = eyd3OXAZgV.openSnapshots.OooO0o0(invoke.R7N8DF4OVS());
            Unit unit = Unit.INSTANCE;
        }
        return invoke;
    }
}
