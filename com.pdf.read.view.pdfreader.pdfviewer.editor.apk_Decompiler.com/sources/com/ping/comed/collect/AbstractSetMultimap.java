package com.ping.comed.collect;

import java.util.Collection;
import java.util.Map;
import java.util.Set;
import oOOO0O0O.oOo00Oo0.o000O0O0;

abstract class AbstractSetMultimap<K, V> extends AbstractMapBasedMultimap<K, V> implements o000O0O0 {
    private static final long serialVersionUID = 7431625294878419160L;

    public AbstractSetMultimap(Map<K, Collection<V>> map) {
        super(map);
    }

    public Map<K, Collection<V>> asMap() {
        return super.asMap();
    }

    public abstract Set<V> createCollection();

    public boolean equals(Object obj) {
        return super.equals(obj);
    }

    public boolean put(K k, V v) {
        return super.put(k, v);
    }

    public Set<V> createUnmodifiableEmptyCollection() {
        return ImmutableSet.of();
    }

    public Set<Map.Entry<K, V>> entries() {
        return (Set) super.entries();
    }

    public Set<V> get(K k) {
        return (Set) super.get(k);
    }

    public Set<V> removeAll(Object obj) {
        return (Set) super.removeAll(obj);
    }

    public Set<V> replaceValues(K k, Iterable<? extends V> iterable) {
        return (Set) super.replaceValues(k, iterable);
    }
}
