package com.google.common.collect;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import oOOO0O0O.o0Ooo0oO.C5382OooOo;
import oOOO0O0O.oO0oOOO.C8275HISPj7KHQ7;

final class MultimapBuilder$ArrayListSupplier<V> implements C5382OooOo, Serializable {
    private final int expectedValuesPerKey;

    public MultimapBuilder$ArrayListSupplier(int i) {
        C8275HISPj7KHQ7.OooO(i, "expectedValuesPerKey");
        this.expectedValuesPerKey = i;
    }

    public List<V> get() {
        return new ArrayList(this.expectedValuesPerKey);
    }
}
