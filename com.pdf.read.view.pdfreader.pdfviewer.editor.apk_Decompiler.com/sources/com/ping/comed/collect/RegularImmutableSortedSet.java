package com.ping.comed.collect;

import com.moloco.sdk.internal.publisher.C6887OooO0oo;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import oOOO0O0O.oOo00Oo0.C9850o000Ooo;
import oOOO0O0O.oOo00Oo0.C9852o000OooO;
import oOOO0O0O.oOo00Oo0.C9861o0ooOoO;
import oOOO0O0O.oOo00Oo0.o000;

final class RegularImmutableSortedSet<E> extends ImmutableSortedSet<E> {
    private final transient ImmutableList<E> elements;

    public RegularImmutableSortedSet(ImmutableList<E> immutableList, Comparator<? super E> comparator) {
        super(comparator);
        this.elements = immutableList;
        C6887OooO0oo.OooO(!immutableList.isEmpty());
    }

    private int unsafeBinarySearch(Object obj) throws ClassCastException {
        return Collections.binarySearch(this.elements, obj, unsafeComparator());
    }

    public E ceiling(E e) {
        int tailIndex = tailIndex(e, true);
        if (tailIndex == size()) {
            return null;
        }
        return this.elements.get(tailIndex);
    }

    public boolean contains(Object obj) {
        if (obj != null) {
            try {
                if (unsafeBinarySearch(obj) >= 0) {
                    return true;
                }
            } catch (ClassCastException unused) {
            }
        }
        return false;
    }

    public boolean containsAll(Collection<?> collection) {
        if (collection instanceof o000) {
            collection = ((o000) collection).elementSet();
        }
        if (!C9850o000Ooo.OooO0oO(collection, comparator()) || collection.size() <= 1) {
            return super.containsAll(collection);
        }
        C9861o0ooOoO o0ooooo = new C9861o0ooOoO(iterator());
        Iterator<?> it2 = collection.iterator();
        Object next = it2.next();
        while (o0ooooo.hasNext()) {
            try {
                int unsafeCompare = unsafeCompare(o0ooooo.HISPj7KHQ7(), next);
                if (unsafeCompare < 0) {
                    o0ooooo.next();
                } else if (unsafeCompare == 0) {
                    if (!it2.hasNext()) {
                        return true;
                    }
                    next = it2.next();
                } else if (unsafeCompare > 0) {
                    break;
                }
            } catch (ClassCastException | NullPointerException unused) {
            }
        }
        return false;
    }

    public int copyIntoArray(Object[] objArr, int i) {
        return this.elements.copyIntoArray(objArr, i);
    }

    public ImmutableList<E> createAsList() {
        return new ImmutableSortedAsList(this, this.elements);
    }

    public ImmutableSortedSet<E> createDescendingSet() {
        return new RegularImmutableSortedSet(this.elements.reverse(), C7003OooooO0.from(this.comparator).reverse());
    }

    public C9852o000OooO descendingIterator() {
        return this.elements.reverse().iterator();
    }

