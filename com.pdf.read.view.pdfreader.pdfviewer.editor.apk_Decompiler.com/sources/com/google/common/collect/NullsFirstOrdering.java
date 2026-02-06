package com.google.common.collect;

import java.io.Serializable;

final class NullsFirstOrdering<T> extends o0Oo0oo implements Serializable {
    private static final long serialVersionUID = 0;
    final o0Oo0oo ordering;

    public NullsFirstOrdering(o0Oo0oo o0oo0oo) {
        this.ordering = o0oo0oo;
    }

    public int compare(T t, T t2) {
        if (t == t2) {
            return 0;
        }
        if (t == null) {
            return -1;
        }
        if (t2 == null) {
            return 1;
        }
        return this.ordering.compare(t, t2);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof NullsFirstOrdering) {
            return this.ordering.equals(((NullsFirstOrdering) obj).ordering);
        }
        return false;
    }

    public int hashCode() {
        return this.ordering.hashCode() ^ 957692532;
    }

    public <S extends T> o0Oo0oo nullsFirst() {
        return this;
    }

    public <S extends T> o0Oo0oo nullsLast() {
        return this.ordering.nullsLast();
    }

    public <S extends T> o0Oo0oo reverse() {
        return this.ordering.reverse().nullsLast();
    }

    public String toString() {
        return this.ordering + ".nullsFirst()";
    }
}
