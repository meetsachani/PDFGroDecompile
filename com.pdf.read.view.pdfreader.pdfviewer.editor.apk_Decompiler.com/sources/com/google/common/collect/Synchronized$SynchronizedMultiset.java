package com.google.common.collect;

import java.util.Set;
import oOOO0O0O.o0Ooo.C5250o000OO0o;
import oOOO0O0O.o0Ooo.o000OOO;

final class Synchronized$SynchronizedMultiset<E> extends Synchronized$SynchronizedCollection<E> implements o000OOO {
    private static final long serialVersionUID = 0;
    transient Set<E> elementSet;
    transient Set<C5250o000OO0o> entrySet;

    public Synchronized$SynchronizedMultiset(o000OOO o000ooo, Object obj) {
        super(o000ooo, obj);
    }

    public int add(E e, int i) {
        int add;
        synchronized (this.mutex) {
            add = delegate().add(e, i);
        }
        return add;
    }

    public int count(Object obj) {
        int count;
        synchronized (this.mutex) {
            count = delegate().count(obj);
        }
        return count;
    }

    public Set<E> elementSet() {
        Set<E> set;
        synchronized (this.mutex) {
            try {
                if (this.elementSet == null) {
                    this.elementSet = C4924OoooOoO.HISPj7KHQ7(delegate().elementSet(), this.mutex);
                }
                set = this.elementSet;
            } catch (Throwable th) {
                throw th;
            }
        }
        return set;
    }

    public Set<C5250o000OO0o> entrySet() {
        Set<C5250o000OO0o> set;
        synchronized (this.mutex) {
            try {
                if (this.entrySet == null) {
                    this.entrySet = C4924OoooOoO.HISPj7KHQ7(delegate().entrySet(), this.mutex);
                }
                set = this.entrySet;
            } catch (Throwable th) {
                throw th;
            }
        }
        return set;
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

    public int remove(Object obj, int i) {
        int remove;
        synchronized (this.mutex) {
            remove = delegate().remove(obj, i);
        }
        return remove;
    }

    public int setCount(E e, int i) {
        int count;
        synchronized (this.mutex) {
            count = delegate().setCount(e, i);
        }
        return count;
    }

    public o000OOO delegate() {
        return (o000OOO) super.delegate();
    }

    public boolean setCount(E e, int i, int i2) {
        boolean count;
        synchronized (this.mutex) {
            count = delegate().setCount(e, i, i2);
        }
        return count;
    }
}
