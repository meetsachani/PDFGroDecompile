package com.google.common.collect;

import java.util.Collection;
import java.util.Map;
import java.util.Set;
import oOOO0O0O.o0Ooo.C5280o000oo0O;
import oOOO0O0O.o0Ooo.C5281o000oo0o;
import oOOO0O0O.o0Ooo.o000O0O;

final class Synchronized$SynchronizedTable<R, C, V> extends Synchronized$SynchronizedObject implements C5281o000oo0o {
    public Synchronized$SynchronizedTable(C5281o000oo0o o000oo0o, Object obj) {
        super(o000oo0o, obj);
    }

    public Set<C5280o000oo0O> cellSet() {
        Synchronized$SynchronizedSet synchronized$SynchronizedSet;
        synchronized (this.mutex) {
            synchronized$SynchronizedSet = new Synchronized$SynchronizedSet(delegate().cellSet(), this.mutex);
        }
        return synchronized$SynchronizedSet;
    }

    public void clear() {
        synchronized (this.mutex) {
            delegate().clear();
        }
    }

    public Map<R, V> column(C c) {
        Synchronized$SynchronizedMap synchronized$SynchronizedMap;
        synchronized (this.mutex) {
            synchronized$SynchronizedMap = new Synchronized$SynchronizedMap(delegate().column(c), this.mutex);
        }
        return synchronized$SynchronizedMap;
    }

    public Set<C> columnKeySet() {
        Synchronized$SynchronizedSet synchronized$SynchronizedSet;
        synchronized (this.mutex) {
            synchronized$SynchronizedSet = new Synchronized$SynchronizedSet(delegate().columnKeySet(), this.mutex);
        }
        return synchronized$SynchronizedSet;
    }

    public Map<C, Map<R, V>> columnMap() {
        Synchronized$SynchronizedMap synchronized$SynchronizedMap;
        synchronized (this.mutex) {
            synchronized$SynchronizedMap = new Synchronized$SynchronizedMap(new o000O0O(delegate().columnMap(), C4924OoooOoO.R7N8DF4OVS(new o0000(this, 1))), this.mutex);
        }
        return synchronized$SynchronizedMap;
    }

    public boolean contains(Object obj, Object obj2) {
        boolean contains;
        synchronized (this.mutex) {
            contains = delegate().contains(obj, obj2);
        }
        return contains;
    }

    public boolean containsColumn(Object obj) {
        boolean containsColumn;
        synchronized (this.mutex) {
            containsColumn = delegate().containsColumn(obj);
        }
        return containsColumn;
    }

    public boolean containsRow(Object obj) {
        boolean containsRow;
        synchronized (this.mutex) {
            containsRow = delegate().containsRow(obj);
        }
        return containsRow;
    }

    public boolean containsValue(Object obj) {
        boolean containsValue;
        synchronized (this.mutex) {
            containsValue = delegate().containsValue(obj);
        }
        return containsValue;
    }

    public boolean equals(Object obj) {
        boolean equals;
        if (this == obj) {
            return true;
        }
        synchronized (this.mutex) {
            equals = delegate().equals(obj);
        }
        return equals;
    }

    public V get(Object obj, Object obj2) {
        V v;
        synchronized (this.mutex) {
            v = delegate().get(obj, obj2);
        }
        return v;
    }

    public int hashCode() {
        int hashCode;
        synchronized (this.mutex) {
            hashCode = delegate().hashCode();
        }
        return hashCode;
    }

    public boolean isEmpty() {
        boolean isEmpty;
        synchronized (this.mutex) {
            isEmpty = delegate().isEmpty();
        }
        return isEmpty;
    }

    public V put(R r, C c, V v) {
        V put;
        synchronized (this.mutex) {
            put = delegate().put(r, c, v);
        }
        return put;
    }

    public void putAll(C5281o000oo0o o000oo0o) {
        synchronized (this.mutex) {
            delegate().putAll(o000oo0o);
        }
    }

    public V remove(Object obj, Object obj2) {
        V remove;
        synchronized (this.mutex) {
            remove = delegate().remove(obj, obj2);
        }
        return remove;
    }

    public Map<C, V> row(R r) {
        Synchronized$SynchronizedMap synchronized$SynchronizedMap;
        synchronized (this.mutex) {
            synchronized$SynchronizedMap = new Synchronized$SynchronizedMap(delegate().row(r), this.mutex);
        }
        return synchronized$SynchronizedMap;
    }

    public Set<R> rowKeySet() {
        Synchronized$SynchronizedSet synchronized$SynchronizedSet;
        synchronized (this.mutex) {
            synchronized$SynchronizedSet = new Synchronized$SynchronizedSet(delegate().rowKeySet(), this.mutex);
        }
        return synchronized$SynchronizedSet;
    }

    public Map<R, Map<C, V>> rowMap() {
        Synchronized$SynchronizedMap synchronized$SynchronizedMap;
        synchronized (this.mutex) {
            synchronized$SynchronizedMap = new Synchronized$SynchronizedMap(new o000O0O(delegate().rowMap(), C4924OoooOoO.R7N8DF4OVS(new o0000(this, 0))), this.mutex);
        }
        return synchronized$SynchronizedMap;
    }

    public int size() {
        int size;
        synchronized (this.mutex) {
            size = delegate().size();
        }
        return size;
    }

    public Collection<V> values() {
        Synchronized$SynchronizedCollection synchronized$SynchronizedCollection;
        synchronized (this.mutex) {
            synchronized$SynchronizedCollection = new Synchronized$SynchronizedCollection(delegate().values(), this.mutex);
        }
        return synchronized$SynchronizedCollection;
    }

    public C5281o000oo0o delegate() {
        return (C5281o000oo0o) super.delegate();
    }
}
