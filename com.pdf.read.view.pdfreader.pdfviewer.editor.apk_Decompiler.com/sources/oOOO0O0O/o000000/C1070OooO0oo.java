package oOOO0O0O.o000000;

import kotlin.Unit;
import oOOO0O0O.o0ooOOo.R7N8DF4OVS;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: oOOO0O0O.o000000.OooO0oo  reason: case insensitive filesystem */
public final class C1070OooO0oo extends OooOo00 {
    private R7N8DF4OVS map;
    private int modification;

    public C1070OooO0oo(R7N8DF4OVS r7n8df4ovs) {
        this.map = r7n8df4ovs;
    }

    public final void HISPj7KHQ7(OooOo00 oooOo00) {
        C8255OooO0o0.OooOO0O(oooOo00, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateMap.StateMapStateRecord<K of androidx.compose.runtime.snapshots.SnapshotStateMap.StateMapStateRecord, V of androidx.compose.runtime.snapshots.SnapshotStateMap.StateMapStateRecord>");
        C1070OooO0oo oooO0oo = (C1070OooO0oo) oooOo00;
        synchronized (OooOO0.sync) {
            this.map = oooO0oo.map;
            this.modification = oooO0oo.modification;
            Unit unit = Unit.INSTANCE;
        }
    }

    public final void OooO00o(int i) {
        this.modification = i;
    }

    public final void OyIbF7L6XB(R7N8DF4OVS r7n8df4ovs) {
        this.map = r7n8df4ovs;
    }

    public final int SJowARcXwM() {
        return this.modification;
    }

    public final OooOo00 Wja3o2vx62() {
        return new C1070OooO0oo(this.map);
    }

    public final R7N8DF4OVS cWbN6pumKk() {
        return this.map;
    }
}
