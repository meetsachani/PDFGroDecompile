package com.google.common.collect;

import java.io.Serializable;
import java.lang.reflect.Array;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import oOOO0O0O.o0Oo0Oo.C4651Wja3o2vx62;
import oOOO0O0O.o0Ooo.C5175OooO0oo;
import oOOO0O0O.o0Ooo.C5177OooOOOo;
import oOOO0O0O.o0Ooo.C5280o000oo0O;
import oOOO0O0O.o0Ooo.C5281o000oo0o;
import oOOO0O0O.o0Ooo.OooO;
import oOOO0O0O.o0Ooo.OooOO0;
import oOOO0O0O.o0Ooo.OooOOO;
import oOOO0O0O.o0Ooo.OooOOOO;
import oOOO0O0O.o0OoooOo.C5505OooOOO0;

public final class ArrayTable<R, C, V> extends C5175OooO0oo implements Serializable {
    private static final long serialVersionUID = 0;
    private final V[][] array;
    /* access modifiers changed from: private */
    public final ImmutableMap<C, Integer> columnKeyToIndex;
    /* access modifiers changed from: private */
    public final ImmutableList<C> columnList;
    private transient OooOOOO columnMap;
    /* access modifiers changed from: private */
    public final ImmutableMap<R, Integer> rowKeyToIndex;
    /* access modifiers changed from: private */
    public final ImmutableList<R> rowList;
    private transient C5177OooOOOo rowMap;

    private ArrayTable(Iterable<? extends R> iterable, Iterable<? extends C> iterable2) {
        ImmutableList<R> copyOf = ImmutableList.copyOf(iterable);
        this.rowList = copyOf;
        ImmutableList<C> copyOf2 = ImmutableList.copyOf(iterable2);
        this.columnList = copyOf2;
        C5505OooOOO0.Oooo0o(copyOf.isEmpty() == copyOf2.isEmpty());
        this.rowKeyToIndex = C4924OoooOoO.OooO0o(copyOf);
        this.columnKeyToIndex = C4924OoooOoO.OooO0o(copyOf2);
        int size = copyOf.size();
        int[] iArr = new int[2];
        iArr[1] = copyOf2.size();
        iArr[0] = size;
        this.array = (Object[][]) Array.newInstance(Object.class, iArr);
        eraseAll();
    }

    public static <R, C, V> ArrayTable<R, C, V> create(Iterable<? extends R> iterable, Iterable<? extends C> iterable2) {
        return new ArrayTable<>(iterable, iterable2);
    }

    /* access modifiers changed from: private */
    public C5280o000oo0O getCell(int i) {
        return new OooOO0(this, i);
    }

    /* access modifiers changed from: private */
    public V getValue(int i) {
        return at(i / this.columnList.size(), i % this.columnList.size());
    }

    public V at(int i, int i2) {
        C5505OooOOO0.OoooO0(i, this.rowList.size());
        C5505OooOOO0.OoooO0(i2, this.columnList.size());
        return this.array[i][i2];
    }

    public Iterator<C5280o000oo0O> cellIterator() {
        return new OooO(this, size(), 0);
    }

    public Set<C5280o000oo0O> cellSet() {
        return super.cellSet();
    }

    @Deprecated
    public void clear() {
        throw new UnsupportedOperationException();
    }

    public Map<R, V> column(C c) {
        c.getClass();
        Integer num = this.columnKeyToIndex.get(c);
        return num == null ? Collections.emptyMap() : new OooOOO(this, num.intValue(), 0);
    }

    public ImmutableList<C> columnKeyList() {
        return this.columnList;
    }

    public Map<C, Map<R, V>> columnMap() {
        OooOOOO oooOOOO = this.columnMap;
        if (oooOOOO != null) {
            return oooOOOO;
        }
        OooOOOO oooOOOO2 = new OooOOOO(this);
        this.columnMap = oooOOOO2;
        return oooOOOO2;
    }

    public boolean contains(Object obj, Object obj2) {
        return containsRow(obj) && containsColumn(obj2);
    }

    public boolean containsColumn(Object obj) {
        return this.columnKeyToIndex.containsKey(obj);
    }

    public boolean containsRow(Object obj) {
        return this.rowKeyToIndex.containsKey(obj);
    }

    public boolean containsValue(Object obj) {
        for (V[] vArr : this.array) {
            for (V OooOo00 : r0[r3]) {
                if (C4651Wja3o2vx62.OooOo00(obj, OooOo00)) {
                    return true;
                }
            }
        }
        return false;
    }

    public /* bridge */ /* synthetic */ boolean equals(Object obj) {
        return super.equals(obj);
    }

    public V erase(Object obj, Object obj2) {
        Integer num = this.rowKeyToIndex.get(obj);
        Integer num2 = this.columnKeyToIndex.get(obj2);
        if (num == null || num2 == null) {
            return null;
        }
        return set(num.intValue(), num2.intValue(), (Object) null);
    }

