package com.google.common.collect;

import com.google.common.collect.MapMakerInternalMap;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.atomic.AtomicInteger;

public final class o0OOO0o extends o0Oo0oo {
    private final AtomicInteger counter = new AtomicInteger(0);
    private final ConcurrentMap<Object, Integer> uids;

    public o0OOO0o() {
        C4925OoooOoo ooooOoo = new C4925OoooOoo();
        ooooOoo.DxDJysLV5r(MapMakerInternalMap.Strength.WEAK);
        this.uids = ooooOoo.eyd3OXAZgV();
    }

    /* JADX WARNING: Code restructure failed: missing block: B:14:0x0025, code lost:
        r0 = java.lang.Integer.valueOf(r4.counter.getAndIncrement());
     */
    /* JADX WARNING: Code restructure failed: missing block: B:19:0x0044, code lost:
        r5 = java.lang.Integer.valueOf(r4.counter.getAndIncrement());
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final int compare(java.lang.Object r5, java.lang.Object r6) {
        /*
            r4 = this;
            if (r5 != r6) goto L_0x0004
            r5 = 0
            return r5
        L_0x0004:
            r0 = -1
            if (r5 != 0) goto L_0x0008
            return r0
        L_0x0008:
            r1 = 1
            if (r6 != 0) goto L_0x000c
            return r1
        L_0x000c:
            int r2 = java.lang.System.identityHashCode(r5)
            int r3 = java.lang.System.identityHashCode(r6)
            if (r2 == r3) goto L_0x001b
            if (r2 >= r3) goto L_0x0019
            goto L_0x001a
        L_0x0019:
            r0 = r1
        L_0x001a:
            return r0
        L_0x001b:
            java.util.concurrent.ConcurrentMap<java.lang.Object, java.lang.Integer> r0 = r4.uids
            java.lang.Object r0 = r0.get(r5)
            java.lang.Integer r0 = (java.lang.Integer) r0
            if (r0 != 0) goto L_0x003a
            java.util.concurrent.atomic.AtomicInteger r0 = r4.counter
            int r0 = r0.getAndIncrement()
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            java.util.concurrent.ConcurrentMap<java.lang.Object, java.lang.Integer> r1 = r4.uids
            java.lang.Object r5 = r1.putIfAbsent(r5, r0)
            java.lang.Integer r5 = (java.lang.Integer) r5
            if (r5 == 0) goto L_0x003a
            r0 = r5
        L_0x003a:
            java.util.concurrent.ConcurrentMap<java.lang.Object, java.lang.Integer> r5 = r4.uids
            java.lang.Object r5 = r5.get(r6)
            java.lang.Integer r5 = (java.lang.Integer) r5
            if (r5 != 0) goto L_0x0059
            java.util.concurrent.atomic.AtomicInteger r5 = r4.counter
            int r5 = r5.getAndIncrement()
            java.lang.Integer r5 = java.lang.Integer.valueOf(r5)
            java.util.concurrent.ConcurrentMap<java.lang.Object, java.lang.Integer> r1 = r4.uids
            java.lang.Object r6 = r1.putIfAbsent(r6, r5)
            java.lang.Integer r6 = (java.lang.Integer) r6
            if (r6 == 0) goto L_0x0059
            r5 = r6
        L_0x0059:
            int r5 = r0.compareTo(r5)
            if (r5 == 0) goto L_0x0060
            return r5
        L_0x0060:
            java.lang.AssertionError r5 = new java.lang.AssertionError
            r5.<init>()
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.common.collect.o0OOO0o.compare(java.lang.Object, java.lang.Object):int");
    }

    public final String toString() {
        return "Ordering.arbitrary()";
    }
}
