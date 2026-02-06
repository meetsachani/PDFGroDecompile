package com.google.common.collect;

import java.util.Iterator;
import java.util.NoSuchElementException;
import oOOO0O0O.oO0oOOO.C8275HISPj7KHQ7;

/* renamed from: com.google.common.collect.o0ooOO0  reason: case insensitive filesystem */
public final class C4944o0ooOO0 implements Iterator {
    public final /* synthetic */ o0ooOOo o0000OO;
    public int o0000OO0;

    public C4944o0ooOO0(o0ooOOo o0ooooo) {
        this.o0000OO = o0ooooo;
    }

    public final boolean hasNext() {
        if (this.o0000OO0 == 0) {
            o0ooOOo o0ooooo = this.o0000OO;
            if (o0ooooo.o0000OOO.map.containsKey(o0ooooo.o0000OO)) {
                return true;
            }
        }
        return false;
    }

    public final Object next() {
        if (hasNext()) {
            this.o0000OO0++;
            o0ooOOo o0ooooo = this.o0000OO;
            return o0ooooo.o0000OOO.map.get(o0ooooo.o0000OO);
        }
        throw new NoSuchElementException();
    }

    public final void remove() {
        boolean z = true;
        if (this.o0000OO0 != 1) {
            z = false;
        }
        C8275HISPj7KHQ7.OooOO0o(z);
        this.o0000OO0 = -1;
        o0ooOOo o0ooooo = this.o0000OO;
        o0ooooo.o0000OOO.map.remove(o0ooooo.o0000OO);
    }
}
