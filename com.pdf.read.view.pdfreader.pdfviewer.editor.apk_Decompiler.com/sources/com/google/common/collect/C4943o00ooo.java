package com.google.common.collect;

import java.util.Map;
import oOOO0O0O.o0Ooo.C5170DxDJysLV5r;

/* renamed from: com.google.common.collect.o00ooo  reason: case insensitive filesystem */
public final class C4943o00ooo extends C5170DxDJysLV5r {
    public Object o0000OO;
    public final Object o0000OO0;
    public final /* synthetic */ MapMakerInternalMap o0000OOO;

    public C4943o00ooo(MapMakerInternalMap mapMakerInternalMap, Object obj, Object obj2) {
        this.o0000OOO = mapMakerInternalMap;
        this.o0000OO0 = obj;
        this.o0000OO = obj2;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof Map.Entry)) {
            return false;
        }
        Map.Entry entry = (Map.Entry) obj;
        return this.o0000OO0.equals(entry.getKey()) && this.o0000OO.equals(entry.getValue());
    }

    public final Object getKey() {
        return this.o0000OO0;
    }

    public final Object getValue() {
        return this.o0000OO;
    }

    public final int hashCode() {
        return this.o0000OO0.hashCode() ^ this.o0000OO.hashCode();
    }

    public final Object setValue(Object obj) {
        Object put = this.o0000OOO.put(this.o0000OO0, obj);
        this.o0000OO = obj;
        return put;
    }
}
