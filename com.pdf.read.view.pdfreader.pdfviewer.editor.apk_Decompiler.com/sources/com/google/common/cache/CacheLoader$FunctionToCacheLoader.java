package com.google.common.cache;

import java.io.Serializable;
import oOOO0O0O.o0Ooo0oO.C5368OooO0o;

final class CacheLoader$FunctionToCacheLoader<K, V> extends Wja3o2vx62 implements Serializable {
    private static final long serialVersionUID = 0;
    private final C5368OooO0o computingFunction;

    public CacheLoader$FunctionToCacheLoader(C5368OooO0o oooO0o) {
        oooO0o.getClass();
        this.computingFunction = oooO0o;
    }

    public V load(K k) {
        C5368OooO0o oooO0o = this.computingFunction;
        k.getClass();
        return oooO0o.apply(k);
    }
}
