package com.google.common.collect;

import java.util.AbstractSet;
import java.util.Iterator;
import oOOO0O0O.o0Ooo.o0000OO0;

/* renamed from: com.google.common.collect.Ooooo00  reason: case insensitive filesystem */
public final class C4926Ooooo00 extends AbstractSet {
    public final /* synthetic */ MapMakerInternalMap o0000OO;
    public final /* synthetic */ int o0000OO0;

    public /* synthetic */ C4926Ooooo00(MapMakerInternalMap mapMakerInternalMap, int i) {
        this.o0000OO0 = i;
        this.o0000OO = mapMakerInternalMap;
    }

    public final void clear() {
        switch (this.o0000OO0) {
            case 0:
                this.o0000OO.clear();
                return;
            default:
                this.o0000OO.clear();
                return;
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:6:0x0012, code lost:
        r4 = (java.util.Map.Entry) r4;
        r0 = r4.getKey();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:8:0x001b, code lost:
        r2 = r3.o0000OO;
        r0 = r2.get(r0);
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean contains(java.lang.Object r4) {
        /*
            r3 = this;
            int r0 = r3.o0000OO0
            switch(r0) {
                case 0: goto L_0x000c;
                default: goto L_0x0005;
            }
        L_0x0005:
            com.google.common.collect.MapMakerInternalMap r0 = r3.o0000OO
            boolean r4 = r0.containsKey(r4)
            return r4
        L_0x000c:
            boolean r0 = r4 instanceof java.util.Map.Entry
            r1 = 0
            if (r0 != 0) goto L_0x0012
            goto L_0x0032
        L_0x0012:
            java.util.Map$Entry r4 = (java.util.Map.Entry) r4
            java.lang.Object r0 = r4.getKey()
            if (r0 != 0) goto L_0x001b
            goto L_0x0032
        L_0x001b:
            com.google.common.collect.MapMakerInternalMap r2 = r3.o0000OO
            java.lang.Object r0 = r2.get(r0)
            if (r0 == 0) goto L_0x0032
            com.google.common.base.DxDJysLV5r r2 = r2.valueEquivalence()
            java.lang.Object r4 = r4.getValue()
            boolean r4 = r2.equivalent(r4, r0)
            if (r4 == 0) goto L_0x0032
            r1 = 1
        L_0x0032:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.common.collect.C4926Ooooo00.contains(java.lang.Object):boolean");
    }

    public final boolean isEmpty() {
        switch (this.o0000OO0) {
            case 0:
                return this.o0000OO.isEmpty();
            default:
                return this.o0000OO.isEmpty();
        }
    }

    public final Iterator iterator() {
        switch (this.o0000OO0) {
            case 0:
                return new o0000OO0(this.o0000OO, 0);
            default:
                return new o0000OO0(this.o0000OO, 1);
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:8:0x0017, code lost:
        r4 = (java.util.Map.Entry) r4;
        r0 = r4.getKey();
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean remove(java.lang.Object r4) {
        /*
            r3 = this;
            int r0 = r3.o0000OO0
            switch(r0) {
                case 0: goto L_0x0011;
                default: goto L_0x0005;
            }
        L_0x0005:
            com.google.common.collect.MapMakerInternalMap r0 = r3.o0000OO
            java.lang.Object r4 = r0.remove(r4)
            if (r4 == 0) goto L_0x000f
            r4 = 1
            goto L_0x0010
        L_0x000f:
            r4 = 0
        L_0x0010:
            return r4
        L_0x0011:
            boolean r0 = r4 instanceof java.util.Map.Entry
            r1 = 0
            if (r0 != 0) goto L_0x0017
            goto L_0x002c
        L_0x0017:
            java.util.Map$Entry r4 = (java.util.Map.Entry) r4
            java.lang.Object r0 = r4.getKey()
            if (r0 == 0) goto L_0x002c
            com.google.common.collect.MapMakerInternalMap r2 = r3.o0000OO
            java.lang.Object r4 = r4.getValue()
            boolean r4 = r2.remove(r0, r4)
            if (r4 == 0) goto L_0x002c
            r1 = 1
        L_0x002c:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.common.collect.C4926Ooooo00.remove(java.lang.Object):boolean");
    }

    public final int size() {
        switch (this.o0000OO0) {
            case 0:
                return this.o0000OO.size();
            default:
                return this.o0000OO.size();
        }
    }

    public final Object[] toArray() {
        return MapMakerInternalMap.toArrayList(this).toArray();
    }

    public final Object[] toArray(Object[] objArr) {
        return MapMakerInternalMap.toArrayList(this).toArray(objArr);
    }
}
