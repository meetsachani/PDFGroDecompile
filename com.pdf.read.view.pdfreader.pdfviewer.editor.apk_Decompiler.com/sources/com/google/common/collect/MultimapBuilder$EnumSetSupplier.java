package com.google.common.collect;

import java.io.Serializable;
import java.lang.Enum;
import java.util.EnumSet;
import java.util.Set;
import oOOO0O0O.o0Ooo0oO.C5382OooOo;

final class MultimapBuilder$EnumSetSupplier<V extends Enum<V>> implements C5382OooOo, Serializable {
    private final Class<V> clazz;

    public MultimapBuilder$EnumSetSupplier(Class<V> cls) {
        cls.getClass();
        this.clazz = cls;
    }

    public Set<V> get() {
        return EnumSet.noneOf(this.clazz);
    }
}
