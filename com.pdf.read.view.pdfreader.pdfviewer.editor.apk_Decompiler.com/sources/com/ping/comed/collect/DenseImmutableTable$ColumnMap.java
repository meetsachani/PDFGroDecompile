package com.ping.comed.collect;

import java.util.Map;

final class DenseImmutableTable$ColumnMap extends DenseImmutableTable$ImmutableArrayMap<Object, Map<Object, Object>> {
    final /* synthetic */ C6970OooOOo0 this$0;

    private DenseImmutableTable$ColumnMap(C6970OooOOo0 oooOOo0) {
        int i = C6970OooOOo0.o0000OO0;
        throw null;
    }

    public boolean isPartialView() {
        return false;
    }

    public ImmutableMap<Object, Integer> keyToIndex() {
        int i = C6970OooOOo0.o0000OO0;
        throw null;
    }

    public Map<Object, Object> getValue(int i) {
        return new DenseImmutableTable$Column((C6970OooOOo0) null, i);
    }
}
