package com.ping.comed.collect;

import java.util.List;
import java.util.RandomAccess;

class Synchronized$SynchronizedRandomAccessList<E> extends Synchronized$SynchronizedList<E> implements RandomAccess {
    private static final long serialVersionUID = 0;

    public Synchronized$SynchronizedRandomAccessList(List<E> list, Object obj) {
        super(list, obj);
    }
}
