package androidx.recyclerview.widget;

import com.moloco.sdk.acm.eventprocessing.eyd3OXAZgV;
import java.util.ArrayList;
import java.util.List;
import oOOO0O0O.o000OooO.C1501BsUTWEAMAI;
import oOOO0O0O.o000OooO.C1502DxDJysLV5r;
import oOOO0O0O.o00OoO.C2377HISPj7KHQ7;

public final class HISPj7KHQ7 {
    private static final boolean DEBUG = false;
    private static final String TAG = "AHT";
    public final eyd3OXAZgV DxDJysLV5r;
    public final ArrayList HISPj7KHQ7 = new ArrayList();
    public final ArrayList Wja3o2vx62 = new ArrayList();
    public final OooO0O0 eyd3OXAZgV;
    private int mExistingUpdateTypes = 0;
    private C1502DxDJysLV5r mUpdateOpPool = new C1501BsUTWEAMAI(30);

    public HISPj7KHQ7(OooO0O0 oooO0O0) {
        this.eyd3OXAZgV = oooO0O0;
        this.DxDJysLV5r = new eyd3OXAZgV(this, 22);
    }

    public final void BsUTWEAMAI(C2377HISPj7KHQ7 hISPj7KHQ7, int i) {
        OooO0O0 oooO0O0 = this.eyd3OXAZgV;
        oooO0O0.HISPj7KHQ7(hISPj7KHQ7);
        int i2 = hISPj7KHQ7.HISPj7KHQ7;
        if (i2 == 2) {
            int i3 = hISPj7KHQ7.DxDJysLV5r;
            RecyclerView recyclerView = oooO0O0.HISPj7KHQ7;
            recyclerView.offsetPositionRecordsForRemove(i, i3, true);
            recyclerView.mItemsAddedOrRemoved = true;
            recyclerView.mState.eyd3OXAZgV += i3;
        } else if (i2 == 4) {
            int i4 = hISPj7KHQ7.DxDJysLV5r;
            Object obj = hISPj7KHQ7.eyd3OXAZgV;
            RecyclerView recyclerView2 = oooO0O0.HISPj7KHQ7;
            recyclerView2.viewRangeUpdate(i, i4, obj);
            recyclerView2.mItemsChanged = true;
        } else {
            throw new IllegalArgumentException("only remove and update ops can be dispatched in first pass");
        }
    }

    public final void DxDJysLV5r(C2377HISPj7KHQ7 hISPj7KHQ7) {
        int i;
        int i2 = hISPj7KHQ7.HISPj7KHQ7;
        if (i2 == 1 || i2 == 8) {
            throw new IllegalArgumentException("should not dispatch add or move for pre layout");
        }
        int OooOO0 = OooOO0(hISPj7KHQ7.Wja3o2vx62, i2);
        int i3 = hISPj7KHQ7.Wja3o2vx62;
        int i4 = hISPj7KHQ7.HISPj7KHQ7;
        if (i4 == 2) {
            i = 0;
        } else if (i4 == 4) {
            i = 1;
        } else {
            throw new IllegalArgumentException("op should be remove or update." + hISPj7KHQ7);
        }
        int i5 = 1;
        for (int i6 = 1; i6 < hISPj7KHQ7.DxDJysLV5r; i6++) {
            int OooOO02 = OooOO0((i * i6) + hISPj7KHQ7.Wja3o2vx62, hISPj7KHQ7.HISPj7KHQ7);
            int i7 = hISPj7KHQ7.HISPj7KHQ7;
            if (i7 == 2 ? OooOO02 != OooOO0 : !(i7 == 4 && OooOO02 == OooOO0 + 1)) {
                C2377HISPj7KHQ7 OyIbF7L6XB = OyIbF7L6XB(i7, OooOO0, i5, hISPj7KHQ7.eyd3OXAZgV);
                BsUTWEAMAI(OyIbF7L6XB, i3);
                OyIbF7L6XB.eyd3OXAZgV = null;
                this.mUpdateOpPool.HISPj7KHQ7(OyIbF7L6XB);
                if (hISPj7KHQ7.HISPj7KHQ7 == 4) {
                    i3 += i5;
                }
                i5 = 1;
                OooOO0 = OooOO02;
            } else {
                i5++;
            }
        }
        Object obj = hISPj7KHQ7.eyd3OXAZgV;
        hISPj7KHQ7.eyd3OXAZgV = null;
        this.mUpdateOpPool.HISPj7KHQ7(hISPj7KHQ7);
        if (i5 > 0) {
            C2377HISPj7KHQ7 OyIbF7L6XB2 = OyIbF7L6XB(hISPj7KHQ7.HISPj7KHQ7, OooOO0, i5, obj);
            BsUTWEAMAI(OyIbF7L6XB2, i3);
            OyIbF7L6XB2.eyd3OXAZgV = null;
            this.mUpdateOpPool.HISPj7KHQ7(OyIbF7L6XB2);
        }
    }

