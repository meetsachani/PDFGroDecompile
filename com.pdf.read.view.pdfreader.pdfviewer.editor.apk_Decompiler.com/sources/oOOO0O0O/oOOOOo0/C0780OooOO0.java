package oOOO0O0O.OoooOo0;

import androidx.collection.HISPj7KHQ7;
import androidx.collection.Wja3o2vx62;
import java.util.Collection;
import java.util.Iterator;
import java.util.Set;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8265SJowARcXwM;
import oOOO0O0O.oO0oOO0o.C8271HISPj7KHQ7;
import oOOO0O0O.oO0oOO0o.C8272R7N8DF4OVS;

/* renamed from: oOOO0O0O.OoooOo0.OooOO0  reason: case insensitive filesystem */
public final class C0780OooOO0 implements C8272R7N8DF4OVS, Set, C8271HISPj7KHQ7 {
    public final /* synthetic */ C0781OooOO0O o0000OO;
    public final /* synthetic */ Wja3o2vx62 o0000OO0;

    public C0780OooOO0(C0781OooOO0O oooOO0O) {
        this.o0000OO = oooOO0O;
        this.o0000OO0 = oooOO0O;
    }

    public final boolean add(Object obj) {
        return this.o0000OO.DxDJysLV5r(obj);
    }

    public final boolean addAll(Collection collection) {
        C8255OooO0o0.OooOOO0(collection, "elements");
        C0781OooOO0O oooOO0O = this.o0000OO;
        oooOO0O.getClass();
        int i = oooOO0O.DxDJysLV5r;
        for (Object next : collection) {
            oooOO0O.Wja3o2vx62[oooOO0O.R7N8DF4OVS(next)] = next;
        }
        return i != oooOO0O.DxDJysLV5r;
    }

    public final void clear() {
        this.o0000OO.BsUTWEAMAI();
    }

    public final boolean contains(Object obj) {
        return this.o0000OO0.HISPj7KHQ7(obj);
    }

    public final boolean containsAll(Collection collection) {
        C8255OooO0o0.OooOOO0(collection, "elements");
        for (Object HISPj7KHQ7 : collection) {
            if (!this.o0000OO0.HISPj7KHQ7(HISPj7KHQ7)) {
                return false;
            }
        }
        return true;
    }

    public final boolean isEmpty() {
        return this.o0000OO0.Wja3o2vx62();
    }

    public final Iterator iterator() {
        return new HISPj7KHQ7(this.o0000OO);
    }

