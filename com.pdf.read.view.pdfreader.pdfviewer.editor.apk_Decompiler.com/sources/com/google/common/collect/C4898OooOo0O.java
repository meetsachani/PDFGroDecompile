package com.google.common.collect;

import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.NoSuchElementException;
import oOOO0O0O.oO0oOOO.C8275HISPj7KHQ7;

/* renamed from: com.google.common.collect.OooOo0O  reason: case insensitive filesystem */
public final class C4898OooOo0O implements Iterator {
    public int o0000OO;
    public int o0000OO0;
    public int o0000OOO = -1;
    public final /* synthetic */ CompactHashSet o0000OOo;

    public C4898OooOo0O(CompactHashSet compactHashSet) {
        this.o0000OOo = compactHashSet;
        this.o0000OO0 = compactHashSet.metadata;
        this.o0000OO = compactHashSet.firstEntryIndex();
    }

    public final boolean hasNext() {
        return this.o0000OO >= 0;
    }

    public final Object next() {
        CompactHashSet compactHashSet = this.o0000OOo;
        if (compactHashSet.metadata != this.o0000OO0) {
            throw new ConcurrentModificationException();
        } else if (hasNext()) {
            int i = this.o0000OO;
            this.o0000OOO = i;
            Object access$100 = compactHashSet.element(i);
            this.o0000OO = compactHashSet.getSuccessor(this.o0000OO);
            return access$100;
        } else {
            throw new NoSuchElementException();
        }
    }

    public final void remove() {
        CompactHashSet compactHashSet = this.o0000OOo;
        if (compactHashSet.metadata == this.o0000OO0) {
            C8275HISPj7KHQ7.OooOO0o(this.o0000OOO >= 0);
            this.o0000OO0 += 32;
            compactHashSet.remove(compactHashSet.element(this.o0000OOO));
            this.o0000OO = compactHashSet.adjustAfterRemove(this.o0000OO, this.o0000OOO);
            this.o0000OOO = -1;
            return;
        }
        throw new ConcurrentModificationException();
    }
}