    public final boolean HISPj7KHQ7(int i) {
        ArrayList arrayList = this.Wja3o2vx62;
        int size = arrayList.size();
        for (int i2 = 0; i2 < size; i2++) {
            C2377HISPj7KHQ7 hISPj7KHQ7 = (C2377HISPj7KHQ7) arrayList.get(i2);
            int i3 = hISPj7KHQ7.HISPj7KHQ7;
            if (i3 == 8) {
                if (R7N8DF4OVS(hISPj7KHQ7.DxDJysLV5r, i2 + 1) == i) {
                    return true;
                }
            } else if (i3 == 1) {
                int i4 = hISPj7KHQ7.Wja3o2vx62;
                int i5 = hISPj7KHQ7.DxDJysLV5r + i4;
                while (i4 < i5) {
                    if (R7N8DF4OVS(i4, i2 + 1) == i) {
                        return true;
                    }
                    i4++;
                }
                continue;
            } else {
                continue;
            }
        }
        return false;
    }

    public final void OooO() {
        OooO0oo(this.HISPj7KHQ7);
        OooO0oo(this.Wja3o2vx62);
        this.mExistingUpdateTypes = 0;
    }

    public final boolean OooO00o(int i, int i2, Object obj) {
        if (i2 < 1) {
            return false;
        }
        ArrayList arrayList = this.HISPj7KHQ7;
        arrayList.add(OyIbF7L6XB(4, i, i2, obj));
        this.mExistingUpdateTypes |= 4;
        return arrayList.size() == 1;
    }

    public final boolean OooO0O0(int i, int i2) {
        if (i2 < 1) {
            return false;
        }
        ArrayList arrayList = this.HISPj7KHQ7;
        arrayList.add(OyIbF7L6XB(1, i, i2, (Object) null));
        this.mExistingUpdateTypes |= 1;
        return arrayList.size() == 1;
    }

    public final boolean OooO0OO(int i, int i2) {
        if (i == i2) {
            return false;
        }
        ArrayList arrayList = this.HISPj7KHQ7;
        arrayList.add(OyIbF7L6XB(8, i, i2, (Object) null));
        this.mExistingUpdateTypes |= 8;
        return arrayList.size() == 1;
    }

    public final boolean OooO0Oo(int i, int i2) {
        if (i2 < 1) {
            return false;
        }
        ArrayList arrayList = this.HISPj7KHQ7;
        arrayList.add(OyIbF7L6XB(2, i, i2, (Object) null));
        this.mExistingUpdateTypes |= 2;
        return arrayList.size() == 1;
    }

