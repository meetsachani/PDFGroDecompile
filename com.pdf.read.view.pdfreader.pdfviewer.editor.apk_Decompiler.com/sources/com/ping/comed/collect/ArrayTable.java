package com.ping.comed.collect;

import com.moloco.sdk.internal.publisher.C6887OooO0oo;
import java.io.Serializable;
import java.lang.reflect.Array;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import oOOO0O0O.oOOoOoOO.C9591OooOO0o;
import oOOO0O0O.oOo00Oo0.C9768OooO0o0;
import oOOO0O0O.oOo00Oo0.C9769OooO0oO;
import oOOO0O0O.oOo00Oo0.C9771OooOO0o;
import oOOO0O0O.oOo00Oo0.OooOO0O;
import oOOO0O0O.oOo00Oo0.OooOOO0;
import oOOO0O0O.oOo00Oo0.o000OOo0;
import oOOO0O0O.oOo00Oo0.o000OOoO;

public final class ArrayTable<R, C, V> extends C9768OooO0o0 implements Serializable {
    private static final long serialVersionUID = 0;
    private final V[][] array;
    /* access modifiers changed from: private */
    public final ImmutableMap<C, Integer> columnKeyToIndex;
    /* access modifiers changed from: private */
    public final ImmutableList<C> columnList;
    private transient C9771OooOO0o columnMap;
    /* access modifiers changed from: private */
    public final ImmutableMap<R, Integer> rowKeyToIndex;
    /* access modifiers changed from: private */
    public final ImmutableList<R> rowList;
    private transient OooOOO0 rowMap;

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
        eraseAll();
        for (int i = 0; i < this.rowList.size(); i++) {
            V[] vArr2 = arrayTable.array[i];
            System.arraycopy(vArr2, 0, vArr[i], 0, vArr2.length);
        }
    }

    public static <R, C, V> ArrayTable<R, C, V> create(Iterable<? extends R> iterable, Iterable<? extends C> iterable2) {
        return new ArrayTable<>(iterable, iterable2);
    }

    private static <E> ImmutableMap<E, Integer> index(List<E> list) {
        C6979OooOoo0 builder = ImmutableMap.builder();
        for (int i = 0; i < list.size(); i++) {
            builder.Wja3o2vx62(list.get(i), Integer.valueOf(i));
        }
        return builder.HISPj7KHQ7();
    }

    public V at(int i, int i2) {
        C6887OooO0oo.OooOOO0(i, this.rowList.size());
        C6887OooO0oo.OooOOO0(i2, this.columnList.size());
        return this.array[i][i2];
    }

    public Iterator<o000OOo0> cellIterator() {
        return new C9769OooO0oO((Object) this, size(), 0);
    }

    public Set<o000OOo0> cellSet() {
        return super.cellSet();
    }

    @Deprecated
    public void clear() {
        throw new UnsupportedOperationException();
    }

    public Map<R, V> column(C c) {
        c.getClass();
        Integer num = this.columnKeyToIndex.get(c);
        return num == null ? ImmutableMap.of() : new OooOO0O(this, num.intValue(), 0);
    }

    public ImmutableList<C> columnKeyList() {
        return this.columnList;
    }

    public ImmutableSet<C> columnKeySet() {
        return this.columnKeyToIndex.keySet();
    }

    public Map<C, Map<R, V>> columnMap() {
        C9771OooOO0o oooOO0o = this.columnMap;
        if (oooOO0o != null) {
            return oooOO0o;
        }
        C9771OooOO0o oooOO0o2 = new C9771OooOO0o(this);
        this.columnMap = oooOO0o2;
        return oooOO0o2;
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
            for (V OooO0oo : r0[r3]) {
                if (C9591OooOO0o.OooO0oo(obj, OooO0oo)) {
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
        return false;
    }

    public V put(R r, C c, V v) {
        r.getClass();
        c.getClass();
        Integer num = this.rowKeyToIndex.get(r);
        boolean z = false;
        C6887OooO0oo.OooOO0O(num != null, "Row %s not in %s", r, this.rowList);
        Integer num2 = this.columnKeyToIndex.get(c);
        if (num2 != null) {
            z = true;
        }
        C6887OooO0oo.OooOO0O(z, "Column %s not in %s", c, this.columnList);
        return set(num.intValue(), num2.intValue(), v);
    }

    public void putAll(o000OOoO o000oooo) {
        super.putAll(o000oooo);
    }

    @Deprecated
    public V remove(Object obj, Object obj2) {
        throw new UnsupportedOperationException();
    }

    public Map<C, V> row(R r) {
        r.getClass();
        Integer num = this.rowKeyToIndex.get(r);
        return num == null ? ImmutableMap.of() : new OooOO0O(this, num.intValue(), 1);
    }

    public ImmutableList<R> rowKeyList() {
        return this.rowList;
    }

    public ImmutableSet<R> rowKeySet() {
        return this.rowKeyToIndex.keySet();
    }

    public Map<R, Map<C, V>> rowMap() {
        OooOOO0 oooOOO0 = this.rowMap;
        if (oooOOO0 != null) {
            return oooOOO0;
        }
        OooOOO0 oooOOO02 = new OooOOO0(this);
        this.rowMap = oooOOO02;
        return oooOOO02;
    }

    public V set(int i, int i2, V v) {
        C6887OooO0oo.OooOOO0(i, this.rowList.size());
        C6887OooO0oo.OooOOO0(i2, this.columnList.size());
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

    private ArrayTable(Iterable<? extends R> iterable, Iterable<? extends C> iterable2) {
        ImmutableList<R> copyOf = ImmutableList.copyOf(iterable);
        this.rowList = copyOf;
        ImmutableList<C> copyOf2 = ImmutableList.copyOf(iterable2);
        this.columnList = copyOf2;
        C6887OooO0oo.OooO(!copyOf.isEmpty());
        C6887OooO0oo.OooO(!copyOf2.isEmpty());
        this.rowKeyToIndex = index(copyOf);
        this.columnKeyToIndex = index(copyOf2);
        int size = copyOf.size();
        int[] iArr = new int[2];
        iArr[1] = copyOf2.size();
        iArr[0] = size;
        this.array = (Object[][]) Array.newInstance(Object.class, iArr);
        eraseAll();
    }

    public static <R, C, V> ArrayTable<R, C, V> create(o000OOoO o000oooo) {
        return o000oooo instanceof ArrayTable ? new ArrayTable<>((ArrayTable) o000oooo) : new ArrayTable<>(o000oooo);
    }

    private ArrayTable(o000OOoO o000oooo) {
        this(o000oooo.rowKeySet(), o000oooo.columnKeySet());
        putAll(o000oooo);
    }
}
