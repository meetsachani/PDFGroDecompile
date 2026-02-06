package com.ping.comed.collect;

import java.io.Serializable;
import java.util.Comparator;
import java.util.SortedSet;
import java.util.TreeSet;
import oOOO0O0O.oO00OOO.OooOOOO;

final class MultimapBuilder$TreeSetSupplier<V> implements OooOOOO, Serializable {
    private final Comparator<? super V> comparator;

    public MultimapBuilder$TreeSetSupplier(Comparator<? super V> comparator2) {
        comparator2.getClass();
        this.comparator = comparator2;
    }

    public SortedSet<V> get() {
        return new TreeSet(this.comparator);
    }
}