    /* JADX WARNING: Removed duplicated region for block: B:176:0x0009 A[SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:26:0x006b  */
    /* JADX WARNING: Removed duplicated region for block: B:27:0x0070  */
    /* JADX WARNING: Removed duplicated region for block: B:33:0x008c  */
    /* JADX WARNING: Removed duplicated region for block: B:34:0x0090  */
    /* JADX WARNING: Removed duplicated region for block: B:36:0x009f  */
    /* JADX WARNING: Removed duplicated region for block: B:38:0x00a4  */
    /* JADX WARNING: Removed duplicated region for block: B:70:0x0119  */
    /* JADX WARNING: Removed duplicated region for block: B:71:0x012b  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void OooO0o() {
        /*
            r17 = this;
            r0 = r17
            java.util.ArrayList r1 = r0.HISPj7KHQ7
            com.moloco.sdk.acm.eventprocessing.eyd3OXAZgV r2 = r0.DxDJysLV5r
            r2.getClass()
        L_0x0009:
            int r3 = r1.size()
            r4 = 1
            int r3 = r3 - r4
            r6 = 0
        L_0x0010:
            r7 = -1
            r8 = 8
            if (r3 < 0) goto L_0x0026
            java.lang.Object r9 = r1.get(r3)
            oOOO0O0O.o00OoO.HISPj7KHQ7 r9 = (oOOO0O0O.o00OoO.C2377HISPj7KHQ7) r9
            int r9 = r9.HISPj7KHQ7
            if (r9 != r8) goto L_0x0022
            if (r6 == 0) goto L_0x0023
            goto L_0x0027
        L_0x0022:
            r6 = r4
        L_0x0023:
            int r3 = r3 + -1
            goto L_0x0010
        L_0x0026:
            r3 = r7
        L_0x0027:
            r6 = 0
            r9 = 4
            r10 = 2
            if (r3 == r7) goto L_0x01cb
            int r8 = r3 + 1
            java.lang.Object r11 = r1.get(r3)
            oOOO0O0O.o00OoO.HISPj7KHQ7 r11 = (oOOO0O0O.o00OoO.C2377HISPj7KHQ7) r11
            java.lang.Object r12 = r1.get(r8)
            oOOO0O0O.o00OoO.HISPj7KHQ7 r12 = (oOOO0O0O.o00OoO.C2377HISPj7KHQ7) r12
            int r13 = r12.HISPj7KHQ7
            if (r13 == r4) goto L_0x01a1
            java.lang.Object r7 = r2.o0000OO
            androidx.recyclerview.widget.HISPj7KHQ7 r7 = (androidx.recyclerview.widget.HISPj7KHQ7) r7
            if (r13 == r10) goto L_0x00a9
            if (r13 == r9) goto L_0x0047
            goto L_0x0009
        L_0x0047:
            int r5 = r11.DxDJysLV5r
            int r10 = r12.Wja3o2vx62
            if (r5 >= r10) goto L_0x0052
            int r10 = r10 + -1
            r12.Wja3o2vx62 = r10
            goto L_0x0064
        L_0x0052:
            int r13 = r12.DxDJysLV5r
            int r10 = r10 + r13
            if (r5 >= r10) goto L_0x0064
            int r13 = r13 + -1
            r12.DxDJysLV5r = r13
            int r5 = r11.Wja3o2vx62
            java.lang.Object r10 = r12.eyd3OXAZgV
            oOOO0O0O.o00OoO.HISPj7KHQ7 r4 = r7.OyIbF7L6XB(r9, r5, r4, r10)
            goto L_0x0065
        L_0x0064:
            r4 = r6
        L_0x0065:
            int r5 = r11.Wja3o2vx62
            int r10 = r12.Wja3o2vx62
            if (r5 > r10) goto L_0x0070
            int r10 = r10 + 1
            r12.Wja3o2vx62 = r10
            goto L_0x0084
        L_0x0070:
            int r13 = r12.DxDJysLV5r
            int r10 = r10 + r13
            if (r5 >= r10) goto L_0x0084
            int r10 = r10 - r5
            int r5 = r5 + 1
            java.lang.Object r13 = r12.eyd3OXAZgV
            oOOO0O0O.o00OoO.HISPj7KHQ7 r5 = r7.OyIbF7L6XB(r9, r5, r10, r13)
            int r9 = r12.DxDJysLV5r
            int r9 = r9 - r10
            r12.DxDJysLV5r = r9
            goto L_0x0085
        L_0x0084:
            r5 = r6
        L_0x0085:
            r1.set(r8, r11)
            int r8 = r12.DxDJysLV5r
            if (r8 <= 0) goto L_0x0090
            r1.set(r3, r12)
            goto L_0x009d
        L_0x0090:
            r1.remove(r3)
            r7.getClass()
            r12.eyd3OXAZgV = r6
            oOOO0O0O.o000OooO.DxDJysLV5r r6 = r7.mUpdateOpPool
            r6.HISPj7KHQ7(r12)
        L_0x009d:
            if (r4 == 0) goto L_0x00a2
            r1.add(r3, r4)
        L_0x00a2:
            if (r5 == 0) goto L_0x0009
            r1.add(r3, r5)
            goto L_0x0009
        L_0x00a9:
            int r9 = r11.Wja3o2vx62
            int r13 = r11.DxDJysLV5r
            if (r9 >= r13) goto L_0x00be
            int r14 = r12.Wja3o2vx62
            if (r14 != r9) goto L_0x00bc
            int r14 = r12.DxDJysLV5r
            int r9 = r13 - r9
            if (r14 != r9) goto L_0x00bc
            r5 = r4
        L_0x00ba:
            r9 = 0
            goto L_0x00ce
        L_0x00bc:
            r5 = 0
            goto L_0x00ba
        L_0x00be:
            int r14 = r12.Wja3o2vx62
            int r15 = r13 + 1
            if (r14 != r15) goto L_0x00cc
            int r14 = r12.DxDJysLV5r
            int r9 = r9 - r13
            if (r14 != r9) goto L_0x00cc
            r5 = r4
            r9 = r5
            goto L_0x00ce
        L_0x00cc:
            r9 = r4
            r5 = 0
        L_0x00ce:
            int r14 = r12.Wja3o2vx62
            if (r13 >= r14) goto L_0x00d7
            int r14 = r14 + -1
            r12.Wja3o2vx62 = r14
            goto L_0x00f7
        L_0x00d7:
            int r15 = r12.DxDJysLV5r
            int r14 = r14 + r15
            if (r13 >= r14) goto L_0x00f7
            int r15 = r15 + -1
            r12.DxDJysLV5r = r15
            r11.HISPj7KHQ7 = r10
            r11.DxDJysLV5r = r4
            int r3 = r12.DxDJysLV5r
            if (r3 != 0) goto L_0x0009
            r1.remove(r8)
            r7.getClass()
            r12.eyd3OXAZgV = r6
            oOOO0O0O.o000OooO.DxDJysLV5r r3 = r7.mUpdateOpPool
            r3.HISPj7KHQ7(r12)
            goto L_0x0009
        L_0x00f7:
            int r4 = r11.Wja3o2vx62
            int r13 = r12.Wja3o2vx62
            if (r4 > r13) goto L_0x0102
            int r13 = r13 + 1
            r12.Wja3o2vx62 = r13
            goto L_0x0116
        L_0x0102:
            int r14 = r12.DxDJysLV5r
            int r13 = r13 + r14
            if (r4 >= r13) goto L_0x0116
            int r13 = r13 - r4
            int r4 = r4 + 1
            oOOO0O0O.o00OoO.HISPj7KHQ7 r4 = r7.OyIbF7L6XB(r10, r4, r13, r6)
            int r10 = r11.Wja3o2vx62
            int r13 = r12.Wja3o2vx62
            int r10 = r10 - r13
            r12.DxDJysLV5r = r10
            goto L_0x0117
        L_0x0116:
            r4 = r6
        L_0x0117:
            if (r5 == 0) goto L_0x012b
            r1.set(r3, r12)
            r1.remove(r8)
            r7.getClass()
            r11.eyd3OXAZgV = r6
            oOOO0O0O.o000OooO.DxDJysLV5r r3 = r7.mUpdateOpPool
            r3.HISPj7KHQ7(r11)
            goto L_0x0009
        L_0x012b:
            if (r9 == 0) goto L_0x015c
            if (r4 == 0) goto L_0x0145
            int r5 = r11.Wja3o2vx62
            int r6 = r4.Wja3o2vx62
            if (r5 <= r6) goto L_0x013a
            int r6 = r4.DxDJysLV5r
            int r5 = r5 - r6
            r11.Wja3o2vx62 = r5
        L_0x013a:
            int r5 = r11.DxDJysLV5r
            int r6 = r4.Wja3o2vx62
            if (r5 <= r6) goto L_0x0145
            int r6 = r4.DxDJysLV5r
            int r5 = r5 - r6
            r11.DxDJysLV5r = r5
        L_0x0145:
            int r5 = r11.Wja3o2vx62
            int r6 = r12.Wja3o2vx62
            if (r5 <= r6) goto L_0x0150
            int r6 = r12.DxDJysLV5r
            int r5 = r5 - r6
            r11.Wja3o2vx62 = r5
        L_0x0150:
            int r5 = r11.DxDJysLV5r
            int r6 = r12.Wja3o2vx62
            if (r5 <= r6) goto L_0x018a
            int r6 = r12.DxDJysLV5r
            int r5 = r5 - r6
            r11.DxDJysLV5r = r5
            goto L_0x018a
        L_0x015c:
            if (r4 == 0) goto L_0x0174
            int r5 = r11.Wja3o2vx62
            int r6 = r4.Wja3o2vx62
            if (r5 < r6) goto L_0x0169
            int r6 = r4.DxDJysLV5r
            int r5 = r5 - r6
            r11.Wja3o2vx62 = r5
        L_0x0169:
            int r5 = r11.DxDJysLV5r
            int r6 = r4.Wja3o2vx62
            if (r5 < r6) goto L_0x0174
            int r6 = r4.DxDJysLV5r
            int r5 = r5 - r6
            r11.DxDJysLV5r = r5
        L_0x0174:
            int r5 = r11.Wja3o2vx62
            int r6 = r12.Wja3o2vx62
            if (r5 < r6) goto L_0x017f
            int r6 = r12.DxDJysLV5r
            int r5 = r5 - r6
            r11.Wja3o2vx62 = r5
        L_0x017f:
            int r5 = r11.DxDJysLV5r
            int r6 = r12.Wja3o2vx62
            if (r5 < r6) goto L_0x018a
            int r6 = r12.DxDJysLV5r
            int r5 = r5 - r6
            r11.DxDJysLV5r = r5
        L_0x018a:
            r1.set(r3, r12)
            int r5 = r11.Wja3o2vx62
            int r6 = r11.DxDJysLV5r
            if (r5 == r6) goto L_0x0197
            r1.set(r8, r11)
            goto L_0x019a
        L_0x0197:
            r1.remove(r8)
        L_0x019a:
            if (r4 == 0) goto L_0x0009
            r1.add(r3, r4)
            goto L_0x0009
        L_0x01a1:
            int r4 = r11.DxDJysLV5r
            int r6 = r12.Wja3o2vx62
            if (r4 >= r6) goto L_0x01a9
            r5 = r7
            goto L_0x01aa
        L_0x01a9:
            r5 = 0
        L_0x01aa:
            int r7 = r11.Wja3o2vx62
            if (r7 >= r6) goto L_0x01b0
            int r5 = r5 + 1
        L_0x01b0:
            if (r6 > r7) goto L_0x01b7
            int r6 = r12.DxDJysLV5r
            int r7 = r7 + r6
            r11.Wja3o2vx62 = r7
        L_0x01b7:
            int r6 = r12.Wja3o2vx62
            if (r6 > r4) goto L_0x01c0
            int r7 = r12.DxDJysLV5r
            int r4 = r4 + r7
            r11.DxDJysLV5r = r4
        L_0x01c0:
            int r6 = r6 + r5
            r12.Wja3o2vx62 = r6
            r1.set(r3, r12)
            r1.set(r8, r11)
            goto L_0x0009
        L_0x01cb:
            int r2 = r1.size()
            r3 = 0
        L_0x01d0:
            if (r3 >= r2) goto L_0x02a0
            java.lang.Object r11 = r1.get(r3)
            oOOO0O0O.o00OoO.HISPj7KHQ7 r11 = (oOOO0O0O.o00OoO.C2377HISPj7KHQ7) r11
            int r12 = r11.HISPj7KHQ7
            if (r12 == r4) goto L_0x0298
            androidx.recyclerview.widget.OooO0O0 r13 = r0.eyd3OXAZgV
            if (r12 == r10) goto L_0x023f
            if (r12 == r9) goto L_0x01eb
            if (r12 == r8) goto L_0x01e6
            goto L_0x029b
        L_0x01e6:
            r0.OooO0o0(r11)
            goto L_0x029b
        L_0x01eb:
            int r12 = r11.Wja3o2vx62
            int r14 = r11.DxDJysLV5r
            int r14 = r14 + r12
            r15 = r12
            r5 = 0
        L_0x01f2:
            if (r12 >= r14) goto L_0x0222
            androidx.recyclerview.widget.OooOO0o r16 = r13.Wja3o2vx62(r12)
            if (r16 != 0) goto L_0x0210
            boolean r16 = r0.HISPj7KHQ7(r12)
            if (r16 == 0) goto L_0x0201
            goto L_0x0210
        L_0x0201:
            if (r7 != r4) goto L_0x020e
            java.lang.Object r7 = r11.eyd3OXAZgV
            oOOO0O0O.o00OoO.HISPj7KHQ7 r5 = r0.OyIbF7L6XB(r9, r15, r5, r7)
            r0.OooO0o0(r5)
            r15 = r12
            r5 = 0
        L_0x020e:
            r7 = 0
            goto L_0x021e
        L_0x0210:
            if (r7 != 0) goto L_0x021d
            java.lang.Object r7 = r11.eyd3OXAZgV
            oOOO0O0O.o00OoO.HISPj7KHQ7 r5 = r0.OyIbF7L6XB(r9, r15, r5, r7)
            r0.DxDJysLV5r(r5)
            r15 = r12
            r5 = 0
        L_0x021d:
            r7 = r4
        L_0x021e:
            int r5 = r5 + r4
            int r12 = r12 + 1
            goto L_0x01f2
        L_0x0222:
            int r12 = r11.DxDJysLV5r
            if (r5 == r12) goto L_0x0233
            java.lang.Object r12 = r11.eyd3OXAZgV
            r11.eyd3OXAZgV = r6
            oOOO0O0O.o000OooO.DxDJysLV5r r13 = r0.mUpdateOpPool
            r13.HISPj7KHQ7(r11)
            oOOO0O0O.o00OoO.HISPj7KHQ7 r11 = r0.OyIbF7L6XB(r9, r15, r5, r12)
        L_0x0233:
            if (r7 != 0) goto L_0x023a
            r0.DxDJysLV5r(r11)
            goto L_0x029b
        L_0x023a:
            r0.OooO0o0(r11)
            goto L_0x029b
        L_0x023f:
            int r5 = r11.Wja3o2vx62
            int r7 = r11.DxDJysLV5r
            int r7 = r7 + r5
            r12 = r5
            r14 = 0
            r15 = -1
        L_0x0247:
            if (r12 >= r7) goto L_0x027f
            androidx.recyclerview.widget.OooOO0o r16 = r13.Wja3o2vx62(r12)
            if (r16 != 0) goto L_0x0265
            boolean r16 = r0.HISPj7KHQ7(r12)
            if (r16 == 0) goto L_0x0256
            goto L_0x0265
        L_0x0256:
            if (r15 != r4) goto L_0x0261
            oOOO0O0O.o00OoO.HISPj7KHQ7 r15 = r0.OyIbF7L6XB(r10, r5, r14, r6)
            r0.OooO0o0(r15)
            r15 = r4
            goto L_0x0262
        L_0x0261:
            r15 = 0
        L_0x0262:
            r16 = 0
            goto L_0x0273
        L_0x0265:
            if (r15 != 0) goto L_0x0270
            oOOO0O0O.o00OoO.HISPj7KHQ7 r15 = r0.OyIbF7L6XB(r10, r5, r14, r6)
            r0.DxDJysLV5r(r15)
            r15 = r4
            goto L_0x0271
        L_0x0270:
            r15 = 0
        L_0x0271:
            r16 = r4
        L_0x0273:
            if (r15 == 0) goto L_0x0279
            int r12 = r12 - r14
            int r7 = r7 - r14
            r14 = r4
            goto L_0x027b
        L_0x0279:
            int r14 = r14 + 1
        L_0x027b:
            int r12 = r12 + r4
            r15 = r16
            goto L_0x0247
        L_0x027f:
            int r7 = r11.DxDJysLV5r
            if (r14 == r7) goto L_0x028e
            r11.eyd3OXAZgV = r6
            oOOO0O0O.o000OooO.DxDJysLV5r r7 = r0.mUpdateOpPool
            r7.HISPj7KHQ7(r11)
            oOOO0O0O.o00OoO.HISPj7KHQ7 r11 = r0.OyIbF7L6XB(r10, r5, r14, r6)
        L_0x028e:
            if (r15 != 0) goto L_0x0294
            r0.DxDJysLV5r(r11)
            goto L_0x029b
        L_0x0294:
            r0.OooO0o0(r11)
            goto L_0x029b
        L_0x0298:
            r0.OooO0o0(r11)
        L_0x029b:
            int r3 = r3 + 1
            r7 = -1
            goto L_0x01d0
        L_0x02a0:
            r1.clear()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.HISPj7KHQ7.OooO0o():void");
    }

    public final void OooO0o0(C2377HISPj7KHQ7 hISPj7KHQ7) {
        this.Wja3o2vx62.add(hISPj7KHQ7);
        int i = hISPj7KHQ7.HISPj7KHQ7;
        OooO0O0 oooO0O0 = this.eyd3OXAZgV;
        if (i == 1) {
            int i2 = hISPj7KHQ7.Wja3o2vx62;
            int i3 = hISPj7KHQ7.DxDJysLV5r;
            RecyclerView recyclerView = oooO0O0.HISPj7KHQ7;
            recyclerView.offsetPositionRecordsForInsert(i2, i3);
            recyclerView.mItemsAddedOrRemoved = true;
        } else if (i == 2) {
            int i4 = hISPj7KHQ7.Wja3o2vx62;
            int i5 = hISPj7KHQ7.DxDJysLV5r;
            RecyclerView recyclerView2 = oooO0O0.HISPj7KHQ7;
            recyclerView2.offsetPositionRecordsForRemove(i4, i5, false);
            recyclerView2.mItemsAddedOrRemoved = true;
        } else if (i == 4) {
            int i6 = hISPj7KHQ7.Wja3o2vx62;
            int i7 = hISPj7KHQ7.DxDJysLV5r;
            Object obj = hISPj7KHQ7.eyd3OXAZgV;
            RecyclerView recyclerView3 = oooO0O0.HISPj7KHQ7;
            recyclerView3.viewRangeUpdate(i6, i7, obj);
            recyclerView3.mItemsChanged = true;
        } else if (i == 8) {
            int i8 = hISPj7KHQ7.Wja3o2vx62;
            int i9 = hISPj7KHQ7.DxDJysLV5r;
            RecyclerView recyclerView4 = oooO0O0.HISPj7KHQ7;
            recyclerView4.offsetPositionRecordsForMove(i8, i9);
            recyclerView4.mItemsAddedOrRemoved = true;
        } else {
            throw new IllegalArgumentException("Unknown update op type for " + hISPj7KHQ7);
        }
    }

    public final void OooO0oO(C2377HISPj7KHQ7 hISPj7KHQ7) {
        hISPj7KHQ7.eyd3OXAZgV = null;
        this.mUpdateOpPool.HISPj7KHQ7(hISPj7KHQ7);
    }

    public final void OooO0oo(List list) {
        int size = list.size();
        for (int i = 0; i < size; i++) {
            OooO0oO((C2377HISPj7KHQ7) list.get(i));
        }
        list.clear();
    }

    public final int OooOO0(int i, int i2) {
        int i3;
        int i4;
        ArrayList arrayList = this.Wja3o2vx62;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            C2377HISPj7KHQ7 hISPj7KHQ7 = (C2377HISPj7KHQ7) arrayList.get(size);
            int i5 = hISPj7KHQ7.HISPj7KHQ7;
            if (i5 == 8) {
                int i6 = hISPj7KHQ7.Wja3o2vx62;
                int i7 = hISPj7KHQ7.DxDJysLV5r;
                if (i6 < i7) {
                    i4 = i6;
                    i3 = i7;
                } else {
                    i3 = i6;
                    i4 = i7;
                }
                if (i < i4 || i > i3) {
                    if (i < i6) {
                        if (i2 == 1) {
                            hISPj7KHQ7.Wja3o2vx62 = i6 + 1;
                            hISPj7KHQ7.DxDJysLV5r = i7 + 1;
                        } else if (i2 == 2) {
                            hISPj7KHQ7.Wja3o2vx62 = i6 - 1;
                            hISPj7KHQ7.DxDJysLV5r = i7 - 1;
                        }
                    }
                } else if (i4 == i6) {
                    if (i2 == 1) {
                        hISPj7KHQ7.DxDJysLV5r = i7 + 1;
                    } else if (i2 == 2) {
                        hISPj7KHQ7.DxDJysLV5r = i7 - 1;
                    }
                    i++;
                } else {
                    if (i2 == 1) {
                        hISPj7KHQ7.Wja3o2vx62 = i6 + 1;
                    } else if (i2 == 2) {
                        hISPj7KHQ7.Wja3o2vx62 = i6 - 1;
                    }
                    i--;
                }
            } else {
                int i8 = hISPj7KHQ7.Wja3o2vx62;
                if (i8 <= i) {
                    if (i5 == 1) {
                        i -= hISPj7KHQ7.DxDJysLV5r;
                    } else if (i5 == 2) {
                        i += hISPj7KHQ7.DxDJysLV5r;
                    }
                } else if (i2 == 1) {
                    hISPj7KHQ7.Wja3o2vx62 = i8 + 1;
                } else if (i2 == 2) {
                    hISPj7KHQ7.Wja3o2vx62 = i8 - 1;
                }
            }
        }
        for (int size2 = arrayList.size() - 1; size2 >= 0; size2--) {
            C2377HISPj7KHQ7 hISPj7KHQ72 = (C2377HISPj7KHQ7) arrayList.get(size2);
            if (hISPj7KHQ72.HISPj7KHQ7 == 8) {
                int i9 = hISPj7KHQ72.DxDJysLV5r;
                if (i9 == hISPj7KHQ72.Wja3o2vx62 || i9 < 0) {
                    arrayList.remove(size2);
                    hISPj7KHQ72.eyd3OXAZgV = null;
                    this.mUpdateOpPool.HISPj7KHQ7(hISPj7KHQ72);
                }
            } else if (hISPj7KHQ72.DxDJysLV5r <= 0) {
                arrayList.remove(size2);
                hISPj7KHQ72.eyd3OXAZgV = null;
                this.mUpdateOpPool.HISPj7KHQ7(hISPj7KHQ72);
            }
        }
        return i;
    }

    /* JADX WARNING: type inference failed for: r0v3, types: [java.lang.Object, oOOO0O0O.o00OoO.HISPj7KHQ7] */
    public final C2377HISPj7KHQ7 OyIbF7L6XB(int i, int i2, int i3, Object obj) {
        C2377HISPj7KHQ7 hISPj7KHQ7 = (C2377HISPj7KHQ7) this.mUpdateOpPool.Wja3o2vx62();
        if (hISPj7KHQ7 == null) {
            ? obj2 = new Object();
            obj2.HISPj7KHQ7 = i;
            obj2.Wja3o2vx62 = i2;
            obj2.DxDJysLV5r = i3;
            obj2.eyd3OXAZgV = obj;
            return obj2;
        }
        hISPj7KHQ7.HISPj7KHQ7 = i;
        hISPj7KHQ7.Wja3o2vx62 = i2;
        hISPj7KHQ7.DxDJysLV5r = i3;
        hISPj7KHQ7.eyd3OXAZgV = obj;
        return hISPj7KHQ7;
    }

