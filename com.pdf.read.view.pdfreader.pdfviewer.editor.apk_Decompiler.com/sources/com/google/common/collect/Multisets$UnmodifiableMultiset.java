package com.google.common.collect;

import com.moloco.sdk.internal.publisher.C6887OooO0oo;
import java.io.Serializable;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.Set;
import oOOO0O0O.o0Ooo.C5208OoooOoO;
import oOOO0O0O.o0Ooo.C5250o000OO0o;
import oOOO0O0O.o0Ooo.o000OOO;

class Multisets$UnmodifiableMultiset<E> extends C5208OoooOoO implements Serializable {
    private static final long serialVersionUID = 0;
    final o000OOO delegate;
    transient Set<E> elementSet;
    transient Set<C5250o000OO0o> entrySet;

    public Multisets$UnmodifiableMultiset(o000OOO o000ooo) {
        this.delegate = o000ooo;
    }

    public boolean add(E e) {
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

    public Set<C5250o000OO0o> entrySet() {
        Set<C5250o000OO0o> set = this.entrySet;
        if (set != null) {
            return set;
        }
        Set<C5250o000OO0o> unmodifiableSet = Collections.unmodifiableSet(this.delegate.entrySet());
        this.entrySet = unmodifiableSet;
        return unmodifiableSet;
    }

    public Iterator<E> iterator() {
        return C6887OooO0oo.OoooOoO(this.delegate.iterator());
    }

    public boolean remove(Object obj) {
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

    public int add(E e, int i) {
        throw new UnsupportedOperationException();
    }

    public int remove(Object obj, int i) {
        throw new UnsupportedOperationException();
    }

    public boolean setCount(E e, int i, int i2) {
        throw new UnsupportedOperationException();
    }

    public o000OOO delegate() {
        return this.delegate;
    }
}
