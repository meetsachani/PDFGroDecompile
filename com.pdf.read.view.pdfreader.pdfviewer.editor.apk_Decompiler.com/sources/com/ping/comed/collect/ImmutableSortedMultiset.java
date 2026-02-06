package com.ping.comed.collect;

import com.moloco.sdk.internal.publisher.C6887OooO0oo;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import oOOO0O0O.oOo00Oo0.C9836o0000ooO;
import oOOO0O0O.oOo00Oo0.C9840o000O0oo;
import oOOO0O0O.oOo00Oo0.C9850o000Ooo;
import oOOO0O0O.oOo00Oo0.o00O0O;

public abstract class ImmutableSortedMultiset<E> extends ImmutableSortedMultisetFauxverideShim<E> implements C9840o000O0oo {
    private static final ImmutableSortedMultiset<Comparable> NATURAL_EMPTY_MULTISET;
    private static final Comparator<Comparable> NATURAL_ORDER;
    transient ImmutableSortedMultiset<E> descendingMultiset;

    public static final class SerializedForm<E> implements Serializable {
        Comparator<? super E> comparator;
        int[] counts;
        E[] elements;

        public SerializedForm(C9840o000O0oo o000o0oo) {
            this.comparator = o000o0oo.comparator();
            int size = o000o0oo.entrySet().size();
            this.elements = new Object[size];
            this.counts = new int[size];
            int i = 0;
            for (C9836o0000ooO o0000ooo : o000o0oo.entrySet()) {
                this.elements[i] = o0000ooo.getElement();
                this.counts[i] = o0000ooo.getCount();
                i++;
            }
        }

        public Object readResolve() {
            int length = this.elements.length;
            Comparator<? super E> comparator2 = this.comparator;
            comparator2.getClass();
            TreeMultiset<E> create = TreeMultiset.create(comparator2);
            for (int i = 0; i < length; i++) {
                E e = this.elements[i];
                int i2 = this.counts[i];
                e.getClass();
                create.add(e, i2);
            }
            return ImmutableSortedMultiset.copyOfSorted(create);
        }
    }

    static {
        C7003OooooO0 natural = C7003OooooO0.natural();
        NATURAL_ORDER = natural;
        NATURAL_EMPTY_MULTISET = new EmptyImmutableSortedMultiset(natural);
    }

    public static <E> ImmutableSortedMultiset<E> copyOf(Iterable<? extends E> iterable) {
        return copyOf(C7003OooooO0.natural(), iterable);
    }

    public static <E> ImmutableSortedMultiset<E> copyOfSorted(C9840o000O0oo o000o0oo) {
        return copyOfSortedEntries(o000o0oo.comparator(), C9850o000Ooo.OooO(o000o0oo.entrySet()));
    }

    private static <E> ImmutableSortedMultiset<E> copyOfSortedEntries(Comparator<? super E> comparator, Collection<C9836o0000ooO> collection) {
        if (collection.isEmpty()) {
            return emptyMultiset(comparator);
        }
        int size = collection.size();
        C9850o000Ooo.OyIbF7L6XB(size, "initialCapacity");
        Object[] objArr = new Object[size];
        int[] iArr = new int[collection.size()];
        long[] jArr = new long[(collection.size() + 1)];
        int i = 0;
        int i2 = 0;
        for (C9836o0000ooO next : collection) {
            Object element = next.getElement();
            element.getClass();
            int i3 = i2 + 1;
            if (objArr.length < i3) {
                objArr = C9850o000Ooo.R7N8DF4OVS(C9850o000Ooo.OooO0Oo(objArr.length, i3), objArr);
            }
            objArr[i2] = element;
            int count = next.getCount();
            iArr[i] = count;
            int i4 = i + 1;
            jArr[i4] = jArr[i] + ((long) count);
            i = i4;
            i2 = i3;
        }
        return new RegularImmutableSortedMultiset(new RegularImmutableSortedSet(ImmutableList.asImmutableList(objArr, i2), comparator), iArr, jArr, 0, collection.size());
    }

    public static <E> ImmutableSortedMultiset<E> emptyMultiset(Comparator<? super E> comparator) {
        return NATURAL_ORDER.equals(comparator) ? NATURAL_EMPTY_MULTISET : new EmptyImmutableSortedMultiset(comparator);
    }

    public static <E extends Comparable<E>> o00O0O naturalOrder() {
        return new o00O0O(C7003OooooO0.natural());
    }

    public static <E> ImmutableSortedMultiset<E> of() {
        return NATURAL_EMPTY_MULTISET;
    }

    public static <E> o00O0O orderedBy(Comparator<E> comparator) {
        return new o00O0O(comparator);
    }

    public static <E extends Comparable<E>> o00O0O reverseOrder() {
        return new o00O0O(C7003OooooO0.natural().reverse());
    }

    public final Comparator<? super E> comparator() {
        return elementSet().comparator();
    }

    public abstract /* synthetic */ int count(Object obj);

