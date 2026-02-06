package com.ping.comed.collect;

import com.moloco.sdk.internal.publisher.C6887OooO0oo;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.Set;
import java.util.SortedSet;
import oOOO0O0O.oO00OOoO.C7318Wja3o2vx62;
import oOOO0O0O.oOo00Oo0.C9836o0000ooO;
import oOOO0O0O.oOo00Oo0.C9840o000O0oo;
import oOOO0O0O.oOo00Oo0.C9848o000OoOO;
import oOOO0O0O.oOo00Oo0.C9849o000OoOo;
import oOOO0O0O.oOo00Oo0.C9850o000Ooo;
import oOOO0O0O.oOo00Oo0.C9851o000Ooo0;

public final class TreeMultiset<E> extends OooOOO0 implements Serializable {
    private static final long serialVersionUID = 1;
    /* access modifiers changed from: private */
    public final transient o0Oo0oo header;
    /* access modifiers changed from: private */
    public final transient GeneralRange<E> range;
    private final transient C9851o000Ooo0 rootReference;

    public enum Aggregate {
        SIZE {
            public int nodeAggregate(o0Oo0oo o0oo0oo) {
                return o0oo0oo.elemCount;
            }

            public long treeAggregate(o0Oo0oo o0oo0oo) {
                if (o0oo0oo == null) {
                    return 0;
                }
                return o0oo0oo.totalCount;
            }
        },
        DISTINCT {
            public int nodeAggregate(o0Oo0oo o0oo0oo) {
                return 1;
            }

            public long treeAggregate(o0Oo0oo o0oo0oo) {
                if (o0oo0oo == null) {
                    return 0;
                }
                return (long) o0oo0oo.distinctElements;
            }
        };

        public abstract int nodeAggregate(o0Oo0oo o0oo0oo);

        public abstract long treeAggregate(o0Oo0oo o0oo0oo);
    }

    /* JADX WARNING: type inference failed for: r3v3, types: [oOOO0O0O.oOo00Oo0.o000Ooo0, java.lang.Object] */
    public TreeMultiset(Comparator<? super E> comparator) {
        super(comparator);
        this.range = GeneralRange.all(comparator);
        o0Oo0oo o0oo0oo = new o0Oo0oo((Object) null, 1);
        this.header = o0oo0oo;
        successor(o0oo0oo, o0oo0oo);
        this.rootReference = new Object();
    }

    private long aggregateAboveRange(Aggregate aggregate, o0Oo0oo o0oo0oo) {
        long j;
        long j2;
        if (o0oo0oo == null) {
            return 0;
        }
        int compare = comparator().compare(this.range.getUpperEndpoint(), o0oo0oo.elem);
        if (compare > 0) {
            return aggregateAboveRange(aggregate, o0oo0oo.right);
        }
        if (compare == 0) {
            int i = C9849o000OoOo.HISPj7KHQ7[this.range.getUpperBoundType().ordinal()];
            if (i == 1) {
                j2 = (long) aggregate.nodeAggregate(o0oo0oo);
                j = aggregate.treeAggregate(o0oo0oo.right);
            } else if (i == 2) {
                return aggregate.treeAggregate(o0oo0oo.right);
            } else {
                throw new AssertionError();
            }
        } else {
            j2 = aggregate.treeAggregate(o0oo0oo.right) + ((long) aggregate.nodeAggregate(o0oo0oo));
            j = aggregateAboveRange(aggregate, o0oo0oo.left);
        }
        return j2 + j;
    }

    private long aggregateBelowRange(Aggregate aggregate, o0Oo0oo o0oo0oo) {
        long j;
        long j2;
        if (o0oo0oo == null) {
            return 0;
        }
        int compare = comparator().compare(this.range.getLowerEndpoint(), o0oo0oo.elem);
        if (compare < 0) {
            return aggregateBelowRange(aggregate, o0oo0oo.left);
        }
        if (compare == 0) {
            int i = C9849o000OoOo.HISPj7KHQ7[this.range.getLowerBoundType().ordinal()];
            if (i == 1) {
                j2 = (long) aggregate.nodeAggregate(o0oo0oo);
                j = aggregate.treeAggregate(o0oo0oo.left);
            } else if (i == 2) {
                return aggregate.treeAggregate(o0oo0oo.left);
            } else {
                throw new AssertionError();
            }
        } else {
            j2 = aggregate.treeAggregate(o0oo0oo.left) + ((long) aggregate.nodeAggregate(o0oo0oo));
            j = aggregateBelowRange(aggregate, o0oo0oo.right);
        }
        return j2 + j;
    }

