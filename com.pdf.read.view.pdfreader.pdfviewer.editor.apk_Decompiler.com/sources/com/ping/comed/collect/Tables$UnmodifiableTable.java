package com.ping.comed.collect;

import java.io.Serializable;
import java.util.Collection;
import java.util.Collections;
import java.util.Map;
import java.util.Set;
import oOOO0O0O.oOo00Oo0.C9799OoooOO0;
import oOOO0O0O.oOo00Oo0.C9845o000Oo0O;
import oOOO0O0O.oOo00Oo0.o000OOo0;
import oOOO0O0O.oOo00Oo0.o000OOoO;

class Tables$UnmodifiableTable<R, C, V> extends C9799OoooOO0 implements Serializable {
    private static final long serialVersionUID = 0;
    final o000OOoO delegate;

    public Tables$UnmodifiableTable(o000OOoO o000oooo) {
        o000oooo.getClass();
        this.delegate = o000oooo;
    }

    public Set<o000OOo0> cellSet() {
        return Collections.unmodifiableSet(delegate().cellSet());
    }

    public void clear() {
        throw new UnsupportedOperationException();
    }

    public Map<R, V> column(C c) {
        return Collections.unmodifiableMap(delegate().column(c));
    }

    public Set<C> columnKeySet() {
        return Collections.unmodifiableSet(delegate().columnKeySet());
    }

    public Map<C, Map<R, V>> columnMap() {
        return Collections.unmodifiableMap(C6997OoooOOo.OooO00o(delegate().columnMap(), C9845o000Oo0O.HISPj7KHQ7()));
    }

    public V put(R r, C c, V v) {
        throw new UnsupportedOperationException();
    }

    public void putAll(o000OOoO o000oooo) {
        throw new UnsupportedOperationException();
    }

    public V remove(Object obj, Object obj2) {
        throw new UnsupportedOperationException();
    }

    public Map<C, V> row(R r) {
        return Collections.unmodifiableMap(delegate().row(r));
    }

    public Set<R> rowKeySet() {
        return Collections.unmodifiableSet(delegate().rowKeySet());
    }

    public Map<R, Map<C, V>> rowMap() {
        return Collections.unmodifiableMap(C6997OoooOOo.OooO00o(delegate().rowMap(), C9845o000Oo0O.HISPj7KHQ7()));
    }

    public Collection<V> values() {
        return Collections.unmodifiableCollection(delegate().values());
    }

    public o000OOoO delegate() {
        return this.delegate;
    }
}
