package com.google.common.base;

import java.io.Serializable;
import oOOO0O0O.o0Ooo0oO.C5382OooOo;

class Suppliers$ThreadSafeSupplier<T> implements C5382OooOo, Serializable {
    private static final long serialVersionUID = 0;
    final C5382OooOo delegate;

    public Suppliers$ThreadSafeSupplier(C5382OooOo oooOo) {
        oooOo.getClass();
        this.delegate = oooOo;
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
