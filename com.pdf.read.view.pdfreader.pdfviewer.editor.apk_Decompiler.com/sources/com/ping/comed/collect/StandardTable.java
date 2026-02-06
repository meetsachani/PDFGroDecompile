package com.ping.comed.collect;

import java.io.Serializable;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import oOOO0O0O.oO00OOO.OooOOOO;
import oOOO0O0O.oOo00Oo0.C9768OooO0o0;
import oOOO0O0O.oOo00Oo0.o000OOo0;

class StandardTable<R, C, V> extends C9768OooO0o0 implements Serializable {
    private static final long serialVersionUID = 0;
    final Map<R, Map<C, V>> backingMap;
    private transient Set<C> columnKeySet;
    private transient oo000o columnMap;
    final OooOOOO factory;
    private transient Map<R, Map<C, V>> rowMap;

    public StandardTable(Map<R, Map<C, V>> map, OooOOOO oooOOOO) {
        this.backingMap = map;
        this.factory = oooOOOO;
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

    public Iterator<o000OOo0> cellIterator() {
        return new Wja3o2vx62(this);
    }

    public Set<o000OOo0> cellSet() {
        return super.cellSet();
    }

    public void clear() {
        this.backingMap.clear();
    }

    public Map<R, V> column(C c) {
        return new o00Oo0(this, c);
    }

    public Set<C> columnKeySet() {
        Set<C> set = this.columnKeySet;
        if (set != null) {
            return set;
        }
        C7010o00o0O o00o0o = new C7010o00o0O(this);
        this.columnKeySet = o00o0o;
        return o00o0o;
    }

    public Map<C, Map<R, V>> columnMap() {
        oo000o oo000o = this.columnMap;
        if (oo000o != null) {
            return oo000o;
        }
        oo000o oo000o2 = new oo000o(this);
        this.columnMap = oo000o2;
        return oo000o2;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:2:0x0004, code lost:
        r2 = (java.util.Map) com.ping.comed.collect.C6997OoooOOo.SJowARcXwM(r2, rowMap());
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public boolean contains(java.lang.Object r2, java.lang.Object r3) {
        /*
            r1 = this;
            if (r2 == 0) goto L_0x0018
            if (r3 == 0) goto L_0x0018
            java.util.Map r0 = r1.rowMap()
            java.lang.Object r2 = com.ping.comed.collect.C6997OoooOOo.SJowARcXwM(r2, r0)
            java.util.Map r2 = (java.util.Map) r2
            if (r2 == 0) goto L_0x0018
            boolean r2 = com.ping.comed.collect.C6997OoooOOo.cWbN6pumKk(r3, r2)
            if (r2 == 0) goto L_0x0018
            r2 = 1
            goto L_0x0019
        L_0x0018:
            r2 = 0
        L_0x0019:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ping.comed.collect.StandardTable.contains(java.lang.Object, java.lang.Object):boolean");
    }

    public boolean containsColumn(Object obj) {
        if (obj == null) {
            return false;
        }
        for (Map<C, V> cWbN6pumKk : this.backingMap.values()) {
            if (C6997OoooOOo.cWbN6pumKk(obj, cWbN6pumKk)) {
                return true;
            }
        }
        return false;
    }

    public boolean containsRow(Object obj) {
        return obj != null && C6997OoooOOo.cWbN6pumKk(obj, this.backingMap);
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
        return new o00Ooo(this);
    }

    public Map<R, Map<C, V>> createRowMap() {
        return new o00oO0O(this);
    }

    public V get(Object obj, Object obj2) {
        if (obj == null || obj2 == null) {
            return null;
        }
        return super.get(obj, obj2);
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
        if (obj == null || obj2 == null || (map = (Map) C6997OoooOOo.SJowARcXwM(obj, this.backingMap)) == null) {
            return null;
        }
        V remove = map.remove(obj2);
        if (map.isEmpty()) {
            this.backingMap.remove(obj);
        }
        return remove;
    }

    public Map<C, V> row(R r) {
        return new C7011o00oO0o(this, r);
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
