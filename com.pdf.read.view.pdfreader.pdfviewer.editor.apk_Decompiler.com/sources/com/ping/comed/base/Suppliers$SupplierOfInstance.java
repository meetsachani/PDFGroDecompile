package com.ping.comed.base;

import java.io.Serializable;
import java.util.Arrays;
import oOOO0O0O.OoooOoo.C0810OooO0o;
import oOOO0O0O.oO00OOO.OooOOOO;
import oOOO0O0O.oOOoOoOO.C9591OooOO0o;

class Suppliers$SupplierOfInstance<T> implements OooOOOO, Serializable {
    private static final long serialVersionUID = 0;
    final T instance;

    public Suppliers$SupplierOfInstance(T t) {
        this.instance = t;
    }

    public boolean equals(Object obj) {
        if (obj instanceof Suppliers$SupplierOfInstance) {
            return C9591OooOO0o.OooO0oo(this.instance, ((Suppliers$SupplierOfInstance) obj).instance);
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
