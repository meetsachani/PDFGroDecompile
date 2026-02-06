package com.google.common.collect;

import java.util.Comparator;
import java.util.NavigableSet;
import oOOO0O0O.o0Ooo.C5250o000OO0o;
import oOOO0O0O.o0Ooo.C5273o000o0oO;

final class UnmodifiableSortedMultiset<E> extends Multisets$UnmodifiableMultiset<E> implements C5273o000o0oO {
    private static final long serialVersionUID = 0;
    private transient UnmodifiableSortedMultiset<E> descendingMultiset;

    public UnmodifiableSortedMultiset(C5273o000o0oO o000o0oo) {
        super(o000o0oo);
    }

    public Comparator<? super E> comparator() {
        return delegate().comparator();
    }

    public C5273o000o0oO descendingMultiset() {
        UnmodifiableSortedMultiset<E> unmodifiableSortedMultiset = this.descendingMultiset;
        if (unmodifiableSortedMultiset != null) {
            return unmodifiableSortedMultiset;
        }
        UnmodifiableSortedMultiset<E> unmodifiableSortedMultiset2 = new UnmodifiableSortedMultiset<>(delegate().descendingMultiset());
        unmodifiableSortedMultiset2.descendingMultiset = this;
        this.descendingMultiset = unmodifiableSortedMultiset2;
        return unmodifiableSortedMultiset2;
    }

    public C5250o000OO0o firstEntry() {
        return delegate().firstEntry();
    }

    public C5273o000o0oO headMultiset(E e, BoundType boundType) {
        C5273o000o0oO headMultiset = delegate().headMultiset(e, boundType);
        headMultiset.getClass();
        return new UnmodifiableSortedMultiset(headMultiset);
    }

    public C5250o000OO0o lastEntry() {
        return delegate().lastEntry();
    }

    public C5250o000OO0o pollFirstEntry() {
        throw new UnsupportedOperationException();
    }

    public C5250o000OO0o pollLastEntry() {
        throw new UnsupportedOperationException();
    }

    public C5273o000o0oO subMultiset(E e, BoundType boundType, E e2, BoundType boundType2) {
        C5273o000o0oO subMultiset = delegate().subMultiset(e, boundType, e2, boundType2);
        subMultiset.getClass();
        return new UnmodifiableSortedMultiset(subMultiset);
    }

    public C5273o000o0oO tailMultiset(E e, BoundType boundType) {
        C5273o000o0oO tailMultiset = delegate().tailMultiset(e, boundType);
        tailMultiset.getClass();
        return new UnmodifiableSortedMultiset(tailMultiset);
    }

    public NavigableSet<E> createElementSet() {
        return C4924OoooOoO.OooOo0O(delegate().elementSet());
    }

    public NavigableSet<E> elementSet() {
        return (NavigableSet) super.elementSet();
    }

    public C5273o000o0oO delegate() {
        return (C5273o000o0oO) super.delegate();
    }
}
