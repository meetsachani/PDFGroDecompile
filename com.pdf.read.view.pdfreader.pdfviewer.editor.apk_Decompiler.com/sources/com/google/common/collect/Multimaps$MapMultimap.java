package com.google.common.collect;

import java.io.Serializable;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import oOOO0O0O.o0Ooo.C5223cWbN6pumKk;
import oOOO0O0O.o0Ooo.C5266o000o00o;
import oOOO0O0O.o0Ooo.C5292o0OoO0o;
import oOOO0O0O.o0Ooo.o000O;
import oOOO0O0O.o0Ooo.o000OO0O;
import oOOO0O0O.o0Ooo.o000OOO;

class Multimaps$MapMultimap<K, V> extends C5223cWbN6pumKk implements C5266o000o00o, Serializable {
    private static final long serialVersionUID = 7845222491160860175L;
    final Map<K, V> map;

    public Multimaps$MapMultimap(Map<K, V> map2) {
        map2.getClass();
        this.map = map2;
    }

    public void clear() {
        this.map.clear();
    }

    public boolean containsEntry(Object obj, Object obj2) {
        return this.map.entrySet().contains(new ImmutableEntry(obj, obj2));
    }

    public boolean containsKey(Object obj) {
        return this.map.containsKey(obj);
    }

    public boolean containsValue(Object obj) {
        return this.map.containsValue(obj);
    }

    public Map<K, Collection<V>> createAsMap() {
        return new o000O(this);
    }

    public Collection<Map.Entry<K, V>> createEntries() {
        throw new AssertionError("unreachable");
    }

    public Set<K> createKeySet() {
        return this.map.keySet();
    }

    public o000OOO createKeys() {
        return new C5292o0OoO0o(this);
    }

    public Collection<V> createValues() {
        return this.map.values();
    }

    public Iterator<Map.Entry<K, V>> entryIterator() {
        return this.map.entrySet().iterator();
    }

    public int hashCode() {
        return this.map.hashCode();
    }

    public boolean put(K k, V v) {
        throw new UnsupportedOperationException();
    }

    public boolean putAll(K k, Iterable<? extends V> iterable) {
        throw new UnsupportedOperationException();
    }

    public boolean remove(Object obj, Object obj2) {
        return this.map.entrySet().remove(new ImmutableEntry(obj, obj2));
    }

    public int size() {
        return this.map.size();
    }

    public Set<Map.Entry<K, V>> entries() {
        return this.map.entrySet();
    }

    public Set<V> get(K k) {
        return new o0ooOOo(this, k);
    }

    public boolean putAll(o000OO0O o000oo0o) {
        throw new UnsupportedOperationException();
    }

    public Set<V> removeAll(Object obj) {
        HashSet hashSet = new HashSet(2);
        if (!this.map.containsKey(obj)) {
            return hashSet;
        }
        hashSet.add(this.map.remove(obj));
        return hashSet;
    }

    public Set<V> replaceValues(K k, Iterable<? extends V> iterable) {
        throw new UnsupportedOperationException();
    }
}