    public void eraseAll() {
        for (V[] fill : this.array) {
            Arrays.fill(fill, (Object) null);
        }
    }

    public V get(Object obj, Object obj2) {
        Integer num = this.rowKeyToIndex.get(obj);
        Integer num2 = this.columnKeyToIndex.get(obj2);
        if (num == null || num2 == null) {
            return null;
        }
        return at(num.intValue(), num2.intValue());
    }

    public /* bridge */ /* synthetic */ int hashCode() {
        return super.hashCode();
    }

    public boolean isEmpty() {
        return this.rowList.isEmpty() || this.columnList.isEmpty();
    }

    public V put(R r, C c, V v) {
        r.getClass();
        c.getClass();
        Integer num = this.rowKeyToIndex.get(r);
        boolean z = false;
        C5505OooOOO0.OoooO00(num != null, "Row %s not in %s", r, this.rowList);
        Integer num2 = this.columnKeyToIndex.get(c);
        if (num2 != null) {
            z = true;
        }
        C5505OooOOO0.OoooO00(z, "Column %s not in %s", c, this.columnList);
        return set(num.intValue(), num2.intValue(), v);
    }

    public void putAll(C5281o000oo0o o000oo0o) {
        super.putAll(o000oo0o);
    }

    @Deprecated
    public V remove(Object obj, Object obj2) {
        throw new UnsupportedOperationException();
    }

    public Map<C, V> row(R r) {
        r.getClass();
        Integer num = this.rowKeyToIndex.get(r);
        return num == null ? Collections.emptyMap() : new OooOOO(this, num.intValue(), 1);
    }

    public ImmutableList<R> rowKeyList() {
        return this.rowList;
    }

    public Map<R, Map<C, V>> rowMap() {
        C5177OooOOOo oooOOOo = this.rowMap;
        if (oooOOOo != null) {
            return oooOOOo;
        }
        C5177OooOOOo oooOOOo2 = new C5177OooOOOo(this);
        this.rowMap = oooOOOo2;
        return oooOOOo2;
    }

    public V set(int i, int i2, V v) {
        C5505OooOOO0.OoooO0(i, this.rowList.size());
        C5505OooOOO0.OoooO0(i2, this.columnList.size());
        V[] vArr = this.array[i];
        V v2 = vArr[i2];
        vArr[i2] = v;
        return v2;
    }

    public int size() {
        return this.columnList.size() * this.rowList.size();
    }

    public V[][] toArray(Class<V> cls) {
        V[][] vArr = (Object[][]) Array.newInstance(cls, new int[]{this.rowList.size(), this.columnList.size()});
        for (int i = 0; i < this.rowList.size(); i++) {
            V[] vArr2 = this.array[i];
            System.arraycopy(vArr2, 0, vArr[i], 0, vArr2.length);
        }
        return vArr;
    }

    public /* bridge */ /* synthetic */ String toString() {
        return super.toString();
    }

    public Collection<V> values() {
        return super.values();
    }

    public Iterator<V> valuesIterator() {
        return new OooO(this, size(), 1);
    }

    public static <R, C, V> ArrayTable<R, C, V> create(C5281o000oo0o o000oo0o) {
        if (o000oo0o instanceof ArrayTable) {
            return new ArrayTable<>((ArrayTable) o000oo0o);
        }
        return new ArrayTable<>(o000oo0o);
    }

    public ImmutableSet<C> columnKeySet() {
        return this.columnKeyToIndex.keySet();
    }

    public ImmutableSet<R> rowKeySet() {
        return this.rowKeyToIndex.keySet();
    }

    private ArrayTable(C5281o000oo0o o000oo0o) {
        this(o000oo0o.rowKeySet(), o000oo0o.columnKeySet());
        putAll(o000oo0o);
    }

    private ArrayTable(ArrayTable<R, C, V> arrayTable) {
        ImmutableList<R> immutableList = arrayTable.rowList;
        this.rowList = immutableList;
        ImmutableList<C> immutableList2 = arrayTable.columnList;
        this.columnList = immutableList2;
        this.rowKeyToIndex = arrayTable.rowKeyToIndex;
        this.columnKeyToIndex = arrayTable.columnKeyToIndex;
        int size = immutableList.size();
        int[] iArr = new int[2];
        iArr[1] = immutableList2.size();
        iArr[0] = size;
        V[][] vArr = (Object[][]) Array.newInstance(Object.class, iArr);
        this.array = vArr;
        for (int i = 0; i < this.rowList.size(); i++) {
            V[] vArr2 = arrayTable.array[i];
            System.arraycopy(vArr2, 0, vArr[i], 0, vArr2.length);
        }
    }
}
