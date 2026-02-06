package com.ping.comed.collect;

import com.ping.comed.collect.HashBiMap;
import java.util.Iterator;
import java.util.Map;
import oOOO0O0O.oOo00Oo0.C9822o0000Oo;

/* renamed from: com.ping.comed.collect.OooOo0o  reason: case insensitive filesystem */
public final class C6974OooOo0o extends C9822o0000Oo {
    public final /* synthetic */ HashBiMap.Inverse o0000OOO;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public C6974OooOo0o(HashBiMap.Inverse inverse) {
        super(0);
        this.o0000OOO = inverse;
    }

    public final Map HISPj7KHQ7() {
        return this.o0000OOO;
    }

    public final Iterator iterator() {
        return new C6973OooOo0O(this);
    }
}
