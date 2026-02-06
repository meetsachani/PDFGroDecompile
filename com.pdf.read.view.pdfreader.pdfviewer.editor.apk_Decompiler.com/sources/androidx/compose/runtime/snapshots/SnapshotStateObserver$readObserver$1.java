package androidx.compose.runtime.snapshots;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.o000000.C1071OooOO0o;
import oOOO0O0O.o0ooOO0.BsUTWEAMAI;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

final class SnapshotStateObserver$readObserver$1 extends Lambda implements Function1<Object, Unit> {
    final /* synthetic */ BsUTWEAMAI this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public SnapshotStateObserver$readObserver$1(BsUTWEAMAI bsUTWEAMAI) {
        super(1);
        this.this$0 = bsUTWEAMAI;
    }

    public final void invoke(Object obj) {
        if (!this.this$0.isPaused) {
            BsUTWEAMAI DxDJysLV5r = this.this$0.observedScopeMaps;
            BsUTWEAMAI bsUTWEAMAI = this.this$0;
            synchronized (DxDJysLV5r) {
                C1071OooOO0o eyd3OXAZgV = bsUTWEAMAI.currentMap;
                C8255OooO0o0.OooOO0(eyd3OXAZgV);
                eyd3OXAZgV.OooO00o(obj);
                Unit unit = Unit.INSTANCE;
            }
        }
    }
}
