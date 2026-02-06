package com.ping.comed.collect;

import com.moloco.sdk.internal.publisher.C6887OooO0oo;
import java.io.Serializable;
import java.util.AbstractList;
import java.util.RandomAccess;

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
        C6887OooO0oo.OooOOO0(i, size());
        return i == 0 ? this.first : this.rest[i - 1];
    }

    public int size() {
        return this.rest.length + 1;
    }
}
