package com.google.common.collect;

import java.io.Serializable;
import oOOO0O0O.o0Ooo.o000OOo0;
import oOOO0O0O.oO0oOOO.C8275HISPj7KHQ7;

class Multisets$ImmutableEntry<E> extends o000OOo0 implements Serializable {
    private static final long serialVersionUID = 0;
    private final int count;
    private final E element;

    public Multisets$ImmutableEntry(E e, int i) {
        this.element = e;
        this.count = i;
        C8275HISPj7KHQ7.OooO(i, "count");
    }

    public final int getCount() {
        return this.count;
    }

    public final E getElement() {
        return this.element;
    }

    public Multisets$ImmutableEntry<E> nextInBucket() {
        return null;
    }
}
