package com.ping.comed.collect;

import java.io.Serializable;
import java.lang.Enum;
import java.util.EnumSet;
import java.util.Set;
import oOOO0O0O.oO00OOO.OooOOOO;

final class MultimapBuilder$EnumSetSupplier<V extends Enum<V>> implements OooOOOO, Serializable {
    private final Class<V> clazz;

    public MultimapBuilder$EnumSetSupplier(Class<V> cls) {
        cls.getClass();
        this.clazz = cls;
    }

    public Set<V> get() {
        return EnumSet.noneOf(this.clazz);
    }
}
