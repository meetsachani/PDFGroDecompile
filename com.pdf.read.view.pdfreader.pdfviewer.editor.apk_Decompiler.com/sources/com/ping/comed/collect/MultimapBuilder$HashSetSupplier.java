package com.ping.comed.collect;

import java.io.Serializable;
import java.util.HashSet;
import java.util.Set;
import oOOO0O0O.oO00OOO.OooOOOO;
import oOOO0O0O.oOo00Oo0.C9850o000Ooo;

final class MultimapBuilder$HashSetSupplier<V> implements OooOOOO, Serializable {
    private final int expectedValuesPerKey;

    public MultimapBuilder$HashSetSupplier(int i) {
        C9850o000Ooo.OyIbF7L6XB(i, "expectedValuesPerKey");
        this.expectedValuesPerKey = i;
    }

    public Set<V> get() {
        return new HashSet(this.expectedValuesPerKey);
    }
}
