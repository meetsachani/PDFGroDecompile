package com.google.common.collect;

import java.util.Iterator;
import java.util.Map;
import java.util.Objects;
import oOOO0O0O.o0Ooo.o000O000;
import oOOO0O0O.oO0oOoO0.C8368OooOo0o;

public final class SJowARcXwM extends o000O000 {
    public final /* synthetic */ OooO00o o0000OOO;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public SJowARcXwM(OooO00o oooO00o) {
        super(0);
        this.o0000OOO = oooO00o;
    }

    public final Map HISPj7KHQ7() {
        return this.o0000OOO;
    }

    public final boolean contains(Object obj) {
        return C8368OooOo0o.OoooOo0(obj, this.o0000OOO.o0000OO0.entrySet());
    }

    public final Iterator iterator() {
        return new OyIbF7L6XB(this.o0000OOO);
    }

    public final boolean remove(Object obj) {
        if (!contains(obj)) {
            return false;
        }
        Map.Entry entry = (Map.Entry) obj;
        Objects.requireNonNull(entry);
        this.o0000OOO.o0000OO.removeValuesForKey(entry.getKey());
        return true;
    }
}
