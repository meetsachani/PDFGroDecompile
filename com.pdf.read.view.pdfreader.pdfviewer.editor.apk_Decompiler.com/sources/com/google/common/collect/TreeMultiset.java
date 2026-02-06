package com.google.common.collect;

import com.google.common.primitives.HISPj7KHQ7;
import com.moloco.sdk.internal.publisher.C6887OooO0oo;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.util.Comparator;
import java.util.Iterator;
import java.util.NavigableSet;
import java.util.Objects;
import java.util.Set;
import oOOO0O0O.o0000O0.DxDJysLV5r;
import oOOO0O0O.o0Ooo.C5174OooO0oO;
import oOOO0O0O.o0Ooo.C5250o000OO0o;
import oOOO0O0O.o0Ooo.C5273o000o0oO;
import oOOO0O0O.o0Ooo.o00O000;
import oOOO0O0O.o0Ooo.o00O000o;
import oOOO0O0O.o0Ooo.o00oOoo;
import oOOO0O0O.o0OoooOo.C5505OooOOO0;
import oOOO0O0O.oO0oOOO.C8275HISPj7KHQ7;
import oOOO0O0O.oOOoOoOO.C9591OooOO0o;

public final class TreeMultiset<E> extends C4893OooOOOo implements Serializable {
    private static final long serialVersionUID = 1;
    /* access modifiers changed from: private */
    public final transient o0000oO header;
    /* access modifiers changed from: private */
    public final transient GeneralRange<E> range;
    private final transient o00O000o rootReference;

    public enum Aggregate {
        SIZE {
            public int nodeAggregate(o0000oO o0000oo) {
                return o0000oo.elemCount;
            }

            public long treeAggregate(o0000oO o0000oo) {
                if (o0000oo == null) {
                    return 0;
                }
                return o0000oo.totalCount;
            }
        },
        DISTINCT {
            public int nodeAggregate(o0000oO o0000oo) {
                return 1;
            }

            public long treeAggregate(o0000oO o0000oo) {
                if (o0000oo == null) {
                    return 0;
                }
                return (long) o0000oo.distinctElements;
            }
        };

        public abstract int nodeAggregate(o0000oO o0000oo);

        public abstract long treeAggregate(o0000oO o0000oo);
    }

    public TreeMultiset(o00O000o o00o000o, GeneralRange<E> generalRange, o0000oO o0000oo) {
        super(generalRange.comparator());
        this.rootReference = o00o000o;
        this.range = generalRange;
        this.header = o0000oo;
    }

    private long aggregateAboveRange(Aggregate aggregate, o0000oO o0000oo) {
        long treeAggregate;
        long aggregateAboveRange;
        if (o0000oo == null) {
            return 0;
        }
        int compare = comparator().compare(this.range.getUpperEndpoint(), o0000oo.OooOO0o());
        if (compare > 0) {
            return aggregateAboveRange(aggregate, o0000oo.right);
        }
        if (compare == 0) {
            int i = o00O000.HISPj7KHQ7[this.range.getUpperBoundType().ordinal()];
            if (i == 1) {
                treeAggregate = (long) aggregate.nodeAggregate(o0000oo);
                aggregateAboveRange = aggregate.treeAggregate(o0000oo.right);
            } else if (i == 2) {
                return aggregate.treeAggregate(o0000oo.right);
            } else {
                throw new AssertionError();
            }
        } else {
            treeAggregate = aggregate.treeAggregate(o0000oo.right) + ((long) aggregate.nodeAggregate(o0000oo));
            aggregateAboveRange = aggregateAboveRange(aggregate, o0000oo.left);
        }
        return treeAggregate + aggregateAboveRange;
    }

    private long aggregateBelowRange(Aggregate aggregate, o0000oO o0000oo) {
        long treeAggregate;
        long aggregateBelowRange;
        if (o0000oo == null) {
            return 0;
        }
        int compare = comparator().compare(this.range.getLowerEndpoint(), o0000oo.OooOO0o());
        if (compare < 0) {
            return aggregateBelowRange(aggregate, o0000oo.left);
        }
        if (compare == 0) {
            int i = o00O000.HISPj7KHQ7[this.range.getLowerBoundType().ordinal()];
            if (i == 1) {
                treeAggregate = (long) aggregate.nodeAggregate(o0000oo);
                aggregateBelowRange = aggregate.treeAggregate(o0000oo.left);
            } else if (i == 2) {
                return aggregate.treeAggregate(o0000oo.left);
            } else {
                throw new AssertionError();
            }
        } else {
            treeAggregate = aggregate.treeAggregate(o0000oo.left) + ((long) aggregate.nodeAggregate(o0000oo));
            aggregateBelowRange = aggregateBelowRange(aggregate, o0000oo.right);
        }
        return treeAggregate + aggregateBelowRange;
    }

