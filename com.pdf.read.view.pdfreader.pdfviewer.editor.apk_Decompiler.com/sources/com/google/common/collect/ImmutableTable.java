package com.google.common.collect;

import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Map;
import java.util.function.BinaryOperator;
import java.util.function.Function;
import java.util.stream.Collector;
import oOOO0O0O.o0O000oo.C3595DxDJysLV5r;
import oOOO0O0O.o0Ooo.C5175OooO0oo;
import oOOO0O0O.o0Ooo.C5181OooOo0;
import oOOO0O0O.o0Ooo.C5182OooOo0O;
import oOOO0O0O.o0Ooo.C5277o000oo;
import oOOO0O0O.o0Ooo.C5280o000oo0O;
import oOOO0O0O.o0Ooo.C5281o000oo0o;
import oOOO0O0O.o0Ooo.C5282o000ooO;
import oOOO0O0O.o0Ooo.C5283o000ooO0;
import oOOO0O0O.o0Ooo.OooOo00;
import oOOO0O0O.o0Ooo.oOO00O;
import oOOO0O0O.o0OoooOo.C5505OooOOO0;
import oOOO0O0O.oO0oOOO.C8275HISPj7KHQ7;
import oOOO0O0O.oOOO0OO0.Wja3o2vx62;

public abstract class ImmutableTable<R, C, V> extends C5175OooO0oo implements Serializable {
    private static final long serialVersionUID = 912559;

    public static final class SerializedForm implements Serializable {
        private static final long serialVersionUID = 0;
        private final int[] cellColumnIndices;
        private final int[] cellRowIndices;
        private final Object[] cellValues;
        private final Object[] columnKeys;
        private final Object[] rowKeys;

        private SerializedForm(Object[] objArr, Object[] objArr2, Object[] objArr3, int[] iArr, int[] iArr2) {
            this.rowKeys = objArr;
            this.columnKeys = objArr2;
            this.cellValues = objArr3;
            this.cellRowIndices = iArr;
            this.cellColumnIndices = iArr2;
        }

        public static SerializedForm create(ImmutableTable<?, ?, ?> immutableTable, int[] iArr, int[] iArr2) {
            return new SerializedForm(immutableTable.rowKeySet().toArray(), immutableTable.columnKeySet().toArray(), immutableTable.values().toArray(), iArr, iArr2);
        }

        public Object readResolve() {
            Object[] objArr = this.cellValues;
            if (objArr.length == 0) {
                return ImmutableTable.of();
            }
            int i = 0;
            if (objArr.length == 1) {
                return ImmutableTable.of(this.rowKeys[0], this.columnKeys[0], objArr[0]);
            }
            int length = objArr.length;
            C8275HISPj7KHQ7.OooO(length, "initialCapacity");
            Object[] objArr2 = new Object[length];
            int i2 = 0;
            while (true) {
                Object[] objArr3 = this.cellValues;
                if (i >= objArr3.length) {
                    return RegularImmutableTable.forOrderedComponents(ImmutableList.asImmutableList(objArr2, i2), ImmutableSet.copyOf((E[]) this.rowKeys), ImmutableSet.copyOf((E[]) this.columnKeys));
                }
                C5280o000oo0O cellOf = ImmutableTable.cellOf(this.rowKeys[this.cellRowIndices[i]], this.columnKeys[this.cellColumnIndices[i]], objArr3[i]);
                cellOf.getClass();
                int i3 = i2 + 1;
                if (objArr2.length < i3) {
                    objArr2 = Arrays.copyOf(objArr2, Wja3o2vx62.OooOOo(objArr2.length, i3));
                }
                objArr2[i2] = cellOf;
                i++;
                i2 = i3;
            }
        }
    }

    public static <R, C, V> C4920OoooOO0 builder() {
        return new C4920OoooOO0();
    }

    public static <R, C, V> C5280o000oo0O cellOf(R r, C c, V v) {
        C5505OooOOO0.OoooO0O(r, "rowKey");
        C5505OooOOO0.OoooO0O(c, "columnKey");
        C5505OooOOO0.OoooO0O(v, "value");
        return new Tables$ImmutableCell(r, c, v);
    }

    public static <R, C, V> ImmutableTable<R, C, V> copyOf(C5281o000oo0o o000oo0o) {
        if (o000oo0o instanceof ImmutableTable) {
            return (ImmutableTable) o000oo0o;
        }
        return copyOf((Iterable<? extends C5280o000oo0O>) o000oo0o.cellSet());
    }

    public static <R, C, V> ImmutableTable<R, C, V> of() {
        return SparseImmutableTable.EMPTY;
    }

