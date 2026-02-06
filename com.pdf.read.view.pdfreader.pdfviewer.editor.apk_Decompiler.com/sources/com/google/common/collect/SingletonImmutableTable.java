package com.google.common.collect;

import com.google.common.collect.ImmutableTable;
import java.util.Map;
import oOOO0O0O.o0Ooo.C5280o000oo0O;

class SingletonImmutableTable<R, C, V> extends ImmutableTable<R, C, V> {
    final C singleColumnKey;
    final R singleRowKey;
    final V singleValue;

    public SingletonImmutableTable(R r, C c, V v) {
        r.getClass();
        this.singleRowKey = r;
        c.getClass();
        this.singleColumnKey = c;
        v.getClass();
        this.singleValue = v;
    }

    public int size() {
        return 1;
    }

    public Object writeReplace() {
        return ImmutableTable.SerializedForm.create(this, new int[]{0}, new int[]{0});
    }

    public ImmutableMap<R, V> column(C c) {
        c.getClass();
        if (containsColumn(c)) {
            return ImmutableMap.of(this.singleRowKey, this.singleValue);
        }
        return ImmutableMap.of();
    }

    public ImmutableMap<C, Map<R, V>> columnMap() {
        return ImmutableMap.of(this.singleColumnKey, ImmutableMap.of(this.singleRowKey, this.singleValue));
    }

    public ImmutableSet<C5280o000oo0O> createCellSet() {
        return ImmutableSet.of(ImmutableTable.cellOf(this.singleRowKey, this.singleColumnKey, this.singleValue));
    }

    public ImmutableCollection<V> createValues() {
        return ImmutableSet.of(this.singleValue);
    }

    public ImmutableMap<R, Map<C, V>> rowMap() {
        return ImmutableMap.of(this.singleRowKey, ImmutableMap.of(this.singleColumnKey, this.singleValue));
    }

    public SingletonImmutableTable(C5280o000oo0O o000oo0o) {
        this(o000oo0o.getRowKey(), o000oo0o.getColumnKey(), o000oo0o.getValue());
    }
}
