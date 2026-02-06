package com.ping.comed.collect;

import java.util.Collections;
import java.util.Comparator;
import java.util.SortedSet;
import oOOO0O0O.oOo00Oo0.C9836o0000ooO;
import oOOO0O0O.oOo00Oo0.C9840o000O0oo;

final class UnmodifiableSortedMultiset<E> extends Multisets$UnmodifiableMultiset<E> implements C9840o000O0oo {
    private static final long serialVersionUID = 0;
    private transient UnmodifiableSortedMultiset<E> descendingMultiset;

    public UnmodifiableSortedMultiset(C9840o000O0oo o000o0oo) {
        super(o000o0oo);
    }

    public Comparator<? super E> comparator() {
        return delegate().comparator();
    }

    public C9840o000O0oo descendingMultiset() {
        UnmodifiableSortedMultiset<E> unmodifiableSortedMultiset = this.descendingMultiset;
        if (unmodifiableSortedMultiset != null) {
            return unmodifiableSortedMultiset;
        }
        UnmodifiableSortedMultiset<E> unmodifiableSortedMultiset2 = new UnmodifiableSortedMultiset<>(delegate().descendingMultiset());
        unmodifiableSortedMultiset2.descendingMultiset = this;
        this.descendingMultiset = unmodifiableSortedMultiset2;
        return unmodifiableSortedMultiset2;
    }

    public C9836o0000ooO firstEntry() {
        return delegate().firstEntry();
    }

    public C9840o000O0oo headMultiset(E e, BoundType boundType) {
        C9840o000O0oo headMultiset = delegate().headMultiset(e, boundType);
        int i = C7001Ooooo00.HISPj7KHQ7;
        headMultiset.getClass();
        return new UnmodifiableSortedMultiset(headMultiset);
    }

    public C9836o0000ooO lastEntry() {
        return delegate().lastEntry();
    }

    public C9836o0000ooO pollFirstEntry() {
        throw new UnsupportedOperationException();
    }

    public C9836o0000ooO pollLastEntry() {
        throw new UnsupportedOperationException();
    }

    public C9840o000O0oo subMultiset(E e, BoundType boundType, E e2, BoundType boundType2) {
        C9840o000O0oo subMultiset = delegate().subMultiset(e, boundType, e2, boundType2);
        int i = C7001Ooooo00.HISPj7KHQ7;
        subMultiset.getClass();
        return new UnmodifiableSortedMultiset(subMultiset);
    }

    public C9840o000O0oo tailMultiset(E e, BoundType boundType) {
        C9840o000O0oo tailMultiset = delegate().tailMultiset(e, boundType);
        int i = C7001Ooooo00.HISPj7KHQ7;
        tailMultiset.getClass();
        return new UnmodifiableSortedMultiset(tailMultiset);
    }

    public SortedSet<E> createElementSet() {
        return Collections.unmodifiableSortedSet(delegate().elementSet());
    }

    public SortedSet<E> elementSet() {
        return (SortedSet) super.elementSet();
    }

    public C9840o000O0oo delegate() {
        return (C9840o000O0oo) super.delegate();
    }
}
