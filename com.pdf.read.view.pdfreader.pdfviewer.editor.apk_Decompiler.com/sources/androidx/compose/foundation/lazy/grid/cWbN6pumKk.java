package androidx.compose.foundation.lazy.grid;

import java.util.ArrayList;
import java.util.List;
import kotlin.collections.EmptyList;
import oOOO0O0O.Oooooo.C1015eyd3OXAZgV;
import oOOO0O0O.Oooooo.OooO;
import oOOO0O0O.Oooooo.OooOO0;
import oOOO0O0O.oO0oO0.OooOO0O;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

public final class cWbN6pumKk {
    private final ArrayList<OooO> buckets;
    private final List<Integer> cachedBucket = new ArrayList();
    private int cachedBucketIndex = -1;
    private final eyd3OXAZgV itemsSnapshot;
    private int lastLineIndex;
    private int lastLineStartItemIndex;
    private int lastLineStartKnownSpan;
    private List<C1015eyd3OXAZgV> previousDefaultSpans = EmptyList.INSTANCE;
    private int slotsPerLine;

    public cWbN6pumKk(eyd3OXAZgV eyd3oxazgv) {
        C8255OooO0o0.OooOOO0(eyd3oxazgv, "itemsSnapshot");
        this.itemsSnapshot = eyd3oxazgv;
        ArrayList<OooO> arrayList = new ArrayList<>();
        arrayList.add(new OooO(0, 0));
        this.buckets = arrayList;
    }

    public final void BsUTWEAMAI(int i, int i2) {
        eyd3OXAZgV eyd3oxazgv = this.itemsSnapshot;
        OooOO0.HISPj7KHQ7(i2);
        OooOO0.Wja3o2vx62(this.slotsPerLine);
        eyd3oxazgv.cWbN6pumKk(i);
        throw null;
    }

    public final void DxDJysLV5r(int i) {
        if (i != this.slotsPerLine) {
            this.slotsPerLine = i;
            this.buckets.clear();
            this.buckets.add(new OooO(0, 0));
            this.lastLineIndex = 0;
            this.lastLineStartItemIndex = 0;
            this.cachedBucketIndex = -1;
            this.cachedBucket.clear();
        }
    }

