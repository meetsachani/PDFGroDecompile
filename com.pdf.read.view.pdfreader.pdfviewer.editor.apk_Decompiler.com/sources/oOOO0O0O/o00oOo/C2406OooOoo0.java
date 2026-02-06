package oOOO0O0O.o00OoO;

import android.util.SparseIntArray;

/* renamed from: oOOO0O0O.o00OoO.OooOoo0  reason: case insensitive filesystem */
public abstract class C2406OooOoo0 {
    public final SparseIntArray HISPj7KHQ7 = new SparseIntArray();
    public final SparseIntArray Wja3o2vx62 = new SparseIntArray();
    private boolean mCacheSpanGroupIndices = false;
    private boolean mCacheSpanIndices = false;

    public final void DxDJysLV5r() {
        this.HISPj7KHQ7.clear();
    }

    public final int HISPj7KHQ7(int i, int i2) {
        if (!this.mCacheSpanGroupIndices) {
            return eyd3OXAZgV(i, i2);
        }
        SparseIntArray sparseIntArray = this.Wja3o2vx62;
        int i3 = sparseIntArray.get(i, -1);
        if (i3 != -1) {
            return i3;
        }
        int eyd3OXAZgV = eyd3OXAZgV(i, i2);
        sparseIntArray.put(i, eyd3OXAZgV);
        return eyd3OXAZgV;
    }

    public final int Wja3o2vx62(int i, int i2) {
        if (!this.mCacheSpanIndices) {
            return i % i2;
        }
        SparseIntArray sparseIntArray = this.HISPj7KHQ7;
        int i3 = sparseIntArray.get(i, -1);
        if (i3 != -1) {
            return i3;
        }
        int i4 = i % i2;
        sparseIntArray.put(i, i4);
        return i4;
    }

    /* JADX WARNING: Removed duplicated region for block: B:20:0x0048  */
    /* JADX WARNING: Removed duplicated region for block: B:28:0x005b  */
    /* JADX WARNING: Removed duplicated region for block: B:39:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final int eyd3OXAZgV(int r8, int r9) {
        /*
            r7 = this;
            boolean r0 = r7.mCacheSpanGroupIndices
            r1 = 1
            r2 = 0
            if (r0 == 0) goto L_0x0043
            android.util.SparseIntArray r0 = r7.Wja3o2vx62
            int r3 = r0.size()
            int r3 = r3 - r1
            r4 = r2
        L_0x000e:
            if (r4 > r3) goto L_0x0020
            int r5 = r4 + r3
            int r5 = r5 >>> r1
            int r6 = r0.keyAt(r5)
            if (r6 >= r8) goto L_0x001c
            int r4 = r5 + 1
            goto L_0x000e
        L_0x001c:
            int r5 = r5 + -1
            r3 = r5
            goto L_0x000e
        L_0x0020:
            int r4 = r4 - r1
            r3 = -1
            if (r4 < 0) goto L_0x002f
            int r5 = r0.size()
            if (r4 >= r5) goto L_0x002f
            int r4 = r0.keyAt(r4)
            goto L_0x0030
        L_0x002f:
            r4 = r3
        L_0x0030:
            if (r4 == r3) goto L_0x0043
            int r0 = r0.get(r4)
            int r3 = r4 + 1
            int r4 = r7.Wja3o2vx62(r4, r9)
            int r4 = r4 + r1
            if (r4 != r9) goto L_0x0046
            int r0 = r0 + 1
            r4 = r2
            goto L_0x0046
        L_0x0043:
            r0 = r2
            r3 = r0
            r4 = r3
        L_0x0046:
            if (r3 >= r8) goto L_0x0058
            int r4 = r4 + 1
            if (r4 != r9) goto L_0x0050
            int r0 = r0 + 1
            r4 = r2
            goto L_0x0055
        L_0x0050:
            if (r4 <= r9) goto L_0x0055
            int r0 = r0 + 1
            r4 = r1
        L_0x0055:
            int r3 = r3 + 1
            goto L_0x0046
        L_0x0058:
            int r4 = r4 + r1
            if (r4 <= r9) goto L_0x005d
            int r0 = r0 + 1
        L_0x005d:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o00OoO.C2406OooOoo0.eyd3OXAZgV(int, int):int");
    }
}
