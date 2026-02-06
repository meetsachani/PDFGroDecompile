package com.ping.comed.collect;

import java.io.Serializable;
import java.util.AbstractMap;
import java.util.Collections;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentMap;
import oOOO0O0O.oOOoOoOO.C9591OooOO0o;

class MapMaker$NullConcurrentMap<K, V> extends AbstractMap<K, V> implements Serializable, ConcurrentMap<K, V> {
    private static final long serialVersionUID = 0;
    private final MapMaker$RemovalCause removalCause;
    private final C6987Oooo0o removalListener;

    public MapMaker$NullConcurrentMap(C6989Oooo0oO oooo0oO) {
        this.removalListener = (C6987Oooo0o) C9591OooOO0o.OooOO0O((C6987Oooo0o) oooo0oO.o0000OO, GenericMapMaker$NullListener.INSTANCE);
        this.removalCause = oooo0oO.o0000o0o;
    }

    public boolean containsKey(Object obj) {
        return false;
    }

    public boolean containsValue(Object obj) {
        return false;
    }

    public Set<Map.Entry<K, V>> entrySet() {
        return Collections.emptySet();
    }

    public V get(Object obj) {
        return null;
    }

    public void notifyRemoval(K k, V v) {
        this.removalListener.onRemoval(new MapMaker$RemovalNotification(k, v, this.removalCause));
    }

    public V put(K k, V v) {
        k.getClass();
        v.getClass();
        notifyRemoval(k, v);
        return null;
    }

    public V putIfAbsent(K k, V v) {
        return put(k, v);
    }

    public V remove(Object obj) {
        return null;
    }

    public V replace(K k, V v) {
        k.getClass();
        v.getClass();
        return null;
    }

    public boolean remove(Object obj, Object obj2) {
        return false;
    }

    public boolean replace(K k, V v, V v2) {
        k.getClass();
        v2.getClass();
        return false;
    }
}
