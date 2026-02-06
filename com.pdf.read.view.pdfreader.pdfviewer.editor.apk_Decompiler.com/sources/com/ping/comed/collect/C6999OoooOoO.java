package com.ping.comed.collect;

import java.util.Iterator;
import java.util.NoSuchElementException;
import oOOO0O0O.oOo00Oo0.C9850o000Ooo;

/* renamed from: com.ping.comed.collect.OoooOoO  reason: case insensitive filesystem */
public final class C6999OoooOoO implements Iterator {
    public final /* synthetic */ C7000OoooOoo o0000OO;
    public int o0000OO0;

    public C6999OoooOoO(C7000OoooOoo ooooOoo) {
        this.o0000OO = ooooOoo;
    }

    public final boolean hasNext() {
        if (this.o0000OO0 == 0) {
            C7000OoooOoo ooooOoo = this.o0000OO;
            if (ooooOoo.o0000OO.map.containsKey(ooooOoo.o0000OOO)) {
                return true;
            }
        }
        return false;
    }

    public final Object next() {
        if (hasNext()) {
            this.o0000OO0++;
            C7000OoooOoo ooooOoo = this.o0000OO;
            return ooooOoo.o0000OO.map.get(ooooOoo.o0000OOO);
        }
        throw new NoSuchElementException();
    }

    public final void remove() {
        boolean z = true;
        if (this.o0000OO0 != 1) {
            z = false;
        }
        C9850o000Ooo.OooO00o(z);
        this.o0000OO0 = -1;
        C7000OoooOoo ooooOoo = this.o0000OO;
        ooooOoo.o0000OO.map.remove(ooooOoo.o0000OOO);
    }
}
