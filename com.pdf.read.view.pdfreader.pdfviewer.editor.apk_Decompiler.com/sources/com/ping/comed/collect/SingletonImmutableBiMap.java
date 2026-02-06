package com.ping.comed.collect;

import java.util.Map;
import oOOO0O0O.oO00OOO.OooO0o;
import oOOO0O0O.oOo00Oo0.C9850o000Ooo;

final class SingletonImmutableBiMap<K, V> extends ImmutableBiMap<K, V> {
    transient ImmutableBiMap<V, K> inverse;
    final transient K singleKey;
    final transient V singleValue;

    public SingletonImmutableBiMap(K k, V v) {
        C9850o000Ooo.SJowARcXwM(k, v);
        this.singleKey = k;
        this.singleValue = v;
    }

    public boolean containsKey(Object obj) {
        return this.singleKey.equals(obj);
    }

    public boolean containsValue(Object obj) {
        return this.singleValue.equals(obj);
    }

    public ImmutableSet<Map.Entry<K, V>> createEntrySet() {
        K k = this.singleKey;
        V v = this.singleValue;
        OooO0o oooO0o = C6997OoooOOo.HISPj7KHQ7;
        return ImmutableSet.of(new ImmutableEntry(k, v));
    }

    public ImmutableSet<K> createKeySet() {
        return ImmutableSet.of(this.singleKey);
    }

    public V get(Object obj) {
        if (this.singleKey.equals(obj)) {
            return this.singleValue;
        }
        return null;
    }

    public ImmutableBiMap<V, K> inverse() {
        ImmutableBiMap<V, K> immutableBiMap = this.inverse;
        if (immutableBiMap != null) {
            return immutableBiMap;
        }
        SingletonImmutableBiMap singletonImmutableBiMap = new SingletonImmutableBiMap(this.singleValue, this.singleKey, this);
        this.inverse = singletonImmutableBiMap;
        return singletonImmutableBiMap;
    }

    public boolean isPartialView() {
        return false;
    }

    public int size() {
        return 1;
    }

    private SingletonImmutableBiMap(K k, V v, ImmutableBiMap<V, K> immutableBiMap) {
        this.singleKey = k;
        this.singleValue = v;
        this.inverse = immutableBiMap;
    }

    public SingletonImmutableBiMap(Map.Entry<? extends K, ? extends V> entry) {
        this(entry.getKey(), entry.getValue());
    }
}
