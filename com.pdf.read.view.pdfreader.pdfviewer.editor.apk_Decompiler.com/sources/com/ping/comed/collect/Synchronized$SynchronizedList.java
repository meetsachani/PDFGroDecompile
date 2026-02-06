package com.ping.comed.collect;

import java.util.Collection;
import java.util.List;
import java.util.ListIterator;

class Synchronized$SynchronizedList<E> extends Synchronized$SynchronizedCollection<E> implements List<E> {
    private static final long serialVersionUID = 0;

    public Synchronized$SynchronizedList(List<E> list, Object obj) {
        super(list, obj);
    }

    public void add(int i, E e) {
        synchronized (this.mutex) {
            delegate().add(i, e);
        }
    }

    public boolean addAll(int i, Collection<? extends E> collection) {
        boolean addAll;
        synchronized (this.mutex) {
            addAll = delegate().addAll(i, collection);
        }
        return addAll;
    }

    public boolean equals(Object obj) {
        boolean equals;
        if (obj == this) {
            return true;
        }
        synchronized (this.mutex) {
            equals = delegate().equals(obj);
        }
        return equals;
    }

    public E get(int i) {
        E e;
        synchronized (this.mutex) {
            e = delegate().get(i);
        }
        return e;
    }

    public int hashCode() {
        int hashCode;
        synchronized (this.mutex) {
            hashCode = delegate().hashCode();
        }
        return hashCode;
    }

    public int indexOf(Object obj) {
        int indexOf;
        synchronized (this.mutex) {
            indexOf = delegate().indexOf(obj);
        }
        return indexOf;
    }

    public int lastIndexOf(Object obj) {
        int lastIndexOf;
        synchronized (this.mutex) {
            lastIndexOf = delegate().lastIndexOf(obj);
        }
        return lastIndexOf;
    }

    public ListIterator<E> listIterator() {
        return delegate().listIterator();
    }

    public E remove(int i) {
        E remove;
        synchronized (this.mutex) {
            remove = delegate().remove(i);
        }
        return remove;
    }

    public E set(int i, E e) {
        E e2;
        synchronized (this.mutex) {
            e2 = delegate().set(i, e);
        }
        return e2;
    }

    public List<E> subList(int i, int i2) {
        List<E> eyd3OXAZgV;
        synchronized (this.mutex) {
            eyd3OXAZgV = o0ooOOo.eyd3OXAZgV(this.mutex, delegate().subList(i, i2));
        }
        return eyd3OXAZgV;
    }

    public ListIterator<E> listIterator(int i) {
        return delegate().listIterator(i);
    }

    public List<E> delegate() {
        return (List) super.delegate();
    }
}