    public final int R7N8DF4OVS(int i, int i2) {
        ArrayList arrayList = this.Wja3o2vx62;
        int size = arrayList.size();
        while (i2 < size) {
            C2377HISPj7KHQ7 hISPj7KHQ7 = (C2377HISPj7KHQ7) arrayList.get(i2);
            int i3 = hISPj7KHQ7.HISPj7KHQ7;
            if (i3 == 8) {
                int i4 = hISPj7KHQ7.Wja3o2vx62;
                if (i4 == i) {
                    i = hISPj7KHQ7.DxDJysLV5r;
                } else {
                    if (i4 < i) {
                        i--;
                    }
                    if (hISPj7KHQ7.DxDJysLV5r <= i) {
                        i++;
                    }
                }
            } else {
                int i5 = hISPj7KHQ7.Wja3o2vx62;
                if (i5 > i) {
                    continue;
                } else if (i3 == 2) {
                    int i6 = hISPj7KHQ7.DxDJysLV5r;
                    if (i < i5 + i6) {
                        return -1;
                    }
                    i -= i6;
                } else if (i3 == 1) {
                    i += hISPj7KHQ7.DxDJysLV5r;
                }
            }
            i2++;
        }
        return i;
    }

    public final boolean SJowARcXwM() {
        return this.HISPj7KHQ7.size() > 0;
    }

