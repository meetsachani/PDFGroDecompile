package com.google.common.collect;

import java.util.Collections;
import java.util.Comparator;
import java.util.SortedSet;
import oOOO0O0O.o0Ooo.C5279o000oo00;

class Multimaps$UnmodifiableSortedSetMultimap<K, V> extends Multimaps$UnmodifiableSetMultimap<K, V> implements C5279o000oo00 {
    private static final long serialVersionUID = 0;

    public Multimaps$UnmodifiableSortedSetMultimap(C5279o000oo00 o000oo00) {
        super(o000oo00);
    }

    public Comparator<? super V> valueComparator() {
        return delegate().valueComparator();
    }

    public SortedSet<V> get(K k) {
        return Collections.unmodifiableSortedSet(delegate().get(k));
    }

    public SortedSet<V> removeAll(Object obj) {
        throw new UnsupportedOperationException();
    }

    public SortedSet<V> replaceValues(K k, Iterable<? extends V> iterable) {
        throw new UnsupportedOperationException();
    }

    public C5279o000oo00 delegate() {
        return (C5279o000oo00) super.delegate();
    }
}
