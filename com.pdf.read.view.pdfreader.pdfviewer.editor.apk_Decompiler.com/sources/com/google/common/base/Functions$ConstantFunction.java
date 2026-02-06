package com.google.common.base;

import java.io.Serializable;
import oOOO0O0O.OoooOoo.C0810OooO0o;
import oOOO0O0O.o0Oo0Oo.C4651Wja3o2vx62;
import oOOO0O0O.o0Ooo0oO.C5368OooO0o;

class Functions$ConstantFunction<E> implements C5368OooO0o, Serializable {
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
            return C4651Wja3o2vx62.OooOo00(this.value, ((Functions$ConstantFunction) obj).value);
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
        return C0810OooO0o.OooOO0(new StringBuilder("Functions.constant("), this.value, ")");
    }
}
