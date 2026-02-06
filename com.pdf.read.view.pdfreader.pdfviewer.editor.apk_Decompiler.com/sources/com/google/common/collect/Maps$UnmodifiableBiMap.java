package com.google.common.collect;

import com.google.j2objc.annotations.RetainedWith;
import java.io.Serializable;
import java.util.Collections;
import java.util.Map;
import java.util.Set;
import oOOO0O0O.o0Ooo.C5178OooOOo;
import oOOO0O0O.o0Ooo.C5205OoooOOO;

class Maps$UnmodifiableBiMap<K, V> extends C5205OoooOOO implements C5178OooOOo, Serializable {
    private static final long serialVersionUID = 0;
    final C5178OooOOo delegate;
    @RetainedWith
    C5178OooOOo inverse;
    final Map<K, V> unmodifiableMap;
    transient Set<V> values;

    public Maps$UnmodifiableBiMap(C5178OooOOo oooOOo, C5178OooOOo oooOOo2) {
        this.unmodifiableMap = Collections.unmodifiableMap(oooOOo);
        this.delegate = oooOOo;
        this.inverse = oooOOo2;
    }

    public V forcePut(K k, V v) {
        throw new UnsupportedOperationException();
    }

    public C5178OooOOo inverse() {
        C5178OooOOo oooOOo = this.inverse;
        if (oooOOo != null) {
            return oooOOo;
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
