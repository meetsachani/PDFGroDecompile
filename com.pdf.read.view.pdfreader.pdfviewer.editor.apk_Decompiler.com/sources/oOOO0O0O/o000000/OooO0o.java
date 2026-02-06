package oOOO0O0O.o000000;

import kotlin.Unit;
import oOOO0O0O.o0ooOOo.DxDJysLV5r;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

public final class OooO0o extends OooOo00 {
    private DxDJysLV5r list;
    private int modification;
    private int structuralChange;

    public OooO0o(DxDJysLV5r dxDJysLV5r) {
        this.list = dxDJysLV5r;
    }

    public final void HISPj7KHQ7(OooOo00 oooOo00) {
        synchronized (C1069OooO0oO.HISPj7KHQ7()) {
            C8255OooO0o0.OooOO0O(oooOo00, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord.assign$lambda$0>");
            this.list = ((OooO0o) oooOo00).list;
            this.modification = ((OooO0o) oooOo00).modification;
            this.structuralChange = ((OooO0o) oooOo00).structuralChange;
            Unit unit = Unit.INSTANCE;
        }
    }

    public final void OooO00o(DxDJysLV5r dxDJysLV5r) {
        this.list = dxDJysLV5r;
    }

    public final void OooO0O0(int i) {
        this.modification = i;
    }

    public final void OooO0OO(int i) {
        this.structuralChange = i;
    }

    public final int OyIbF7L6XB() {
        return this.structuralChange;
    }

    public final int SJowARcXwM() {
        return this.modification;
    }

    public final OooOo00 Wja3o2vx62() {
        return new OooO0o(this.list);
    }

    public final DxDJysLV5r cWbN6pumKk() {
        return this.list;
    }
}
