package com.ping.comed.collect;

import com.applovin.impl.sdk.utils.JsonUtils;
import java.util.Comparator;
import java.util.Map;

final class EmptyImmutableSortedMap<K, V> extends ImmutableSortedMap<K, V> {
    private final transient ImmutableSortedSet<K> keySet;

    public EmptyImmutableSortedMap(Comparator<? super K> comparator) {
        this.keySet = ImmutableSortedSet.emptySet(comparator);
    }

    public ImmutableSetMultimap<K, V> asMultimap() {
        return ImmutableSetMultimap.of();
    }

    public ImmutableSortedMap<K, V> createDescendingMap() {
        return new EmptyImmutableSortedMap(C7003OooooO0.from(comparator()).reverse(), this);
    }

    public ImmutableSet<Map.Entry<K, V>> createEntrySet() {
        throw new AssertionError("should never be called");
    }

    public ImmutableSet<Map.Entry<K, V>> entrySet() {
        return ImmutableSet.of();
    }

    public V get(Object obj) {
        return null;
    }

    public ImmutableSortedMap<K, V> headMap(K k, boolean z) {
        k.getClass();
        return this;
    }

    public boolean isEmpty() {
        return true;
    }

    public boolean isPartialView() {
        return false;
    }

    public int size() {
        return 0;
    }

    public ImmutableSortedMap<K, V> tailMap(K k, boolean z) {
        k.getClass();
        return this;
    }

    public String toString() {
        return JsonUtils.EMPTY_JSON;
    }

    public ImmutableCollection<V> values() {
        return ImmutableList.of();
    }

    public EmptyImmutableSortedMap(Comparator<? super K> comparator, ImmutableSortedMap<K, V> immutableSortedMap) {
        super(immutableSortedMap);
        this.keySet = ImmutableSortedSet.emptySet(comparator);
    }

    public ImmutableSortedSet<K> keySet() {
        return this.keySet;
    }
}