    private long aggregateForEntries(Aggregate aggregate) {
        o0000oO o0000oo = (o0000oO) this.rootReference.eyd3OXAZgV();
        long treeAggregate = aggregate.treeAggregate(o0000oo);
        if (this.range.hasLowerBound()) {
            treeAggregate -= aggregateBelowRange(aggregate, o0000oo);
        }
        return this.range.hasUpperBound() ? treeAggregate - aggregateAboveRange(aggregate, o0000oo) : treeAggregate;
    }

    public static <E extends Comparable> TreeMultiset<E> create() {
        return new TreeMultiset<>(o0Oo0oo.natural());
    }

    /* access modifiers changed from: private */
    public o0000oO firstNode() {
        o0000oO o0000oo;
        o0000oO o0000oo2 = (o0000oO) this.rootReference.eyd3OXAZgV();
        if (o0000oo2 == null) {
            return null;
        }
        if (this.range.hasLowerBound()) {
            E lowerEndpoint = this.range.getLowerEndpoint();
            o0000oo = o0000oo2.OooO0oO(comparator(), lowerEndpoint);
            if (o0000oo == null) {
                return null;
            }
            if (this.range.getLowerBoundType() == BoundType.OPEN && comparator().compare(lowerEndpoint, o0000oo.OooOO0o()) == 0) {
                o0000oo = o0000oO.OooO00o(o0000oo);
            }
        } else {
            o0000oo = o0000oO.OooO00o(this.header);
        }
        if (o0000oo == this.header || !this.range.contains(o0000oo.OooOO0o())) {
            return null;
        }
        return o0000oo;
    }

    /* access modifiers changed from: private */
    public o0000oO lastNode() {
        o0000oO o0000oo;
        o0000oO o0000oo2 = (o0000oO) this.rootReference.eyd3OXAZgV();
        if (o0000oo2 == null) {
            return null;
        }
        if (this.range.hasUpperBound()) {
            E upperEndpoint = this.range.getUpperEndpoint();
            o0000oo = o0000oo2.OooOO0(comparator(), upperEndpoint);
            if (o0000oo == null) {
                return null;
            }
            if (this.range.getUpperBoundType() == BoundType.OPEN && comparator().compare(upperEndpoint, o0000oo.OooOO0o()) == 0) {
                o0000oo = o0000oO.HISPj7KHQ7(o0000oo);
            }
        } else {
            o0000oo = o0000oO.HISPj7KHQ7(this.header);
        }
        if (o0000oo == this.header || !this.range.contains(o0000oo.OooOO0o())) {
            return null;
        }
        return o0000oo;
    }

    private void readObject(ObjectInputStream objectInputStream) throws IOException, ClassNotFoundException {
        objectInputStream.defaultReadObject();
        Object readObject = objectInputStream.readObject();
        Objects.requireNonNull(readObject);
        Comparator comparator = (Comparator) readObject;
        DxDJysLV5r.OooO0oo(C4893OooOOOo.class, "comparator").Wja3o2vx62(this, comparator);
        Class<TreeMultiset> cls = TreeMultiset.class;
        DxDJysLV5r.OooO0oo(cls, "range").Wja3o2vx62(this, GeneralRange.all(comparator));
        DxDJysLV5r.OooO0oo(cls, "rootReference").Wja3o2vx62(this, new Object());
        o0000oO o0000oo = new o0000oO();
        DxDJysLV5r.OooO0oo(cls, "header").Wja3o2vx62(this, o0000oo);
        successor(o0000oo, o0000oo);
        DxDJysLV5r.OooOo0o(this, objectInputStream, objectInputStream.readInt());
    }

    /* access modifiers changed from: private */
    public static <T> void successor(o0000oO o0000oo, o0000oO o0000oo2) {
        o0000oo.succ = o0000oo2;
        o0000oo2.pred = o0000oo;
    }

    /* access modifiers changed from: private */
    public C5250o000OO0o wrapEntry(o0000oO o0000oo) {
        return new o00oOoo(this, o0000oo);
    }

