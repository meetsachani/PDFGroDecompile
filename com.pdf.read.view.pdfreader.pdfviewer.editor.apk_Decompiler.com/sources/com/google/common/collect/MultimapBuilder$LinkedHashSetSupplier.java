package com.google.common.collect;

import java.io.Serializable;
import java.util.Set;
import oOOO0O0O.o0Ooo0oO.C5382OooOo;
import oOOO0O0O.oO0oOOO.C8275HISPj7KHQ7;

final class MultimapBuilder$LinkedHashSetSupplier<V> implements C5382OooOo, Serializable {
    private final int expectedValuesPerKey;

    public MultimapBuilder$LinkedHashSetSupplier(int i) {
        C8275HISPj7KHQ7.OooO(i, "expectedValuesPerKey");
        this.expectedValuesPerKey = i;
    }

    public Set<V> get() {
        return CompactLinkedHashSet.createWithExpectedSize(this.expectedValuesPerKey);
    }
}
