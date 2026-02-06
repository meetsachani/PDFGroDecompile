package com.google.common.collect;

import com.google.common.primitives.HISPj7KHQ7;
import java.io.Serializable;
import java.util.AbstractList;
import java.util.RandomAccess;
import oOOO0O0O.o0OoooOo.C5505OooOOO0;

class Lists$TwoPlusArrayList<E> extends AbstractList<E> implements Serializable, RandomAccess {
    private static final long serialVersionUID = 0;
    final E first;
    final E[] rest;
    final E second;

    public Lists$TwoPlusArrayList(E e, E e2, E[] eArr) {
        this.first = e;
        this.second = e2;
        eArr.getClass();
        this.rest = eArr;
    }

    public E get(int i) {
        if (i == 0) {
            return this.first;
        }
        if (i == 1) {
            return this.second;
        }
        C5505OooOOO0.OoooO0(i, size());
        return this.rest[i - 2];
    }

    public int size() {
        return HISPj7KHQ7.DxDJysLV5r(((long) this.rest.length) + ((long) 2));
    }
}
