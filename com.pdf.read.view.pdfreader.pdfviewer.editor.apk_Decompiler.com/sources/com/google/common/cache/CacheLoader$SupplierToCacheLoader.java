package com.google.common.cache;

import java.io.Serializable;
import oOOO0O0O.o0Ooo0oO.C5382OooOo;

final class CacheLoader$SupplierToCacheLoader<V> extends Wja3o2vx62 implements Serializable {
    private static final long serialVersionUID = 0;
    private final C5382OooOo computingSupplier;

    public CacheLoader$SupplierToCacheLoader(C5382OooOo oooOo) {
        oooOo.getClass();
        this.computingSupplier = oooOo;
    }

    public V load(Object obj) {
        obj.getClass();
        return this.computingSupplier.get();
    }
}
