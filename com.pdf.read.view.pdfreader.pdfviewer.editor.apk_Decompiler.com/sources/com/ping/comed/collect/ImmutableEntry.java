package com.ping.comed.collect;

import java.io.Serializable;
import oOOO0O0O.oOo00Oo0.BsUTWEAMAI;

class ImmutableEntry<K, V> extends BsUTWEAMAI implements Serializable {
    private static final long serialVersionUID = 0;
    final K key;
    final V value;

    public ImmutableEntry(K k, V v) {
        this.key = k;
        this.value = v;
    }

    public final K getKey() {
        return this.key;
    }

    public final V getValue() {
        return this.value;
    }

    public final V setValue(V v) {
        throw new UnsupportedOperationException();
    }
}