    private long aggregateForEntries(Aggregate aggregate) {
        o0Oo0oo o0oo0oo = (o0Oo0oo) this.rootReference.Wja3o2vx62();
        long treeAggregate = aggregate.treeAggregate(o0oo0oo);
        if (this.range.hasLowerBound()) {
            treeAggregate -= aggregateBelowRange(aggregate, o0oo0oo);
        }
        return this.range.hasUpperBound() ? treeAggregate - aggregateAboveRange(aggregate, o0oo0oo) : treeAggregate;
    }

    public static <E extends Comparable> TreeMultiset<E> create() {
        return new TreeMultiset<>(C7003OooooO0.natural());
    }

    /* access modifiers changed from: private */
    public o0Oo0oo firstNode() {
        o0Oo0oo o0oo0oo;
        if (((o0Oo0oo) this.rootReference.Wja3o2vx62()) == null) {
            return null;
        }
        if (this.range.hasLowerBound()) {
            E lowerEndpoint = this.range.getLowerEndpoint();
            o0oo0oo = ((o0Oo0oo) this.rootReference.Wja3o2vx62()).OooO0o0(comparator(), lowerEndpoint);
            if (o0oo0oo == null) {
                return null;
            }
            if (this.range.getLowerBoundType() == BoundType.OPEN && comparator().compare(lowerEndpoint, o0oo0oo.getElement()) == 0) {
                o0oo0oo = o0oo0oo.succ;
            }
        } else {
            o0oo0oo = this.header.succ;
        }
        if (o0oo0oo == this.header || !this.range.contains(o0oo0oo.getElement())) {
            return null;
        }
        return o0oo0oo;
    }

    /* access modifiers changed from: private */
    public o0Oo0oo lastNode() {
        o0Oo0oo o0oo0oo;
        if (((o0Oo0oo) this.rootReference.Wja3o2vx62()) == null) {
            return null;
        }
        if (this.range.hasUpperBound()) {
            E upperEndpoint = this.range.getUpperEndpoint();
            o0oo0oo = ((o0Oo0oo) this.rootReference.Wja3o2vx62()).OooO0oo(comparator(), upperEndpoint);
            if (o0oo0oo == null) {
                return null;
            }
            if (this.range.getUpperBoundType() == BoundType.OPEN && comparator().compare(upperEndpoint, o0oo0oo.getElement()) == 0) {
                o0oo0oo = o0oo0oo.pred;
            }
        } else {
            o0oo0oo = this.header.pred;
        }
        if (o0oo0oo == this.header || !this.range.contains(o0oo0oo.getElement())) {
            return null;
        }
        return o0oo0oo;
    }

    private void readObject(ObjectInputStream objectInputStream) throws IOException, ClassNotFoundException {
        objectInputStream.defaultReadObject();
        Comparator comparator = (Comparator) objectInputStream.readObject();
        C9850o000Ooo.OooO0o0(OooOOO0.class, "comparator").Wja3o2vx62(this, comparator);
        Class<TreeMultiset> cls = TreeMultiset.class;
        C9850o000Ooo.OooO0o0(cls, "range").Wja3o2vx62(this, GeneralRange.all(comparator));
        C9850o000Ooo.OooO0o0(cls, "rootReference").Wja3o2vx62(this, new Object());
        o0Oo0oo o0oo0oo = new o0Oo0oo((Object) null, 1);
        C9850o000Ooo.OooO0o0(cls, "header").Wja3o2vx62(this, o0oo0oo);
        successor(o0oo0oo, o0oo0oo);
        C9850o000Ooo.OooOOO0(this, objectInputStream, objectInputStream.readInt());
    }

    /* access modifiers changed from: private */
    public static <T> void successor(o0Oo0oo o0oo0oo, o0Oo0oo o0oo0oo2) {
        o0oo0oo.succ = o0oo0oo2;
        o0oo0oo2.pred = o0oo0oo;
    }

    /* access modifiers changed from: private */
    public C9836o0000ooO wrapEntry(o0Oo0oo o0oo0oo) {
        return new C9848o000OoOO(this, o0oo0oo);
    }

