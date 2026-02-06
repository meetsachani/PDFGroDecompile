package com.ping.comed.collect;

import java.io.Serializable;
import java.util.List;
import oOOO0O0O.oOo00Oo0.C9850o000Ooo;

final class AllEqualOrdering extends C7003OooooO0 implements Serializable {
    static final AllEqualOrdering INSTANCE = new AllEqualOrdering();
    private static final long serialVersionUID = 0;

    private Object readResolve() {
        return INSTANCE;
    }

    public int compare(Object obj, Object obj2) {
        return 0;
    }

    public <E> ImmutableList<E> immutableSortedCopy(Iterable<E> iterable) {
        return ImmutableList.copyOf(iterable);
    }

    public <S> C7003OooooO0 reverse() {
        return this;
    }

    public <E> List<E> sortedCopy(Iterable<E> iterable) {
        return C9850o000Ooo.OooO(iterable);
    }

    public String toString() {
        return "Ordering.allEqual()";
    }
}