    public final boolean remove(Object obj) {
        return this.o0000OO.OooO00o(obj);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:15:0x0091, code lost:
        if (((r5 & ((~r5) << 6)) & -9187201950435737472L) == 0) goto L_0x009b;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:16:0x0093, code lost:
        r14 = -1;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean removeAll(java.util.Collection r19) {
        /*
            r18 = this;
            java.lang.String r0 = "elements"
            r1 = r19
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r1, r0)
            r0 = r18
            oOOO0O0O.OoooOo0.OooOO0O r2 = r0.o0000OO
            int r3 = r2.DxDJysLV5r
            java.util.Iterator r1 = r19.iterator()
        L_0x0011:
            boolean r4 = r1.hasNext()
            r5 = 1
            r6 = 0
            if (r4 == 0) goto L_0x00a1
            java.lang.Object r4 = r1.next()
            if (r4 == 0) goto L_0x0027
            r2.getClass()
            int r7 = r4.hashCode()
            goto L_0x0028
        L_0x0027:
            r7 = r6
        L_0x0028:
            r8 = -862048943(0xffffffffcc9e2d51, float:-8.2930312E7)
            int r7 = r7 * r8
            int r8 = r7 << 16
            r7 = r7 ^ r8
            r8 = r7 & 127(0x7f, float:1.78E-43)
            int r9 = r2.eyd3OXAZgV
            int r7 = r7 >>> 7
            r7 = r7 & r9
        L_0x0036:
            long[] r10 = r2.HISPj7KHQ7
            int r11 = r7 >> 3
            r12 = r7 & 7
            int r12 = r12 << 3
            r13 = r10[r11]
            long r13 = r13 >>> r12
            int r11 = r11 + r5
            r10 = r10[r11]
            int r15 = 64 - r12
            long r10 = r10 << r15
            r15 = r6
            long r5 = (long) r12
            long r5 = -r5
            r12 = 63
            long r5 = r5 >> r12
            long r5 = r5 & r10
            long r5 = r5 | r13
            long r10 = (long) r8
            r12 = 72340172838076673(0x101010101010101, double:7.748604185489348E-304)
            long r10 = r10 * r12
            long r10 = r10 ^ r5
            long r12 = r10 - r12
            long r10 = ~r10
            long r10 = r10 & r12
            r12 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            long r10 = r10 & r12
        L_0x0061:
            r16 = 0
            int r14 = (r10 > r16 ? 1 : (r10 == r16 ? 0 : -1))
            if (r14 == 0) goto L_0x0085
            int r14 = java.lang.Long.numberOfTrailingZeros(r10)
            int r14 = r14 >> 3
            int r14 = r14 + r7
            r14 = r14 & r9
            java.lang.Object[] r12 = r2.Wja3o2vx62
            r12 = r12[r14]
            boolean r12 = oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooO0o(r12, r4)
            if (r12 == 0) goto L_0x007a
            goto L_0x0094
        L_0x007a:
            r12 = 1
            long r12 = r10 - r12
            long r10 = r10 & r12
            r12 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            goto L_0x0061
        L_0x0085:
            long r10 = ~r5
            r12 = 6
            long r10 = r10 << r12
            long r5 = r5 & r10
            r10 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            long r5 = r5 & r10
            int r5 = (r5 > r16 ? 1 : (r5 == r16 ? 0 : -1))
            if (r5 == 0) goto L_0x009b
            r14 = -1
        L_0x0094:
            if (r14 < 0) goto L_0x0011
            r2.OooO0O0(r14)
            goto L_0x0011
        L_0x009b:
            int r6 = r15 + 8
            int r7 = r7 + r6
            r7 = r7 & r9
            r5 = 1
            goto L_0x0036
        L_0x00a1:
            int r1 = r2.DxDJysLV5r
            if (r3 == r1) goto L_0x00a7
            r5 = 1
            goto L_0x00a8
        L_0x00a7:
            r5 = r6
        L_0x00a8:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.OoooOo0.C0780OooOO0.removeAll(java.util.Collection):boolean");
    }

    public final boolean retainAll(Collection collection) {
        Collection collection2 = collection;
        C8255OooO0o0.OooOOO0(collection2, "elements");
        C0781OooOO0O oooOO0O = this.o0000OO;
        long[] jArr = oooOO0O.HISPj7KHQ7;
        int length = jArr.length - 2;
        boolean z = false;
        if (length >= 0) {
            int i = 0;
            boolean z2 = false;
            while (true) {
                long j = jArr[i];
                if ((((~j) << 7) & j & -9187201950435737472L) != -9187201950435737472L) {
                    int i2 = 8 - ((~(i - length)) >>> 31);
                    for (int i3 = 0; i3 < i2; i3++) {
                        if ((255 & j) < 128) {
                            int i4 = (i << 3) + i3;
                            if (!collection2.contains(oooOO0O.Wja3o2vx62[i4])) {
                                oooOO0O.OooO0O0(i4);
                                z2 = true;
                            }
                        }
                        j >>= 8;
                    }
                    if (i2 != 8) {
                        return z2;
                    }
                }
                if (i == length) {
                    z = z2;
                    break;
                }
                i++;
            }
        }
        return z;
    }

    public final int size() {
        return this.o0000OO0.DxDJysLV5r;
    }

    public final Object[] toArray() {
        return C8265SJowARcXwM.HISPj7KHQ7(this);
    }

    public final Object[] toArray(Object[] objArr) {
        C8255OooO0o0.OooOOO0(objArr, "array");
        return C8265SJowARcXwM.Wja3o2vx62(this, objArr);
    }
}