    private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        objectOutputStream.defaultWriteObject();
        objectOutputStream.writeObject(elementSet().comparator());
        C9850o000Ooo.OooOOoo(this, objectOutputStream);
    }

    public int add(E e, int i) {
        C9850o000Ooo.OyIbF7L6XB(i, "occurrences");
        if (i == 0) {
            return count(e);
        }
        C6887OooO0oo.OooO(this.range.contains(e));
        o0Oo0oo o0oo0oo = (o0Oo0oo) this.rootReference.Wja3o2vx62();
        if (o0oo0oo == null) {
            comparator().compare(e, e);
            o0Oo0oo o0oo0oo2 = new o0Oo0oo(e, i);
            o0Oo0oo o0oo0oo3 = this.header;
            successor(o0oo0oo3, o0oo0oo2, o0oo0oo3);
            this.rootReference.HISPj7KHQ7(o0oo0oo, o0oo0oo2);
            return 0;
        }
        int[] iArr = new int[1];
        this.rootReference.HISPj7KHQ7(o0oo0oo, o0oo0oo.OooO0O0(comparator(), e, i, iArr));
        return iArr[0];
    }

    public /* bridge */ /* synthetic */ boolean addAll(Collection collection) {
        return super.addAll(collection);
    }

    public /* bridge */ /* synthetic */ void clear() {
        super.clear();
    }

    public Comparator comparator() {
        return this.comparator;
    }

    public /* bridge */ /* synthetic */ boolean contains(Object obj) {
        return super.contains(obj);
    }

    public int count(Object obj) {
        try {
            o0Oo0oo o0oo0oo = (o0Oo0oo) this.rootReference.Wja3o2vx62();
            if (this.range.contains(obj)) {
                if (o0oo0oo != null) {
                    return o0oo0oo.OooO0o(comparator(), obj);
                }
            }
        } catch (ClassCastException | NullPointerException unused) {
        }
        return 0;
    }

    public Iterator<C9836o0000ooO> descendingEntryIterator() {
        return new o0OOO0o(this, 1);
    }

    public /* bridge */ /* synthetic */ C9840o000O0oo descendingMultiset() {
        return super.descendingMultiset();
    }

    public int distinctElements() {
        return C7318Wja3o2vx62.HISPj7KHQ7(aggregateForEntries(Aggregate.DISTINCT));
    }

    public /* bridge */ /* synthetic */ SortedSet elementSet() {
        return super.elementSet();
    }

    public Iterator<C9836o0000ooO> entryIterator() {
        return new o0OOO0o(this, 0);
    }

    public /* bridge */ /* synthetic */ Set entrySet() {
        return super.entrySet();
    }

    public /* bridge */ /* synthetic */ boolean equals(Object obj) {
        return super.equals(obj);
    }

    public C9836o0000ooO firstEntry() {
        Iterator<C9836o0000ooO> entryIterator = entryIterator();
        if (entryIterator.hasNext()) {
            return entryIterator.next();
        }
        return null;
    }

    public /* bridge */ /* synthetic */ int hashCode() {
        return super.hashCode();
    }

    public C9840o000O0oo headMultiset(E e, BoundType boundType) {
        return new TreeMultiset(this.rootReference, this.range.intersect(GeneralRange.upTo(comparator(), e, boundType)), this.header);
    }

    public /* bridge */ /* synthetic */ boolean isEmpty() {
        return super.isEmpty();
    }

    public Iterator iterator() {
        return C7001Ooooo00.DxDJysLV5r(this);
    }

    public C9836o0000ooO lastEntry() {
        Iterator<C9836o0000ooO> descendingEntryIterator = descendingEntryIterator();
        if (descendingEntryIterator.hasNext()) {
            return descendingEntryIterator.next();
        }
        return null;
    }

    public C9836o0000ooO pollFirstEntry() {
        Iterator<C9836o0000ooO> entryIterator = entryIterator();
        if (!entryIterator.hasNext()) {
            return null;
        }
        C9836o0000ooO next = entryIterator.next();
        Object element = next.getElement();
        int count = next.getCount();
        int i = C7001Ooooo00.HISPj7KHQ7;
        Multisets$ImmutableEntry multisets$ImmutableEntry = new Multisets$ImmutableEntry(element, count);
        entryIterator.remove();
        return multisets$ImmutableEntry;
    }

    public C9836o0000ooO pollLastEntry() {
        Iterator<C9836o0000ooO> descendingEntryIterator = descendingEntryIterator();
        if (!descendingEntryIterator.hasNext()) {
            return null;
        }
        C9836o0000ooO next = descendingEntryIterator.next();
        Object element = next.getElement();
        int count = next.getCount();
        int i = C7001Ooooo00.HISPj7KHQ7;
        Multisets$ImmutableEntry multisets$ImmutableEntry = new Multisets$ImmutableEntry(element, count);
        descendingEntryIterator.remove();
        return multisets$ImmutableEntry;
    }

    public int remove(Object obj, int i) {
        C9850o000Ooo.OyIbF7L6XB(i, "occurrences");
        if (i == 0) {
            return count(obj);
        }
        o0Oo0oo o0oo0oo = (o0Oo0oo) this.rootReference.Wja3o2vx62();
        int[] iArr = new int[1];
        try {
            if (this.range.contains(obj)) {
                if (o0oo0oo != null) {
                    this.rootReference.HISPj7KHQ7(o0oo0oo, o0oo0oo.OooOO0o(comparator(), obj, i, iArr));
                    return iArr[0];
                }
            }
        } catch (ClassCastException | NullPointerException unused) {
        }
        return 0;
    }

    public /* bridge */ /* synthetic */ boolean removeAll(Collection collection) {
        return super.removeAll(collection);
    }

    public /* bridge */ /* synthetic */ boolean retainAll(Collection collection) {
        return super.retainAll(collection);
    }

    public int setCount(E e, int i) {
        C9850o000Ooo.OyIbF7L6XB(i, "count");
        boolean z = true;
        if (!this.range.contains(e)) {
            if (i != 0) {
                z = false;
            }
            C6887OooO0oo.OooO(z);
            return 0;
        }
        o0Oo0oo o0oo0oo = (o0Oo0oo) this.rootReference.Wja3o2vx62();
        if (o0oo0oo == null) {
            if (i > 0) {
                add(e, i);
            }
            return 0;
        }
        int[] iArr = new int[1];
        this.rootReference.HISPj7KHQ7(o0oo0oo, o0oo0oo.OooOOo(comparator(), e, i, iArr));
        return iArr[0];
    }

    public int size() {
        return C7318Wja3o2vx62.HISPj7KHQ7(aggregateForEntries(Aggregate.SIZE));
    }

    public C9840o000O0oo subMultiset(Object obj, BoundType boundType, Object obj2, BoundType boundType2) {
        boundType.getClass();
        boundType2.getClass();
        return tailMultiset(obj, boundType).headMultiset(obj2, boundType2);
    }

    public C9840o000O0oo tailMultiset(E e, BoundType boundType) {
        return new TreeMultiset(this.rootReference, this.range.intersect(GeneralRange.downTo(comparator(), e, boundType)), this.header);
    }

    public /* bridge */ /* synthetic */ String toString() {
        return super.toString();
    }

    public static <E extends Comparable> TreeMultiset<E> create(Iterable<? extends E> iterable) {
        TreeMultiset<E> create = create();
        C9850o000Ooo.BsUTWEAMAI(create, iterable);
        return create;
    }

    public static int distinctElements(o0Oo0oo o0oo0oo) {
        if (o0oo0oo == null) {
            return 0;
        }
        return o0oo0oo.distinctElements;
    }

    /* access modifiers changed from: private */
    public static <T> void successor(o0Oo0oo o0oo0oo, o0Oo0oo o0oo0oo2, o0Oo0oo o0oo0oo3) {
        successor(o0oo0oo, o0oo0oo2);
        successor(o0oo0oo2, o0oo0oo3);
    }

    public /* bridge */ /* synthetic */ boolean add(Object obj) {
        return super.add(obj);
    }

    public /* bridge */ /* synthetic */ boolean remove(Object obj) {
        return super.remove(obj);
    }

    public boolean setCount(E e, int i, int i2) {
        C9850o000Ooo.OyIbF7L6XB(i2, "newCount");
        C9850o000Ooo.OyIbF7L6XB(i, "oldCount");
        C6887OooO0oo.OooO(this.range.contains(e));
        o0Oo0oo o0oo0oo = (o0Oo0oo) this.rootReference.Wja3o2vx62();
        if (o0oo0oo != null) {
            int[] iArr = new int[1];
            this.rootReference.HISPj7KHQ7(o0oo0oo, o0oo0oo.OooOOo0(comparator(), e, i, i2, iArr));
            return iArr[0] == i;
        } else if (i != 0) {
            return false;
        } else {
            if (i2 > 0) {
                add(e, i2);
            }
            return true;
        }
    }

    public TreeMultiset(C9851o000Ooo0 o000ooo0, GeneralRange<E> generalRange, o0Oo0oo o0oo0oo) {
        super(generalRange.comparator());
        this.rootReference = o000ooo0;
        this.range = generalRange;
        this.header = o0oo0oo;
    }

    public static <E> TreeMultiset<E> create(Comparator<? super E> comparator) {
        return comparator == null ? new TreeMultiset<>(C7003OooooO0.natural()) : new TreeMultiset<>(comparator);
    }
}
