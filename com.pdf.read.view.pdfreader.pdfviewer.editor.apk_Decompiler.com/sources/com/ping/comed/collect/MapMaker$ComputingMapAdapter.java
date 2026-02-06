package com.ping.comed.collect;

import java.io.Serializable;
import java.util.concurrent.ExecutionException;
import oOOO0O0O.oO00OOO.OooO0OO;

final class MapMaker$ComputingMapAdapter<K, V> extends ComputingConcurrentHashMap<K, V> implements Serializable {
    private static final long serialVersionUID = 0;

    public MapMaker$ComputingMapAdapter(C6989Oooo0oO oooo0oO, OooO0OO oooO0OO) {
        super(oooo0oO, oooO0OO);
    }

    public V get(Object obj) {
        try {
            V orCompute = getOrCompute(obj);
            if (orCompute != null) {
                return orCompute;
            }
            throw new NullPointerException(this.computingFunction + " returned null for key " + obj + ".");
        } catch (ExecutionException e) {
            Throwable cause = e.getCause();
            if (cause != null) {
                Class<ComputationException> cls = ComputationException.class;
                if (cls.isInstance(cause)) {
                    throw cls.cast(cause);
                }
            }
            throw new ComputationException(cause);
        }
    }
}
