package com.google.common.base;

import java.io.Serializable;
import oOOO0O0O.OoooOoo.C0810OooO0o;

public final class Equivalence$Wrapper<T> implements Serializable {
    private static final long serialVersionUID = 0;
    private final DxDJysLV5r equivalence;
    private final T reference;

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof Equivalence$Wrapper)) {
            return false;
        }
        Equivalence$Wrapper equivalence$Wrapper = (Equivalence$Wrapper) obj;
        if (this.equivalence.equals(equivalence$Wrapper.equivalence)) {
            return this.equivalence.equivalent(this.reference, equivalence$Wrapper.reference);
        }
        return false;
    }

    public T get() {
        return this.reference;
    }

    public int hashCode() {
        return this.equivalence.hash(this.reference);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.equivalence);
        sb.append(".wrap(");
        return C0810OooO0o.OooOO0(sb, this.reference, ")");
    }

    private Equivalence$Wrapper(DxDJysLV5r dxDJysLV5r, T t) {
        dxDJysLV5r.getClass();
        this.equivalence = dxDJysLV5r;
        this.reference = t;
    }
}
