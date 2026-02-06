package com.google.common.collect;

import java.io.Serializable;
import java.util.List;

final class AllEqualOrdering extends o0Oo0oo implements Serializable {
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

    public <S> o0Oo0oo reverse() {
        return this;
    }

    public <E> List<E> sortedCopy(Iterable<E> iterable) {
        return C4924OoooOoO.OooOO0O(iterable);
    }

    public String toString() {
        return "Ordering.allEqual()";
    }
}
