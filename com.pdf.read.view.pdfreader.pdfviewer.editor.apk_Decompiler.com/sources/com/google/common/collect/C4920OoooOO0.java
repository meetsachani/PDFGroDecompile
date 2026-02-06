package com.google.common.collect;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import oOOO0O0O.o0Ooo.C5280o000oo0O;
import oOOO0O0O.o0OoooOo.C5505OooOOO0;
import oOOO0O0O.oOOoOoOO.C9591OooOO0o;

/* renamed from: com.google.common.collect.OoooOO0  reason: case insensitive filesystem */
public final class C4920OoooOO0 {
    private final List<C5280o000oo0O> cells = new ArrayList();
    private Comparator<Object> columnComparator;
    private Comparator<Object> rowComparator;

    public final void DxDJysLV5r(C5280o000oo0O o000oo0o) {
        if (o000oo0o instanceof Tables$ImmutableCell) {
            C5505OooOOO0.OoooO0O(o000oo0o.getRowKey(), "row");
            C5505OooOOO0.OoooO0O(o000oo0o.getColumnKey(), "column");
            C5505OooOOO0.OoooO0O(o000oo0o.getValue(), "value");
            this.cells.add(o000oo0o);
            return;
        }
        eyd3OXAZgV(o000oo0o.getRowKey(), o000oo0o.getColumnKey(), o000oo0o.getValue());
    }

    public final ImmutableTable HISPj7KHQ7() {
        int size = this.cells.size();
        return size != 0 ? size != 1 ? RegularImmutableTable.forCells(this.cells, this.rowComparator, this.columnComparator) : new SingletonImmutableTable((C5280o000oo0O) C9591OooOO0o.OooOo00(this.cells)) : ImmutableTable.of();
    }

    public final void Wja3o2vx62(C4920OoooOO0 ooooOO0) {
        this.cells.addAll(ooooOO0.cells);
    }

    public final void eyd3OXAZgV(Object obj, Object obj2, Object obj3) {
        this.cells.add(ImmutableTable.cellOf(obj, obj2, obj3));
    }
}
