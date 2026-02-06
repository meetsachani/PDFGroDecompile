package com.google.common.collect;

import com.moloco.sdk.internal.publisher.C6887OooO0oo;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.NavigableSet;
import java.util.SortedSet;
import java.util.stream.Collector;
import oOOO0O0O.HISPj7KHQ7.eyd3OXAZgV;
import oOOO0O0O.o00O00O.HISPj7KHQ7;
import oOOO0O0O.o0Ooo.C5181OooOo0;
import oOOO0O0O.o0Ooo.C5182OooOo0O;
import oOOO0O0O.o0Ooo.C5183OooOo0o;
import oOOO0O0O.o0Ooo.C5186OooOoOO;
import oOOO0O0O.o0Ooo.C5189OooOooO;
import oOOO0O0O.o0Ooo.C5272o000o0o0;
import oOOO0O0O.o0Ooo.o0Oo0oo;
import oOOO0O0O.o0Ooo.oOO00O;
import oOOO0O0O.o0OoooOo.C5505OooOOO0;

public abstract class ImmutableSortedSet<E> extends ImmutableSet<E> implements NavigableSet<E>, C5272o000o0o0 {
    private static final long serialVersionUID = 912559;
    final transient Comparator<? super E> comparator;
    transient ImmutableSortedSet<E> descendingSet;

    public static class SerializedForm<E> implements Serializable {
        private static final long serialVersionUID = 0;
        final Comparator<? super E> comparator;
        final Object[] elements;

        public SerializedForm(Comparator<? super E> comparator2, Object[] objArr) {
            this.comparator = comparator2;
            this.elements = objArr;
        }

        public Object readResolve() {
            o0Oo0oo o0oo0oo = new o0Oo0oo(this.comparator);
            o0oo0oo.o00Oo0(this.elements);
            return o0oo0oo.ooOO();
        }
    }

    public ImmutableSortedSet(Comparator<? super E> comparator2) {
        this.comparator = comparator2;
    }

    @Deprecated
    public static <E> o0Oo0oo builder() {
        throw new UnsupportedOperationException();
    }

    @Deprecated
    public static <E> o0Oo0oo builderWithExpectedSize(int i) {
        throw new UnsupportedOperationException();
    }

    public static <E> ImmutableSortedSet<E> construct(Comparator<? super E> comparator2, int i, E... eArr) {
        if (i == 0) {
            return emptySet(comparator2);
        }
        eyd3OXAZgV.OooO0OO(i, eArr);
        Arrays.sort(eArr, 0, i, comparator2);
        int i2 = 1;
        for (int i3 = 1; i3 < i; i3++) {
            E e = eArr[i3];
            if (comparator2.compare(e, eArr[i2 - 1]) != 0) {
                eArr[i2] = e;
                i2++;
            }
        }
        Arrays.fill(eArr, i2, i, (Object) null);
        if (i2 < eArr.length / 2) {
            eArr = Arrays.copyOf(eArr, i2);
        }
        return new RegularImmutableSortedSet(ImmutableList.asImmutableList(eArr, i2), comparator2);
    }

    public static <E extends Comparable<? super E>> ImmutableSortedSet<E> copyOf(E[] eArr) {
        return construct(o0Oo0oo.natural(), eArr.length, (Comparable[]) eArr.clone());
    }

    public static <E> ImmutableSortedSet<E> copyOfSorted(SortedSet<E> sortedSet) {
        Comparator<? super E> comparator2 = sortedSet.comparator();
        if (comparator2 == null) {
            comparator2 = o0Oo0oo.natural();
        }
        ImmutableList<E> copyOf = ImmutableList.copyOf(sortedSet);
        return copyOf.isEmpty() ? emptySet(comparator2) : new RegularImmutableSortedSet(copyOf, comparator2);
    }

    public static <E> RegularImmutableSortedSet<E> emptySet(Comparator<? super E> comparator2) {
        return o0Oo0oo.natural().equals(comparator2) ? RegularImmutableSortedSet.NATURAL_EMPTY_SET : new RegularImmutableSortedSet<>(ImmutableList.of(), comparator2);
    }

    public static <E extends Comparable<?>> o0Oo0oo naturalOrder() {
        return new o0Oo0oo(o0Oo0oo.natural());
    }

