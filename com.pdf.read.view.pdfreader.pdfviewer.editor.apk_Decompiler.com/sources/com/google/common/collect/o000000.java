package com.google.common.collect;

import java.util.Comparator;
import java.util.Map;
import java.util.Set;
import java.util.SortedMap;
import java.util.SortedSet;
import oOOO0O0O.o0Ooo.C5234o0000Ooo;

public final class o000000 extends C4938o00000oO implements SortedMap {
    public final /* synthetic */ StandardRowSortedTable o0000OO;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public o000000(StandardRowSortedTable standardRowSortedTable) {
        super(standardRowSortedTable);
        this.o0000OO = standardRowSortedTable;
    }

    public final Set DxDJysLV5r() {
        return new C5234o0000Ooo((Map) this);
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
