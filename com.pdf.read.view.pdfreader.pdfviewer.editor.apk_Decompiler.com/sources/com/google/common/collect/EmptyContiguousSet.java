package com.google.common.collect;

import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.lang.Comparable;
import java.util.NoSuchElementException;
import java.util.Set;
import oOOO0O0O.o0Ooo.C5225o000000o;
import oOOO0O0O.o0Ooo.oOO00O;
import okhttp3.HttpUrl;

final class EmptyContiguousSet<C extends Comparable> extends ContiguousSet<C> {

    public static final class SerializedForm<C extends Comparable> implements Serializable {
        private static final long serialVersionUID = 0;
        private final C4901OooOoO0 domain;

        private Object readResolve() {
            return new EmptyContiguousSet(this.domain);
        }

        private SerializedForm(C4901OooOoO0 oooOoO0) {
            this.domain = oooOoO0;
        }
    }

    public EmptyContiguousSet(C4901OooOoO0 oooOoO0) {
        super(oooOoO0);
    }

    private void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
        throw new InvalidObjectException("Use SerializedForm");
    }

    public ImmutableList<C> asList() {
        return ImmutableList.of();
    }

    public boolean contains(Object obj) {
        return false;
    }

    public ImmutableSortedSet<C> createDescendingSet() {
        return ImmutableSortedSet.emptySet(o0Oo0oo.natural().reverse());
    }

    public boolean equals(Object obj) {
        if (obj instanceof Set) {
            return ((Set) obj).isEmpty();
        }
        return false;
    }

    public int hashCode() {
        return 0;
    }

    public ContiguousSet<C> headSetImpl(C c, boolean z) {
        return this;
    }

    public int indexOf(Object obj) {
        return -1;
    }

    public ContiguousSet<C> intersection(ContiguousSet<C> contiguousSet) {
        return this;
    }

    public boolean isEmpty() {
        return true;
    }

    public boolean isHashCodeFast() {
        return true;
    }

    public boolean isPartialView() {
        return false;
    }

    public Range<C> range() {
        throw new NoSuchElementException();
    }

    public int size() {
        return 0;
    }

    public ContiguousSet<C> subSetImpl(C c, boolean z, C c2, boolean z2) {
        return this;
    }

    public ContiguousSet<C> tailSetImpl(C c, boolean z) {
        return this;
    }

    public String toString() {
        return HttpUrl.PATH_SEGMENT_ENCODE_SET_URI;
    }

    public Object writeReplace() {
        return new SerializedForm(this.domain);
    }

    public oOO00O descendingIterator() {
        return C5225o000000o.o0000OO0;
    }

    public C first() {
        throw new NoSuchElementException();
    }

    public oOO00O iterator() {
        return C5225o000000o.o0000OO0;
    }

    public C last() {
        throw new NoSuchElementException();
    }

    public Range<C> range(BoundType boundType, BoundType boundType2) {
        throw new NoSuchElementException();
    }
}