    public static <E> ImmutableSortedSet<E> of() {
        return RegularImmutableSortedSet.NATURAL_EMPTY_SET;
    }

    public static <E> o0Oo0oo orderedBy(Comparator<E> comparator2) {
        return new o0Oo0oo(comparator2);
    }

    private void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
        throw new InvalidObjectException("Use SerializedForm");
    }

    public static <E extends Comparable<?>> o0Oo0oo reverseOrder() {
        return new o0Oo0oo(Collections.reverseOrder());
    }

    @Deprecated
    public static <E> Collector<E, ?, ImmutableSet<E>> toImmutableSet() {
        throw new UnsupportedOperationException();
    }

    public static <E> Collector<E, ?, ImmutableSortedSet<E>> toImmutableSortedSet(Comparator<? super E> comparator2) {
        int i = C5189OooOooO.HISPj7KHQ7;
        comparator2.getClass();
        return Collector.of(new C5186OooOoOO(comparator2, 1), new C5183OooOo0o(3), new C5181OooOo0(7), new C5182OooOo0O(10), new Collector.Characteristics[0]);
    }

    public E ceiling(E e) {
        return C6887OooO0oo.Oooo000(tailSet(e, true).iterator(), (String) null);
    }

    public Comparator<? super E> comparator() {
        return this.comparator;
    }

    public abstract ImmutableSortedSet<E> createDescendingSet();

    public abstract oOO00O descendingIterator();

    public E first() {
        return iterator().next();
    }

    public E floor(E e) {
        return C6887OooO0oo.Oooo000(headSet(e, true).descendingIterator(), (String) null);
    }

    public abstract ImmutableSortedSet<E> headSetImpl(E e, boolean z);

    public E higher(E e) {
        return C6887OooO0oo.Oooo000(tailSet(e, false).iterator(), (String) null);
    }

    public abstract int indexOf(Object obj);

    public abstract oOO00O iterator();

    public E last() {
        return descendingIterator().next();
    }

    public E lower(E e) {
        return C6887OooO0oo.Oooo000(headSet(e, false).descendingIterator(), (String) null);
    }

    @Deprecated
    public final E pollFirst() {
        throw new UnsupportedOperationException();
    }

    @Deprecated
    public final E pollLast() {
        throw new UnsupportedOperationException();
    }

    public abstract ImmutableSortedSet<E> subSetImpl(E e, boolean z, E e2, boolean z2);

    public abstract ImmutableSortedSet<E> tailSetImpl(E e, boolean z);

    public int unsafeCompare(Object obj, Object obj2) {
        return unsafeCompare(this.comparator, obj, obj2);
    }

    public Object writeReplace() {
        return new SerializedForm(this.comparator, toArray());
    }

    public static <E> ImmutableSortedSet<E> copyOf(Iterable<? extends E> iterable) {
        return copyOf(o0Oo0oo.natural(), iterable);
    }

    public static <E extends Comparable<? super E>> ImmutableSortedSet<E> of(E e) {
        return new RegularImmutableSortedSet(ImmutableList.of(e), o0Oo0oo.natural());
    }

    public static int unsafeCompare(Comparator<?> comparator2, Object obj, Object obj2) {
        return comparator2.compare(obj, obj2);
    }

    public ImmutableSortedSet<E> descendingSet() {
        ImmutableSortedSet<E> immutableSortedSet = this.descendingSet;
        if (immutableSortedSet != null) {
            return immutableSortedSet;
        }
        ImmutableSortedSet<E> createDescendingSet = createDescendingSet();
        this.descendingSet = createDescendingSet;
        createDescendingSet.descendingSet = this;
        return createDescendingSet;
    }

    public static <E extends Comparable<? super E>> ImmutableSortedSet<E> of(E e, E e2) {
        return construct(o0Oo0oo.natural(), 2, e, e2);
    }

    public ImmutableSortedSet<E> headSet(E e) {
        return headSet(e, false);
    }

    public ImmutableSortedSet<E> subSet(E e, E e2) {
        return subSet(e, true, e2, false);
    }

    public ImmutableSortedSet<E> tailSet(E e) {
        return tailSet(e, true);
    }

    public static <E> ImmutableSortedSet<E> copyOf(Collection<? extends E> collection) {
        return copyOf(o0Oo0oo.natural(), collection);
    }

    public static <E extends Comparable<? super E>> ImmutableSortedSet<E> of(E e, E e2, E e3) {
        return construct(o0Oo0oo.natural(), 3, e, e2, e3);
    }

    public ImmutableSortedSet<E> headSet(E e, boolean z) {
        e.getClass();
        return headSetImpl(e, z);
    }

    public ImmutableSortedSet<E> subSet(E e, boolean z, E e2, boolean z2) {
        e.getClass();
        e2.getClass();
        C5505OooOOO0.Oooo0o(this.comparator.compare(e, e2) <= 0);
        return subSetImpl(e, z, e2, z2);
    }

    public ImmutableSortedSet<E> tailSet(E e, boolean z) {
        e.getClass();
        return tailSetImpl(e, z);
    }

    public static <E extends Comparable<? super E>> ImmutableSortedSet<E> of(E e, E e2, E e3, E e4) {
        return construct(o0Oo0oo.natural(), 4, e, e2, e3, e4);
    }

    public static <E> ImmutableSortedSet<E> copyOf(Iterator<? extends E> it2) {
        return copyOf(o0Oo0oo.natural(), it2);
    }

    public static <E extends Comparable<? super E>> ImmutableSortedSet<E> of(E e, E e2, E e3, E e4, E e5) {
        return construct(o0Oo0oo.natural(), 5, e, e2, e3, e4, e5);
    }

    public static <E extends Comparable<? super E>> ImmutableSortedSet<E> of(E e, E e2, E e3, E e4, E e5, E e6, E... eArr) {
        int length = eArr.length + 6;
        Comparable[] comparableArr = new Comparable[length];
        comparableArr[0] = e;
        comparableArr[1] = e2;
        comparableArr[2] = e3;
        comparableArr[3] = e4;
        comparableArr[4] = e5;
        comparableArr[5] = e6;
        System.arraycopy(eArr, 0, comparableArr, 6, eArr.length);
        return construct(o0Oo0oo.natural(), length, comparableArr);
    }

    public static <E> ImmutableSortedSet<E> copyOf(Comparator<? super E> comparator2, Iterator<? extends E> it2) {
        o0Oo0oo o0oo0oo = new o0Oo0oo(comparator2);
        o0oo0oo.o00o0O(it2);
        return o0oo0oo.ooOO();
    }

    public static <E> ImmutableSortedSet<E> copyOf(Comparator<? super E> comparator2, Collection<? extends E> collection) {
        return copyOf(comparator2, collection);
    }

    public static <E> ImmutableSortedSet<E> copyOf(Comparator<? super E> comparator2, Iterable<? extends E> iterable) {
        Collection collection;
        comparator2.getClass();
        if (HISPj7KHQ7.OooOOo(iterable, comparator2) && (iterable instanceof ImmutableSortedSet)) {
            ImmutableSortedSet<E> immutableSortedSet = (ImmutableSortedSet) iterable;
            if (!immutableSortedSet.isPartialView()) {
                return immutableSortedSet;
            }
        }
        if (iterable instanceof Collection) {
            collection = (Collection) iterable;
        } else {
            collection = C4924OoooOoO.OooOO0o(iterable.iterator());
        }
        Object[] array = collection.toArray();
        return construct(comparator2, array.length, array);
    }

    @Deprecated
    public static <E> ImmutableSortedSet<E> of(E e) {
        throw new UnsupportedOperationException();
    }

    @Deprecated
    public static <E> ImmutableSortedSet<E> of(E e, E e2) {
        throw new UnsupportedOperationException();
    }

    @Deprecated
    public static <E> ImmutableSortedSet<E> of(E e, E e2, E e3) {
        throw new UnsupportedOperationException();
    }

    @Deprecated
    public static <E> ImmutableSortedSet<E> of(E e, E e2, E e3, E e4) {
        throw new UnsupportedOperationException();
    }

    @Deprecated
    public static <Z> ImmutableSortedSet<Z> copyOf(Z[] zArr) {
        throw new UnsupportedOperationException();
    }

    @Deprecated
    public static <E> ImmutableSortedSet<E> of(E e, E e2, E e3, E e4, E e5) {
        throw new UnsupportedOperationException();
    }

    @Deprecated
    public static <E> ImmutableSortedSet<E> of(E e, E e2, E e3, E e4, E e5, E e6, E... eArr) {
        throw new UnsupportedOperationException();
    }
}