    public final int HISPj7KHQ7() {
        return ((int) Math.sqrt((((double) this.itemsSnapshot.DxDJysLV5r()) * 1.0d) / ((double) this.slotsPerLine))) + 1;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:29:0x00a8, code lost:
        if (r7 < r6) goto L_0x00ac;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final oOOO0O0O.Oooooo.OooOO0O Wja3o2vx62(int r10) {
        /*
            r9 = this;
            androidx.compose.foundation.lazy.grid.eyd3OXAZgV r0 = r9.itemsSnapshot
            boolean r0 = r0.eyd3OXAZgV()
            r1 = 1
            r2 = 0
            if (r0 != 0) goto L_0x0041
            int r0 = r9.slotsPerLine
            int r10 = r10 * r0
            oOOO0O0O.Oooooo.OooOO0O r3 = new oOOO0O0O.Oooooo.OooOO0O
            androidx.compose.foundation.lazy.grid.eyd3OXAZgV r4 = r9.itemsSnapshot
            int r4 = r4.DxDJysLV5r()
            int r4 = r4 - r10
            if (r0 <= r4) goto L_0x0019
            r0 = r4
        L_0x0019:
            if (r0 >= 0) goto L_0x001c
            r0 = r2
        L_0x001c:
            java.util.List<oOOO0O0O.Oooooo.eyd3OXAZgV> r4 = r9.previousDefaultSpans
            int r4 = r4.size()
            if (r0 != r4) goto L_0x0027
            java.util.List<oOOO0O0O.Oooooo.eyd3OXAZgV> r0 = r9.previousDefaultSpans
            goto L_0x003d
        L_0x0027:
            java.util.ArrayList r4 = new java.util.ArrayList
            r4.<init>(r0)
        L_0x002c:
            if (r2 >= r0) goto L_0x003a
            long r5 = (long) r1
            oOOO0O0O.Oooooo.eyd3OXAZgV r7 = new oOOO0O0O.Oooooo.eyd3OXAZgV
            r7.<init>(r5)
            r4.add(r7)
            int r2 = r2 + 1
            goto L_0x002c
        L_0x003a:
            r9.previousDefaultSpans = r4
            r0 = r4
        L_0x003d:
            r3.<init>(r10, r0)
            return r3
        L_0x0041:
            int r0 = r9.HISPj7KHQ7()
            int r0 = r10 / r0
            java.util.ArrayList<oOOO0O0O.Oooooo.OooO> r3 = r9.buckets
            int r3 = r3.size()
            int r3 = r3 - r1
            int r0 = java.lang.Math.min(r0, r3)
            int r3 = r9.HISPj7KHQ7()
            int r3 = r3 * r0
            java.util.ArrayList<oOOO0O0O.Oooooo.OooO> r4 = r9.buckets
            java.lang.Object r4 = r4.get(r0)
            oOOO0O0O.Oooooo.OooO r4 = (oOOO0O0O.Oooooo.OooO) r4
            int r4 = r4.HISPj7KHQ7()
            java.util.ArrayList<oOOO0O0O.Oooooo.OooO> r5 = r9.buckets
            java.lang.Object r5 = r5.get(r0)
            oOOO0O0O.Oooooo.OooO r5 = (oOOO0O0O.Oooooo.OooO) r5
            int r5 = r5.Wja3o2vx62()
            int r6 = r9.lastLineIndex
            if (r3 > r6) goto L_0x007b
            if (r6 > r10) goto L_0x007b
            int r4 = r9.lastLineStartItemIndex
            int r5 = r9.lastLineStartKnownSpan
            r3 = r6
            goto L_0x0097
        L_0x007b:
            int r6 = r9.cachedBucketIndex
            if (r0 != r6) goto L_0x0097
            int r6 = r10 - r3
            java.util.List<java.lang.Integer> r7 = r9.cachedBucket
            int r7 = r7.size()
            if (r6 >= r7) goto L_0x0097
            java.util.List<java.lang.Integer> r3 = r9.cachedBucket
            java.lang.Object r3 = r3.get(r6)
            java.lang.Number r3 = (java.lang.Number) r3
            int r4 = r3.intValue()
            r3 = r10
            r5 = r2
        L_0x0097:
            int r6 = r9.HISPj7KHQ7()
            int r6 = r3 % r6
            if (r6 != 0) goto L_0x00ab
            int r6 = r9.HISPj7KHQ7()
            int r7 = r10 - r3
            r8 = 2
            if (r8 > r7) goto L_0x00ab
            if (r7 >= r6) goto L_0x00ab
            goto L_0x00ac
        L_0x00ab:
            r1 = r2
        L_0x00ac:
            if (r1 == 0) goto L_0x00b5
            r9.cachedBucketIndex = r0
            java.util.List<java.lang.Integer> r0 = r9.cachedBucket
            r0.clear()
        L_0x00b5:
            java.lang.String r0 = "Check failed."
            if (r3 > r10) goto L_0x015e
        L_0x00b9:
            r6 = 0
            if (r3 >= r10) goto L_0x0124
            androidx.compose.foundation.lazy.grid.eyd3OXAZgV r7 = r9.itemsSnapshot
            int r7 = r7.DxDJysLV5r()
            if (r4 >= r7) goto L_0x0124
            if (r1 == 0) goto L_0x00cf
            java.util.List<java.lang.Integer> r7 = r9.cachedBucket
            java.lang.Integer r8 = java.lang.Integer.valueOf(r4)
            r7.add(r8)
        L_0x00cf:
            r7 = r2
        L_0x00d0:
            int r8 = r9.slotsPerLine
            if (r7 >= r8) goto L_0x00ef
            androidx.compose.foundation.lazy.grid.eyd3OXAZgV r8 = r9.itemsSnapshot
            int r8 = r8.DxDJysLV5r()
            if (r4 >= r8) goto L_0x00ef
            if (r5 == 0) goto L_0x00e8
            int r7 = r7 + r5
            int r8 = r9.slotsPerLine
            if (r7 <= r8) goto L_0x00e4
            goto L_0x00ef
        L_0x00e4:
            int r4 = r4 + 1
            r5 = r2
            goto L_0x00d0
        L_0x00e8:
            int r10 = r9.slotsPerLine
            int r10 = r10 - r7
            r9.BsUTWEAMAI(r4, r10)
            throw r6
        L_0x00ef:
            int r3 = r3 + 1
            int r6 = r9.HISPj7KHQ7()
            int r6 = r3 % r6
            if (r6 != 0) goto L_0x00b9
            androidx.compose.foundation.lazy.grid.eyd3OXAZgV r6 = r9.itemsSnapshot
            int r6 = r6.DxDJysLV5r()
            if (r4 >= r6) goto L_0x00b9
            int r6 = r9.HISPj7KHQ7()
            int r6 = r3 / r6
            java.util.ArrayList<oOOO0O0O.Oooooo.OooO> r7 = r9.buckets
            int r7 = r7.size()
            if (r7 != r6) goto L_0x011a
            java.util.ArrayList<oOOO0O0O.Oooooo.OooO> r6 = r9.buckets
            oOOO0O0O.Oooooo.OooO r7 = new oOOO0O0O.Oooooo.OooO
            r7.<init>(r4, r5)
            r6.add(r7)
            goto L_0x00b9
        L_0x011a:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r0 = r0.toString()
            r10.<init>(r0)
            throw r10
        L_0x0124:
            r9.lastLineIndex = r10
            r9.lastLineStartItemIndex = r4
            r9.lastLineStartKnownSpan = r5
            java.util.ArrayList r10 = new java.util.ArrayList
            r10.<init>()
            r0 = r2
            r1 = r4
        L_0x0131:
            int r3 = r9.slotsPerLine
            if (r0 >= r3) goto L_0x0158
            androidx.compose.foundation.lazy.grid.eyd3OXAZgV r3 = r9.itemsSnapshot
            int r3 = r3.DxDJysLV5r()
            if (r1 >= r3) goto L_0x0158
            if (r5 == 0) goto L_0x0151
            int r0 = r0 + r5
            int r3 = r9.slotsPerLine
            if (r0 > r3) goto L_0x0158
            int r1 = r1 + 1
            long r7 = (long) r5
            oOOO0O0O.Oooooo.eyd3OXAZgV r3 = new oOOO0O0O.Oooooo.eyd3OXAZgV
            r3.<init>(r7)
            r10.add(r3)
            r5 = r2
            goto L_0x0131
        L_0x0151:
            int r10 = r9.slotsPerLine
            int r10 = r10 - r0
            r9.BsUTWEAMAI(r1, r10)
            throw r6
        L_0x0158:
            oOOO0O0O.Oooooo.OooOO0O r0 = new oOOO0O0O.Oooooo.OooOO0O
            r0.<init>(r4, r10)
            return r0
        L_0x015e:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r0 = r0.toString()
            r10.<init>(r0)
            throw r10
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.lazy.grid.cWbN6pumKk.Wja3o2vx62(int):oOOO0O0O.Oooooo.OooOO0O");
    }

    public final int eyd3OXAZgV(int i) {
        int i2;
        int i3 = 0;
        if (this.itemsSnapshot.DxDJysLV5r() <= 0) {
            return 0;
        }
        if (i >= this.itemsSnapshot.DxDJysLV5r()) {
            throw new IllegalArgumentException("Failed requirement.".toString());
        } else if (!this.itemsSnapshot.eyd3OXAZgV()) {
            return i / this.slotsPerLine;
        } else {
            ArrayList<OooO> arrayList = this.buckets;
            LazyGridSpanLayoutProvider$getLineIndexOfItem$lowerBoundBucket$1 lazyGridSpanLayoutProvider$getLineIndexOfItem$lowerBoundBucket$1 = new LazyGridSpanLayoutProvider$getLineIndexOfItem$lowerBoundBucket$1(i);
            int size = arrayList.size();
            OooOO0O.oo000o(arrayList.size(), 0, size);
            int i4 = size - 1;
            while (true) {
                if (i3 > i4) {
                    i2 = -(i3 + 1);
                    break;
                }
                i2 = (i3 + i4) >>> 1;
                int intValue = ((Number) lazyGridSpanLayoutProvider$getLineIndexOfItem$lowerBoundBucket$1.invoke(arrayList.get(i2))).intValue();
                if (intValue >= 0) {
                    if (intValue <= 0) {
                        break;
                    }
                    i4 = i2 - 1;
                } else {
                    i3 = i2 + 1;
                }
            }
            if (i2 < 0) {
                i2 = (-i2) - 2;
            }
            HISPj7KHQ7();
            int HISPj7KHQ7 = this.buckets.get(i2).HISPj7KHQ7();
            if (HISPj7KHQ7 > i) {
                throw new IllegalArgumentException("Failed requirement.".toString());
            } else if (HISPj7KHQ7 < i) {
                BsUTWEAMAI(HISPj7KHQ7, this.slotsPerLine);
                throw null;
            } else {
                BsUTWEAMAI(i, this.slotsPerLine);
                throw null;
            }
        }
    }
}
