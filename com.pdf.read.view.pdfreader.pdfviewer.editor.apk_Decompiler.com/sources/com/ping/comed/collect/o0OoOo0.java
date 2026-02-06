package com.ping.comed.collect;

import java.util.Comparator;
import java.util.Map;
import java.util.Set;
import java.util.SortedMap;
import java.util.SortedSet;

public final class o0OoOo0 extends o00oO0O implements SortedMap {
    public final /* synthetic */ StandardRowSortedTable o0000OO;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public o0OoOo0(StandardRowSortedTable standardRowSortedTable) {
        super(standardRowSortedTable);
        this.o0000OO = standardRowSortedTable;
    }

    public final Set DxDJysLV5r() {
        return new C6996OoooOOO((Map) this);
    }

    public final Comparator comparator() {
        return this.o0000OO.sortedBackingMap().comparator();
    }

    public final Object firstKey() {
        return this.o0000OO.sortedBackingMap().firstKey();
    }

    public final SortedMap headMap(Object obj) {
        obj.getClass();
        StandardRowSortedTable standardRowSortedTable = this.o0000OO;
        return new StandardRowSortedTable(standardRowSortedTable.sortedBackingMap().headMap(obj), standardRowSortedTable.factory).rowMap();
    }

    public final Set keySet() {
        return (SortedSet) super.keySet();
    }

    public final Object lastKey() {
        return this.o0000OO.sortedBackingMap().lastKey();
    }

    public final SortedMap subMap(Object obj, Object obj2) {
        obj.getClass();
        obj2.getClass();
        StandardRowSortedTable standardRowSortedTable = this.o0000OO;
        return new StandardRowSortedTable(standardRowSortedTable.sortedBackingMap().subMap(obj, obj2), standardRowSortedTable.factory).rowMap();
    }

    public final SortedMap tailMap(Object obj) {
        obj.getClass();
        StandardRowSortedTable standardRowSortedTable = this.o0000OO;
        return new StandardRowSortedTable(standardRowSortedTable.sortedBackingMap().tailMap(obj), standardRowSortedTable.factory).rowMap();
    }
}
