package com.google.common.base;

import java.io.Serializable;
import java.util.Arrays;
import oOOO0O0O.OoooOoo.C0810OooO0o;
import oOOO0O0O.o0Oo0Oo.C4651Wja3o2vx62;
import oOOO0O0O.o0Ooo0oO.C5380OooOOo0;

final class Equivalence$EquivalentToPredicate<T> implements C5380OooOOo0, Serializable {
    private static final long serialVersionUID = 0;
    private final DxDJysLV5r equivalence;
    private final T target;

    public Equivalence$EquivalentToPredicate(DxDJysLV5r dxDJysLV5r, T t) {
        dxDJysLV5r.getClass();
        this.equivalence = dxDJysLV5r;
        this.target = t;
    }

    public boolean apply(T t) {
        return this.equivalence.equivalent(t, this.target);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Equivalence$EquivalentToPredicate)) {
            return false;
        }
        Equivalence$EquivalentToPredicate equivalence$EquivalentToPredicate = (Equivalence$EquivalentToPredicate) obj;
        return this.equivalence.equals(equivalence$EquivalentToPredicate.equivalence) && C4651Wja3o2vx62.OooOo00(this.target, equivalence$EquivalentToPredicate.target);
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.equivalence, this.target});
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.equivalence);
        sb.append(".equivalentTo(");
        return C0810OooO0o.OooOO0(sb, this.target, ")");
    }
}
