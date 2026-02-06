package oOOO0O0O.o000000;

import androidx.compose.runtime.snapshots.Wja3o2vx62;
import androidx.compose.runtime.snapshots.eyd3OXAZgV;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

public final class OooOo extends SJowARcXwM {
    private final boolean mergeParentObservers = false;
    private final boolean ownsPreviousSnapshot;
    private final SJowARcXwM previousSnapshot;
    private Function1<Object, Unit> readObserver;
    private final SJowARcXwM root;
    private final long threadId;
    private final Function1<Object, Unit> writeObserver;

    /* JADX WARNING: Code restructure failed: missing block: B:2:0x0010, code lost:
        r3 = r3.SJowARcXwM();
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public OooOo(oOOO0O0O.o000000.SJowARcXwM r3, kotlin.jvm.functions.Function1 r4, boolean r5) {
        /*
            r2 = this;
            androidx.compose.runtime.snapshots.Wja3o2vx62 r0 = androidx.compose.runtime.snapshots.Wja3o2vx62.EMPTY
            r1 = 0
            r2.<init>(r1, r0)
            r2.previousSnapshot = r3
            r2.mergeParentObservers = r1
            r2.ownsPreviousSnapshot = r5
            if (r3 == 0) goto L_0x0016
            kotlin.jvm.functions.Function1 r3 = r3.SJowARcXwM()
            if (r3 != 0) goto L_0x0024
        L_0x0016:
            java.util.concurrent.atomic.AtomicReference r3 = androidx.compose.runtime.snapshots.eyd3OXAZgV.currentGlobalSnapshot
            java.lang.Object r3 = r3.get()
            androidx.compose.runtime.snapshots.HISPj7KHQ7 r3 = (androidx.compose.runtime.snapshots.HISPj7KHQ7) r3
            kotlin.jvm.functions.Function1 r3 = r3.SJowARcXwM()
        L_0x0024:
            kotlin.jvm.functions.Function1 r3 = androidx.compose.runtime.snapshots.eyd3OXAZgV.OooOOOO(r4, r3, r1)
            r2.readObserver = r3
            java.lang.Thread r3 = java.lang.Thread.currentThread()
            long r3 = r3.getId()
            r2.threadId = r3
            r2.root = r2
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o000000.OooOo.<init>(oOOO0O0O.o000000.SJowARcXwM, kotlin.jvm.functions.Function1, boolean):void");
    }

    public final void DxDJysLV5r() {
        SJowARcXwM sJowARcXwM;
        OooOO0O();
        if (this.ownsPreviousSnapshot && (sJowARcXwM = this.previousSnapshot) != null) {
            sJowARcXwM.DxDJysLV5r();
        }
    }

    public final Function1 OooO0O0() {
        return this.writeObserver;
    }

    public final void OooO0Oo() {
        OooOO0.Wja3o2vx62();
        throw null;
    }

    public final void OooO0o() {
        OooOOo().OooO0o();
    }

    public final void OooO0o0() {
        OooOO0.Wja3o2vx62();
        throw null;
    }

    public final void OooO0oO(C1073OooOOo oooOOo) {
        OooOOo().OooO0oO(oooOOo);
    }

    public final SJowARcXwM OooOOOO(Function1 function1) {
        Function1 OooOOOO = eyd3OXAZgV.OooOOOO(function1, this.readObserver, true);
        return !this.mergeParentObservers ? eyd3OXAZgV.OooOO0(OooOOo().OooOOOO((Function1) null), OooOOOO, true) : OooOOo().OooOOOO(OooOOOO);
    }

    public final SJowARcXwM OooOOo() {
        SJowARcXwM sJowARcXwM = this.previousSnapshot;
        return sJowARcXwM == null ? (SJowARcXwM) eyd3OXAZgV.currentGlobalSnapshot.get() : sJowARcXwM;
    }

    public final boolean OyIbF7L6XB() {
        return OooOOo().OyIbF7L6XB();
    }

    public final int R7N8DF4OVS() {
        return OooOOo().R7N8DF4OVS();
    }

    public final Function1 SJowARcXwM() {
        return this.readObserver;
    }

    public final Wja3o2vx62 cWbN6pumKk() {
        return OooOOo().cWbN6pumKk();
    }
}
