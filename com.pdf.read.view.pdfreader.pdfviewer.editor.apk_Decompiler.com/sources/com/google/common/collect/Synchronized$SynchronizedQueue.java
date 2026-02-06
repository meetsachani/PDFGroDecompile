package com.google.common.collect;

import java.util.Queue;

class Synchronized$SynchronizedQueue<E> extends Synchronized$SynchronizedCollection<E> implements Queue<E> {
    private static final long serialVersionUID = 0;

    public Synchronized$SynchronizedQueue(Queue<E> queue, Object obj) {
        super(queue, obj);
    }

    public E element() {
        E element;
        synchronized (this.mutex) {
            element = delegate().element();
        }
        return element;
    }

    public boolean offer(E e) {
        boolean offer;
        synchronized (this.mutex) {
            offer = delegate().offer(e);
        }
        return offer;
    }

    public E peek() {
        E peek;
        synchronized (this.mutex) {
            peek = delegate().peek();
        }
        return peek;
    }

    public E poll() {
        E poll;
        synchronized (this.mutex) {
            poll = delegate().poll();
        }
        return poll;
    }

    public E remove() {
        E remove;
        synchronized (this.mutex) {
            remove = delegate().remove();
        }
        return remove;
    }

    public Queue<E> delegate() {
        return (Queue) super.delegate();
    }
}
