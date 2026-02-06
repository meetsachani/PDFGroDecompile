package com.ping.comed.collect;

import com.ping.comed.collect.HashBiMap;

public final class OooOo extends C6976OooOoO0 {
    public final /* synthetic */ int o0000Oo;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public /* synthetic */ OooOo(HashBiMap hashBiMap, int i) {
        super(hashBiMap);
        this.o0000Oo = i;
    }

    public final Object HISPj7KHQ7(HashBiMap.BiEntry biEntry) {
        switch (this.o0000Oo) {
            case 0:
                return biEntry.value;
            default:
                return biEntry.key;
        }
    }
}
