package com.ping.comed.base;

import java.io.Serializable;
import oOOO0O0O.oO00OOO.OooOOOO;

class Suppliers$ThreadSafeSupplier<T> implements OooOOOO, Serializable {
    private static final long serialVersionUID = 0;
    final OooOOOO delegate;

    public Suppliers$ThreadSafeSupplier(OooOOOO oooOOOO) {
        this.delegate = oooOOOO;
    }

    public T get() {
        T t;
        synchronized (this.delegate) {
            t = this.delegate.get();
        }
        return t;
    }

    public String toString() {
        return "Suppliers.synchronizedSupplier(" + this.delegate + ")";
    }
}
