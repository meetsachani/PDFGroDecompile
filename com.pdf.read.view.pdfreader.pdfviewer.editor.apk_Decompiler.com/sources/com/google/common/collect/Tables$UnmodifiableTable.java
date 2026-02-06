package com.google.common.collect;

import java.io.Serializable;
import java.util.Collection;
import java.util.Collections;
import java.util.Map;
import java.util.Set;
import oOOO0O0O.o0Ooo.C5214OooooOo;
import oOOO0O0O.o0Ooo.C5280o000oo0O;
import oOOO0O0O.o0Ooo.C5281o000oo0o;
import oOOO0O0O.o0Ooo.C5288o000oooo;
import oOOO0O0O.o0Ooo.o000O0O;

class Tables$UnmodifiableTable<R, C, V> extends C5214OooooOo implements Serializable {
    private static final long serialVersionUID = 0;
    final C5281o000oo0o delegate;

    public Tables$UnmodifiableTable(C5281o000oo0o o000oo0o) {
        o000oo0o.getClass();
        this.delegate = o000oo0o;
    }

    public Set<C5280o000oo0O> cellSet() {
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
        return Collections.unmodifiableMap(new o000O0O(delegate().columnMap(), C4924OoooOoO.R7N8DF4OVS(C5288o000oooo.HISPj7KHQ7())));
    }

    public V put(R r, C c, V v) {
        throw new UnsupportedOperationException();
    }

    public void putAll(C5281o000oo0o o000oo0o) {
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
        return Collections.unmodifiableMap(new o000O0O(delegate().rowMap(), C4924OoooOoO.R7N8DF4OVS(C5288o000oooo.HISPj7KHQ7())));
    }

    public Collection<V> values() {
        return Collections.unmodifiableCollection(delegate().values());
    }

    public C5281o000oo0o delegate() {
        return this.delegate;
    }
}