    public ImmutableSortedMultiset<E> descendingMultiset() {
        ImmutableSortedMultiset<E> immutableSortedMultiset = this.descendingMultiset;
        if (immutableSortedMultiset != null) {
            return immutableSortedMultiset;
        }
        DescendingImmutableSortedMultiset descendingImmutableSortedMultiset = new DescendingImmutableSortedMultiset(this);
        this.descendingMultiset = descendingImmutableSortedMultiset;
        return descendingImmutableSortedMultiset;
    }

    public abstract ImmutableSortedSet<E> elementSet();

    public abstract /* synthetic */ C9836o0000ooO firstEntry();

    public abstract ImmutableSortedMultiset<E> headMultiset(E e, BoundType boundType);

    public abstract /* synthetic */ C9836o0000ooO lastEntry();

    @Deprecated
    public final C9836o0000ooO pollFirstEntry() {
        throw new UnsupportedOperationException();
    }

    @Deprecated
    public final C9836o0000ooO pollLastEntry() {
        throw new UnsupportedOperationException();
    }

    public ImmutableSortedMultiset<E> subMultiset(E e, BoundType boundType, E e2, BoundType boundType2) {
        C6887OooO0oo.OooOO0O(comparator().compare(e, e2) <= 0, "Expected lowerBound <= upperBound but %s > %s", e, e2);
        return tailMultiset(e, boundType).headMultiset(e2, boundType2);
    }

    public abstract ImmutableSortedMultiset<E> tailMultiset(E e, BoundType boundType);

    public Object writeReplace() {
        return new SerializedForm(this);
    }

    public static <E> ImmutableSortedMultiset<E> copyOf(Comparator<? super E> comparator, Iterable<? extends E> iterable) {
        Collection collection;
        if (iterable instanceof ImmutableSortedMultiset) {
            ImmutableSortedMultiset immutableSortedMultiset = (ImmutableSortedMultiset) iterable;
            if (comparator.equals(immutableSortedMultiset.comparator())) {
                if (!immutableSortedMultiset.isPartialView()) {
                    return immutableSortedMultiset;
                }
                collection = immutableSortedMultiset.entrySet().asList();
                return copyOfSortedEntries(comparator, collection);
            }
        }
        ArrayList OooO = C9850o000Ooo.OooO(iterable);
        comparator.getClass();
        TreeMultiset<E> create = TreeMultiset.create(comparator);
        C9850o000Ooo.BsUTWEAMAI(create, OooO);
        collection = create.entrySet();
        return copyOfSortedEntries(comparator, collection);
    }

    public static <E extends Comparable<? super E>> ImmutableSortedMultiset<E> of(E e) {
        return new RegularImmutableSortedMultiset((RegularImmutableSortedSet) ImmutableSortedSet.of(e), new int[]{1}, new long[]{0, 1}, 0, 1);
    }

    public static <E extends Comparable<? super E>> ImmutableSortedMultiset<E> of(E e, E e2) {
        return copyOf(C7003OooooO0.natural(), Arrays.asList(new Comparable[]{e, e2}));
    }

    public static <E> ImmutableSortedMultiset<E> copyOf(Comparator<? super E> comparator, Iterator<? extends E> it2) {
        comparator.getClass();
        o00O0O o00o0o = new o00O0O(comparator);
        o00o0o.DxDJysLV5r(it2);
        return copyOfSorted((C9840o000O0oo) o00o0o.Wja3o2vx62);
    }

    public static <E extends Comparable<? super E>> ImmutableSortedMultiset<E> of(E e, E e2, E e3) {
        return copyOf(C7003OooooO0.natural(), Arrays.asList(new Comparable[]{e, e2, e3}));
    }

    public static <E extends Comparable<? super E>> ImmutableSortedMultiset<E> of(E e, E e2, E e3, E e4) {
        return copyOf(C7003OooooO0.natural(), Arrays.asList(new Comparable[]{e, e2, e3, e4}));
    }

    public static <E extends Comparable<? super E>> ImmutableSortedMultiset<E> of(E e, E e2, E e3, E e4, E e5) {
        return copyOf(C7003OooooO0.natural(), Arrays.asList(new Comparable[]{e, e2, e3, e4, e5}));
    }

    public static <E extends Comparable<? super E>> ImmutableSortedMultiset<E> of(E e, E e2, E e3, E e4, E e5, E e6, E... eArr) {
        int length = eArr.length + 6;
        C9850o000Ooo.OyIbF7L6XB(length, "initialArraySize");
        ArrayList arrayList = new ArrayList(length);
        Collections.addAll(arrayList, new Comparable[]{e, e2, e3, e4, e5, e6});
        Collections.addAll(arrayList, eArr);
        return copyOf(C7003OooooO0.natural(), arrayList);
    }

    public static <E> ImmutableSortedMultiset<E> copyOf(Iterator<? extends E> it2) {
        return copyOf(C7003OooooO0.natural(), it2);
    }

    public static <E extends Comparable<? super E>> ImmutableSortedMultiset<E> copyOf(E[] eArr) {
        return copyOf(C7003OooooO0.natural(), Arrays.asList(eArr));
    }
}
