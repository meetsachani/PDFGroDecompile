package com.google.common.collect;

import java.util.Deque;
import java.util.Iterator;

final class Synchronized$SynchronizedDeque<E> extends Synchronized$SynchronizedQueue<E> implements Deque<E> {
    private static final long serialVersionUID = 0;

    public Synchronized$SynchronizedDeque(Deque<E> deque, Object obj) {
        super(deque, obj);
    }

    public void addFirst(E e) {
        synchronized (this.mutex) {
            delegate().addFirst(e);
        }
    }

    public void addLast(E e) {
        synchronized (this.mutex) {
            delegate().addLast(e);
        }
    }

    public Iterator<E> descendingIterator() {
        Iterator<E> descendingIterator;
        synchronized (this.mutex) {
            descendingIterator = delegate().descendingIterator();
        }
        return descendingIterator;
    }

    public E getFirst() {
        E first;
        synchronized (this.mutex) {
            first = delegate().getFirst();
        }
        return first;
    }

    public E getLast() {
        E last;
        synchronized (this.mutex) {
            last = delegate().getLast();
        }
        return last;
    }

    public boolean offerFirst(E e) {
        boolean offerFirst;
        synchronized (this.mutex) {
            offerFirst = delegate().offerFirst(e);
        }
        return offerFirst;
    }

    public boolean offerLast(E e) {
        boolean offerLast;
        synchronized (this.mutex) {
            offerLast = delegate().offerLast(e);
        }
        return offerLast;
    }

    public E peekFirst() {
        E peekFirst;
        synchronized (this.mutex) {
            peekFirst = delegate().peekFirst();
        }
        return peekFirst;
    }

    public E peekLast() {
        E peekLast;
        synchronized (this.mutex) {
            peekLast = delegate().peekLast();
        }
        return peekLast;
    }

    public E pollFirst() {
        E pollFirst;
        synchronized (this.mutex) {
            pollFirst = delegate().pollFirst();
        }
        return pollFirst;
    }

    public E pollLast() {
        E pollLast;
        synchronized (this.mutex) {
            pollLast = delegate().pollLast();
        }
        return pollLast;
    }

    public E pop() {
        E pop;
        synchronized (this.mutex) {
            pop = delegate().pop();
        }
        return pop;
    }

    public void push(E e) {
        synchronized (this.mutex) {
            delegate().push(e);
        }
    }

    public E removeFirst() {
        E removeFirst;
        synchronized (this.mutex) {
            removeFirst = delegate().removeFirst();
        }
        return removeFirst;
    }

    public boolean removeFirstOccurrence(Object obj) {
        boolean removeFirstOccurrence;
        synchronized (this.mutex) {
            removeFirstOccurrence = delegate().removeFirstOccurrence(obj);
        }
        return removeFirstOccurrence;
    }

    public E removeLast() {
        E removeLast;
        synchronized (this.mutex) {
            removeLast = delegate().removeLast();
        }
        return removeLast;
    }

    public boolean removeLastOccurrence(Object obj) {
        boolean removeLastOccurrence;
        synchronized (this.mutex) {
            removeLastOccurrence = delegate().removeLastOccurrence(obj);
        }
        return removeLastOccurrence;
    }

    public Deque<E> delegate() {
        return (Deque) super.delegate();
    }
}
