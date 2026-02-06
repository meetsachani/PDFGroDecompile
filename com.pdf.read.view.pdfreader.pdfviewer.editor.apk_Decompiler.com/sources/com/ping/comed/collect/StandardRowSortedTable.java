package com.ping.comed.collect;

import java.util.Map;
import java.util.SortedMap;
import java.util.SortedSet;
import oOOO0O0O.oO00OOO.OooOOOO;
import oOOO0O0O.oOo00Oo0.o000O0Oo;

class StandardRowSortedTable<R, C, V> extends StandardTable<R, C, V> implements o000O0Oo {
    private static final long serialVersionUID = 0;

    public StandardRowSortedTable(SortedMap<R, Map<C, V>> sortedMap, OooOOOO oooOOOO) {
        super(sortedMap, oooOOOO);
    }

    /* access modifiers changed from: private */
    public SortedMap<R, Map<C, V>> sortedBackingMap() {
        return (SortedMap) this.backingMap;
    }

    public SortedMap<R, Map<C, V>> createRowMap() {
        return new o0OoOo0(this);
    }

    public SortedSet<R> rowKeySet() {
        return (SortedSet) rowMap().keySet();
    }

    public SortedMap<R, Map<C, V>> rowMap() {
        return (SortedMap) super.rowMap();
    }
}
