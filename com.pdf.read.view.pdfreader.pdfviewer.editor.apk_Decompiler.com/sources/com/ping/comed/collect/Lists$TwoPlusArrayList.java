package com.ping.comed.collect;

import com.moloco.sdk.internal.publisher.C6887OooO0oo;
import java.io.Serializable;
import java.util.AbstractList;
import java.util.RandomAccess;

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
        C6887OooO0oo.OooOOO0(i, size());
        return this.rest[i - 2];
    }

    public int size() {
        return this.rest.length + 2;
    }
}
