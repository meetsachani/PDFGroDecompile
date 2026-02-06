package com.google.common.collect;

import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.NoSuchElementException;
import oOOO0O0O.oO0oOOO.C8275HISPj7KHQ7;

/* renamed from: com.google.common.collect.OooOoo  reason: case insensitive filesystem */
public final class C4903OooOoo implements Iterator {
    private int expectedModCount;
    private int index;
    private int indexToRemove = -1;
    public final /* synthetic */ C4905OooOooO o0000OO0;
    private int remaining;

    public C4903OooOoo(C4905OooOooO oooOooO) {
        this.o0000OO0 = oooOooO;
        this.index = oooOooO.o0000OO0.firstInInsertionOrder;
        HashBiMap hashBiMap = oooOooO.o0000OO0;
        this.expectedModCount = hashBiMap.modCount;
        this.remaining = hashBiMap.size;
    }

    public final boolean hasNext() {
        if (this.o0000OO0.o0000OO0.modCount == this.expectedModCount) {
            return this.index != -2 && this.remaining > 0;
        }
        throw new ConcurrentModificationException();
    }

    public final Object next() {
        if (hasNext()) {
            int i = this.index;
            C4905OooOooO oooOooO = this.o0000OO0;
            Object HISPj7KHQ7 = oooOooO.HISPj7KHQ7(i);
            this.indexToRemove = this.index;
            this.index = oooOooO.o0000OO0.nextInInsertionOrder[this.index];
            this.remaining--;
            return HISPj7KHQ7;
        }
        throw new NoSuchElementException();
    }

    public final void remove() {
        C4905OooOooO oooOooO = this.o0000OO0;
        if (oooOooO.o0000OO0.modCount == this.expectedModCount) {
            C8275HISPj7KHQ7.OooOO0o(this.indexToRemove != -1);
            oooOooO.o0000OO0.removeEntry(this.indexToRemove);
            int i = this.index;
            HashBiMap hashBiMap = oooOooO.o0000OO0;
            if (i == hashBiMap.size) {
                this.index = this.indexToRemove;
            }
            this.indexToRemove = -1;
            this.expectedModCount = hashBiMap.modCount;
            return;
        }
        throw new ConcurrentModificationException();
    }
}
