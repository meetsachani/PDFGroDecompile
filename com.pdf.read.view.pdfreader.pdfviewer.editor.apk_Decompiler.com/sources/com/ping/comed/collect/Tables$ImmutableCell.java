package com.ping.comed.collect;

import java.io.Serializable;
import oOOO0O0O.oOo00Oo0.C9844o000Oo00;

final class Tables$ImmutableCell<R, C, V> extends C9844o000Oo00 implements Serializable {
    private static final long serialVersionUID = 0;
    private final C columnKey;
    private final R rowKey;
    private final V value;

    public Tables$ImmutableCell(R r, C c, V v) {
        this.rowKey = r;
        this.columnKey = c;
        this.value = v;
    }

    public C getColumnKey() {
        return this.columnKey;
    }

    public R getRowKey() {
        return this.rowKey;
    }

    public V getValue() {
        return this.value;
    }
}
