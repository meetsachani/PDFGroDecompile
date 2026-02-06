package com.ping.comed.collect;

import java.io.Serializable;
import java.util.Collections;
import java.util.Map;
import java.util.Set;
import oOOO0O0O.oOo00Oo0.OooOOO;

class Maps$UnmodifiableBiMap<K, V> extends C6971OooOOoo implements OooOOO, Serializable {
    private static final long serialVersionUID = 0;
    final OooOOO delegate;
    OooOOO inverse;
    final Map<K, V> unmodifiableMap;
    transient Set<V> values;

    public Maps$UnmodifiableBiMap(OooOOO oooOOO, OooOOO oooOOO2) {
        this.unmodifiableMap = Collections.unmodifiableMap(oooOOO);
        this.delegate = oooOOO;
        this.inverse = oooOOO2;
    }

    public V forcePut(K k, V v) {
        throw new UnsupportedOperationException();
    }

    public OooOOO inverse() {
        OooOOO oooOOO = this.inverse;
        if (oooOOO != null) {
            return oooOOO;
        }
        Maps$UnmodifiableBiMap maps$UnmodifiableBiMap = new Maps$UnmodifiableBiMap(this.delegate.inverse(), this);
        this.inverse = maps$UnmodifiableBiMap;
        return maps$UnmodifiableBiMap;
    }

    public Map<K, V> delegate() {
        return this.unmodifiableMap;
    }

    public Set<V> values() {
        Set<V> set = this.values;
        if (set != null) {
            return set;
        }
        Set<V> unmodifiableSet = Collections.unmodifiableSet(this.delegate.values());
        this.values = unmodifiableSet;
        return unmodifiableSet;
    }
}
