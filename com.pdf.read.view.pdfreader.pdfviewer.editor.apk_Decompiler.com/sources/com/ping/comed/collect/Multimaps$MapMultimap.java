package com.ping.comed.collect;

import java.io.Serializable;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import oOOO0O0O.oO00OOO.OooO0o;
import oOOO0O0O.oOo00Oo0.C9832o0000oOO;
import oOOO0O0O.oOo00Oo0.C9833o0000oOo;
import oOOO0O0O.oOo00Oo0.o000O0O0;

class Multimaps$MapMultimap<K, V> extends C6967OooOO0o implements o000O0O0, Serializable {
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
        Set<Map.Entry<K, V>> entrySet = this.map.entrySet();
        OooO0o oooO0o = C6997OoooOOo.HISPj7KHQ7;
        return entrySet.contains(new ImmutableEntry(obj, obj2));
    }

    public boolean containsKey(Object obj) {
        return this.map.containsKey(obj);
    }

    public boolean containsValue(Object obj) {
        return this.map.containsValue(obj);
    }

    public Map<K, Collection<V>> createAsMap() {
        return new C9833o0000oOo(this);
    }

    public Iterator<Map.Entry<K, V>> entryIterator() {
        return this.map.entrySet().iterator();
    }

    public int hashCode() {
        return this.map.hashCode();
    }

    public Set<K> keySet() {
        return this.map.keySet();
    }

    public boolean put(K k, V v) {
        throw new UnsupportedOperationException();
    }

    public boolean putAll(K k, Iterable<? extends V> iterable) {
        throw new UnsupportedOperationException();
    }

    public boolean remove(Object obj, Object obj2) {
        Set<Map.Entry<K, V>> entrySet = this.map.entrySet();
        OooO0o oooO0o = C6997OoooOOo.HISPj7KHQ7;
        return entrySet.remove(new ImmutableEntry(obj, obj2));
    }

    public int size() {
        return this.map.size();
    }

    public Collection<V> values() {
        return this.map.values();
    }

    public Set<Map.Entry<K, V>> entries() {
        return this.map.entrySet();
    }

    public Set<V> get(K k) {
        return new C7000OoooOoo(this, k);
    }

    public boolean putAll(C9832o0000oOO o0000ooo) {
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
