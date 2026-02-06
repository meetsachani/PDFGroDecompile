package com.ping.comed.collect;

import java.util.Collections;
import java.util.List;
import oOOO0O0O.oOo00Oo0.o000000O;

class Multimaps$UnmodifiableListMultimap<K, V> extends Multimaps$UnmodifiableMultimap<K, V> implements o000000O {
    private static final long serialVersionUID = 0;

    public Multimaps$UnmodifiableListMultimap(o000000O o000000o) {
        super(o000000o);
    }

    public o000000O delegate() {
        return (o000000O) super.delegate();
    }

    public List<V> get(K k) {
        return Collections.unmodifiableList(delegate().get(k));
    }

    public List<V> removeAll(Object obj) {
        throw new UnsupportedOperationException();
    }

    public List<V> replaceValues(K k, Iterable<? extends V> iterable) {
        throw new UnsupportedOperationException();
    }
}
