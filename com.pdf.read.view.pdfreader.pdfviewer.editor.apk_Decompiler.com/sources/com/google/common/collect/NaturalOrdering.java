package com.google.common.collect;

import java.io.Serializable;

final class NaturalOrdering extends o0Oo0oo implements Serializable {
    static final NaturalOrdering INSTANCE = new NaturalOrdering();
    private static final long serialVersionUID = 0;
    private transient o0Oo0oo nullsFirst;
    private transient o0Oo0oo nullsLast;

    private NaturalOrdering() {
    }

    private Object readResolve() {
        return INSTANCE;
    }

    public <S extends Comparable<?>> o0Oo0oo nullsFirst() {
        o0Oo0oo o0oo0oo = this.nullsFirst;
        if (o0oo0oo != null) {
            return o0oo0oo;
        }
        o0Oo0oo nullsFirst2 = super.nullsFirst();
        this.nullsFirst = nullsFirst2;
        return nullsFirst2;
    }

    public <S extends Comparable<?>> o0Oo0oo nullsLast() {
        o0Oo0oo o0oo0oo = this.nullsLast;
        if (o0oo0oo != null) {
            return o0oo0oo;
        }
        o0Oo0oo nullsLast2 = super.nullsLast();
        this.nullsLast = nullsLast2;
        return nullsLast2;
    }

    public <S extends Comparable<?>> o0Oo0oo reverse() {
        return ReverseNaturalOrdering.INSTANCE;
    }

    public String toString() {
        return "Ordering.natural()";
    }

    public int compare(Comparable<?> comparable, Comparable<?> comparable2) {
        comparable.getClass();
        comparable2.getClass();
        return comparable.compareTo(comparable2);
    }
}
