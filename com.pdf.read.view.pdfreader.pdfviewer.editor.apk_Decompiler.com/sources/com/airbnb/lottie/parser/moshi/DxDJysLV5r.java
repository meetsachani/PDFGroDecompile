package com.airbnb.lottie.parser.moshi;

import java.util.AbstractSet;
import java.util.Iterator;
import oOOO0O0O.o00oo.C3213DxDJysLV5r;

public final class DxDJysLV5r extends AbstractSet {
    public final /* synthetic */ LinkedHashTreeMap o0000OO0;

    public DxDJysLV5r(LinkedHashTreeMap linkedHashTreeMap) {
        this.o0000OO0 = linkedHashTreeMap;
    }

    public final void clear() {
        this.o0000OO0.clear();
    }

    public final boolean contains(Object obj) {
        return this.o0000OO0.containsKey(obj);
    }

    public final Iterator iterator() {
        return new C3213DxDJysLV5r(this.o0000OO0, 1);
    }

    public final boolean remove(Object obj) {
        return this.o0000OO0.removeInternalByKey(obj) != null;
    }

    public final int size() {
        return this.o0000OO0.size;
    }
}
