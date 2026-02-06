package androidx.compose.ui.node;

import androidx.compose.runtime.snapshots.BsUTWEAMAI;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import oOOO0O0O.o0000OOo.C1209OooOo0o;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

public final class OooO00o {
    private final BsUTWEAMAI observer;
    private final Function1<BsUTWEAMAI, Unit> onCommitAffectingLayout = OwnerSnapshotObserver$onCommitAffectingLayout$1.INSTANCE;
    private final Function1<BsUTWEAMAI, Unit> onCommitAffectingLayoutModifier = OwnerSnapshotObserver$onCommitAffectingLayoutModifier$1.INSTANCE;
    private final Function1<BsUTWEAMAI, Unit> onCommitAffectingMeasure = OwnerSnapshotObserver$onCommitAffectingMeasure$1.INSTANCE;

    public OooO00o(Function1 function1) {
        this.observer = new BsUTWEAMAI(function1);
    }

    public final void BsUTWEAMAI(C1209OooOo0o oooOo0o, Function1 function1, Function0 function0) {
        C8255OooO0o0.OooOOO0(oooOo0o, "target");
        C8255OooO0o0.OooOOO0(function1, "onChanged");
        C8255OooO0o0.OooOOO0(function0, "block");
        this.observer.OooO0Oo(oooOo0o, function1, function0);
    }

    public final void DxDJysLV5r(BsUTWEAMAI bsUTWEAMAI, Function0 function0) {
        C8255OooO0o0.OooOOO0(bsUTWEAMAI, "node");
        BsUTWEAMAI(bsUTWEAMAI, this.onCommitAffectingMeasure, function0);
    }

    public final void HISPj7KHQ7() {
        this.observer.OooO0O0(OwnerSnapshotObserver$clearInvalidObservations$1.INSTANCE);
    }

    public final void R7N8DF4OVS() {
        this.observer.OooO0o0();
    }

    public final void Wja3o2vx62(BsUTWEAMAI bsUTWEAMAI, Function0 function0) {
        C8255OooO0o0.OooOOO0(bsUTWEAMAI, "node");
        BsUTWEAMAI(bsUTWEAMAI, this.onCommitAffectingLayoutModifier, function0);
    }

    public final void cWbN6pumKk() {
        this.observer.OooO0o();
        this.observer.OyIbF7L6XB();
    }

    public final void eyd3OXAZgV(BsUTWEAMAI bsUTWEAMAI, Function0 function0) {
        C8255OooO0o0.OooOOO0(bsUTWEAMAI, "node");
        BsUTWEAMAI(bsUTWEAMAI, this.onCommitAffectingLayout, function0);
    }
}
