package com.ping.comed.collect;

import com.moloco.sdk.internal.publisher.C6887OooO0oo;
import java.io.Serializable;
import java.util.Collection;
import java.util.LinkedList;
import java.util.Queue;
import oOOO0O0O.oOo00Oo0.C9798OoooO0O;

public final class EvictingQueue<E> extends C9798OoooO0O implements Serializable {
    private static final long serialVersionUID = 0;
    private final Queue<E> delegate;
    final int maxSize;

    private EvictingQueue(int i) {
        C6887OooO0oo.OooOO0O(i >= 0, "maxSize (%s) must >= 0", Integer.valueOf(i));
        this.delegate = new LinkedList();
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
        return standardAddAll(collection);
    }

    public boolean contains(Object obj) {
        Queue delegate2 = delegate();
        obj.getClass();
        return delegate2.contains(obj);
    }

    public boolean offer(E e) {
        return add(e);
    }

    public int remainingCapacity() {
        return this.maxSize - size();
    }

    public boolean remove(Object obj) {
        Queue delegate2 = delegate();
        obj.getClass();
        return delegate2.remove(obj);
    }

    public Queue<E> delegate() {
        return this.delegate;
    }
}
