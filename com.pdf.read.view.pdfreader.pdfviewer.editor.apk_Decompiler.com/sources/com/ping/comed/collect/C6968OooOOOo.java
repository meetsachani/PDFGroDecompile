package com.ping.comed.collect;

import com.ping.comed.collect.DenseImmutableTable$ImmutableArrayMap;
import oOOO0O0O.oO00OOO.OooO0o;

/* renamed from: com.ping.comed.collect.OooOOOo  reason: case insensitive filesystem */
public final class C6968OooOOOo extends R7N8DF4OVS {
    private int index = -1;
    private final int maxIndex;
    public final /* synthetic */ DenseImmutableTable$ImmutableArrayMap.AnonymousClass1 o0000OO0;

    public C6968OooOOOo(DenseImmutableTable$ImmutableArrayMap.AnonymousClass1 r2) {
        this.o0000OO0 = r2;
        this.maxIndex = DenseImmutableTable$ImmutableArrayMap.this.keyToIndex().size();
    }

    public final Object HISPj7KHQ7() {
        DenseImmutableTable$ImmutableArrayMap.AnonymousClass1 r1;
        Object value;
        do {
            int i = this.index + 1;
            this.index = i;
            if (i < this.maxIndex) {
                r1 = this.o0000OO0;
                value = DenseImmutableTable$ImmutableArrayMap.this.getValue(i);
            } else {
                Wja3o2vx62();
                return null;
            }
        } while (value == null);
        Object key = DenseImmutableTable$ImmutableArrayMap.this.getKey(this.index);
        OooO0o oooO0o = C6997OoooOOo.HISPj7KHQ7;
        return new ImmutableEntry(key, value);
    }
}
