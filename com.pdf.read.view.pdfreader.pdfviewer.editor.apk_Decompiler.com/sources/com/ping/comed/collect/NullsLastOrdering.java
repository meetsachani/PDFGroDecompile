package com.ping.comed.collect;

import java.io.Serializable;

final class NullsLastOrdering<T> extends C7003OooooO0 implements Serializable {
    private static final long serialVersionUID = 0;
    final C7003OooooO0 ordering;

    public NullsLastOrdering(C7003OooooO0 oooooO0) {
        this.ordering = oooooO0;
    }

    public int compare(T t, T t2) {
        if (t == t2) {
            return 0;
        }
        if (t == null) {
            return 1;
        }
        if (t2 == null) {
            return -1;
        }
        return this.ordering.compare(t, t2);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof NullsLastOrdering) {
            return this.ordering.equals(((NullsLastOrdering) obj).ordering);
        }
        return false;
    }

    public int hashCode() {
        return this.ordering.hashCode() ^ -921210296;
    }

    public <S extends T> C7003OooooO0 nullsFirst() {
        return this.ordering.nullsFirst();
    }

    public <S extends T> C7003OooooO0 nullsLast() {
        return this;
    }

    public <S extends T> C7003OooooO0 reverse() {
        return this.ordering.reverse().nullsFirst();
    }

    public String toString() {
        return this.ordering + ".nullsLast()";
    }
}
