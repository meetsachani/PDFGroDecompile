package com.ping.comed.collect;

import java.io.Serializable;
import oOOO0O0O.oOo00Oo0.C9847o000OoO;
import oOOO0O0O.oOo00Oo0.C9850o000Ooo;

final class Multisets$ImmutableEntry<E> extends C9847o000OoO implements Serializable {
    private static final long serialVersionUID = 0;
    final int count;
    final E element;

    public Multisets$ImmutableEntry(E e, int i) {
        this.element = e;
        this.count = i;
        C9850o000Ooo.OyIbF7L6XB(i, "count");
    }

    public int getCount() {
        return this.count;
    }

    public E getElement() {
        return this.element;
    }
}
