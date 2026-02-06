package androidx.activity.compose;

import androidx.compose.runtime.snapshots.BsUTWEAMAI;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref$BooleanRef;
import oOOO0O0O.Oooo000.OooOOOO;

public final class R7N8DF4OVS implements Function0 {
    private final Function1<Function0<Boolean>, Unit> checkReporter = new ReportDrawnComposition$checkReporter$1(this);
    private final OooOOOO fullyDrawnReporter;
    private final Function0<Boolean> predicate;
    private final BsUTWEAMAI snapshotStateObserver;

    public R7N8DF4OVS(OooOOOO oooOOOO, Function0 function0) {
        this.fullyDrawnReporter = oooOOOO;
        this.predicate = function0;
        BsUTWEAMAI bsUTWEAMAI = new BsUTWEAMAI(ReportDrawnComposition$snapshotStateObserver$1.INSTANCE);
        bsUTWEAMAI.OooO0o0();
        this.snapshotStateObserver = bsUTWEAMAI;
        oooOOOO.Wja3o2vx62(this);
        if (!oooOOOO.BsUTWEAMAI()) {
            oooOOOO.eyd3OXAZgV();
            HISPj7KHQ7(function0);
        }
    }

    public final void HISPj7KHQ7(Function0 function0) {
        Ref$BooleanRef ref$BooleanRef = new Ref$BooleanRef();
        this.snapshotStateObserver.OooO0Oo(function0, this.checkReporter, new ReportDrawnComposition$observeReporter$1(ref$BooleanRef, function0));
        if (ref$BooleanRef.element) {
            Wja3o2vx62();
        }
    }

    public final void Wja3o2vx62() {
        this.snapshotStateObserver.OooO00o(this.predicate);
        if (!this.fullyDrawnReporter.BsUTWEAMAI()) {
            this.fullyDrawnReporter.R7N8DF4OVS();
        }
        this.snapshotStateObserver.OyIbF7L6XB();
        this.snapshotStateObserver.OooO0o();
    }

    public final Object invoke() {
        this.snapshotStateObserver.OyIbF7L6XB();
        this.snapshotStateObserver.OooO0o();
        return Unit.INSTANCE;
    }
}
