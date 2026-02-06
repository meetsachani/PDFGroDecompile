package com.google.common.collect;

import java.util.Comparator;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Set;
import java.util.SortedMap;
import oOOO0O0O.o0Ooo.C5234o0000Ooo;
import oOOO0O0O.o0OoooOo.C5505OooOOO0;

public final class o0000O00 extends o0000Ooo implements SortedMap {
    public final Object o0000OOo;
    public transient SortedMap o0000Oo;
    public final Object o0000Oo0;
    public final /* synthetic */ TreeBasedTable o0000OoO;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public o0000O00(TreeBasedTable treeBasedTable, Object obj, Object obj2, Object obj3) {
        super(treeBasedTable, obj);
        this.o0000OoO = treeBasedTable;
        this.o0000OOo = obj2;
        this.o0000Oo0 = obj3;
        C5505OooOOO0.Oooo0o(obj2 == null || obj3 == null || treeBasedTable.columnComparator().compare(obj2, obj3) <= 0);
    }

    public final void BsUTWEAMAI() {
        SJowARcXwM();
        SortedMap sortedMap = this.o0000Oo;
        if (sortedMap != null && sortedMap.isEmpty()) {
            this.o0000OoO.backingMap.remove(this.o0000OO0);
            this.o0000Oo = null;
            this.o0000OO = null;
        }
    }

    public final Map DxDJysLV5r() {
        SJowARcXwM();
        SortedMap sortedMap = this.o0000Oo;
        if (sortedMap == null) {
            return null;
        }
        Object obj = this.o0000OOo;
        if (obj != null) {
            sortedMap = sortedMap.tailMap(obj);
        }
        Object obj2 = this.o0000Oo0;
        return obj2 != null ? sortedMap.headMap(obj2) : sortedMap;
    }

    public final void SJowARcXwM() {
        SortedMap sortedMap = this.o0000Oo;
        Object obj = this.o0000OO0;
        TreeBasedTable treeBasedTable = this.o0000OoO;
        if (sortedMap == null || (sortedMap.isEmpty() && treeBasedTable.backingMap.containsKey(obj))) {
            this.o0000Oo = (SortedMap) treeBasedTable.backingMap.get(obj);
        }
    }

    public final boolean cWbN6pumKk(Object obj) {
        Object obj2;
        if (obj != null) {
            TreeBasedTable treeBasedTable = this.o0000OoO;
            Object obj3 = this.o0000OOo;
            if ((obj3 == null || treeBasedTable.columnComparator().compare(obj3, obj) <= 0) && ((obj2 = this.o0000Oo0) == null || treeBasedTable.columnComparator().compare(obj2, obj) > 0)) {
                return true;
            }
        }
        return false;
    }

    public final Comparator comparator() {
        return this.o0000OoO.columnComparator();
    }

    public final boolean containsKey(Object obj) {
        return cWbN6pumKk(obj) && super.containsKey(obj);
    }

    public final Object firstKey() {
        R7N8DF4OVS();
        Map map = this.o0000OO;
        if (map != null) {
            return ((SortedMap) map).firstKey();
        }
        throw new NoSuchElementException();
    }

    public final SortedMap headMap(Object obj) {
        obj.getClass();
        C5505OooOOO0.Oooo0o(cWbN6pumKk(obj));
        return new o0000O00(this.o0000OoO, this.o0000OO0, this.o0000OOo, obj);
    }

    public final Set keySet() {
        return new C5234o0000Ooo((Map) this);
    }

    public final Object lastKey() {
        R7N8DF4OVS();
        Map map = this.o0000OO;
        if (map != null) {
            return ((SortedMap) map).lastKey();
        }
        throw new NoSuchElementException();
    }

    public final Object put(Object obj, Object obj2) {
        obj.getClass();
        C5505OooOOO0.Oooo0o(cWbN6pumKk(obj));
        return super.put(obj, obj2);
    }

    public final SortedMap subMap(Object obj, Object obj2) {
        boolean z;
        obj.getClass();
        if (cWbN6pumKk(obj)) {
            obj2.getClass();
            if (cWbN6pumKk(obj2)) {
                z = true;
                C5505OooOOO0.Oooo0o(z);
                return new o0000O00(this.o0000OoO, this.o0000OO0, obj, obj2);
            }
        }
        z = false;
        C5505OooOOO0.Oooo0o(z);
        return new o0000O00(this.o0000OoO, this.o0000OO0, obj, obj2);
    }

    public final SortedMap tailMap(Object obj) {
        obj.getClass();
        C5505OooOOO0.Oooo0o(cWbN6pumKk(obj));
        return new o0000O00(this.o0000OoO, this.o0000OO0, obj, this.o0000Oo0);
    }
}
