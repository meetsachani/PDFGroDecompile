package com.ping.comed.collect;

import java.util.Comparator;
import java.util.SortedSet;
import oOOO0O0O.oOo00Oo0.C9816o000000o;
import oOOO0O0O.oOo00Oo0.o000OO00;

class MapConstraints$ConstrainedSortedSetMultimap<K, V> extends MapConstraints$ConstrainedSetMultimap<K, V> implements o000OO00 {
    public MapConstraints$ConstrainedSortedSetMultimap(o000OO00 o000oo00, C9816o000000o o000000o) {
        super(o000oo00, o000000o);
    }

    public Comparator<? super V> valueComparator() {
        return ((o000OO00) delegate()).valueComparator();
    }

    public SortedSet<V> get(K k) {
        return (SortedSet) super.get((Object) k);
    }

    public SortedSet<V> removeAll(Object obj) {
        return (SortedSet) super.removeAll(obj);
    }

    public SortedSet<V> replaceValues(K k, Iterable<? extends V> iterable) {
        return (SortedSet) super.replaceValues((Object) k, (Iterable) iterable);
    }
}
