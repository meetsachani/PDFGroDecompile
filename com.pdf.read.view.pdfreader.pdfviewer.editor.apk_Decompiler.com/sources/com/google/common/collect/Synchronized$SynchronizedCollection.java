package com.google.common.collect;

import java.util.Collection;
import java.util.Iterator;

class Synchronized$SynchronizedCollection<E> extends Synchronized$SynchronizedObject implements Collection<E> {
    private static final long serialVersionUID = 0;

    public boolean add(E e) {
        boolean add;
        synchronized (this.mutex) {
            add = delegate().add(e);
        }
        return add;
    }

    public boolean addAll(Collection<? extends E> collection) {
        boolean addAll;
        synchronized (this.mutex) {
            addAll = delegate().addAll(collection);
        }
        return addAll;
    }

    public void clear() {
        synchronized (this.mutex) {
            delegate().clear();
        }
    }

    public boolean contains(Object obj) {
        boolean contains;
        synchronized (this.mutex) {
            contains = delegate().contains(obj);
        }
        return contains;
    }

    public boolean containsAll(Collection<?> collection) {
        boolean containsAll;
        synchronized (this.mutex) {
            containsAll = delegate().containsAll(collection);
        }
        return containsAll;
    }

    public boolean isEmpty() {
        boolean isEmpty;
        synchronized (this.mutex) {
            isEmpty = delegate().isEmpty();
        }
        return isEmpty;
    }

    public Iterator<E> iterator() {
        return delegate().iterator();
    }

    public boolean remove(Object obj) {
        boolean remove;
        synchronized (this.mutex) {
            remove = delegate().remove(obj);
        }
        return remove;
    }

    public boolean removeAll(Collection<?> collection) {
        boolean removeAll;
        synchronized (this.mutex) {
            removeAll = delegate().removeAll(collection);
        }
        return removeAll;
    }

    public boolean retainAll(Collection<?> collection) {
        boolean retainAll;
        synchronized (this.mutex) {
            retainAll = delegate().retainAll(collection);
        }
        return retainAll;
    }

    public int size() {
        int size;
        synchronized (this.mutex) {
            size = delegate().size();
        }
        return size;
    }

    public Object[] toArray() {
        Object[] array;
        synchronized (this.mutex) {
            array = delegate().toArray();
        }
        return array;
    }

    private Synchronized$SynchronizedCollection(Collection<E> collection, Object obj) {
        super(collection, obj);
    }

    public Collection<E> delegate() {
        return (Collection) super.delegate();
    }

    public <T> T[] toArray(T[] tArr) {
        T[] array;
        synchronized (this.mutex) {
            array = delegate().toArray(tArr);
        }
        return array;
    }
}
