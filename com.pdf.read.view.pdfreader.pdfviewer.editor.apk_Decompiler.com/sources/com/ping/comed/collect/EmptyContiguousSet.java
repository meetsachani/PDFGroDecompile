package com.ping.comed.collect;

import java.io.Serializable;
import java.lang.Comparable;
import java.util.NoSuchElementException;
import java.util.Set;
import oOOO0O0O.oOo00Oo0.C9852o000OooO;
import oOOO0O0O.oOo00Oo0.o0OOO0o;
import okhttp3.HttpUrl;

final class EmptyContiguousSet<C extends Comparable> extends ContiguousSet<C> {

    public static final class SerializedForm<C extends Comparable> implements Serializable {
        private static final long serialVersionUID = 0;
        private final C6969OooOOo domain;

        private SerializedForm(C6969OooOOo oooOOo) {
            this.domain = oooOOo;
        }

        private Object readResolve() {
            return new EmptyContiguousSet(this.domain);
        }
    }

    public EmptyContiguousSet(C6969OooOOo oooOOo) {
        super(oooOOo);
    }

    public ImmutableList<C> asList() {
        return ImmutableList.of();
    }

    public ImmutableSortedSet<C> createDescendingSet() {
        return new EmptyImmutableSortedSet(C7003OooooO0.natural().reverse());
    }

    public C9852o000OooO descendingIterator() {
        return o0OOO0o.HISPj7KHQ7;
    }

    public boolean equals(Object obj) {
        if (obj instanceof Set) {
            return ((Set) obj).isEmpty();
        }
        return false;
    }

    public C first() {
        throw new NoSuchElementException();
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

    public boolean isPartialView() {
        return false;
    }

    public C last() {
        throw new NoSuchElementException();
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

    public C9852o000OooO iterator() {
        return o0OOO0o.HISPj7KHQ7;
    }

    public Range<C> range(BoundType boundType, BoundType boundType2) {
        throw new NoSuchElementException();
    }
}
