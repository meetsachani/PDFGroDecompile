package com.ping.comed.collect;

import java.util.Map;
import oOOO0O0O.oOo00Oo0.BsUTWEAMAI;

/* renamed from: com.ping.comed.collect.OoooOO0  reason: case insensitive filesystem */
public final class C6995OoooOO0 extends BsUTWEAMAI {
    public final /* synthetic */ MapMakerInternalMap o0000OO;
    public final Object o0000OO0;
    public Object o0000OOO;

    public C6995OoooOO0(MapMakerInternalMap mapMakerInternalMap, Object obj, Object obj2) {
        this.o0000OO = mapMakerInternalMap;
        this.o0000OO0 = obj;
        this.o0000OOO = obj2;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof Map.Entry) {
            Map.Entry entry = (Map.Entry) obj;
            return this.o0000OO0.equals(entry.getKey()) && this.o0000OOO.equals(entry.getValue());
        }
    }

    public final Object getKey() {
        return this.o0000OO0;
    }

    public final Object getValue() {
        return this.o0000OOO;
    }

    public final int hashCode() {
        return this.o0000OO0.hashCode() ^ this.o0000OOO.hashCode();
    }

    public final Object setValue(Object obj) {
        Object put = this.o0000OO.put(this.o0000OO0, obj);
        this.o0000OOO = obj;
        return put;
    }
}
