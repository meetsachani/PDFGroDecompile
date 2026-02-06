package com.google.common.base;

import java.io.Serializable;
import oOOO0O0O.OoooOoo.C0810OooO0o;
import oOOO0O0O.o0Ooo0oO.C5382OooOo;

class Suppliers$MemoizingSupplier<T> implements C5382OooOo, Serializable {
    private static final long serialVersionUID = 0;
    final C5382OooOo delegate;
    volatile transient boolean initialized;
    transient T value;

    public Suppliers$MemoizingSupplier(C5382OooOo oooOo) {
        oooOo.getClass();
        this.delegate = oooOo;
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
        return C0810OooO0o.OooOO0(new StringBuilder("Suppliers.memoize("), this.initialized ? C0810OooO0o.OooOO0(new StringBuilder("<supplier that returned "), this.value, ">") : this.delegate, ")");
    }
}
