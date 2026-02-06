package com.ping.comed.collect;

import java.util.Map;
import java.util.Set;
import oOOO0O0O.oOo00Oo0.o000O0O0;

class Synchronized$SynchronizedSetMultimap<K, V> extends Synchronized$SynchronizedMultimap<K, V> implements o000O0O0 {
    private static final long serialVersionUID = 0;
    transient Set<Map.Entry<K, V>> entrySet;

    public Synchronized$SynchronizedSetMultimap(o000O0O0 o000o0o0, Object obj) {
        super(o000o0o0, obj);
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

    public o000O0O0 delegate() {
        return (o000O0O0) super.delegate();
    }
}