    /* JADX WARNING: Removed duplicated region for block: B:16:0x002d A[Catch:{ ClassCastException | NoSuchElementException -> 0x003f }] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public boolean equals(java.lang.Object r6) {
        /*
            r5 = this;
            r0 = 1
            if (r6 != r5) goto L_0x0004
            return r0
        L_0x0004:
            boolean r1 = r6 instanceof java.util.Set
            r2 = 0
            if (r1 != 0) goto L_0x000a
            return r2
        L_0x000a:
            java.util.Set r6 = (java.util.Set) r6
            int r1 = r5.size()
            int r3 = r6.size()
            if (r1 == r3) goto L_0x0017
            return r2
        L_0x0017:
            java.util.Comparator<? super E> r1 = r5.comparator
            boolean r1 = oOOO0O0O.oOo00Oo0.C9850o000Ooo.OooO0oO(r6, r1)
            if (r1 == 0) goto L_0x0040
            java.util.Iterator r6 = r6.iterator()
            oOOO0O0O.oOo00Oo0.o000OooO r1 = r5.iterator()     // Catch:{ ClassCastException | NoSuchElementException -> 0x003f }
        L_0x0027:
            boolean r3 = r1.hasNext()     // Catch:{ ClassCastException | NoSuchElementException -> 0x003f }
            if (r3 == 0) goto L_0x003e
            java.lang.Object r3 = r1.next()     // Catch:{ ClassCastException | NoSuchElementException -> 0x003f }
            java.lang.Object r4 = r6.next()     // Catch:{ ClassCastException | NoSuchElementException -> 0x003f }
            if (r4 == 0) goto L_0x003d
            int r3 = r5.unsafeCompare(r3, r4)     // Catch:{ ClassCastException | NoSuchElementException -> 0x003f }
            if (r3 == 0) goto L_0x0027
        L_0x003d:
            return r2
        L_0x003e:
            return r0
        L_0x003f:
            return r2
        L_0x0040:
            boolean r6 = r5.containsAll(r6)
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ping.comed.collect.RegularImmutableSortedSet.equals(java.lang.Object):boolean");
    }

    public E first() {
        return this.elements.get(0);
    }

    public E floor(E e) {
        int headIndex = headIndex(e, true) - 1;
        if (headIndex == -1) {
            return null;
        }
        return this.elements.get(headIndex);
    }

    public ImmutableSortedSet<E> getSubSet(int i, int i2) {
        return (i == 0 && i2 == size()) ? this : i < i2 ? new RegularImmutableSortedSet(this.elements.subList(i, i2), this.comparator) : ImmutableSortedSet.emptySet(this.comparator);
    }

    public int headIndex(E e, boolean z) {
        ImmutableList<E> immutableList = this.elements;
        e.getClass();
        return C7009Ooooooo.HISPj7KHQ7(immutableList, e, comparator(), z ? SortedLists$KeyPresentBehavior.FIRST_AFTER : SortedLists$KeyPresentBehavior.FIRST_PRESENT, SortedLists$KeyAbsentBehavior.NEXT_HIGHER);
    }

    public ImmutableSortedSet<E> headSetImpl(E e, boolean z) {
        return getSubSet(0, headIndex(e, z));
    }

    public E higher(E e) {
        int tailIndex = tailIndex(e, false);
        if (tailIndex == size()) {
            return null;
        }
        return this.elements.get(tailIndex);
    }

    public int indexOf(Object obj) {
        if (obj == null) {
            return -1;
        }
        try {
            int HISPj7KHQ7 = C7009Ooooooo.HISPj7KHQ7(this.elements, obj, unsafeComparator(), SortedLists$KeyPresentBehavior.ANY_PRESENT, SortedLists$KeyAbsentBehavior.INVERTED_INSERTION_INDEX);
            if (HISPj7KHQ7 >= 0) {
                return HISPj7KHQ7;
            }
            return -1;
        } catch (ClassCastException unused) {
            return -1;
        }
    }

    public boolean isEmpty() {
        return false;
    }

    public boolean isPartialView() {
        return this.elements.isPartialView();
    }

    public E last() {
        return this.elements.get(size() - 1);
    }

    public E lower(E e) {
        int headIndex = headIndex(e, false) - 1;
        if (headIndex == -1) {
            return null;
        }
        return this.elements.get(headIndex);
    }

    public int size() {
        return this.elements.size();
    }

    public ImmutableSortedSet<E> subSetImpl(E e, boolean z, E e2, boolean z2) {
        return tailSetImpl(e, z).headSetImpl(e2, z2);
    }

    public int tailIndex(E e, boolean z) {
        ImmutableList<E> immutableList = this.elements;
        e.getClass();
        return C7009Ooooooo.HISPj7KHQ7(immutableList, e, comparator(), z ? SortedLists$KeyPresentBehavior.FIRST_PRESENT : SortedLists$KeyPresentBehavior.FIRST_AFTER, SortedLists$KeyAbsentBehavior.NEXT_HIGHER);
    }

    public ImmutableSortedSet<E> tailSetImpl(E e, boolean z) {
        return getSubSet(tailIndex(e, z), size());
    }

    public Comparator<Object> unsafeComparator() {
        return this.comparator;
    }

    public C9852o000OooO iterator() {
        return this.elements.iterator();
    }
}