    private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        objectOutputStream.defaultWriteObject();
        objectOutputStream.writeObject(elementSet().comparator());
        DxDJysLV5r.Oooo00O(this, objectOutputStream);
    }

    public int add(E e, int i) {
        C8275HISPj7KHQ7.OooO(i, "occurrences");
        if (i == 0) {
            return count(e);
        }
        C5505OooOOO0.Oooo0o(this.range.contains(e));
        o0000oO o0000oo = (o0000oO) this.rootReference.eyd3OXAZgV();
        if (o0000oo == null) {
            comparator().compare(e, e);
            o0000oO o0000oo2 = new o0000oO(e, i);
            o0000oO o0000oo3 = this.header;
            successor(o0000oo3, o0000oo2, o0000oo3);
            this.rootReference.HISPj7KHQ7(o0000oo, o0000oo2);
            return 0;
        }
        int[] iArr = new int[1];
        this.rootReference.HISPj7KHQ7(o0000oo, o0000oo.OooO0Oo(comparator(), e, i, iArr));
        return iArr[0];
    }

    public void clear() {
        if (this.range.hasLowerBound() || this.range.hasUpperBound()) {
            C6887OooO0oo.OooOo00(entryIterator());
            return;
        }
        o0000oO OooO00o = o0000oO.OooO00o(this.header);
        while (true) {
            o0000oO o0000oo = this.header;
            if (OooO00o != o0000oo) {
                o0000oO OooO00o2 = o0000oO.OooO00o(OooO00o);
                OooO00o.elemCount = 0;
                OooO00o.left = null;
                OooO00o.right = null;
                OooO00o.pred = null;
                OooO00o.succ = null;
                OooO00o = OooO00o2;
            } else {
                successor(o0000oo, o0000oo);
                this.rootReference.Wja3o2vx62();
                return;
            }
        }
    }

    public Comparator comparator() {
        return this.comparator;
    }

    public /* bridge */ /* synthetic */ boolean contains(Object obj) {
        return super.contains(obj);
    }

    public int count(Object obj) {
        try {
            o0000oO o0000oo = (o0000oO) this.rootReference.eyd3OXAZgV();
            if (this.range.contains(obj)) {
                if (o0000oo != null) {
                    return o0000oo.OooO0oo(comparator(), obj);
                }
            }
        } catch (ClassCastException | NullPointerException unused) {
        }
        return 0;
    }

    public Iterator<C5250o000OO0o> descendingEntryIterator() {
        return new C4940o0000oo(this, 1);
    }

    public /* bridge */ /* synthetic */ C5273o000o0oO descendingMultiset() {
        return super.descendingMultiset();
    }

    public int distinctElements() {
        return HISPj7KHQ7.DxDJysLV5r(aggregateForEntries(Aggregate.DISTINCT));
    }

    public Iterator<E> elementIterator() {
        return new C5174OooO0oO(entryIterator(), 3);
    }

    public /* bridge */ /* synthetic */ NavigableSet elementSet() {
        return super.elementSet();
    }

    public Iterator<C5250o000OO0o> entryIterator() {
        return new C4940o0000oo(this, 0);
    }

    public /* bridge */ /* synthetic */ Set entrySet() {
        return super.entrySet();
    }

    public C5250o000OO0o firstEntry() {
        Iterator<C5250o000OO0o> entryIterator = entryIterator();
        if (entryIterator.hasNext()) {
            return entryIterator.next();
        }
        return null;
    }

    public C5273o000o0oO headMultiset(E e, BoundType boundType) {
        return new TreeMultiset(this.rootReference, this.range.intersect(GeneralRange.upTo(comparator(), e, boundType)), this.header);
    }

    public /* bridge */ /* synthetic */ boolean isEmpty() {
        return super.isEmpty();
    }

    public Iterator<E> iterator() {
        return C4924OoooOoO.OooO0oo(this);
    }

    public C5250o000OO0o lastEntry() {
        Iterator<C5250o000OO0o> descendingEntryIterator = descendingEntryIterator();
        if (descendingEntryIterator.hasNext()) {
            return descendingEntryIterator.next();
        }
        return null;
    }

    public C5250o000OO0o pollFirstEntry() {
        Iterator<C5250o000OO0o> entryIterator = entryIterator();
        if (!entryIterator.hasNext()) {
            return null;
        }
        C5250o000OO0o next = entryIterator.next();
        Multisets$ImmutableEntry multisets$ImmutableEntry = new Multisets$ImmutableEntry(next.getElement(), next.getCount());
        entryIterator.remove();
        return multisets$ImmutableEntry;
    }

    public C5250o000OO0o pollLastEntry() {
        Iterator<C5250o000OO0o> descendingEntryIterator = descendingEntryIterator();
        if (!descendingEntryIterator.hasNext()) {
            return null;
        }
        C5250o000OO0o next = descendingEntryIterator.next();
        Multisets$ImmutableEntry multisets$ImmutableEntry = new Multisets$ImmutableEntry(next.getElement(), next.getCount());
        descendingEntryIterator.remove();
        return multisets$ImmutableEntry;
    }

    public int remove(Object obj, int i) {
        C8275HISPj7KHQ7.OooO(i, "occurrences");
        if (i == 0) {
            return count(obj);
        }
        o0000oO o0000oo = (o0000oO) this.rootReference.eyd3OXAZgV();
        int[] iArr = new int[1];
        try {
            if (this.range.contains(obj)) {
                if (o0000oo != null) {
                    this.rootReference.HISPj7KHQ7(o0000oo, o0000oo.OooOOOo(comparator(), obj, i, iArr));
                    return iArr[0];
                }
            }
        } catch (ClassCastException | NullPointerException unused) {
        }
        return 0;
    }

    public int setCount(E e, int i) {
        C8275HISPj7KHQ7.OooO(i, "count");
        boolean z = true;
        if (!this.range.contains(e)) {
            if (i != 0) {
                z = false;
            }
            C5505OooOOO0.Oooo0o(z);
            return 0;
        }
        o0000oO o0000oo = (o0000oO) this.rootReference.eyd3OXAZgV();
        if (o0000oo == null) {
            if (i > 0) {
                add(e, i);
            }
            return 0;
        }
        int[] iArr = new int[1];
        this.rootReference.HISPj7KHQ7(o0000oo, o0000oo.OooOo0O(comparator(), e, i, iArr));
        return iArr[0];
    }

    public int size() {
        return HISPj7KHQ7.DxDJysLV5r(aggregateForEntries(Aggregate.SIZE));
    }

    public C5273o000o0oO subMultiset(Object obj, BoundType boundType, Object obj2, BoundType boundType2) {
        boundType.getClass();
        boundType2.getClass();
        return tailMultiset(obj, boundType).headMultiset(obj2, boundType2);
    }

    public C5273o000o0oO tailMultiset(E e, BoundType boundType) {
        return new TreeMultiset(this.rootReference, this.range.intersect(GeneralRange.downTo(comparator(), e, boundType)), this.header);
    }

    public static <E> TreeMultiset<E> create(Comparator<? super E> comparator) {
        if (comparator == null) {
            return new TreeMultiset<>(o0Oo0oo.natural());
        }
        return new TreeMultiset<>(comparator);
    }

    public static int distinctElements(o0000oO o0000oo) {
        if (o0000oo == null) {
            return 0;
        }
        return o0000oo.distinctElements;
    }

    /* access modifiers changed from: private */
    public static <T> void successor(o0000oO o0000oo, o0000oO o0000oo2, o0000oO o0000oo3) {
        successor(o0000oo, o0000oo2);
        successor(o0000oo2, o0000oo3);
    }

    public static <E extends Comparable> TreeMultiset<E> create(Iterable<? extends E> iterable) {
        TreeMultiset<E> create = create();
        C9591OooOO0o.cWbN6pumKk(iterable, create);
        return create;
    }

    /* JADX WARNING: type inference failed for: r1v3, types: [oOOO0O0O.o0Ooo.o00O000o, java.lang.Object] */
    public TreeMultiset(Comparator<? super E> comparator) {
        super(comparator);
        this.range = GeneralRange.all(comparator);
        o0000oO o0000oo = new o0000oO();
        this.header = o0000oo;
        successor(o0000oo, o0000oo);
        this.rootReference = new Object();
    }

    public boolean setCount(E e, int i, int i2) {
        C8275HISPj7KHQ7.OooO(i2, "newCount");
        C8275HISPj7KHQ7.OooO(i, "oldCount");
        C5505OooOOO0.Oooo0o(this.range.contains(e));
        o0000oO o0000oo = (o0000oO) this.rootReference.eyd3OXAZgV();
        if (o0000oo != null) {
            int[] iArr = new int[1];
            this.rootReference.HISPj7KHQ7(o0000oo, o0000oo.OooOo0(comparator(), e, i, i2, iArr));
            if (iArr[0] == i) {
                return true;
            }
            return false;
        } else if (i != 0) {
            return false;
        } else {
            if (i2 > 0) {
                add(e, i2);
            }
            return true;
        }
    }
}
