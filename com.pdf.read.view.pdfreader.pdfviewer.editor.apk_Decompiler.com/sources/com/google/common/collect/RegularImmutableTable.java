package com.google.common.collect;

import java.util.Collections;
import java.util.Comparator;
import java.util.LinkedHashSet;
import java.util.List;
import oOOO0O0O.o0Ooo.C5280o000oo0O;
import oOOO0O0O.o0ooO00o.C6676OooO0o;

abstract class RegularImmutableTable<R, C, V> extends ImmutableTable<R, C, V> {

    public final class CellSet extends IndexedImmutableSet<C5280o000oo0O> {
        private CellSet() {
        }

        public boolean contains(Object obj) {
            if (!(obj instanceof C5280o000oo0O)) {
                return false;
            }
            C5280o000oo0O o000oo0o = (C5280o000oo0O) obj;
            Object obj2 = RegularImmutableTable.this.get(o000oo0o.getRowKey(), o000oo0o.getColumnKey());
            return obj2 != null && obj2.equals(o000oo0o.getValue());
        }

        public boolean isPartialView() {
            return false;
        }

        public int size() {
            return RegularImmutableTable.this.size();
        }

        public Object writeReplace() {
            return super.writeReplace();
        }

        public C5280o000oo0O get(int i) {
            return RegularImmutableTable.this.getCell(i);
        }
    }

    public final class Values extends ImmutableList<V> {
        private Values() {
        }

        public V get(int i) {
            return RegularImmutableTable.this.getValue(i);
        }

        public boolean isPartialView() {
            return true;
        }

        public int size() {
            return RegularImmutableTable.this.size();
        }

        public Object writeReplace() {
            return super.writeReplace();
        }
    }

    public static <R, C, V> RegularImmutableTable<R, C, V> forCells(Iterable<C5280o000oo0O> iterable) {
        return forCellsInternal(iterable, (Comparator) null, (Comparator) null);
    }

    private static <R, C, V> RegularImmutableTable<R, C, V> forCellsInternal(Iterable<C5280o000oo0O> iterable, Comparator<? super R> comparator, Comparator<? super C> comparator2) {
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        LinkedHashSet linkedHashSet2 = new LinkedHashSet();
        ImmutableList<E> copyOf = ImmutableList.copyOf(iterable);
        for (C5280o000oo0O next : iterable) {
            linkedHashSet.add(next.getRowKey());
            linkedHashSet2.add(next.getColumnKey());
        }
        return forOrderedComponents(copyOf, comparator == null ? ImmutableSet.copyOf(linkedHashSet) : ImmutableSet.copyOf(ImmutableList.sortedCopyOf(comparator, linkedHashSet)), comparator2 == null ? ImmutableSet.copyOf(linkedHashSet2) : ImmutableSet.copyOf(ImmutableList.sortedCopyOf(comparator2, linkedHashSet2)));
    }

    public static <R, C, V> RegularImmutableTable<R, C, V> forOrderedComponents(ImmutableList<C5280o000oo0O> immutableList, ImmutableSet<R> immutableSet, ImmutableSet<C> immutableSet2) {
        return ((long) immutableList.size()) > (((long) immutableSet.size()) * ((long) immutableSet2.size())) / 2 ? new DenseImmutableTable(immutableList, immutableSet, immutableSet2) : new SparseImmutableTable(immutableList, immutableSet, immutableSet2);
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ int lambda$forCells$0(Comparator comparator, Comparator comparator2, C5280o000oo0O o000oo0o, C5280o000oo0O o000oo0o2) {
        int compare = comparator == null ? 0 : comparator.compare(o000oo0o.getRowKey(), o000oo0o2.getRowKey());
        if (compare != 0) {
            return compare;
        }
        if (comparator2 == null) {
            return 0;
        }
        return comparator2.compare(o000oo0o.getColumnKey(), o000oo0o2.getColumnKey());
    }

    public final void checkNoDuplicate(R r, C c, V v, V v2) {
        if (!(v == null)) {
            throw new IllegalArgumentException(C6676OooO0o.o0Oo0oo("Duplicate key: (row=%s, column=%s), values: [%s, %s].", r, c, v2, v));
        }
    }

    public abstract C5280o000oo0O getCell(int i);

    public abstract V getValue(int i);

    public abstract /* synthetic */ int size();

    public abstract Object writeReplace();

    public static <R, C, V> RegularImmutableTable<R, C, V> forCells(List<C5280o000oo0O> list, Comparator<? super R> comparator, Comparator<? super C> comparator2) {
        list.getClass();
        if (!(comparator == null && comparator2 == null)) {
            Collections.sort(list, new o000OOo(comparator, comparator2));
        }
        return forCellsInternal(list, comparator, comparator2);
    }

    public final ImmutableSet<C5280o000oo0O> createCellSet() {
        return isEmpty() ? ImmutableSet.of() : new CellSet();
    }

    public final ImmutableCollection<V> createValues() {
        return isEmpty() ? ImmutableList.of() : new Values();
    }
}
