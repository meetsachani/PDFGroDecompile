package com.airbnb.lottie.parser.moshi;

import java.util.AbstractSet;
import java.util.Iterator;
import java.util.Map;
import oOOO0O0O.o00oo.C3213DxDJysLV5r;

public final class eyd3OXAZgV extends AbstractSet {
    public final /* synthetic */ LinkedHashTreeMap o0000OO0;

    public eyd3OXAZgV(LinkedHashTreeMap linkedHashTreeMap) {
        this.o0000OO0 = linkedHashTreeMap;
    }

    public final void clear() {
        this.o0000OO0.clear();
    }

    public final boolean contains(Object obj) {
        return (obj instanceof Map.Entry) && this.o0000OO0.findByEntry((Map.Entry) obj) != null;
    }

    public final Iterator iterator() {
        return new C3213DxDJysLV5r(this.o0000OO0, 0);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:3:0x0006, code lost:
        r0 = r2.o0000OO0;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean remove(java.lang.Object r3) {
        /*
            r2 = this;
            boolean r0 = r3 instanceof java.util.Map.Entry
            r1 = 0
            if (r0 != 0) goto L_0x0006
            return r1
        L_0x0006:
            java.util.Map$Entry r3 = (java.util.Map.Entry) r3
            com.airbnb.lottie.parser.moshi.LinkedHashTreeMap r0 = r2.o0000OO0
            oOOO0O0O.o00oo.BsUTWEAMAI r3 = r0.findByEntry(r3)
            if (r3 != 0) goto L_0x0011
            return r1
        L_0x0011:
            r1 = 1
            r0.removeInternal(r3, r1)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.airbnb.lottie.parser.moshi.eyd3OXAZgV.remove(java.lang.Object):boolean");
    }

    public final int size() {
        return this.o0000OO0.size;
    }
}
