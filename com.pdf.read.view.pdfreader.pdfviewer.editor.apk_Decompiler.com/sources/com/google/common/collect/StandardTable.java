package com.google.common.collect;

import java.io.Serializable;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import oOOO0O0O.o0Ooo.C5175OooO0oo;
import oOOO0O0O.o0Ooo.C5280o000oo0O;
import oOOO0O0O.o0Ooo0oO.C5382OooOo;

class StandardTable<R, C, V> extends C5175OooO0oo implements Serializable {
    private static final long serialVersionUID = 0;
    final Map<R, Map<C, V>> backingMap;
    private transient Set<C> columnKeySet;
    private transient C4937o00000o0 columnMap;
    final C5382OooOo factory;
    private transient Map<R, Map<C, V>> rowMap;

    public StandardTable(Map<R, Map<C, V>> map, C5382OooOo oooOo) {
        this.backingMap = map;
        this.factory = oooOo;
    }

    /* access modifiers changed from: private */
    public boolean containsMapping(Object obj, Object obj2, Object obj3) {
        return obj3 != null && obj3.equals(get(obj, obj2));
    }

    private Map<C, V> getOrCreate(R r) {
        Map<C, V> map = this.backingMap.get(r);
        if (map != null) {
            return map;
        }
        Map<C, V> map2 = (Map) this.factory.get();
        this.backingMap.put(r, map2);
        return map2;
    }

    /* access modifiers changed from: private */
    public Map<R, V> removeColumn(Object obj) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Iterator<Map.Entry<R, Map<C, V>>> it2 = this.backingMap.entrySet().iterator();
        while (it2.hasNext()) {
            Map.Entry next = it2.next();
            Object remove = ((Map) next.getValue()).remove(obj);
            if (remove != null) {
                linkedHashMap.put(next.getKey(), remove);
                if (((Map) next.getValue()).isEmpty()) {
                    it2.remove();
                }
            }
        }
        return linkedHashMap;
    }

    /* access modifiers changed from: private */
    public boolean removeMapping(Object obj, Object obj2, Object obj3) {
        if (!containsMapping(obj, obj2, obj3)) {
            return false;
        }
        remove(obj, obj2);
        return true;
    }

    public Iterator<C5280o000oo0O> cellIterator() {
        return new OyIbF7L6XB(this);
    }

    public Set<C5280o000oo0O> cellSet() {
        return super.cellSet();
    }

    public void clear() {
        this.backingMap.clear();
    }

    public Map<R, V> column(C c) {
        return new o00000O0(this, c);
    }

    public Set<C> columnKeySet() {
        Set<C> set = this.columnKeySet;
        if (set != null) {
            return set;
        }
        o00000OO o00000oo = new o00000OO(this);
        this.columnKeySet = o00000oo;
        return o00000oo;
    }

    public Map<C, Map<R, V>> columnMap() {
        C4937o00000o0 o00000o0 = this.columnMap;
        if (o00000o0 != null) {
            return o00000o0;
        }
        C4937o00000o0 o00000o02 = new C4937o00000o0(this);
        this.columnMap = o00000o02;
        return o00000o02;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:2:0x0004, code lost:
        r2 = (java.util.Map) com.google.common.collect.C4924OoooOoO.OooOOo(r2, rowMap());
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public boolean contains(java.lang.Object r2, java.lang.Object r3) {
        /*
            r1 = this;
            if (r2 == 0) goto L_0x0018
            if (r3 == 0) goto L_0x0018
            java.util.Map r0 = r1.rowMap()
            java.lang.Object r2 = com.google.common.collect.C4924OoooOoO.OooOOo(r2, r0)
            java.util.Map r2 = (java.util.Map) r2
            if (r2 == 0) goto L_0x0018
            boolean r2 = com.google.common.collect.C4924OoooOoO.OooOOo0(r3, r2)
            if (r2 == 0) goto L_0x0018
            r2 = 1
            goto L_0x0019
        L_0x0018:
            r2 = 0
        L_0x0019:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.common.collect.StandardTable.contains(java.lang.Object, java.lang.Object):boolean");
    }

    public boolean containsColumn(Object obj) {
        if (obj == null) {
            return false;
        }
        for (Map<C, V> OooOOo0 : this.backingMap.values()) {
            if (C4924OoooOoO.OooOOo0(obj, OooOOo0)) {
                return true;
            }
        }
        return false;
    }

    public boolean containsRow(Object obj) {
        return obj != null && C4924OoooOoO.OooOOo0(obj, this.backingMap);
    }

    public boolean containsValue(Object obj) {
        if (obj != null) {
            for (Map containsValue : rowMap().values()) {
                if (containsValue.containsValue(obj)) {
                    return true;
                }
            }
        }
        return false;
    }

    public Iterator<C> createColumnKeyIterator() {
        return new o00000O(this);
    }

    public Map<R, Map<C, V>> createRowMap() {
        return new C4938o00000oO(this);
    }

    public V get(Object obj, Object obj2) {
        Map map;
        if (obj == null || obj2 == null || (map = (Map) C4924OoooOoO.OooOOo(obj, rowMap())) == null) {
            return null;
        }
        return C4924OoooOoO.OooOOo(obj2, map);
    }

    public boolean isEmpty() {
        return this.backingMap.isEmpty();
    }

    public V put(R r, C c, V v) {
        r.getClass();
        c.getClass();
        v.getClass();
        return getOrCreate(r).put(c, v);
    }

    public V remove(Object obj, Object obj2) {
        Map map;
        if (obj == null || obj2 == null || (map = (Map) C4924OoooOoO.OooOOo(obj, this.backingMap)) == null) {
            return null;
        }
        V remove = map.remove(obj2);
        if (map.isEmpty()) {
            this.backingMap.remove(obj);
        }
        return remove;
    }

    public Map<C, V> row(R r) {
        return new o0000Ooo(this, r);
    }

    public Set<R> rowKeySet() {
        return rowMap().keySet();
    }

    public Map<R, Map<C, V>> rowMap() {
        Map<R, Map<C, V>> map = this.rowMap;
        if (map != null) {
            return map;
        }
        Map<R, Map<C, V>> createRowMap = createRowMap();
        this.rowMap = createRowMap;
        return createRowMap;
    }

    public int size() {
        int i = 0;
        for (Map<C, V> size : this.backingMap.values()) {
            i += size.size();
        }
        return i;
    }

    public Collection<V> values() {
        return super.values();
    }
}