    public final void Wja3o2vx62() {
        ArrayList arrayList = this.Wja3o2vx62;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            this.eyd3OXAZgV.HISPj7KHQ7((C2377HISPj7KHQ7) arrayList.get(i));
        }
        OooO0oo(arrayList);
        this.mExistingUpdateTypes = 0;
    }

    public final boolean cWbN6pumKk(int i) {
        return (i & this.mExistingUpdateTypes) != 0;
    }

    public final void eyd3OXAZgV() {
        Wja3o2vx62();
        ArrayList arrayList = this.HISPj7KHQ7;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            C2377HISPj7KHQ7 hISPj7KHQ7 = (C2377HISPj7KHQ7) arrayList.get(i);
            int i2 = hISPj7KHQ7.HISPj7KHQ7;
            OooO0O0 oooO0O0 = this.eyd3OXAZgV;
            if (i2 == 1) {
                oooO0O0.HISPj7KHQ7(hISPj7KHQ7);
                int i3 = hISPj7KHQ7.Wja3o2vx62;
                int i4 = hISPj7KHQ7.DxDJysLV5r;
                RecyclerView recyclerView = oooO0O0.HISPj7KHQ7;
                recyclerView.offsetPositionRecordsForInsert(i3, i4);
                recyclerView.mItemsAddedOrRemoved = true;
            } else if (i2 == 2) {
                oooO0O0.HISPj7KHQ7(hISPj7KHQ7);
                int i5 = hISPj7KHQ7.Wja3o2vx62;
                int i6 = hISPj7KHQ7.DxDJysLV5r;
                RecyclerView recyclerView2 = oooO0O0.HISPj7KHQ7;
                recyclerView2.offsetPositionRecordsForRemove(i5, i6, true);
                recyclerView2.mItemsAddedOrRemoved = true;
                recyclerView2.mState.eyd3OXAZgV += i6;
            } else if (i2 == 4) {
                oooO0O0.HISPj7KHQ7(hISPj7KHQ7);
                int i7 = hISPj7KHQ7.Wja3o2vx62;
                int i8 = hISPj7KHQ7.DxDJysLV5r;
                Object obj = hISPj7KHQ7.eyd3OXAZgV;
                RecyclerView recyclerView3 = oooO0O0.HISPj7KHQ7;
                recyclerView3.viewRangeUpdate(i7, i8, obj);
                recyclerView3.mItemsChanged = true;
            } else if (i2 == 8) {
                oooO0O0.HISPj7KHQ7(hISPj7KHQ7);
                int i9 = hISPj7KHQ7.Wja3o2vx62;
                int i10 = hISPj7KHQ7.DxDJysLV5r;
                RecyclerView recyclerView4 = oooO0O0.HISPj7KHQ7;
                recyclerView4.offsetPositionRecordsForMove(i9, i10);
                recyclerView4.mItemsAddedOrRemoved = true;
            }
        }
        OooO0oo(arrayList);
        this.mExistingUpdateTypes = 0;
    }
}
