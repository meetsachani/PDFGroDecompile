package com.ping.comed.collect;

import java.io.Serializable;
import java.util.Set;
import oOOO0O0O.oOo00Oo0.OooOOO;

class Synchronized$SynchronizedBiMap<K, V> extends Synchronized$SynchronizedMap<K, V> implements OooOOO, Serializable {
    private static final long serialVersionUID = 0;
    private transient OooOOO inverse;
    private transient Set<V> valueSet;

    private Synchronized$SynchronizedBiMap(OooOOO oooOOO, Object obj, OooOOO oooOOO2) {
        super(oooOOO, obj);
        this.inverse = oooOOO2;
    }

    public V forcePut(K k, V v) {
        V forcePut;
        synchronized (this.mutex) {
            forcePut = delegate().forcePut(k, v);
        }
        return forcePut;
    }

    public OooOOO inverse() {
        OooOOO oooOOO;
        synchronized (this.mutex) {
            try {
                if (this.inverse == null) {
                    this.inverse = new Synchronized$SynchronizedBiMap(delegate().inverse(), this.mutex, this);
                }
                oooOOO = this.inverse;
            } catch (Throwable th) {
                throw th;
            }
        }
        return oooOOO;
    }

    public Set<V> values() {
        Set<V> set;
        synchronized (this.mutex) {
            try {
                if (this.valueSet == null) {
                    this.valueSet = new Synchronized$SynchronizedSet(delegate().values(), this.mutex);
                }
                set = this.valueSet;
            } catch (Throwable th) {
                throw th;
            }
        }
        return set;
    }

    public OooOOO delegate() {
        return (OooOOO) super.delegate();
    }
}
