package com.google.common.collect;

import java.util.Map;
import java.util.SortedMap;
import java.util.SortedSet;
import oOOO0O0O.o0Ooo.C5263o000o00;
import oOOO0O0O.o0Ooo0oO.C5382OooOo;

class StandardRowSortedTable<R, C, V> extends StandardTable<R, C, V> implements C5263o000o00 {
    private static final long serialVersionUID = 0;

    public StandardRowSortedTable(SortedMap<R, Map<C, V>> sortedMap, C5382OooOo oooOo) {
        super(sortedMap, oooOo);
    }

    /* access modifiers changed from: private */
    public SortedMap<R, Map<C, V>> sortedBackingMap() {
        return (SortedMap) this.backingMap;
    }

    public SortedMap<R, Map<C, V>> createRowMap() {
        return new o000000(this);
    }

    public SortedSet<R> rowKeySet() {
        return (SortedSet) rowMap().keySet();
    }

    public SortedMap<R, Map<C, V>> rowMap() {
        return (SortedMap) super.rowMap();
    }
}
