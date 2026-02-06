package com.google.common.collect;

import java.util.Map;
import oOOO0O0O.o0Ooo.oOO00O;

public final class Oooo0 extends oOO00O {
    public final oOO00O o0000OO0;

    public Oooo0(ImmutableMapValues immutableMapValues) {
        this.o0000OO0 = immutableMapValues.map.entrySet().iterator();
    }

    public final boolean hasNext() {
        return this.o0000OO0.hasNext();
    }

    public final Object next() {
        return ((Map.Entry) this.o0000OO0.next()).getValue();
    }
}
