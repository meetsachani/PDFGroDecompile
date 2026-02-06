package com.ping.comed.collect;

import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import oOOO0O0O.oO00OOO.C7289OooO0o0;
import oOOO0O0O.oOo00Oo0.C9772OooOOOo;
import oOOO0O0O.oOo00Oo0.C9822o0000Oo;

public final class SJowARcXwM extends C9822o0000Oo {
    public final /* synthetic */ OyIbF7L6XB o0000OOO;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public SJowARcXwM(OyIbF7L6XB oyIbF7L6XB) {
        super(0);
        this.o0000OOO = oyIbF7L6XB;
    }

    public final Map HISPj7KHQ7() {
        return this.o0000OOO;
    }

    public final boolean contains(Object obj) {
        Set entrySet = this.o0000OOO.o0000OO0.entrySet();
        C7289OooO0o0 oooO0o0 = C9772OooOOOo.HISPj7KHQ7;
        entrySet.getClass();
        try {
            return entrySet.contains(obj);
        } catch (ClassCastException | NullPointerException unused) {
            return false;
        }
    }

    public final Iterator iterator() {
        return new Wja3o2vx62(this.o0000OOO);
    }

    public final boolean remove(Object obj) {
        if (!contains(obj)) {
            return false;
        }
        int unused = this.o0000OOO.o0000OO.removeValuesForKey(((Map.Entry) obj).getKey());
        return true;
    }
}
