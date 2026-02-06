package com.google.common.collect;

import java.util.Map;
import java.util.Set;
import oOOO0O0O.o0Ooo.C5266o000o00o;

class Synchronized$SynchronizedSetMultimap<K, V> extends Synchronized$SynchronizedMultimap<K, V> implements C5266o000o00o {
    private static final long serialVersionUID = 0;
    transient Set<Map.Entry<K, V>> entrySet;

    public Synchronized$SynchronizedSetMultimap(C5266o000o00o o000o00o, Object obj) {
        super(o000o00o, obj);
    }

    public Set<Map.Entry<K, V>> entries() {
        Set<Map.Entry<K, V>> set;
        synchronized (this.mutex) {
            try {
                if (this.entrySet == null) {
                    this.entrySet = new Synchronized$SynchronizedSet(delegate().entries(), this.mutex);
                }
                set = this.entrySet;
            } catch (Throwable th) {
                throw th;
            }
        }
        return set;
    }

    public Set<V> get(K k) {
        Synchronized$SynchronizedSet synchronized$SynchronizedSet;
        synchronized (this.mutex) {
            synchronized$SynchronizedSet = new Synchronized$SynchronizedSet(delegate().get(k), this.mutex);
        }
        return synchronized$SynchronizedSet;
    }

    public Set<V> removeAll(Object obj) {
        Set<V> removeAll;
        synchronized (this.mutex) {
            removeAll = delegate().removeAll(obj);
        }
        return removeAll;
    }

    public Set<V> replaceValues(K k, Iterable<? extends V> iterable) {
        Set<V> replaceValues;
        synchronized (this.mutex) {
            replaceValues = delegate().replaceValues(k, iterable);
        }
        return replaceValues;
    }

    public C5266o000o00o delegate() {
        return (C5266o000o00o) super.delegate();
    }
}
