package oOOO0O0O.o00O00o0;

import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import oOOO0O0O.o00O000.C1898OoooOO0;
import oOOO0O0O.o00O00O.C1919OooOo0o;
import oOOO0O0O.o00O0OO0.C2120OooooOo;

/* renamed from: oOOO0O0O.o00O00o0.OoooooO  reason: case insensitive filesystem */
public final class C2005OoooooO extends HISPj7KHQ7 {
    private final HashMap<Object, Integer> childIndexByUid;
    private final int[] firstPeriodInChildIndices;
    private final int[] firstWindowInChildIndices;
    private final int periodCount;
    private final C1898OoooOO0[] timelines;
    private final Object[] uids;
    private final int windowCount;

    public C2005OoooooO(C1898OoooOO0[] ooooOO0Arr, Object[] objArr, C2120OooooOo oooooOo) {
        super(oooooOo);
        int length = ooooOO0Arr.length;
        this.timelines = ooooOO0Arr;
        this.firstPeriodInChildIndices = new int[length];
        this.firstWindowInChildIndices = new int[length];
        this.uids = objArr;
        this.childIndexByUid = new HashMap<>();
        int length2 = ooooOO0Arr.length;
        int i = 0;
        int i2 = 0;
        int i3 = 0;
        int i4 = 0;
        while (i < length2) {
            C1898OoooOO0 ooooOO0 = ooooOO0Arr[i];
            this.timelines[i4] = ooooOO0;
            this.firstWindowInChildIndices[i4] = i2;
            this.firstPeriodInChildIndices[i4] = i3;
            i2 += ooooOO0.OooO0oO();
            i3 += this.timelines[i4].OyIbF7L6XB();
            this.childIndexByUid.put(objArr[i4], Integer.valueOf(i4));
            i++;
            i4++;
        }
        this.windowCount = i2;
        this.periodCount = i3;
    }

    public final int OooO(Object obj) {
        Integer num = this.childIndexByUid.get(obj);
        if (num == null) {
            return -1;
        }
        return num.intValue();
    }

    public final int OooO0oO() {
        return this.windowCount;
    }

    public final int OooOO0(int i) {
        return C1919OooOo0o.DxDJysLV5r(this.firstPeriodInChildIndices, i + 1, false, false);
    }

    public final int OooOO0O(int i) {
        return C1919OooOo0o.DxDJysLV5r(this.firstWindowInChildIndices, i + 1, false, false);
    }

    public final Object OooOO0o(int i) {
        return this.uids[i];
    }

    public final int OooOOO(int i) {
        return this.firstWindowInChildIndices[i];
    }

    public final int OooOOO0(int i) {
        return this.firstPeriodInChildIndices[i];
    }

    public final C2005OoooooO OooOOo(C2120OooooOo oooooOo) {
        C1898OoooOO0[] ooooOO0Arr = new C1898OoooOO0[this.timelines.length];
        int i = 0;
        while (true) {
            C1898OoooOO0[] ooooOO0Arr2 = this.timelines;
            if (i >= ooooOO0Arr2.length) {
                return new C2005OoooooO(ooooOO0Arr, this.uids, oooooOo);
            }
            ooooOO0Arr[i] = new C2003Oooooo(ooooOO0Arr2[i]);
            i++;
        }
    }

    public final C1898OoooOO0 OooOOo0(int i) {
        return this.timelines[i];
    }

    public final List OooOOoo() {
        return Arrays.asList(this.timelines);
    }

    public final int OyIbF7L6XB() {
        return this.periodCount;
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public C2005OoooooO(java.util.Collection r7, oOOO0O0O.o00O0OO0.C2120OooooOo r8) {
        /*
            r6 = this;
            int r0 = r7.size()
            oOOO0O0O.o00O000.OoooOO0[] r0 = new oOOO0O0O.o00O000.C1898OoooOO0[r0]
            java.util.Iterator r1 = r7.iterator()
            r2 = 0
            r3 = r2
        L_0x000c:
            boolean r4 = r1.hasNext()
            if (r4 == 0) goto L_0x0022
            java.lang.Object r4 = r1.next()
            oOOO0O0O.o00O00o0.OoooO r4 = (oOOO0O0O.o00O00o0.C1988OoooO) r4
            int r5 = r3 + 1
            oOOO0O0O.o00O000.OoooOO0 r4 = r4.Wja3o2vx62()
            r0[r3] = r4
            r3 = r5
            goto L_0x000c
        L_0x0022:
            int r1 = r7.size()
            java.lang.Object[] r1 = new java.lang.Object[r1]
            java.util.Iterator r7 = r7.iterator()
        L_0x002c:
            boolean r3 = r7.hasNext()
            if (r3 == 0) goto L_0x0042
            java.lang.Object r3 = r7.next()
            oOOO0O0O.o00O00o0.OoooO r3 = (oOOO0O0O.o00O00o0.C1988OoooO) r3
            int r4 = r2 + 1
            java.lang.Object r3 = r3.HISPj7KHQ7()
            r1[r2] = r3
            r2 = r4
            goto L_0x002c
        L_0x0042:
            r6.<init>(r0, r1, r8)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o00O00o0.C2005OoooooO.<init>(java.util.Collection, oOOO0O0O.o00O0OO0.OooooOo):void");
    }
}
