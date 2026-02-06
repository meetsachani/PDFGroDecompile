package com.ping.comed.base;

import java.io.Serializable;
import oOOO0O0O.OoooOoo.C0810OooO0o;
import oOOO0O0O.oO00OOO.OooO0OO;
import oOOO0O0O.oOOoOoOO.C9591OooOO0o;

class Functions$ConstantFunction<E> implements OooO0OO, Serializable {
    private static final long serialVersionUID = 0;
    private final E value;

    public Functions$ConstantFunction(E e) {
        this.value = e;
    }

    public E apply(Object obj) {
        return this.value;
    }

    public boolean equals(Object obj) {
        if (obj instanceof Functions$ConstantFunction) {
            return C9591OooOO0o.OooO0oo(this.value, ((Functions$ConstantFunction) obj).value);
        }
        return false;
    }

    public int hashCode() {
        E e = this.value;
        if (e == null) {
            return 0;
        }
        return e.hashCode();
    }

    public String toString() {
        return C0810OooO0o.OooOO0(new StringBuilder("constant("), this.value, ")");
    }
}
