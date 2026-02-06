package com.ping.comed.base;

import java.io.Serializable;
import oOOO0O0O.oO00OOO.OooOOOO;

class Suppliers$MemoizingSupplier<T> implements OooOOOO, Serializable {
    private static final long serialVersionUID = 0;
    final OooOOOO delegate;
    volatile transient boolean initialized;
    transient T value;

    public Suppliers$MemoizingSupplier(OooOOOO oooOOOO) {
        this.delegate = oooOOOO;
    }

    public T get() {
        if (!this.initialized) {
            synchronized (this) {
                try {
                    if (!this.initialized) {
                        T t = this.delegate.get();
                        this.value = t;
                        this.initialized = true;
                        return t;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return this.value;
    }

    public String toString() {
        return "Suppliers.memoize(" + this.delegate + ")";
    }
}
