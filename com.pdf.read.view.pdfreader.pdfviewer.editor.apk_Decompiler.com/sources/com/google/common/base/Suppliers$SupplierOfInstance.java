package com.google.common.base;

import java.io.Serializable;
import java.util.Arrays;
import oOOO0O0O.OoooOoo.C0810OooO0o;
import oOOO0O0O.o0Oo0Oo.C4651Wja3o2vx62;
import oOOO0O0O.o0Ooo0oO.C5382OooOo;

class Suppliers$SupplierOfInstance<T> implements C5382OooOo, Serializable {
    private static final long serialVersionUID = 0;
    final T instance;

    public Suppliers$SupplierOfInstance(T t) {
        this.instance = t;
    }

    public boolean equals(Object obj) {
        if (obj instanceof Suppliers$SupplierOfInstance) {
            return C4651Wja3o2vx62.OooOo00(this.instance, ((Suppliers$SupplierOfInstance) obj).instance);
        }
        return false;
    }

    public T get() {
        return this.instance;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.instance});
    }

    public String toString() {
        return C0810OooO0o.OooOO0(new StringBuilder("Suppliers.ofInstance("), this.instance, ")");
    }
}
