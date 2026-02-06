package androidx.work.impl;

import androidx.work.ExistingWorkPolicy;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.o00o0Oo.C2810OooO0oO;
import oOOO0O0O.o00o0Oo.C2814R7N8DF4OVS;
import oOOO0O0O.o00o0Oo.OooOOO0;
import oOOO0O0O.o00o0Oo0.C2838OooOOo;
import oOOO0O0O.o00o0oOO.C2915BsUTWEAMAI;
import oOOO0O0O.oO0oOoO0.C8368OooOo0o;

final class WorkerUpdater$enqueueUniquelyNamedPeriodic$enqueueNew$1 extends Lambda implements Function0<Unit> {
    final /* synthetic */ String $name;
    final /* synthetic */ C2814R7N8DF4OVS $operation;
    final /* synthetic */ OooOOO0 $this_enqueueUniquelyNamedPeriodic;
    final /* synthetic */ C2838OooOOo $workRequest;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public WorkerUpdater$enqueueUniquelyNamedPeriodic$enqueueNew$1(C2838OooOOo oooOOo, OooOOO0 oooOOO0, String str, C2814R7N8DF4OVS r7n8df4ovs) {
        super(0);
        this.$workRequest = oooOOo;
        this.$this_enqueueUniquelyNamedPeriodic = oooOOO0;
        this.$name = str;
        this.$operation = r7n8df4ovs;
    }

    public final void invoke() {
        new C2915BsUTWEAMAI(new C2810OooO0oO(this.$this_enqueueUniquelyNamedPeriodic, this.$name, ExistingWorkPolicy.KEEP, C8368OooOo0o.Oooo0o0(this.$workRequest)), this.$operation).run();
    }
}
