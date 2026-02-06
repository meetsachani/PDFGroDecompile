package com.google.common.collect;

import java.util.Collections;
import java.util.List;
import oOOO0O0O.o0Ooo.o0000O0;

class Multimaps$UnmodifiableListMultimap<K, V> extends Multimaps$UnmodifiableMultimap<K, V> implements o0000O0 {
    private static final long serialVersionUID = 0;

    public Multimaps$UnmodifiableListMultimap(o0000O0 o0000o0) {
        super(o0000o0);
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

    public o0000O0 delegate() {
        return (o0000O0) super.delegate();
    }
}
