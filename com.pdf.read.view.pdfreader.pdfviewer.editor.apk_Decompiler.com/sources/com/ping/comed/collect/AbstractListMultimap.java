package com.ping.comed.collect;

import java.util.Collection;
import java.util.List;
import java.util.Map;
import oOOO0O0O.oOo00Oo0.o000000O;

abstract class AbstractListMultimap<K, V> extends AbstractMapBasedMultimap<K, V> implements o000000O {
    private static final long serialVersionUID = 6588350623831699109L;

    public AbstractListMultimap(Map<K, Collection<V>> map) {
        super(map);
    }

    public Map<K, Collection<V>> asMap() {
        return super.asMap();
    }

    public abstract List<V> createCollection();

    public boolean equals(Object obj) {
        return super.equals(obj);
    }

    public boolean put(K k, V v) {
        return super.put(k, v);
    }

    public List<V> createUnmodifiableEmptyCollection() {
        return ImmutableList.of();
    }

    public List<V> get(K k) {
        return (List) super.get(k);
    }

    public List<V> removeAll(Object obj) {
        return (List) super.removeAll(obj);
    }

    public List<V> replaceValues(K k, Iterable<? extends V> iterable) {
        return (List) super.replaceValues(k, iterable);
    }
}
