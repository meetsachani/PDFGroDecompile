package com.google.common.collect;

import java.util.AbstractSet;
import java.util.Iterator;

/* renamed from: com.google.common.collect.OooOooO  reason: case insensitive filesystem */
public abstract class C4905OooOooO extends AbstractSet {
    public final HashBiMap o0000OO0;

    public C4905OooOooO(HashBiMap hashBiMap) {
        this.o0000OO0 = hashBiMap;
    }

    public abstract Object HISPj7KHQ7(int i);

    public final void clear() {
        this.o0000OO0.clear();
    }

    public final Iterator iterator() {
        return new C4903OooOoo(this);
    }

    public final int size() {
        return this.o0000OO0.size;
    }
}
