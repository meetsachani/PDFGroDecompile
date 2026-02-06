package com.google.common.collect;

import java.util.Set;

class Synchronized$SynchronizedSet<E> extends Synchronized$SynchronizedCollection<E> implements Set<E> {
    private static final long serialVersionUID = 0;

    public Synchronized$SynchronizedSet(Set<E> set, Object obj) {
        super(set, obj);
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

    public int hashCode() {
        int hashCode;
        synchronized (this.mutex) {
            hashCode = delegate().hashCode();
        }
        return hashCode;
    }

    public Set<E> delegate() {
        return (Set) super.delegate();
    }
}
