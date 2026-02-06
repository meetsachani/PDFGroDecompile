package com.ping.comed.collect;

import java.io.Serializable;
import java.util.Collection;
import java.util.Collections;
import java.util.Map;
import java.util.Set;
import oOOO0O0O.oO00OOO.OooO0o;
import oOOO0O0O.oOO0OO0O.Wja3o2vx62;
import oOOO0O0O.oOo00Oo0.C9786Oooo;
import oOOO0O0O.oOo00Oo0.C9826o0000o;
import oOOO0O0O.oOo00Oo0.C9832o0000oOO;
import oOOO0O0O.oOo00Oo0.C9850o000Ooo;
import oOOO0O0O.oOo00Oo0.o000;

class Multimaps$UnmodifiableMultimap<K, V> extends C9786Oooo implements Serializable {
    private static final long serialVersionUID = 0;
    final C9832o0000oOO delegate;
    transient Collection<Map.Entry<K, V>> entries;
    transient Set<K> keySet;
    transient o000 keys;
    transient Map<K, Collection<V>> map;
    transient Collection<V> values;

    public Multimaps$UnmodifiableMultimap(C9832o0000oOO o0000ooo) {
        o0000ooo.getClass();
        this.delegate = o0000ooo;
    }

    public Map<K, Collection<V>> asMap() {
        Map<K, Collection<V>> map2 = this.map;
        if (map2 != null) {
            return map2;
        }
        Map<K, Collection<V>> unmodifiableMap = Collections.unmodifiableMap(C6997OoooOOo.OooO00o(this.delegate.asMap(), new Wja3o2vx62(18)));
        this.map = unmodifiableMap;
        return unmodifiableMap;
    }

    public void clear() {
        throw new UnsupportedOperationException();
    }

    public Collection<Map.Entry<K, V>> entries() {
        C9826o0000o o0000o;
        Collection<Map.Entry<K, V>> collection = this.entries;
        if (collection == null) {
            Collection entries2 = this.delegate.entries();
            if (entries2 instanceof Set) {
                OooO0o oooO0o = C6997OoooOOo.HISPj7KHQ7;
                o0000o = new C9826o0000o(Collections.unmodifiableSet((Set) entries2));
            } else {
                o0000o = new C9826o0000o(Collections.unmodifiableCollection(entries2));
            }
            collection = o0000o;
            this.entries = collection;
        }
        return collection;
    }

    public Collection<V> get(K k) {
        return C9850o000Ooo.Wja3o2vx62(this.delegate.get(k));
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

    public o000 keys() {
        o000 o000 = this.keys;
        if (o000 == null) {
            o000 = this.delegate.keys();
            int i = C7001Ooooo00.HISPj7KHQ7;
            if (!(o000 instanceof Multisets$UnmodifiableMultiset) && !(o000 instanceof ImmutableMultiset)) {
                o000.getClass();
                o000 = new Multisets$UnmodifiableMultiset(o000);
            }
            this.keys = o000;
        }
        return o000;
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

    public C9832o0000oOO delegate() {
        return this.delegate;
    }

    public boolean putAll(C9832o0000oOO o0000ooo) {
        throw new UnsupportedOperationException();
    }
}
