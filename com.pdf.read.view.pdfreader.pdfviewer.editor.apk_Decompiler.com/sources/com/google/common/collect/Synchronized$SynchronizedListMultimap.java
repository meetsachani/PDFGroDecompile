package com.google.common.collect;

import java.util.List;
import oOOO0O0O.o0Ooo.o0000O0;

final class Synchronized$SynchronizedListMultimap<K, V> extends Synchronized$SynchronizedMultimap<K, V> implements o0000O0 {
    private static final long serialVersionUID = 0;

    public Synchronized$SynchronizedListMultimap(o0000O0 o0000o0, Object obj) {
        super(o0000o0, obj);
    }

    public List<V> get(K k) {
        List<V> OooOO0;
        synchronized (this.mutex) {
            OooOO0 = C4924OoooOoO.OooOO0(this.mutex, delegate().get(k));
        }
        return OooOO0;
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

    public o0000O0 delegate() {
        return (o0000O0) super.delegate();
    }
}
