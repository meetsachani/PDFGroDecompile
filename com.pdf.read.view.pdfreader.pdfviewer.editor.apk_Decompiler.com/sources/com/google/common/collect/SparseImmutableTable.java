package com.google.common.collect;

import com.google.common.collect.ImmutableTable;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;
import oOOO0O0O.o0Ooo.C5280o000oo0O;
import oOOO0O0O.o0Ooo.oOO00O;

final class SparseImmutableTable<R, C, V> extends RegularImmutableTable<R, C, V> {
    static final ImmutableTable<Object, Object, Object> EMPTY = new SparseImmutableTable(ImmutableList.of(), ImmutableSet.of(), ImmutableSet.of());
    private final int[] cellColumnInRowIndices;
    private final int[] cellRowIndices;
    private final ImmutableMap<C, ImmutableMap<R, V>> columnMap;
    private final ImmutableMap<R, ImmutableMap<C, V>> rowMap;

    public SparseImmutableTable(ImmutableList<C5280o000oo0O> immutableList, ImmutableSet<R> immutableSet, ImmutableSet<C> immutableSet2) {
        ImmutableMap OooO0o = C4924OoooOoO.OooO0o(immutableSet);
        LinkedHashMap OooOOO = C4924OoooOoO.OooOOO();
        oOO00O it2 = immutableSet.iterator();
        while (it2.hasNext()) {
            OooOOO.put(it2.next(), new LinkedHashMap());
        }
        LinkedHashMap OooOOO2 = C4924OoooOoO.OooOOO();
        oOO00O it3 = immutableSet2.iterator();
        while (it3.hasNext()) {
            OooOOO2.put(it3.next(), new LinkedHashMap());
        }
        int[] iArr = new int[immutableList.size()];
        int[] iArr2 = new int[immutableList.size()];
        for (int i = 0; i < immutableList.size(); i++) {
            C5280o000oo0O o000oo0o = immutableList.get(i);
            Object rowKey = o000oo0o.getRowKey();
            Object columnKey = o000oo0o.getColumnKey();
            Object value = o000oo0o.getValue();
            Integer num = (Integer) OooO0o.get(rowKey);
            Objects.requireNonNull(num);
            iArr[i] = num.intValue();
            Map map = (Map) OooOOO.get(rowKey);
            Objects.requireNonNull(map);
            Map map2 = map;
            iArr2[i] = map2.size();
            checkNoDuplicate(rowKey, columnKey, map2.put(columnKey, value), value);
            Map map3 = (Map) OooOOO2.get(columnKey);
            Objects.requireNonNull(map3);
            map3.put(rowKey, value);
        }
        this.cellRowIndices = iArr;
        this.cellColumnInRowIndices = iArr2;
        Oooo000 oooo000 = new Oooo000(OooOOO.size());
        for (Map.Entry entry : OooOOO.entrySet()) {
            oooo000.R7N8DF4OVS(entry.getKey(), ImmutableMap.copyOf((Map) entry.getValue()));
        }
        this.rowMap = oooo000.eyd3OXAZgV();
        Oooo000 oooo0002 = new Oooo000(OooOOO2.size());
        for (Map.Entry entry2 : OooOOO2.entrySet()) {
            oooo0002.R7N8DF4OVS(entry2.getKey(), ImmutableMap.copyOf((Map) entry2.getValue()));
        }
        this.columnMap = oooo0002.eyd3OXAZgV();
    }

    public C5280o000oo0O getCell(int i) {
        Map.Entry entry = this.rowMap.entrySet().asList().get(this.cellRowIndices[i]);
        Map.Entry entry2 = (Map.Entry) ((ImmutableMap) entry.getValue()).entrySet().asList().get(this.cellColumnInRowIndices[i]);
        return ImmutableTable.cellOf(entry.getKey(), entry2.getKey(), entry2.getValue());
    }

    public V getValue(int i) {
        int i2 = this.cellRowIndices[i];
        return this.rowMap.values().asList().get(i2).values().asList().get(this.cellColumnInRowIndices[i]);
    }

    public int size() {
        return this.cellRowIndices.length;
    }

    public Object writeReplace() {
        ImmutableMap OooO0o = C4924OoooOoO.OooO0o(columnKeySet());
        int[] iArr = new int[cellSet().size()];
        oOO00O it2 = cellSet().iterator();
        int i = 0;
        while (it2.hasNext()) {
            Integer num = (Integer) OooO0o.get(((C5280o000oo0O) it2.next()).getColumnKey());
            Objects.requireNonNull(num);
            iArr[i] = num.intValue();
            i++;
        }
        return ImmutableTable.SerializedForm.create(this, this.cellRowIndices, iArr);
    }

    public ImmutableMap<C, Map<R, V>> columnMap() {
        return ImmutableMap.copyOf(this.columnMap);
    }

    public ImmutableMap<R, Map<C, V>> rowMap() {
        return ImmutableMap.copyOf(this.rowMap);
    }
}
