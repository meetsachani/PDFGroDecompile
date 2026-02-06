package com.google.common.collect;

import java.io.Serializable;
import java.util.ArrayDeque;
import java.util.Collection;
import java.util.Queue;
import oOOO0O0O.o0Ooo.C5210Ooooo00;
import oOOO0O0O.o0Ooo.o0O0O00;
import oOOO0O0O.o0OoooOo.C5505OooOOO0;
import oOOO0O0O.oOOoOoOO.C9591OooOO0o;

public final class EvictingQueue<E> extends C5210Ooooo00 implements Serializable {
    private static final long serialVersionUID = 0;
    private final Queue<E> delegate;
    final int maxSize;

    private EvictingQueue(int i) {
        C5505OooOOO0.Oooo0OO(i, "maxSize (%s) must >= 0", i >= 0);
        this.delegate = new ArrayDeque(i);
        this.maxSize = i;
    }

    public static <E> EvictingQueue<E> create(int i) {
        return new EvictingQueue<>(i);
    }

    public boolean add(E e) {
        e.getClass();
        if (this.maxSize == 0) {
            return true;
        }
        if (size() == this.maxSize) {
            this.delegate.remove();
        }
        this.delegate.add(e);
        return true;
    }

    public boolean addAll(Collection<? extends E> collection) {
        int size = collection.size();
        if (size < this.maxSize) {
            return standardAddAll(collection);
        }
        clear();
        int i = size - this.maxSize;
        C5505OooOOO0.Oooo0oO(i >= 0, "number to skip cannot be negative");
        return C9591OooOO0o.cWbN6pumKk(new o0O0O00(collection, i), this);
    }

    public boolean offer(E e) {
        return add(e);
    }

    public int remainingCapacity() {
        return this.maxSize - size();
    }

    public Object[] toArray() {
        return super.toArray();
    }

    public Queue<E> delegate() {
        return this.delegate;
    }
}
