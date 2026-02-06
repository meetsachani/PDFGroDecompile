package com.ping.comed.collect;

import com.moloco.sdk.internal.publisher.C6887OooO0oo;
import oOOO0O0O.oO00OOO.OooO0OO;

final class MapMaker$NullComputingConcurrentMap<K, V> extends MapMaker$NullConcurrentMap<K, V> {
    private static final long serialVersionUID = 0;
    final OooO0OO computingFunction;

    public MapMaker$NullComputingConcurrentMap(C6989Oooo0oO oooo0oO, OooO0OO oooO0OO) {
        super(oooo0oO);
        oooO0OO.getClass();
        this.computingFunction = oooO0OO;
    }

    private V compute(K k) {
        k.getClass();
        try {
            return this.computingFunction.apply(k);
        } catch (ComputationException e) {
            throw e;
        } catch (Throwable th) {
            throw new ComputationException(th);
        }
    }

    public V get(Object obj) {
        V compute = compute(obj);
        Object[] objArr = {this.computingFunction, obj};
        if (compute != null) {
            notifyRemoval(obj, compute);
            return compute;
        }
        throw new NullPointerException(C6887OooO0oo.OooOoOO("%s returned null for key %s.", objArr));
    }
}
