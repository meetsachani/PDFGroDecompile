package com.google.common.collect;

import java.io.Serializable;
import java.util.Collection;
import java.util.Collections;
import java.util.Map;
import java.util.Set;
import oOOO0O0O.HISPj7KHQ7.Wja3o2vx62;
import oOOO0O0O.o0Ooo.C5207OoooOo0;
import oOOO0O0O.o0Ooo.o000O00;
import oOOO0O0O.o0Ooo.o000O0O;
import oOOO0O0O.o0Ooo.o000OO0O;
import oOOO0O0O.o0Ooo.o000OOO;

class Multimaps$UnmodifiableMultimap<K, V> extends C5207OoooOo0 implements Serializable {
    private static final long serialVersionUID = 0;
    final o000OO0O delegate;
    transient Collection<Map.Entry<K, V>> entries;
    transient Set<K> keySet;
    transient o000OOO keys;
    transient Map<K, Collection<V>> map;
    transient Collection<V> values;

    public Multimaps$UnmodifiableMultimap(o000OO0O o000oo0o) {
        o000oo0o.getClass();
        this.delegate = o000oo0o;
    }

    /* JADX WARNING: type inference failed for: r1v0, types: [oOOO0O0O.o0Ooo0oO.OooO0o, java.lang.Object] */
    public Map<K, Collection<V>> asMap() {
        Map<K, Collection<V>> map2 = this.map;
        if (map2 != null) {
            return map2;
        }
        Map<K, Collection<V>> unmodifiableMap = Collections.unmodifiableMap(new o000O0O(this.delegate.asMap(), C4924OoooOoO.R7N8DF4OVS(new Object())));
        this.map = unmodifiableMap;
        return unmodifiableMap;
    }

    public void clear() {
        throw new UnsupportedOperationException();
    }

    public Collection<Map.Entry<K, V>> entries() {
        Collection<Map.Entry<K, V>> collection = this.entries;
        if (collection == null) {
            Collection entries2 = this.delegate.entries();
            collection = entries2 instanceof Set ? new o000O00(Collections.unmodifiableSet((Set) entries2)) : new o000O00(Collections.unmodifiableCollection(entries2));
            this.entries = collection;
        }
        return collection;
    }

    public Collection<V> get(K k) {
        return Wja3o2vx62.OooO0Oo(this.delegate.get(k));
    }

    public Set<K> keySet() {
        Set<K> set = this.keySet;
        if (set != null) {
            return set;
        }
        Set<K> unmodifiableSet = Collections.unmodifiableSet(this.delegate.keySet());
        this.keySet = unmodifiableSet;
        return unmodifiableSet;
    }

    public o000OOO keys() {
        o000OOO o000ooo = this.keys;
        if (o000ooo == null) {
            o000ooo = this.delegate.keys();
            if (!(o000ooo instanceof Multisets$UnmodifiableMultiset) && !(o000ooo instanceof ImmutableMultiset)) {
                o000ooo.getClass();
                o000ooo = new Multisets$UnmodifiableMultiset(o000ooo);
            }
            this.keys = o000ooo;
        }
        return o000ooo;
    }

    public boolean put(K k, V v) {
        throw new UnsupportedOperationException();
    }

    public boolean putAll(K k, Iterable<? extends V> iterable) {
        throw new UnsupportedOperationException();
    }

    public boolean remove(Object obj, Object obj2) {
        throw new UnsupportedOperationException();
    }

    public Collection<V> removeAll(Object obj) {
        throw new UnsupportedOperationException();
    }

    public Collection<V> replaceValues(K k, Iterable<? extends V> iterable) {
        throw new UnsupportedOperationException();
    }

    public Collection<V> values() {
        Collection<V> collection = this.values;
        if (collection != null) {
            return collection;
        }
        Collection<V> unmodifiableCollection = Collections.unmodifiableCollection(this.delegate.values());
        this.values = unmodifiableCollection;
        return unmodifiableCollection;
    }

    public o000OO0O delegate() {
        return this.delegate;
    }

    public boolean putAll(o000OO0O o000oo0o) {
        throw new UnsupportedOperationException();
    }
}
