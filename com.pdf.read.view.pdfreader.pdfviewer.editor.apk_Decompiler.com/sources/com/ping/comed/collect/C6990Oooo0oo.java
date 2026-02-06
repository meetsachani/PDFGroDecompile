package com.ping.comed.collect;

import java.util.AbstractSet;
import java.util.Iterator;
import oOOO0O0O.oOo00Oo0.C9768OooO0o0;
import oOOO0O0O.oOo00Oo0.C9819o00000oO;

/* renamed from: com.ping.comed.collect.Oooo0oo  reason: case insensitive filesystem */
public final class C6990Oooo0oo extends AbstractSet {
    public final /* synthetic */ Object o0000OO;
    public final /* synthetic */ int o0000OO0;

    public /* synthetic */ C6990Oooo0oo(Object obj, int i) {
        this.o0000OO0 = i;
        this.o0000OO = obj;
    }

    public final void clear() {
        switch (this.o0000OO0) {
            case 0:
                ((MapMakerInternalMap) this.o0000OO).clear();
                return;
            case 1:
                ((MapMakerInternalMap) this.o0000OO).clear();
                return;
            default:
                ((C9768OooO0o0) this.o0000OO).clear();
                return;
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:17:0x004d, code lost:
        r5 = (java.util.Map.Entry) r5;
        r0 = r5.getKey();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:19:0x0056, code lost:
        r2 = (com.ping.comed.collect.MapMakerInternalMap) r4.o0000OO;
        r0 = r2.get(r0);
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean contains(java.lang.Object r5) {
        /*
            r4 = this;
            int r0 = r4.o0000OO0
            switch(r0) {
                case 0: goto L_0x0047;
                case 1: goto L_0x003e;
                default: goto L_0x0005;
            }
        L_0x0005:
            boolean r0 = r5 instanceof oOOO0O0O.oOo00Oo0.o000OOo0
            r1 = 0
            if (r0 == 0) goto L_0x003d
            oOOO0O0O.oOo00Oo0.o000OOo0 r5 = (oOOO0O0O.oOo00Oo0.o000OOo0) r5
            java.lang.Object r0 = r4.o0000OO
            oOOO0O0O.oOo00Oo0.OooO0o0 r0 = (oOOO0O0O.oOo00Oo0.C9768OooO0o0) r0
            java.util.Map r0 = r0.rowMap()
            java.lang.Object r2 = r5.getRowKey()
            java.lang.Object r0 = com.ping.comed.collect.C6997OoooOOo.SJowARcXwM(r2, r0)
            java.util.Map r0 = (java.util.Map) r0
            if (r0 == 0) goto L_0x003d
            java.util.Set r0 = r0.entrySet()
            java.lang.Object r2 = r5.getColumnKey()
            java.lang.Object r5 = r5.getValue()
            com.ping.comed.collect.ImmutableEntry r3 = new com.ping.comed.collect.ImmutableEntry
            r3.<init>(r2, r5)
            r0.getClass()
            boolean r5 = r0.contains(r3)     // Catch:{ ClassCastException | NullPointerException -> 0x0039 }
            goto L_0x003a
        L_0x0039:
            r5 = r1
        L_0x003a:
            if (r5 == 0) goto L_0x003d
            r1 = 1
        L_0x003d:
            return r1
        L_0x003e:
            java.lang.Object r0 = r4.o0000OO
            com.ping.comed.collect.MapMakerInternalMap r0 = (com.ping.comed.collect.MapMakerInternalMap) r0
            boolean r5 = r0.containsKey(r5)
            return r5
        L_0x0047:
            boolean r0 = r5 instanceof java.util.Map.Entry
            r1 = 0
            if (r0 != 0) goto L_0x004d
            goto L_0x006d
        L_0x004d:
            java.util.Map$Entry r5 = (java.util.Map.Entry) r5
            java.lang.Object r0 = r5.getKey()
            if (r0 != 0) goto L_0x0056
            goto L_0x006d
        L_0x0056:
            java.lang.Object r2 = r4.o0000OO
            com.ping.comed.collect.MapMakerInternalMap r2 = (com.ping.comed.collect.MapMakerInternalMap) r2
            java.lang.Object r0 = r2.get(r0)
            if (r0 == 0) goto L_0x006d
            com.ping.comed.base.DxDJysLV5r r2 = r2.valueEquivalence
            java.lang.Object r5 = r5.getValue()
            boolean r5 = r2.equivalent(r5, r0)
            if (r5 == 0) goto L_0x006d
            r1 = 1
        L_0x006d:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ping.comed.collect.C6990Oooo0oo.contains(java.lang.Object):boolean");
    }

    public boolean isEmpty() {
        switch (this.o0000OO0) {
            case 0:
                return ((MapMakerInternalMap) this.o0000OO).isEmpty();
            case 1:
                return ((MapMakerInternalMap) this.o0000OO).isEmpty();
            default:
                return super.isEmpty();
        }
    }

    public final Iterator iterator() {
        switch (this.o0000OO0) {
            case 0:
                return new C9819o00000oO((MapMakerInternalMap) this.o0000OO, 0);
            case 1:
                return new C9819o00000oO((MapMakerInternalMap) this.o0000OO, 1);
            default:
                return ((C9768OooO0o0) this.o0000OO).cellIterator();
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:19:0x0052, code lost:
        r5 = (java.util.Map.Entry) r5;
        r0 = r5.getKey();
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean remove(java.lang.Object r5) {
        /*
            r4 = this;
            int r0 = r4.o0000OO0
            switch(r0) {
                case 0: goto L_0x004c;
                case 1: goto L_0x003e;
                default: goto L_0x0005;
            }
        L_0x0005:
            boolean r0 = r5 instanceof oOOO0O0O.oOo00Oo0.o000OOo0
            r1 = 0
            if (r0 == 0) goto L_0x003d
            oOOO0O0O.oOo00Oo0.o000OOo0 r5 = (oOOO0O0O.oOo00Oo0.o000OOo0) r5
            java.lang.Object r0 = r4.o0000OO
            oOOO0O0O.oOo00Oo0.OooO0o0 r0 = (oOOO0O0O.oOo00Oo0.C9768OooO0o0) r0
            java.util.Map r0 = r0.rowMap()
            java.lang.Object r2 = r5.getRowKey()
            java.lang.Object r0 = com.ping.comed.collect.C6997OoooOOo.SJowARcXwM(r2, r0)
            java.util.Map r0 = (java.util.Map) r0
            if (r0 == 0) goto L_0x003d
            java.util.Set r0 = r0.entrySet()
            java.lang.Object r2 = r5.getColumnKey()
            java.lang.Object r5 = r5.getValue()
            com.ping.comed.collect.ImmutableEntry r3 = new com.ping.comed.collect.ImmutableEntry
            r3.<init>(r2, r5)
            r0.getClass()
            boolean r5 = r0.remove(r3)     // Catch:{ ClassCastException | NullPointerException -> 0x0039 }
            goto L_0x003a
        L_0x0039:
            r5 = r1
        L_0x003a:
            if (r5 == 0) goto L_0x003d
            r1 = 1
        L_0x003d:
            return r1
        L_0x003e:
            java.lang.Object r0 = r4.o0000OO
            com.ping.comed.collect.MapMakerInternalMap r0 = (com.ping.comed.collect.MapMakerInternalMap) r0
            java.lang.Object r5 = r0.remove(r5)
            if (r5 == 0) goto L_0x004a
            r5 = 1
            goto L_0x004b
        L_0x004a:
            r5 = 0
        L_0x004b:
            return r5
        L_0x004c:
            boolean r0 = r5 instanceof java.util.Map.Entry
            r1 = 0
            if (r0 != 0) goto L_0x0052
            goto L_0x0069
        L_0x0052:
            java.util.Map$Entry r5 = (java.util.Map.Entry) r5
            java.lang.Object r0 = r5.getKey()
            if (r0 == 0) goto L_0x0069
            java.lang.Object r2 = r4.o0000OO
            com.ping.comed.collect.MapMakerInternalMap r2 = (com.ping.comed.collect.MapMakerInternalMap) r2
            java.lang.Object r5 = r5.getValue()
            boolean r5 = r2.remove(r0, r5)
            if (r5 == 0) goto L_0x0069
            r1 = 1
        L_0x0069:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ping.comed.collect.C6990Oooo0oo.remove(java.lang.Object):boolean");
    }

    public final int size() {
        switch (this.o0000OO0) {
            case 0:
                return ((MapMakerInternalMap) this.o0000OO).size();
            case 1:
                return ((MapMakerInternalMap) this.o0000OO).size();
            default:
                return ((C9768OooO0o0) this.o0000OO).size();
        }
    }
}
