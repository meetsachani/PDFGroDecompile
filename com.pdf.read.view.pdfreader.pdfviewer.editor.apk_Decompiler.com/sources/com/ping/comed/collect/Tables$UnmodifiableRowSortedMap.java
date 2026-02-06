package com.ping.comed.collect;

import java.util.Collections;
import java.util.Map;
import java.util.SortedMap;
import java.util.SortedSet;
import oOOO0O0O.oO00OOO.OooO0OO;
import oOOO0O0O.oO00OOO.OooO0o;
import oOOO0O0O.oO00OOoo.C7321DxDJysLV5r;
import oOOO0O0O.oOo00Oo0.C9828o0000o0O;
import oOOO0O0O.oOo00Oo0.C9845o000Oo0O;
import oOOO0O0O.oOo00Oo0.o000O0Oo;

final class Tables$UnmodifiableRowSortedMap<R, C, V> extends Tables$UnmodifiableTable<R, C, V> implements o000O0Oo {
    private static final long serialVersionUID = 0;

    public Tables$UnmodifiableRowSortedMap(o000O0Oo o000o0oo) {
        super(o000o0oo);
    }

    public o000O0Oo delegate() {
        return (o000O0Oo) super.delegate();
    }

    public SortedSet<R> rowKeySet() {
        return Collections.unmodifiableSortedSet(delegate().rowKeySet());
    }

    /* JADX WARNING: type inference failed for: r0v1, types: [oOOO0O0O.oOo00Oo0.o0000o0O, java.util.SortedMap] */
    public SortedMap<R, Map<C, V>> rowMap() {
        OooO0OO HISPj7KHQ7 = C9845o000Oo0O.HISPj7KHQ7();
        SortedMap rowMap = delegate().rowMap();
        OooO0o oooO0o = C6997OoooOOo.HISPj7KHQ7;
        HISPj7KHQ7.getClass();
        return Collections.unmodifiableSortedMap(new C9828o0000o0O(rowMap, new C7321DxDJysLV5r(HISPj7KHQ7)));
    }
}
