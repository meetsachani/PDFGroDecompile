package com.google.common.collect;

import java.util.Map;
import oOOO0O0O.o0Oo0Oo.C4651Wja3o2vx62;
import oOOO0O0O.o0Ooo.C5170DxDJysLV5r;

public final class OooOo00 extends C5170DxDJysLV5r {
    private final Object key;
    private int lastKnownIndex;
    public final /* synthetic */ CompactHashMap o0000OO0;

    public OooOo00(CompactHashMap compactHashMap, int i) {
        this.o0000OO0 = compactHashMap;
        this.key = compactHashMap.key(i);
        this.lastKnownIndex = i;
    }

    public final void HISPj7KHQ7() {
        int i = this.lastKnownIndex;
        CompactHashMap compactHashMap = this.o0000OO0;
        if (i == -1 || i >= compactHashMap.size() || !C4651Wja3o2vx62.OooOo00(this.key, compactHashMap.key(this.lastKnownIndex))) {
            this.lastKnownIndex = compactHashMap.indexOf(this.key);
        }
    }

    public final Object getKey() {
        return this.key;
    }

    public final Object getValue() {
        CompactHashMap compactHashMap = this.o0000OO0;
        Map delegateOrNull = compactHashMap.delegateOrNull();
        if (delegateOrNull != null) {
            return delegateOrNull.get(this.key);
        }
        HISPj7KHQ7();
        int i = this.lastKnownIndex;
        if (i == -1) {
            return null;
        }
        return compactHashMap.value(i);
    }

    public final Object setValue(Object obj) {
        CompactHashMap compactHashMap = this.o0000OO0;
        Map delegateOrNull = compactHashMap.delegateOrNull();
        if (delegateOrNull != null) {
            return delegateOrNull.put(this.key, obj);
        }
        HISPj7KHQ7();
        int i = this.lastKnownIndex;
        if (i == -1) {
            compactHashMap.put(this.key, obj);
            return null;
        }
        Object access$600 = compactHashMap.value(i);
        compactHashMap.setValue(this.lastKnownIndex, obj);
        return access$600;
    }
}
