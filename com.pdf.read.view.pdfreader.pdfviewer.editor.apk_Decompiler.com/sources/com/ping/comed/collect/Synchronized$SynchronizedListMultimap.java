package com.ping.comed.collect;

import java.util.List;
import oOOO0O0O.oOo00Oo0.o000000O;

class Synchronized$SynchronizedListMultimap<K, V> extends Synchronized$SynchronizedMultimap<K, V> implements o000000O {
    private static final long serialVersionUID = 0;

    public Synchronized$SynchronizedListMultimap(o000000O o000000o, Object obj) {
        super(o000000o, obj);
    }

    public o000000O delegate() {
        return (o000000O) super.delegate();
    }

    public List<V> get(K k) {
        List<V> eyd3OXAZgV;
        synchronized (this.mutex) {
            eyd3OXAZgV = o0ooOOo.eyd3OXAZgV(this.mutex, delegate().get(k));
        }
        return eyd3OXAZgV;
    }

    public List<V> removeAll(Object obj) {
        List<V> removeAll;
        synchronized (this.mutex) {
            removeAll = delegate().removeAll(obj);
        }
        return removeAll;
    }

    public List<V> replaceValues(K k, Iterable<? extends V> iterable) {
        List<V> replaceValues;
        synchronized (this.mutex) {
            replaceValues = delegate().replaceValues(k, iterable);
        }
        return replaceValues;
    }
}
