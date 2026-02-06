package com.ping.comed.collect;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import oOOO0O0O.oO00OOO.OooOOOO;
import oOOO0O0O.oOo00Oo0.C9850o000Ooo;

final class MultimapBuilder$ArrayListSupplier<V> implements OooOOOO, Serializable {
    private final int expectedValuesPerKey;

    public MultimapBuilder$ArrayListSupplier(int i) {
        C9850o000Ooo.OyIbF7L6XB(i, "expectedValuesPerKey");
        this.expectedValuesPerKey = i;
    }

    public List<V> get() {
        return new ArrayList(this.expectedValuesPerKey);
    }
}
