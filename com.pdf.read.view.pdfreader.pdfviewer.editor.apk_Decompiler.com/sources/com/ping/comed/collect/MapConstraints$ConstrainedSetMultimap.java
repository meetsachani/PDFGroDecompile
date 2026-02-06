package com.ping.comed.collect;

import java.util.Map;
import java.util.Set;
import oOOO0O0O.oOo00Oo0.C9816o000000o;
import oOOO0O0O.oOo00Oo0.o000O0O0;

class MapConstraints$ConstrainedSetMultimap<K, V> extends MapConstraints$ConstrainedMultimap<K, V> implements o000O0O0 {
    public MapConstraints$ConstrainedSetMultimap(o000O0O0 o000o0o0, C9816o000000o o000000o) {
        super(o000o0o0, o000000o);
    }

    public Set<Map.Entry<K, V>> entries() {
        return (Set) super.entries();
    }

    public Set<V> get(K k) {
        return (Set) super.get(k);
    }

    public Set<V> removeAll(Object obj) {
        return (Set) super.removeAll(obj);
    }

    public Set<V> replaceValues(K k, Iterable<? extends V> iterable) {
        return (Set) super.replaceValues(k, iterable);
    }
}
