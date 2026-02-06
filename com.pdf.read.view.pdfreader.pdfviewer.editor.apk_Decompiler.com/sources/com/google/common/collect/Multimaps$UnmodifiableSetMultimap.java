package com.google.common.collect;

import java.util.Collections;
import java.util.Map;
import java.util.Set;
import oOOO0O0O.o0Ooo.C5266o000o00o;
import oOOO0O0O.o0Ooo.o000O00;

class Multimaps$UnmodifiableSetMultimap<K, V> extends Multimaps$UnmodifiableMultimap<K, V> implements C5266o000o00o {
    private static final long serialVersionUID = 0;

    public Multimaps$UnmodifiableSetMultimap(C5266o000o00o o000o00o) {
        super(o000o00o);
    }

    /* JADX WARNING: type inference failed for: r1v0, types: [oOOO0O0O.o0Ooo.o000O00, java.util.Set<java.util.Map$Entry<K, V>>] */
    public Set<Map.Entry<K, V>> entries() {
        return new o000O00(Collections.unmodifiableSet(delegate().entries()));
    }

    public Set<V> get(K k) {
        return Collections.unmodifiableSet(delegate().get(k));
    }

    public Set<V> removeAll(Object obj) {
        throw new UnsupportedOperationException();
    }

    public Set<V> replaceValues(K k, Iterable<? extends V> iterable) {
        throw new UnsupportedOperationException();
    }

    public C5266o000o00o delegate() {
        return (C5266o000o00o) super.delegate();
    }
}
