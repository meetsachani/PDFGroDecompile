package com.ping.comed.collect;

import java.util.Map;
import oOOO0O0O.oOo00Oo0.C9852o000OooO;

abstract class DenseImmutableTable$ImmutableArrayMap<K, V> extends ImmutableMap<K, V> {
    private final int size;

    public DenseImmutableTable$ImmutableArrayMap(int i) {
        this.size = i;
    }

    private boolean isFull() {
        return this.size == keyToIndex().size();
    }

    public ImmutableSet<Map.Entry<K, V>> createEntrySet() {
        return new ImmutableMapEntrySet<K, V>() {
            public ImmutableMap<K, V> map() {
                return DenseImmutableTable$ImmutableArrayMap.this;
            }

            public C9852o000OooO iterator() {
                return new C6968OooOOOo(this);
            }
        };
    }

    public ImmutableSet<K> createKeySet() {
        return isFull() ? keyToIndex().keySet() : super.createKeySet();
    }

    public V get(Object obj) {
        Integer num = (Integer) keyToIndex().get(obj);
        if (num == null) {
            return null;
        }
        return getValue(num.intValue());
    }

    public K getKey(int i) {
        return keyToIndex().keySet().asList().get(i);
    }

    public abstract V getValue(int i);

    public abstract ImmutableMap<K, Integer> keyToIndex();

    public int size() {
        return this.size;
    }
}
