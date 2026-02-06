package com.ping.comed.collect;

import java.io.Serializable;
import java.util.LinkedHashSet;
import java.util.Set;
import oOOO0O0O.oO00OOO.OooOOOO;
import oOOO0O0O.oOo00Oo0.C9850o000Ooo;

final class MultimapBuilder$LinkedHashSetSupplier<V> implements OooOOOO, Serializable {
    private final int expectedValuesPerKey;

    public MultimapBuilder$LinkedHashSetSupplier(int i) {
        C9850o000Ooo.OyIbF7L6XB(i, "expectedValuesPerKey");
        this.expectedValuesPerKey = i;
    }

    public Set<V> get() {
        return new LinkedHashSet(this.expectedValuesPerKey);
    }
}
