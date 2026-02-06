package com.ping.comed.cache;

import java.io.Serializable;
import oOOO0O0O.oO00OOO.OooO0OO;

final class CacheLoader$FunctionToCacheLoader<K, V> extends Wja3o2vx62 implements Serializable {
    private static final long serialVersionUID = 0;
    private final OooO0OO computingFunction;

    public CacheLoader$FunctionToCacheLoader(OooO0OO oooO0OO) {
        oooO0OO.getClass();
        this.computingFunction = oooO0OO;
    }

    public V load(K k) {
        OooO0OO oooO0OO = this.computingFunction;
        k.getClass();
        return oooO0OO.apply(k);
    }
}
