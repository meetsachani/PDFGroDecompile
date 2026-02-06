package com.google.common.collect;

import java.util.Comparator;
import java.util.SortedMap;

class Synchronized$SynchronizedSortedMap<K, V> extends Synchronized$SynchronizedMap<K, V> implements SortedMap<K, V> {
    private static final long serialVersionUID = 0;

    public Synchronized$SynchronizedSortedMap(SortedMap<K, V> sortedMap, Object obj) {
        super(sortedMap, obj);
    }

    public Comparator<? super K> comparator() {
        Comparator<? super K> comparator;
        synchronized (this.mutex) {
            comparator = delegate().comparator();
        }
        return comparator;
    }

    public K firstKey() {
        K firstKey;
        synchronized (this.mutex) {
            firstKey = delegate().firstKey();
        }
        return firstKey;
    }

    public SortedMap<K, V> headMap(K k) {
        Synchronized$SynchronizedSortedMap synchronized$SynchronizedSortedMap;
        synchronized (this.mutex) {
            synchronized$SynchronizedSortedMap = new Synchronized$SynchronizedSortedMap(delegate().headMap(k), this.mutex);
        }
        return synchronized$SynchronizedSortedMap;
    }

    public K lastKey() {
        K lastKey;
        synchronized (this.mutex) {
            lastKey = delegate().lastKey();
        }
        return lastKey;
    }

    public SortedMap<K, V> subMap(K k, K k2) {
        Synchronized$SynchronizedSortedMap synchronized$SynchronizedSortedMap;
        synchronized (this.mutex) {
            synchronized$SynchronizedSortedMap = new Synchronized$SynchronizedSortedMap(delegate().subMap(k, k2), this.mutex);
        }
        return synchronized$SynchronizedSortedMap;
    }

    public SortedMap<K, V> tailMap(K k) {
        Synchronized$SynchronizedSortedMap synchronized$SynchronizedSortedMap;
        synchronized (this.mutex) {
            synchronized$SynchronizedSortedMap = new Synchronized$SynchronizedSortedMap(delegate().tailMap(k), this.mutex);
        }
        return synchronized$SynchronizedSortedMap;
    }

    public SortedMap<K, V> delegate() {
        return (SortedMap) super.delegate();
    }
}