    private void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
        throw new InvalidObjectException("Use SerializedForm");
    }

    public static <T, R, C, V> Collector<T, ?, ImmutableTable<R, C, V>> toImmutableTable(Function<? super T, ? extends R> function, Function<? super T, ? extends C> function2, Function<? super T, ? extends V> function3) {
        C5505OooOOO0.OoooO0O(function, "rowFunction");
        C5505OooOOO0.OoooO0O(function2, "columnFunction");
        C5505OooOOO0.OoooO0O(function3, "valueFunction");
        return Collector.of(new OooOo00(11), new C5282o000ooO(function, function2, function3), new C5181OooOo0(13), new C5182OooOo0O(16), new Collector.Characteristics[0]);
    }

    @Deprecated
    public final void clear() {
        throw new UnsupportedOperationException();
    }

    public abstract ImmutableMap<C, Map<R, V>> columnMap();

    public boolean contains(Object obj, Object obj2) {
        return get(obj, obj2) != null;
    }

    public boolean containsColumn(Object obj) {
        return C4924OoooOoO.OooOOo0(obj, columnMap());
    }

    public boolean containsRow(Object obj) {
        return C4924OoooOoO.OooOOo0(obj, rowMap());
    }

    public boolean containsValue(Object obj) {
        return values().contains(obj);
    }

    public abstract ImmutableSet<C5280o000oo0O> createCellSet();

    public abstract ImmutableCollection<V> createValues();

    public /* bridge */ /* synthetic */ boolean equals(Object obj) {
        return super.equals(obj);
    }

    public Object get(Object obj, Object obj2) {
        Map map = (Map) C4924OoooOoO.OooOOo(obj, rowMap());
        if (map == null) {
            return null;
        }
        return C4924OoooOoO.OooOOo(obj2, map);
    }

    public /* bridge */ /* synthetic */ int hashCode() {
        return super.hashCode();
    }

    public boolean isEmpty() {
        return size() == 0;
    }

    @Deprecated
    public final V put(R r, C c, V v) {
        throw new UnsupportedOperationException();
    }

    @Deprecated
    public final void putAll(C5281o000oo0o o000oo0o) {
        throw new UnsupportedOperationException();
    }

    @Deprecated
    public final V remove(Object obj, Object obj2) {
        throw new UnsupportedOperationException();
    }

    public abstract ImmutableMap<R, Map<C, V>> rowMap();

    public abstract /* synthetic */ int size();

    public /* bridge */ /* synthetic */ String toString() {
        return super.toString();
    }

    public final Iterator<V> valuesIterator() {
        throw new AssertionError("should never be called");
    }

    public abstract Object writeReplace();

    public static <R, C, V> ImmutableTable<R, C, V> of(R r, C c, V v) {
        return new SingletonImmutableTable(r, c, v);
    }

    public final oOO00O cellIterator() {
        throw new AssertionError("should never be called");
    }

    public ImmutableSet<C5280o000oo0O> cellSet() {
        return (ImmutableSet) super.cellSet();
    }

    public ImmutableMap<R, V> column(C c) {
        C5505OooOOO0.OoooO0O(c, "columnKey");
        return (ImmutableMap) C3595DxDJysLV5r.OooOo((ImmutableMap) columnMap().get(c), ImmutableMap.of());
    }

    public ImmutableSet<C> columnKeySet() {
        return columnMap().keySet();
    }

    public ImmutableMap<C, V> row(R r) {
        C5505OooOOO0.OoooO0O(r, "rowKey");
        return (ImmutableMap) C3595DxDJysLV5r.OooOo((ImmutableMap) rowMap().get(r), ImmutableMap.of());
    }

    public ImmutableSet<R> rowKeySet() {
        return rowMap().keySet();
    }

    public ImmutableCollection<V> values() {
        return (ImmutableCollection) super.values();
    }

    public static <R, C, V> ImmutableTable<R, C, V> copyOf(Iterable<? extends C5280o000oo0O> iterable) {
        C4920OoooOO0 builder = builder();
        for (C5280o000oo0O DxDJysLV5r : iterable) {
            builder.DxDJysLV5r(DxDJysLV5r);
        }
        return builder.HISPj7KHQ7();
    }

    public static <T, R, C, V> Collector<T, ?, ImmutableTable<R, C, V>> toImmutableTable(Function<? super T, ? extends R> function, Function<? super T, ? extends C> function2, Function<? super T, ? extends V> function3, BinaryOperator<V> binaryOperator) {
        C5505OooOOO0.OoooO0O(function, "rowFunction");
        C5505OooOOO0.OoooO0O(function2, "columnFunction");
        C5505OooOOO0.OoooO0O(function3, "valueFunction");
        C5505OooOOO0.OoooO0O(binaryOperator, "mergeFunction");
        return Collector.of(new OooOo00(10), new C5277o000oo(function, function2, function3, binaryOperator), new C5283o000ooO0(binaryOperator), new C5182OooOo0O(15), new Collector.Characteristics[0]);
    }
}
