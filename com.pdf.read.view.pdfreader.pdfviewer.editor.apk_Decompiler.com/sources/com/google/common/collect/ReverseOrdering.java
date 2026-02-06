package com.google.common.collect;

import java.io.Serializable;
import java.util.Iterator;

final class ReverseOrdering<T> extends o0Oo0oo implements Serializable {
    private static final long serialVersionUID = 0;
    final o0Oo0oo forwardOrder;

    public ReverseOrdering(o0Oo0oo o0oo0oo) {
        o0oo0oo.getClass();
        this.forwardOrder = o0oo0oo;
    }

    public int compare(T t, T t2) {
        return this.forwardOrder.compare(t2, t);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof ReverseOrdering) {
            return this.forwardOrder.equals(((ReverseOrdering) obj).forwardOrder);
        }
        return false;
    }

    public int hashCode() {
        return -this.forwardOrder.hashCode();
    }

    public <E extends T> E max(E e, E e2) {
        return this.forwardOrder.min(e, e2);
    }

    public <E extends T> E min(E e, E e2) {
        return this.forwardOrder.max(e, e2);
    }

    public <S extends T> o0Oo0oo reverse() {
        return this.forwardOrder;
    }

    public String toString() {
        return this.forwardOrder + ".reverse()";
    }

    public <E extends T> E max(E e, E e2, E e3, E... eArr) {
        return this.forwardOrder.min(e, e2, e3, eArr);
    }

    public <E extends T> E min(E e, E e2, E e3, E... eArr) {
        return this.forwardOrder.max(e, e2, e3, eArr);
    }

    public <E extends T> E max(Iterator<E> it2) {
        return this.forwardOrder.min(it2);
    }

    public <E extends T> E min(Iterator<E> it2) {
        return this.forwardOrder.max(it2);
    }

    public <E extends T> E max(Iterable<E> iterable) {
        return this.forwardOrder.min(iterable);
    }

    public <E extends T> E min(Iterable<E> iterable) {
        return this.forwardOrder.max(iterable);
    }
}
