package com.google.common.collect;

import java.util.Map;

final class Synchronized$SynchronizedEntry<K, V> extends Synchronized$SynchronizedObject implements Map.Entry<K, V> {
    private static final long serialVersionUID = 0;

    public Synchronized$SynchronizedEntry(Map.Entry<K, V> entry, Object obj) {
        super(entry, obj);
    }

    public boolean equals(Object obj) {
        boolean equals;
        synchronized (this.mutex) {
            equals = delegate().equals(obj);
        }
        return equals;
    }

    public K getKey() {
        K key;
        synchronized (this.mutex) {
            key = delegate().getKey();
        }
        return key;
    }

    public V getValue() {
        V value;
        synchronized (this.mutex) {
            value = delegate().getValue();
        }
        return value;
    }

    public int hashCode() {
        int hashCode;
        synchronized (this.mutex) {
            hashCode = delegate().hashCode();
        }
        return hashCode;
    }

    public V setValue(V v) {
        V value;
        synchronized (this.mutex) {
            value = delegate().setValue(v);
        }
        return value;
    }

    public Map.Entry<K, V> delegate() {
        return (Map.Entry) super.delegate();
    }
}
