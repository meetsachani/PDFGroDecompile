package com.google.common.collect;

import com.google.common.collect.DenseImmutableTable;

public final class OooOo extends R7N8DF4OVS {
    private int index = -1;
    private final int maxIndex;
    public final /* synthetic */ DenseImmutableTable.ImmutableArrayMap o0000OO0;

    public OooOo(DenseImmutableTable.ImmutableArrayMap immutableArrayMap) {
        this.o0000OO0 = immutableArrayMap;
        this.maxIndex = immutableArrayMap.keyToIndex().size();
    }

    public final Object HISPj7KHQ7() {
        int i = this.index;
        while (true) {
            this.index = i + 1;
            int i2 = this.index;
            if (i2 < this.maxIndex) {
                DenseImmutableTable.ImmutableArrayMap immutableArrayMap = this.o0000OO0;
                Object value = immutableArrayMap.getValue(i2);
                if (value != null) {
                    return new ImmutableEntry(immutableArrayMap.getKey(this.index), value);
                }
                i = this.index;
            } else {
                Wja3o2vx62();
                return null;
            }
        }
    }
}
