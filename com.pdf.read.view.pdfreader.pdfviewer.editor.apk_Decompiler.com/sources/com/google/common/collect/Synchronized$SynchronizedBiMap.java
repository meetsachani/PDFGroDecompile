package com.google.common.collect;

import com.google.j2objc.annotations.RetainedWith;
import java.io.Serializable;
import java.util.Set;
import oOOO0O0O.o0Ooo.C5178OooOOo;

final class Synchronized$SynchronizedBiMap<K, V> extends Synchronized$SynchronizedMap<K, V> implements C5178OooOOo, Serializable {
    private static final long serialVersionUID = 0;
    @RetainedWith
    private transient C5178OooOOo inverse;
    private transient Set<V> valueSet;

    public V forcePut(K k, V v) {
        V forcePut;
        synchronized (this.mutex) {
            forcePut = delegate().forcePut(k, v);
        }
        return forcePut;
    }

    public C5178OooOOo inverse() {
        C5178OooOOo oooOOo;
        synchronized (this.mutex) {
            try {
                if (this.inverse == null) {
                    this.inverse = new Synchronized$SynchronizedBiMap(delegate().inverse(), this.mutex, this);
                }
                oooOOo = this.inverse;
            } catch (Throwable th) {
                throw th;
            }
        }
        return oooOOo;
    }

    private Synchronized$SynchronizedBiMap(C5178OooOOo oooOOo, Object obj, C5178OooOOo oooOOo2) {
        super(oooOOo, obj);
        this.inverse = oooOOo2;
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

    public C5178OooOOo delegate() {
        return (C5178OooOOo) super.delegate();
    }
}
