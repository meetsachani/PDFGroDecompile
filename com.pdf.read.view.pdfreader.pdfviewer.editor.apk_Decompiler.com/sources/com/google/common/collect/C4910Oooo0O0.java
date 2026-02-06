package com.google.common.collect;

import java.util.Map;
import java.util.Objects;
import oOOO0O0O.o0Ooo.C5225o000000o;
import oOOO0O0O.o0Ooo.oOO00O;

/* renamed from: com.google.common.collect.Oooo0O0  reason: case insensitive filesystem */
public final class C4910Oooo0O0 extends oOO00O {
    public Object o0000OO = null;
    public final oOO00O o0000OO0;
    public oOO00O o0000OOO = C5225o000000o.o0000OO0;

    public C4910Oooo0O0(ImmutableMultimap immutableMultimap) {
        this.o0000OO0 = immutableMultimap.map.entrySet().iterator();
    }

    public final boolean hasNext() {
        return this.o0000OOO.hasNext() || this.o0000OO0.hasNext();
    }

    public final Object next() {
        if (!this.o0000OOO.hasNext()) {
            Map.Entry entry = (Map.Entry) this.o0000OO0.next();
            this.o0000OO = entry.getKey();
            this.o0000OOO = ((ImmutableCollection) entry.getValue()).iterator();
        }
        Object obj = this.o0000OO;
        Objects.requireNonNull(obj);
        return new ImmutableEntry(obj, this.o0000OOO.next());
    }
}
