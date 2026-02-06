package com.google.common.collect;

import com.google.common.base.R7N8DF4OVS;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import oOOO0O0O.o0Ooo.C5270o000o0Oo;

public final class o000000O extends C5270o000o0Oo {
    public final /* synthetic */ o00000O0 o0000OO;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public o000000O(o00000O0 o00000o0) {
        super(0);
        this.o0000OO = o00000o0;
    }

    public final void clear() {
        this.o0000OO.R7N8DF4OVS(R7N8DF4OVS.Wja3o2vx62());
    }

    public final boolean contains(Object obj) {
        if (!(obj instanceof Map.Entry)) {
            return false;
        }
        Map.Entry entry = (Map.Entry) obj;
        o00000O0 o00000o0 = this.o0000OO;
        return o00000o0.o0000OO.containsMapping(entry.getKey(), o00000o0.o0000OO0, entry.getValue());
    }

    public final boolean isEmpty() {
        o00000O0 o00000o0 = this.o0000OO;
        return !o00000o0.o0000OO.containsColumn(o00000o0.o0000OO0);
    }

    public final Iterator iterator() {
        return new C4935o000000o(this.o0000OO);
    }

    public final boolean remove(Object obj) {
        if (!(obj instanceof Map.Entry)) {
            return false;
        }
        Map.Entry entry = (Map.Entry) obj;
        o00000O0 o00000o0 = this.o0000OO;
        return o00000o0.o0000OO.removeMapping(entry.getKey(), o00000o0.o0000OO0, entry.getValue());
    }

    public final boolean retainAll(Collection collection) {
        return this.o0000OO.R7N8DF4OVS(R7N8DF4OVS.SJowARcXwM(R7N8DF4OVS.R7N8DF4OVS(collection)));
    }

    public final int size() {
        o00000O0 o00000o0 = this.o0000OO;
        int i = 0;
        for (Map<C, V> containsKey : o00000o0.o0000OO.backingMap.values()) {
            if (containsKey.containsKey(o00000o0.o0000OO0)) {
                i++;
            }
        }
        return i;
    }
}
