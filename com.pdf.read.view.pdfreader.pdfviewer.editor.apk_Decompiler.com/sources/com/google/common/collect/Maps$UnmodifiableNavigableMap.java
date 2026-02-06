package com.google.common.collect;

import java.io.Serializable;
import java.util.Collections;
import java.util.Map;
import java.util.NavigableMap;
import java.util.NavigableSet;
import java.util.Set;
import java.util.SortedMap;
import oOOO0O0O.o0Ooo.C5212OooooO0;

class Maps$UnmodifiableNavigableMap<K, V> extends C5212OooooO0 implements NavigableMap<K, V>, Serializable {
    private final NavigableMap<K, ? extends V> delegate;
    private transient Maps$UnmodifiableNavigableMap<K, V> descendingMap;

    public Maps$UnmodifiableNavigableMap(NavigableMap<K, ? extends V> navigableMap) {
        this.delegate = navigableMap;
    }

    public Map.Entry<K, V> ceilingEntry(K k) {
        return C4924OoooOoO.DxDJysLV5r(this.delegate.ceilingEntry(k));
    }

    public K ceilingKey(K k) {
        return this.delegate.ceilingKey(k);
    }

    public NavigableSet<K> descendingKeySet() {
        return C4924OoooOoO.OooOo0O(this.delegate.descendingKeySet());
    }

    public NavigableMap<K, V> descendingMap() {
        Maps$UnmodifiableNavigableMap<K, V> maps$UnmodifiableNavigableMap = this.descendingMap;
        if (maps$UnmodifiableNavigableMap != null) {
            return maps$UnmodifiableNavigableMap;
        }
        Maps$UnmodifiableNavigableMap<K, V> maps$UnmodifiableNavigableMap2 = new Maps$UnmodifiableNavigableMap<>(this.delegate.descendingMap(), this);
        this.descendingMap = maps$UnmodifiableNavigableMap2;
        return maps$UnmodifiableNavigableMap2;
    }

    public Map.Entry<K, V> firstEntry() {
        return C4924OoooOoO.DxDJysLV5r(this.delegate.firstEntry());
    }

    public Map.Entry<K, V> floorEntry(K k) {
        return C4924OoooOoO.DxDJysLV5r(this.delegate.floorEntry(k));
    }

    public K floorKey(K k) {
        return this.delegate.floorKey(k);
    }

    public SortedMap<K, V> headMap(K k) {
        return headMap(k, false);
    }

    public Map.Entry<K, V> higherEntry(K k) {
        return C4924OoooOoO.DxDJysLV5r(this.delegate.higherEntry(k));
    }

    public K higherKey(K k) {
        return this.delegate.higherKey(k);
    }

    public Set<K> keySet() {
        return navigableKeySet();
    }

    public Map.Entry<K, V> lastEntry() {
        return C4924OoooOoO.DxDJysLV5r(this.delegate.lastEntry());
    }

    public Map.Entry<K, V> lowerEntry(K k) {
        return C4924OoooOoO.DxDJysLV5r(this.delegate.lowerEntry(k));
    }

    public K lowerKey(K k) {
        return this.delegate.lowerKey(k);
    }

    public NavigableSet<K> navigableKeySet() {
        return C4924OoooOoO.OooOo0O(this.delegate.navigableKeySet());
    }

    public final Map.Entry<K, V> pollFirstEntry() {
        throw new UnsupportedOperationException();
    }

    public final Map.Entry<K, V> pollLastEntry() {
        throw new UnsupportedOperationException();
    }

    public SortedMap<K, V> subMap(K k, K k2) {
        return subMap(k, true, k2, false);
    }

    public SortedMap<K, V> tailMap(K k) {
        return tailMap(k, true);
    }

    public NavigableMap<K, V> headMap(K k, boolean z) {
        NavigableMap<K, ? extends V> headMap = this.delegate.headMap(k, z);
        headMap.getClass();
        return headMap instanceof Maps$UnmodifiableNavigableMap ? headMap : new Maps$UnmodifiableNavigableMap(headMap);
    }

    public NavigableMap<K, V> subMap(K k, boolean z, K k2, boolean z2) {
        NavigableMap<K, ? extends V> subMap = this.delegate.subMap(k, z, k2, z2);
        subMap.getClass();
        return subMap instanceof Maps$UnmodifiableNavigableMap ? subMap : new Maps$UnmodifiableNavigableMap(subMap);
    }

    public NavigableMap<K, V> tailMap(K k, boolean z) {
        NavigableMap<K, ? extends V> tailMap = this.delegate.tailMap(k, z);
        tailMap.getClass();
        return tailMap instanceof Maps$UnmodifiableNavigableMap ? tailMap : new Maps$UnmodifiableNavigableMap(tailMap);
    }

    public Maps$UnmodifiableNavigableMap(NavigableMap<K, ? extends V> navigableMap, Maps$UnmodifiableNavigableMap<K, V> maps$UnmodifiableNavigableMap) {
        this.delegate = navigableMap;
        this.descendingMap = maps$UnmodifiableNavigableMap;
    }

    public SortedMap<K, V> delegate() {
        return Collections.unmodifiableSortedMap(this.delegate);
    }
}
