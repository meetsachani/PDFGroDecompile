package com.google.common.collect;

import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.function.Function;
import java.util.function.ToIntFunction;
import java.util.stream.Collector;
import oOOO0O0O.o0Ooo.C5181OooOo0;
import oOOO0O0O.o0Ooo.C5184OooOoO;
import oOOO0O0O.o0Ooo.C5186OooOoOO;
import oOOO0O0O.o0Ooo.C5250o000OO0o;
import oOOO0O0O.o0Ooo.C5273o000o0oO;
import oOOO0O0O.o0Ooo.C5290o00oO0o;
import oOOO0O0O.o0Ooo.o000OOO;
import oOOO0O0O.o0Ooo.o0OOO0o;
import oOOO0O0O.o0OoooOo.C5505OooOOO0;
import oOOO0O0O.oO0oOOO.C8275HISPj7KHQ7;
import oOOO0O0O.oOOO0OO0.Wja3o2vx62;

public abstract class ImmutableSortedMultiset<E> extends ImmutableMultiset<E> implements C5273o000o0oO {
    private static final long serialVersionUID = 912559;
    transient ImmutableSortedMultiset<E> descendingMultiset;

    public static final class SerializedForm<E> implements Serializable {
        final Comparator<? super E> comparator;
        final int[] counts;
        final E[] elements;

        public SerializedForm(C5273o000o0oO o000o0oo) {
            this.comparator = o000o0oo.comparator();
            int size = o000o0oo.entrySet().size();
            this.elements = new Object[size];
            this.counts = new int[size];
            int i = 0;
            for (C5250o000OO0o o000oo0o : o000o0oo.entrySet()) {
                this.elements[i] = o000oo0o.getElement();
                this.counts[i] = o000oo0o.getCount();
                i++;
            }
        }

        public Object readResolve() {
            int length = this.elements.length;
            C4916OoooO ooooO = new C4916OoooO(this.comparator);
            for (int i = 0; i < length; i++) {
                ooooO.Oooooo(this.counts[i], this.elements[i]);
            }
            return ooooO.OooooOo();
        }
    }

    @Deprecated
    public static <E> C4916OoooO builder() {
        throw new UnsupportedOperationException();
    }

    public static <E extends Comparable<? super E>> ImmutableSortedMultiset<E> copyOf(E[] eArr) {
        return copyOf(o0Oo0oo.natural(), Arrays.asList(eArr));
    }

    public static <E> ImmutableSortedMultiset<E> copyOfSorted(C5273o000o0oO o000o0oo) {
        return copyOfSortedEntries(o000o0oo.comparator(), C4924OoooOoO.OooOO0O(o000o0oo.entrySet()));
    }

    /* access modifiers changed from: private */
    public static <E> ImmutableSortedMultiset<E> copyOfSortedEntries(Comparator<? super E> comparator, Collection<C5250o000OO0o> collection) {
        if (collection.isEmpty()) {
            return emptyMultiset(comparator);
        }
        int size = collection.size();
        C8275HISPj7KHQ7.OooO(size, "initialCapacity");
        Object[] objArr = new Object[size];
        long[] jArr = new long[(collection.size() + 1)];
        int i = 0;
        int i2 = 0;
        for (C5250o000OO0o next : collection) {
            Object element = next.getElement();
            element.getClass();
            int i3 = i2 + 1;
            if (objArr.length < i3) {
                objArr = Arrays.copyOf(objArr, Wja3o2vx62.OooOOo(objArr.length, i3));
            }
            objArr[i2] = element;
            int i4 = i + 1;
            jArr[i4] = jArr[i] + ((long) next.getCount());
            i = i4;
            i2 = i3;
        }
        return new RegularImmutableSortedMultiset(new RegularImmutableSortedSet(ImmutableList.asImmutableList(objArr, i2), comparator), jArr, 0, collection.size());
    }

