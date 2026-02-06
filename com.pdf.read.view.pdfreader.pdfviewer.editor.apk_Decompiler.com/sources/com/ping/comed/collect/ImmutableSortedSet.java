package com.ping.comed.collect;

import com.moloco.sdk.internal.publisher.C6887OooO0oo;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.util.Arrays;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.SortedSet;
import oOOO0O0O.oOo00Oo0.C9838o000O0o0;
import oOOO0O0O.oOo00Oo0.C9850o000Ooo;
import oOOO0O0O.oOo00Oo0.C9852o000OooO;
import oOOO0O0O.oOo00Oo0.o00Oo0;

public abstract class ImmutableSortedSet<E> extends ImmutableSortedSetFauxverideShim<E> implements C9838o000O0o0, SortedSet<E> {
    private static final ImmutableSortedSet<Comparable> NATURAL_EMPTY_SET;
    private static final Comparator<Comparable> NATURAL_ORDER;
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
            o00Oo0 o00oo0 = new o00Oo0(this.comparator);
            Object[] objArr = this.elements;
            C9850o000Ooo.cWbN6pumKk(objArr.length, objArr);
            int length = o00oo0.eyd3OXAZgV + objArr.length;
            Object[] objArr2 = o00oo0.Wja3o2vx62;
            if (objArr2.length < length) {
                o00oo0.Wja3o2vx62 = C9850o000Ooo.R7N8DF4OVS(C9850o000Ooo.OooO0Oo(objArr2.length, length), objArr2);
            }
            System.arraycopy(objArr, 0, o00oo0.Wja3o2vx62, o00oo0.eyd3OXAZgV, objArr.length);
            o00oo0.eyd3OXAZgV += objArr.length;
            return o00oo0.OooOo0O();
        }
    }

    static {
        C7003OooooO0 natural = C7003OooooO0.natural();
        NATURAL_ORDER = natural;
        NATURAL_EMPTY_SET = new EmptyImmutableSortedSet(natural);
    }

    public ImmutableSortedSet(Comparator<? super E> comparator2) {
        this.comparator = comparator2;
    }

    public static <E> ImmutableSortedSet<E> construct(Comparator<? super E> comparator2, int i, E... eArr) {
        if (i == 0) {
            return emptySet(comparator2);
        }
        C9850o000Ooo.cWbN6pumKk(i, eArr);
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
        return new RegularImmutableSortedSet(ImmutableList.asImmutableList(eArr, i2), comparator2);
    }

    public static <E> ImmutableSortedSet<E> copyOf(Iterable<? extends E> iterable) {
        return copyOf(C7003OooooO0.natural(), iterable);
    }

    public static <E> ImmutableSortedSet<E> copyOfSorted(SortedSet<E> sortedSet) {
        Comparator<? super E> comparator2 = sortedSet.comparator();
        if (comparator2 == null) {
            comparator2 = C7003OooooO0.natural();
        }
        ImmutableList<E> copyOf = ImmutableList.copyOf(sortedSet);
        return copyOf.isEmpty() ? emptySet(comparator2) : new RegularImmutableSortedSet(copyOf, comparator2);
    }

    private static <E> ImmutableSortedSet<E> emptySet() {
        return NATURAL_EMPTY_SET;
    }

    public static <E extends Comparable<?>> o00Oo0 naturalOrder() {
        return new o00Oo0(C7003OooooO0.natural());
    }

    public static <E> ImmutableSortedSet<E> of() {
        return emptySet();
    }

    public static <E> o00Oo0 orderedBy(Comparator<E> comparator2) {
        return new o00Oo0(comparator2);
    }

    private void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
        throw new InvalidObjectException("Use SerializedForm");
    }

    public static <E extends Comparable<?>> o00Oo0 reverseOrder() {
        return new o00Oo0(C7003OooooO0.natural().reverse());
    }

    public E ceiling(E e) {
        Iterator it2 = tailSet(e, true).iterator();
        if (it2.hasNext()) {
            return it2.next();
        }
        return null;
    }

    public Comparator<? super E> comparator() {
        return this.comparator;
    }

    public ImmutableSortedSet<E> createDescendingSet() {
        return new DescendingImmutableSortedSet(this);
    }

    public abstract C9852o000OooO descendingIterator();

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

    public E first() {
        return iterator().next();
    }

    public E floor(E e) {
        C9852o000OooO descendingIterator = headSet(e, true).descendingIterator();
        if (descendingIterator.hasNext()) {
            return descendingIterator.next();
        }
        return null;
    }

    public ImmutableSortedSet<E> headSet(E e) {
        return headSet(e, false);
    }

    public abstract ImmutableSortedSet<E> headSetImpl(E e, boolean z);

    public E higher(E e) {
        Iterator it2 = tailSet(e, false).iterator();
        if (it2.hasNext()) {
            return it2.next();
        }
        return null;
    }

    public abstract int indexOf(Object obj);

    public abstract C9852o000OooO iterator();

    public E last() {
        return descendingIterator().next();
    }

    public E lower(E e) {
        C9852o000OooO descendingIterator = headSet(e, false).descendingIterator();
        if (descendingIterator.hasNext()) {
            return descendingIterator.next();
        }
        return null;
    }

    @Deprecated
    public final E pollFirst() {
        throw new UnsupportedOperationException();
    }

    @Deprecated
    public final E pollLast() {
        throw new UnsupportedOperationException();
    }

    public ImmutableSortedSet<E> subSet(E e, E e2) {
        return subSet(e, true, e2, false);
    }

    public abstract ImmutableSortedSet<E> subSetImpl(E e, boolean z, E e2, boolean z2);

    public ImmutableSortedSet<E> tailSet(E e) {
        return tailSet(e, true);
    }

    public abstract ImmutableSortedSet<E> tailSetImpl(E e, boolean z);

    public int unsafeCompare(Object obj, Object obj2) {
        return unsafeCompare(this.comparator, obj, obj2);
    }

    public Object writeReplace() {
        return new SerializedForm(this.comparator, toArray());
    }

    public static <E> ImmutableSortedSet<E> copyOf(Collection<? extends E> collection) {
        return copyOf(C7003OooooO0.natural(), collection);
    }

    public static <E> ImmutableSortedSet<E> emptySet(Comparator<? super E> comparator2) {
        return NATURAL_ORDER.equals(comparator2) ? emptySet() : new EmptyImmutableSortedSet(comparator2);
    }

    public static <E extends Comparable<? super E>> ImmutableSortedSet<E> of(E e) {
        return new RegularImmutableSortedSet(ImmutableList.of(e), C7003OooooO0.natural());
    }

    public static int unsafeCompare(Comparator<?> comparator2, Object obj, Object obj2) {
        return comparator2.compare(obj, obj2);
    }

    public ImmutableSortedSet<E> headSet(E e, boolean z) {
        e.getClass();
        return headSetImpl(e, z);
    }

    public ImmutableSortedSet<E> subSet(E e, boolean z, E e2, boolean z2) {
        e.getClass();
        e2.getClass();
        C6887OooO0oo.OooO(this.comparator.compare(e, e2) <= 0);
        return subSetImpl(e, z, e2, z2);
    }

    public ImmutableSortedSet<E> tailSet(E e, boolean z) {
        e.getClass();
        return tailSetImpl(e, z);
    }

    public static <E> ImmutableSortedSet<E> copyOf(Comparator<? super E> comparator2, Iterable<? extends E> iterable) {
        comparator2.getClass();
        if (C9850o000Ooo.OooO0oO(iterable, comparator2) && (iterable instanceof ImmutableSortedSet)) {
            ImmutableSortedSet<E> immutableSortedSet = (ImmutableSortedSet) iterable;
            if (!immutableSortedSet.isPartialView()) {
                return immutableSortedSet;
            }
        }
        Object[] OooOOOo = C9850o000Ooo.OooOOOo(iterable);
        return construct(comparator2, OooOOOo.length, OooOOOo);
    }

    public static <E extends Comparable<? super E>> ImmutableSortedSet<E> of(E e, E e2) {
        return construct(C7003OooooO0.natural(), 2, e, e2);
    }

    public static <E extends Comparable<? super E>> ImmutableSortedSet<E> of(E e, E e2, E e3) {
        return construct(C7003OooooO0.natural(), 3, e, e2, e3);
    }

    public static <E> ImmutableSortedSet<E> copyOf(Comparator<? super E> comparator2, Collection<? extends E> collection) {
        return copyOf(comparator2, collection);
    }

    public static <E extends Comparable<? super E>> ImmutableSortedSet<E> of(E e, E e2, E e3, E e4) {
        return construct(C7003OooooO0.natural(), 4, e, e2, e3, e4);
    }

    public static <E> ImmutableSortedSet<E> copyOf(Comparator<? super E> comparator2, Iterator<? extends E> it2) {
        o00Oo0 o00oo0 = new o00Oo0(comparator2);
        o00oo0.DxDJysLV5r(it2);
        return o00oo0.OooOo0O();
    }

    public static <E extends Comparable<? super E>> ImmutableSortedSet<E> of(E e, E e2, E e3, E e4, E e5) {
        return construct(C7003OooooO0.natural(), 5, e, e2, e3, e4, e5);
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
        return construct(C7003OooooO0.natural(), length, comparableArr);
    }

    public static <E> ImmutableSortedSet<E> copyOf(Iterator<? extends E> it2) {
        return copyOf(C7003OooooO0.natural(), it2);
    }

    public static <E extends Comparable<? super E>> ImmutableSortedSet<E> copyOf(E[] eArr) {
        return construct(C7003OooooO0.natural(), eArr.length, (Object[]) eArr.clone());
    }
}
