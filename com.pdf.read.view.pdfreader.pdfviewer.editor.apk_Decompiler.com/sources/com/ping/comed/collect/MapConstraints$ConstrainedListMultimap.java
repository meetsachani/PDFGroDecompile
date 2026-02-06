package com.ping.comed.collect;

import java.util.List;
import oOOO0O0O.oOo00Oo0.C9816o000000o;
import oOOO0O0O.oOo00Oo0.o000000O;

class MapConstraints$ConstrainedListMultimap<K, V> extends MapConstraints$ConstrainedMultimap<K, V> implements o000000O {
    public MapConstraints$ConstrainedListMultimap(o000000O o000000o, C9816o000000o o000000o2) {
        super(o000000o, o000000o2);
    }

    public List<V> get(K k) {
        return (List) super.get(k);
    }

    public List<V> removeAll(Object obj) {
        return (List) super.removeAll(obj);
    }

    public List<V> replaceValues(K k, Iterable<? extends V> iterable) {
        return (List) super.replaceValues(k, iterable);
    }
}