    public static <E> ImmutableSortedMultiset<E> emptyMultiset(Comparator<? super E> comparator) {
        return o0Oo0oo.natural().equals(comparator) ? RegularImmutableSortedMultiset.NATURAL_EMPTY_MULTISET : new RegularImmutableSortedMultiset(comparator);
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ int lambda$toImmutableSortedMultiset$0(Object obj) {
        return 1;
    }

    /* access modifiers changed from: private */
    public static <T, E> void mapAndAdd(T t, o000OOO o000ooo, Function<? super T, ? extends E> function, ToIntFunction<? super T> toIntFunction) {
        Object apply = function.apply(t);
        apply.getClass();
        o000ooo.add(apply, toIntFunction.applyAsInt(t));
    }

    public static <E extends Comparable<?>> C4916OoooO naturalOrder() {
        return new C4916OoooO(o0Oo0oo.natural());
    }

    public static <E> ImmutableSortedMultiset<E> of() {
        return RegularImmutableSortedMultiset.NATURAL_EMPTY_MULTISET;
    }

    public static <E> C4916OoooO orderedBy(Comparator<E> comparator) {
        return new C4916OoooO(comparator);
    }

    private void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
        throw new InvalidObjectException("Use SerializedForm");
    }

    public static <E extends Comparable<?>> C4916OoooO reverseOrder() {
        return new C4916OoooO(o0Oo0oo.natural().reverse());
    }

    @Deprecated
    public static <E> Collector<E, ?, ImmutableMultiset<E>> toImmutableMultiset() {
        throw new UnsupportedOperationException();
    }

    public static <E> Collector<E, ?, ImmutableSortedMultiset<E>> toImmutableSortedMultiset(Comparator<? super E> comparator) {
        return toImmutableSortedMultiset(comparator, Function.identity(), new C5290o00oO0o(1));
    }

    public final Comparator<? super E> comparator() {
        return elementSet().comparator();
    }

    public abstract /* synthetic */ int count(Object obj);

    public abstract ImmutableSortedSet<E> elementSet();

    public abstract /* synthetic */ C5250o000OO0o firstEntry();

    public abstract ImmutableSortedMultiset<E> headMultiset(E e, BoundType boundType);

    public abstract /* synthetic */ C5250o000OO0o lastEntry();

    @Deprecated
    public final C5250o000OO0o pollFirstEntry() {
        throw new UnsupportedOperationException();
    }

    @Deprecated
    public final C5250o000OO0o pollLastEntry() {
        throw new UnsupportedOperationException();
    }

    public abstract ImmutableSortedMultiset<E> tailMultiset(E e, BoundType boundType);

    public Object writeReplace() {
        return new SerializedForm(this);
    }

    public static <E> ImmutableSortedMultiset<E> copyOf(Iterable<? extends E> iterable) {
        return copyOf(o0Oo0oo.natural(), iterable);
    }

    public static <E extends Comparable<? super E>> ImmutableSortedMultiset<E> of(E e) {
        return new RegularImmutableSortedMultiset((RegularImmutableSortedSet) ImmutableSortedSet.of(e), new long[]{0, 1}, 0, 1);
    }

    @Deprecated
    public static <T, E> Collector<T, ?, ImmutableMultiset<E>> toImmutableMultiset(Function<? super T, ? extends E> function, ToIntFunction<? super T> toIntFunction) {
        throw new UnsupportedOperationException();
    }

    public static <T, E> Collector<T, ?, ImmutableSortedMultiset<E>> toImmutableSortedMultiset(Comparator<? super E> comparator, Function<? super T, ? extends E> function, ToIntFunction<? super T> toIntFunction) {
        comparator.getClass();
        function.getClass();
        toIntFunction.getClass();
        return Collector.of(new C5186OooOoOO(comparator, 3), new C5184OooOoO(function, toIntFunction, 1), new C5181OooOo0(12), new o0OOO0o(comparator, 0), new Collector.Characteristics[0]);
    }

    public ImmutableSortedMultiset<E> descendingMultiset() {
        ImmutableSortedMultiset<E> immutableSortedMultiset = this.descendingMultiset;
        if (immutableSortedMultiset == null) {
            if (isEmpty()) {
                immutableSortedMultiset = emptyMultiset(o0Oo0oo.from(comparator()).reverse());
            } else {
                immutableSortedMultiset = new DescendingImmutableSortedMultiset<>(this);
            }
            this.descendingMultiset = immutableSortedMultiset;
        }
        return immutableSortedMultiset;
    }

