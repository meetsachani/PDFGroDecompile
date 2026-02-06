package com.google.common.collect;

import java.util.Collections;
import java.util.Map;
import java.util.SortedMap;
import java.util.SortedSet;
import oOOO0O0O.o0Ooo.C5263o000o00;
import oOOO0O0O.o0Ooo.C5288o000oooo;
import oOOO0O0O.o0Ooo.o000O0O;

final class Tables$UnmodifiableRowSortedMap<R, C, V> extends Tables$UnmodifiableTable<R, C, V> implements C5263o000o00 {
    private static final long serialVersionUID = 0;

    public Tables$UnmodifiableRowSortedMap(C5263o000o00 o000o00) {
        super(o000o00);
    }

    public SortedSet<R> rowKeySet() {
        return Collections.unmodifiableSortedSet(delegate().rowKeySet());
    }

    /* JADX WARNING: type inference failed for: r2v0, types: [oOOO0O0O.o0Ooo.o000O0O, java.util.SortedMap] */
    public SortedMap<R, Map<C, V>> rowMap() {
        return Collections.unmodifiableSortedMap(new o000O0O(delegate().rowMap(), C4924OoooOoO.R7N8DF4OVS(C5288o000oooo.HISPj7KHQ7())));
    }

    public C5263o000o00 delegate() {
        return (C5263o000o00) super.delegate();
    }
}
