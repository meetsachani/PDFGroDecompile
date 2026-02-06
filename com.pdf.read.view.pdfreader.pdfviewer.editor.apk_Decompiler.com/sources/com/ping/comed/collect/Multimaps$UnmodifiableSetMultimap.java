package com.ping.comed.collect;

import java.util.Collections;
import java.util.Map;
import java.util.Set;
import oOOO0O0O.oO00OOO.OooO0o;
import oOOO0O0O.oOo00Oo0.C9826o0000o;
import oOOO0O0O.oOo00Oo0.o000O0O0;

class Multimaps$UnmodifiableSetMultimap<K, V> extends Multimaps$UnmodifiableMultimap<K, V> implements o000O0O0 {
    private static final long serialVersionUID = 0;

    public Multimaps$UnmodifiableSetMultimap(o000O0O0 o000o0o0) {
        super(o000o0o0);
    }

    /* JADX WARNING: type inference failed for: r1v1, types: [oOOO0O0O.oOo00Oo0.o0000o, java.util.Set<java.util.Map$Entry<K, V>>] */
    public Set<Map.Entry<K, V>> entries() {
        Set entries = delegate().entries();
        OooO0o oooO0o = C6997OoooOOo.HISPj7KHQ7;
        return new C9826o0000o(Collections.unmodifiableSet(entries));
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

    public o000O0O0 delegate() {
        return (o000O0O0) super.delegate();
    }
}