    public ImmutableSortedMultiset<E> subMultiset(E e, BoundType boundType, E e2, BoundType boundType2) {
        C5505OooOOO0.OoooO00(comparator().compare(e, e2) <= 0, "Expected lowerBound <= upperBound but %s > %s", e, e2);
        return tailMultiset(e, boundType).headMultiset(e2, boundType2);
    }

    public static <E> ImmutableSortedMultiset<E> copyOf(Iterator<? extends E> it2) {
        return copyOf(o0Oo0oo.natural(), it2);
    }

    public static <E extends Comparable<? super E>> ImmutableSortedMultiset<E> of(E e, E e2) {
        return copyOf(o0Oo0oo.natural(), Arrays.asList(new Comparable[]{e, e2}));
    }

    public static <E> ImmutableSortedMultiset<E> copyOf(Comparator<? super E> comparator, Iterable<? extends E> iterable) {
        if (iterable instanceof ImmutableSortedMultiset) {
            ImmutableSortedMultiset<E> immutableSortedMultiset = (ImmutableSortedMultiset) iterable;
            if (comparator.equals(immutableSortedMultiset.comparator())) {
                return immutableSortedMultiset.isPartialView() ? copyOfSortedEntries(comparator, immutableSortedMultiset.entrySet().asList()) : immutableSortedMultiset;
            }
        }
        C4916OoooO ooooO = new C4916OoooO(comparator);
        ooooO.Oooooo0(iterable);
        return ooooO.OooooOo();
    }

    public static <E extends Comparable<? super E>> ImmutableSortedMultiset<E> of(E e, E e2, E e3) {
        return copyOf(o0Oo0oo.natural(), Arrays.asList(new Comparable[]{e, e2, e3}));
    }

    public static <E extends Comparable<? super E>> ImmutableSortedMultiset<E> of(E e, E e2, E e3, E e4) {
        return copyOf(o0Oo0oo.natural(), Arrays.asList(new Comparable[]{e, e2, e3, e4}));
    }

    public static <E extends Comparable<? super E>> ImmutableSortedMultiset<E> of(E e, E e2, E e3, E e4, E e5) {
        return copyOf(o0Oo0oo.natural(), Arrays.asList(new Comparable[]{e, e2, e3, e4, e5}));
    }

    public static <E extends Comparable<? super E>> ImmutableSortedMultiset<E> of(E e, E e2, E e3, E e4, E e5, E e6, E... eArr) {
        int length = eArr.length + 6;
        C8275HISPj7KHQ7.OooO(length, "initialArraySize");
        ArrayList arrayList = new ArrayList(length);
        Collections.addAll(arrayList, new Comparable[]{e, e2, e3, e4, e5, e6});
        Collections.addAll(arrayList, eArr);
        return copyOf(o0Oo0oo.natural(), arrayList);
    }

    public static <E> ImmutableSortedMultiset<E> copyOf(Comparator<? super E> comparator, Iterator<? extends E> it2) {
        comparator.getClass();
        C4916OoooO ooooO = new C4916OoooO(comparator);
        while (it2.hasNext()) {
            ooooO.Oooooo(1, it2.next());
        }
        return ooooO.OooooOo();
    }

    @Deprecated
    public static <E> ImmutableSortedMultiset<E> of(E e) {
        throw new UnsupportedOperationException();
    }

    @Deprecated
    public static <E> ImmutableSortedMultiset<E> of(E e, E e2) {
        throw new UnsupportedOperationException();
    }

    @Deprecated
    public static <E> ImmutableSortedMultiset<E> of(E e, E e2, E e3) {
        throw new UnsupportedOperationException();
    }

    @Deprecated
    public static <Z> ImmutableSortedMultiset<Z> copyOf(Z[] zArr) {
        throw new UnsupportedOperationException();
    }

    @Deprecated
    public static <E> ImmutableSortedMultiset<E> of(E e, E e2, E e3, E e4) {
        throw new UnsupportedOperationException();
    }

    @Deprecated
    public static <E> ImmutableSortedMultiset<E> of(E e, E e2, E e3, E e4, E e5) {
        throw new UnsupportedOperationException();
    }

    @Deprecated
    public static <E> ImmutableSortedMultiset<E> of(E e, E e2, E e3, E e4, E e5, E e6, E... eArr) {
        throw new UnsupportedOperationException();
    }
}
