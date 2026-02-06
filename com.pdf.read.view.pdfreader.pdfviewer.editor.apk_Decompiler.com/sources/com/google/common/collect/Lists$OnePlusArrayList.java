package com.google.common.collect;

import com.google.common.primitives.HISPj7KHQ7;
import java.io.Serializable;
import java.util.AbstractList;
import java.util.RandomAccess;
import oOOO0O0O.o0OoooOo.C5505OooOOO0;

class Lists$OnePlusArrayList<E> extends AbstractList<E> implements Serializable, RandomAccess {
    private static final long serialVersionUID = 0;
    final E first;
    final E[] rest;

    public Lists$OnePlusArrayList(E e, E[] eArr) {
        this.first = e;
        eArr.getClass();
        this.rest = eArr;
    }

    public E get(int i) {
        C5505OooOOO0.OoooO0(i, size());
        return i == 0 ? this.first : this.rest[i - 1];
    }

    public int size() {
        return HISPj7KHQ7.DxDJysLV5r(((long) this.rest.length) + ((long) 1));
    }
}
