package com.google.common.collect;

import oOOO0O0O.o0Ooo.C5225o000000o;
import oOOO0O0O.o0Ooo.oOO00O;

/* renamed from: com.google.common.collect.Oooo0OO  reason: case insensitive filesystem */
public final class C4911Oooo0OO extends oOO00O {
    public oOO00O o0000OO = C5225o000000o.o0000OO0;
    public final oOO00O o0000OO0;

    public C4911Oooo0OO(ImmutableMultimap immutableMultimap) {
        this.o0000OO0 = immutableMultimap.map.values().iterator();
    }

    public final boolean hasNext() {
        return this.o0000OO.hasNext() || this.o0000OO0.hasNext();
    }

    public final Object next() {
        if (!this.o0000OO.hasNext()) {
            this.o0000OO = ((ImmutableCollection) this.o0000OO0.next()).iterator();
        }
        return this.o0000OO.next();
    }
}
