package oOOO0O0O.oO0oOo00;

import java.util.Iterator;
import java.util.NoSuchElementException;
import oOOO0O0O.o0ooO00o.C6676OooO0o;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0o.C8271HISPj7KHQ7;
import oOOO0O0O.oO0oOOoO.C8302SJowARcXwM;

public final class DxDJysLV5r implements Iterator, C8271HISPj7KHQ7 {
    private int counter;
    private int currentStartIndex;
    private C8302SJowARcXwM nextItem;
    private int nextSearchIndex;
    private int nextState = -1;
    public final /* synthetic */ BsUTWEAMAI o0000OO0;

    public DxDJysLV5r(BsUTWEAMAI bsUTWEAMAI) {
        this.o0000OO0 = bsUTWEAMAI;
        int OoooO00 = C6676OooO0o.OoooO00(bsUTWEAMAI.startIndex, 0, bsUTWEAMAI.input.length());
        this.currentStartIndex = OoooO00;
        this.nextSearchIndex = OoooO00;
    }

    /* JADX WARNING: type inference failed for: r1v1, types: [oOOO0O0O.oO0oOOoO.SJowARcXwM, oOOO0O0O.oO0oOOoO.R7N8DF4OVS] */
    /* JADX WARNING: type inference failed for: r1v4, types: [oOOO0O0O.oO0oOOoO.SJowARcXwM, oOOO0O0O.oO0oOOoO.R7N8DF4OVS] */
    /* JADX WARNING: Code restructure failed: missing block: B:6:0x001f, code lost:
        if (r2 < r0.limit) goto L_0x0021;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void HISPj7KHQ7() {
        /*
            r7 = this;
            int r0 = r7.nextSearchIndex
            r1 = 0
            if (r0 >= 0) goto L_0x000c
            r7.nextState = r1
            r0 = 0
            r7.nextItem = r0
            goto L_0x0092
        L_0x000c:
            oOOO0O0O.oO0oOo00.BsUTWEAMAI r0 = r7.o0000OO0
            int r2 = r0.limit
            r3 = -1
            r4 = 1
            if (r2 <= 0) goto L_0x0021
            int r2 = r7.counter
            int r2 = r2 + r4
            r7.counter = r2
            int r5 = r0.limit
            if (r2 >= r5) goto L_0x002d
        L_0x0021:
            int r2 = r7.nextSearchIndex
            java.lang.CharSequence r5 = r0.input
            int r5 = r5.length()
            if (r2 <= r5) goto L_0x0041
        L_0x002d:
            oOOO0O0O.oO0oOOoO.SJowARcXwM r1 = new oOOO0O0O.oO0oOOoO.SJowARcXwM
            int r2 = r7.currentStartIndex
            java.lang.CharSequence r0 = r0.input
            int r0 = oOOO0O0O.oO0oOo00.OooOO0.o00000(r0)
            r1.<init>(r2, r0, r4)
            r7.nextItem = r1
            r7.nextSearchIndex = r3
            goto L_0x0090
        L_0x0041:
            kotlin.jvm.functions.Function2 r2 = r0.getNextMatch
            java.lang.CharSequence r5 = r0.input
            int r6 = r7.nextSearchIndex
            java.lang.Integer r6 = java.lang.Integer.valueOf(r6)
            java.lang.Object r2 = r2.invoke(r5, r6)
            kotlin.Pair r2 = (kotlin.Pair) r2
            if (r2 != 0) goto L_0x006b
            oOOO0O0O.oO0oOOoO.SJowARcXwM r1 = new oOOO0O0O.oO0oOOoO.SJowARcXwM
            int r2 = r7.currentStartIndex
            java.lang.CharSequence r0 = r0.input
            int r0 = oOOO0O0O.oO0oOo00.OooOO0.o00000(r0)
            r1.<init>(r2, r0, r4)
            r7.nextItem = r1
            r7.nextSearchIndex = r3
            goto L_0x0090
        L_0x006b:
            java.lang.Object r0 = r2.component1()
            java.lang.Number r0 = (java.lang.Number) r0
            int r0 = r0.intValue()
            java.lang.Object r2 = r2.component2()
            java.lang.Number r2 = (java.lang.Number) r2
            int r2 = r2.intValue()
            int r3 = r7.currentStartIndex
            oOOO0O0O.oO0oOOoO.SJowARcXwM r3 = oOOO0O0O.o0ooO00o.C6676OooO0o.o0000oo(r3, r0)
            r7.nextItem = r3
            int r0 = r0 + r2
            r7.currentStartIndex = r0
            if (r2 != 0) goto L_0x008d
            r1 = r4
        L_0x008d:
            int r0 = r0 + r1
            r7.nextSearchIndex = r0
        L_0x0090:
            r7.nextState = r4
        L_0x0092:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.oO0oOo00.DxDJysLV5r.HISPj7KHQ7():void");
    }

    public final boolean hasNext() {
        if (this.nextState == -1) {
            HISPj7KHQ7();
        }
        return this.nextState == 1;
    }

    public final Object next() {
        if (this.nextState == -1) {
            HISPj7KHQ7();
        }
        if (this.nextState != 0) {
            C8302SJowARcXwM sJowARcXwM = this.nextItem;
            C8255OooO0o0.OooOO0O(sJowARcXwM, "null cannot be cast to non-null type kotlin.ranges.IntRange");
            this.nextItem = null;
            this.nextState = -1;
            return sJowARcXwM;
        }
        throw new NoSuchElementException();
    }

    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
