package com.ping.comed.collect;

import java.io.Serializable;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.Set;
import oOOO0O0O.oOo00Oo0.C9797OoooO00;
import oOOO0O0O.oOo00Oo0.C9836o0000ooO;
import oOOO0O0O.oOo00Oo0.C9852o000OooO;
import oOOO0O0O.oOo00Oo0.o000;
import oOOO0O0O.oOo00Oo0.o00oO0O;

class Multisets$UnmodifiableMultiset<E> extends C9797OoooO00 implements Serializable {
    private static final long serialVersionUID = 0;
    final o000 delegate;
    transient Set<E> elementSet;
    transient Set<C9836o0000ooO> entrySet;

    public Multisets$UnmodifiableMultiset(o000 o000) {
        this.delegate = o000;
    }

    public int add(E e, int i) {
        throw new UnsupportedOperationException();
    }

    public boolean addAll(Collection<? extends E> collection) {
        throw new UnsupportedOperationException();
    }

    public void clear() {
        throw new UnsupportedOperationException();
    }

    public Set<E> createElementSet() {
        return Collections.unmodifiableSet(this.delegate.elementSet());
    }

    public Set<E> elementSet() {
        Set<E> set = this.elementSet;
        if (set != null) {
            return set;
        }
        Set<E> createElementSet = createElementSet();
        this.elementSet = createElementSet;
        return createElementSet;
    }

    public Set<C9836o0000ooO> entrySet() {
        Set<C9836o0000ooO> set = this.entrySet;
        if (set != null) {
            return set;
        }
        Set<C9836o0000ooO> unmodifiableSet = Collections.unmodifiableSet(this.delegate.entrySet());
        this.entrySet = unmodifiableSet;
        return unmodifiableSet;
    }

    public Iterator<E> iterator() {
        Iterator it2 = this.delegate.iterator();
        it2.getClass();
        return it2 instanceof C9852o000OooO ? (C9852o000OooO) it2 : new o00oO0O(it2, 0);
    }

    public int remove(Object obj, int i) {
        throw new UnsupportedOperationException();
    }

    public boolean removeAll(Collection<?> collection) {
        throw new UnsupportedOperationException();
    }

    public boolean retainAll(Collection<?> collection) {
        throw new UnsupportedOperationException();
    }

    public int setCount(E e, int i) {
        throw new UnsupportedOperationException();
    }

    public boolean add(E e) {
        throw new UnsupportedOperationException();
    }

    public boolean remove(Object obj) {
        throw new UnsupportedOperationException();
    }

    public boolean setCount(E e, int i, int i2) {
        throw new UnsupportedOperationException();
    }

    public o000 delegate() {
        return this.delegate;
    }
}
