package androidx.compose.foundation.lazy;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.collections.HISPj7KHQ7;
import kotlinx.coroutines.CoroutineStart;
import oOOO0O0O.Ooooo00.C0844OooOO0O;
import oOOO0O0O.Oooooo0.C1029OooOO0O;
import oOOO0O0O.Oooooo0.C1037OooOOoo;
import oOOO0O0O.Oooooo0.C1043eyd3OXAZgV;
import oOOO0O0O.o000Ooo.C1492cWbN6pumKk;
import oOOO0O0O.oO0oO0.C8182OooOOOo;
import oOOO0O0O.oO0oO0.OooOO0;
import oOOO0O0O.oO0oO0.OooOO0O;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOoO0.C8365OooOo0;
import oOOO0O0O.oOOO0OO0.Wja3o2vx62;
import oOOO0O0O.oOo00OoO.C9869SJowARcXwM;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;

public final class eyd3OXAZgV {
    private final boolean isVertical;
    private Map<Object, Integer> keyToIndexMap = HISPj7KHQ7.BsUTWEAMAI();
    private final Map<Object, C1043eyd3OXAZgV> keyToItemInfoMap = new LinkedHashMap();
    private final Set<Object> positionedKeys = new LinkedHashSet();
    private final C8365OooOo0 scope;
    private int viewportEndItemIndex = -1;
    private int viewportEndItemNotVisiblePartSize;
    private int viewportStartItemIndex = -1;
    private int viewportStartItemNotVisiblePartSize;

    public eyd3OXAZgV(C8365OooOo0 oooOo0, boolean z) {
        C8255OooO0o0.OooOOO0(oooOo0, "scope");
        this.scope = oooOo0;
        this.isVertical = z;
    }

    public static int HISPj7KHQ7(ArrayList arrayList, int i, int i2) {
        if (!arrayList.isEmpty() && i >= ((C1029OooOO0O) OooOO0.o00000oO(arrayList)).eyd3OXAZgV() && i <= ((C1029OooOO0O) OooOO0.o000OO(arrayList)).eyd3OXAZgV()) {
            if (i - ((C1029OooOO0O) OooOO0.o00000oO(arrayList)).eyd3OXAZgV() >= ((C1029OooOO0O) OooOO0.o000OO(arrayList)).eyd3OXAZgV() - i) {
                int o00Oo0 = OooOO0O.o00Oo0(arrayList);
                while (-1 < o00Oo0) {
                    C1029OooOO0O oooOO0O = (C1029OooOO0O) arrayList.get(o00Oo0);
                    if (oooOO0O.eyd3OXAZgV() != i) {
                        if (oooOO0O.eyd3OXAZgV() < i) {
                            break;
                        }
                        o00Oo0--;
                    } else {
                        return oooOO0O.OooO00o();
                    }
                }
            } else {
                int size = arrayList.size();
                int i3 = 0;
                while (i3 < size) {
                    C1029OooOO0O oooOO0O2 = (C1029OooOO0O) arrayList.get(i3);
                    if (oooOO0O2.eyd3OXAZgV() != i) {
                        if (oooOO0O2.eyd3OXAZgV() > i) {
                            break;
                        }
                        i3++;
                    } else {
                        return oooOO0O2.OooO00o();
                    }
                }
            }
        }
        return i2;
    }

    public final void BsUTWEAMAI(C1029OooOO0O oooOO0O, C1043eyd3OXAZgV eyd3oxazgv) {
        List list;
        int i;
        C1029OooOO0O oooOO0O2 = oooOO0O;
        while (eyd3oxazgv.Wja3o2vx62().size() > oooOO0O.SJowARcXwM()) {
            C8182OooOOOo.o000OOo(eyd3oxazgv.Wja3o2vx62());
        }
        while (eyd3oxazgv.Wja3o2vx62().size() < oooOO0O.SJowARcXwM()) {
            int size = eyd3oxazgv.Wja3o2vx62().size();
            long cWbN6pumKk = oooOO0O2.cWbN6pumKk(size);
            List Wja3o2vx62 = eyd3oxazgv.Wja3o2vx62();
            long HISPj7KHQ7 = eyd3oxazgv.HISPj7KHQ7();
            int i2 = C1492cWbN6pumKk.HISPj7KHQ7;
            Wja3o2vx62.add(new C1037OooOOoo(Wja3o2vx62.HISPj7KHQ7(((int) (cWbN6pumKk >> 32)) - ((int) (HISPj7KHQ7 >> 32)), ((int) (cWbN6pumKk & 4294967295L)) - ((int) (4294967295L & HISPj7KHQ7))), oooOO0O2.BsUTWEAMAI(size)));
        }
        List Wja3o2vx622 = eyd3oxazgv.Wja3o2vx62();
        int size2 = Wja3o2vx622.size();
        int i3 = 0;
        while (i3 < size2) {
            C1037OooOOoo oooOOoo = (C1037OooOOoo) Wja3o2vx622.get(i3);
            long DxDJysLV5r = oooOOoo.DxDJysLV5r();
            long HISPj7KHQ72 = eyd3oxazgv.HISPj7KHQ7();
            int i4 = C1492cWbN6pumKk.HISPj7KHQ7;
            long HISPj7KHQ73 = Wja3o2vx62.HISPj7KHQ7(((int) (DxDJysLV5r >> 32)) + ((int) (HISPj7KHQ72 >> 32)), ((int) (DxDJysLV5r & 4294967295L)) + ((int) (HISPj7KHQ72 & 4294967295L)));
            long cWbN6pumKk2 = oooOO0O2.cWbN6pumKk(i3);
            oooOOoo.R7N8DF4OVS(oooOO0O2.BsUTWEAMAI(i3));
            C0844OooOO0O HISPj7KHQ74 = oooOO0O2.HISPj7KHQ7(i3);
            if (HISPj7KHQ73 == cWbN6pumKk2) {
                list = Wja3o2vx622;
                i = 1;
            } else {
                long HISPj7KHQ75 = eyd3oxazgv.HISPj7KHQ7();
                list = Wja3o2vx622;
                oooOOoo.cWbN6pumKk(Wja3o2vx62.HISPj7KHQ7(((int) (cWbN6pumKk2 >> 32)) - ((int) (HISPj7KHQ75 >> 32)), ((int) (cWbN6pumKk2 & 4294967295L)) - ((int) (HISPj7KHQ75 & 4294967295L))));
                if (HISPj7KHQ74 != null) {
                    i = 1;
                    oooOOoo.BsUTWEAMAI(true);
                    kotlinx.coroutines.HISPj7KHQ7.SJowARcXwM(this.scope, (C9869SJowARcXwM) null, (CoroutineStart) null, new LazyListItemPlacementAnimator$startAnimationsIfNeeded$1$1(oooOOoo, HISPj7KHQ74, (C9872eyd3OXAZgV<? super LazyListItemPlacementAnimator$startAnimationsIfNeeded$1$1>) null), 3);
                } else {
                    i = 1;
                }
            }
            i3 += i;
            Wja3o2vx622 = list;
        }
    }

    public final void DxDJysLV5r() {
        this.keyToItemInfoMap.clear();
        this.keyToIndexMap = HISPj7KHQ7.BsUTWEAMAI();
        this.viewportStartItemIndex = -1;
        this.viewportStartItemNotVisiblePartSize = 0;
        this.viewportEndItemIndex = -1;
        this.viewportEndItemNotVisiblePartSize = 0;
    }

    public final int Wja3o2vx62(long j) {
        long j2;
        if (this.isVertical) {
            int i = C1492cWbN6pumKk.HISPj7KHQ7;
            j2 = j & 4294967295L;
        } else {
            int i2 = C1492cWbN6pumKk.HISPj7KHQ7;
            j2 = j >> 32;
        }
        return (int) j2;
    }

    /* JADX WARNING: Removed duplicated region for block: B:68:0x0169  */
    /* JADX WARNING: Removed duplicated region for block: B:69:0x0170  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void eyd3OXAZgV(int r29, int r30, int r31, boolean r32, java.util.ArrayList r33, oOOO0O0O.Oooooo0.C1036OooOOo0 r34) {
        /*
            r28 = this;
            r0 = r28
            r1 = r33
            r2 = 1
            int r3 = r33.size()
            r4 = 0
            r5 = r4
        L_0x000b:
            if (r5 >= r3) goto L_0x03db
            java.lang.Object r6 = r1.get(r5)
            oOOO0O0O.Oooooo0.OooOO0O r6 = (oOOO0O0O.Oooooo0.C1029OooOO0O) r6
            boolean r6 = r6.Wja3o2vx62()
            if (r6 == 0) goto L_0x03cf
            boolean r3 = r0.isVertical
            if (r3 == 0) goto L_0x0020
            r5 = r31
            goto L_0x0022
        L_0x0020:
            r5 = r30
        L_0x0022:
            r6 = r29
            if (r32 == 0) goto L_0x0027
            int r6 = -r6
        L_0x0027:
            if (r3 == 0) goto L_0x002b
            r7 = r4
            goto L_0x002c
        L_0x002b:
            r7 = r6
        L_0x002c:
            if (r3 != 0) goto L_0x002f
            r6 = r4
        L_0x002f:
            long r6 = oOOO0O0O.oOOO0OO0.Wja3o2vx62.HISPj7KHQ7(r7, r6)
            java.lang.Object r3 = oOOO0O0O.oO0oO0.OooOO0.o00000oO(r33)
            oOOO0O0O.Oooooo0.OooOO0O r3 = (oOOO0O0O.Oooooo0.C1029OooOO0O) r3
            java.lang.Object r8 = oOOO0O0O.oO0oO0.OooOO0.o000OO(r33)
            oOOO0O0O.Oooooo0.OooOO0O r8 = (oOOO0O0O.Oooooo0.C1029OooOO0O) r8
            int r9 = r33.size()
            r10 = r4
            r11 = r10
        L_0x0045:
            if (r10 >= r9) goto L_0x006a
            java.lang.Object r12 = r1.get(r10)
            oOOO0O0O.Oooooo0.OooOO0O r12 = (oOOO0O0O.Oooooo0.C1029OooOO0O) r12
            java.util.Map<java.lang.Object, oOOO0O0O.Oooooo0.eyd3OXAZgV> r13 = r0.keyToItemInfoMap
            java.lang.Object r14 = r12.DxDJysLV5r()
            java.lang.Object r13 = r13.get(r14)
            oOOO0O0O.Oooooo0.eyd3OXAZgV r13 = (oOOO0O0O.Oooooo0.C1043eyd3OXAZgV) r13
            if (r13 != 0) goto L_0x005c
            goto L_0x0063
        L_0x005c:
            int r14 = r12.eyd3OXAZgV()
            r13.eyd3OXAZgV(r14)
        L_0x0063:
            int r12 = r12.OooO00o()
            int r11 = r11 + r12
            int r10 = r10 + r2
            goto L_0x0045
        L_0x006a:
            int r9 = r33.size()
            int r11 = r11 / r9
            java.util.Set<java.lang.Object> r9 = r0.positionedKeys
            r9.clear()
            int r9 = r33.size()
            r10 = r4
        L_0x0079:
            if (r10 >= r9) goto L_0x0275
            java.lang.Object r15 = r1.get(r10)
            oOOO0O0O.Oooooo0.OooOO0O r15 = (oOOO0O0O.Oooooo0.C1029OooOO0O) r15
            java.util.Set<java.lang.Object> r12 = r0.positionedKeys
            java.lang.Object r13 = r15.DxDJysLV5r()
            r12.add(r13)
            java.util.Map<java.lang.Object, oOOO0O0O.Oooooo0.eyd3OXAZgV> r12 = r0.keyToItemInfoMap
            java.lang.Object r13 = r15.DxDJysLV5r()
            java.lang.Object r12 = r12.get(r13)
            oOOO0O0O.Oooooo0.eyd3OXAZgV r12 = (oOOO0O0O.Oooooo0.C1043eyd3OXAZgV) r12
            if (r12 != 0) goto L_0x0220
            boolean r12 = r15.Wja3o2vx62()
            if (r12 == 0) goto L_0x0211
            oOOO0O0O.Oooooo0.eyd3OXAZgV r12 = new oOOO0O0O.Oooooo0.eyd3OXAZgV
            int r13 = r15.eyd3OXAZgV()
            r12.<init>(r13)
            java.util.Map<java.lang.Object, java.lang.Integer> r13 = r0.keyToIndexMap
            java.lang.Object r14 = r15.DxDJysLV5r()
            java.lang.Object r13 = r13.get(r14)
            java.lang.Integer r13 = (java.lang.Integer) r13
            r16 = r3
            long r2 = r15.cWbN6pumKk(r4)
            int r17 = r15.BsUTWEAMAI(r4)
            if (r13 != 0) goto L_0x00c5
            int r13 = r0.Wja3o2vx62(r2)
            goto L_0x0173
        L_0x00c5:
            if (r32 != 0) goto L_0x00cc
            int r18 = r0.Wja3o2vx62(r2)
            goto L_0x00d8
        L_0x00cc:
            int r18 = r0.Wja3o2vx62(r2)
            int r19 = r15.OooO00o()
            int r18 = r18 - r19
            int r18 = r18 + r17
        L_0x00d8:
            int r19 = r15.OooO00o()
            int r13 = r13.intValue()
            int r14 = r0.viewportEndItemIndex
            if (r32 != 0) goto L_0x00ea
            if (r14 >= r13) goto L_0x00e8
        L_0x00e6:
            r14 = 1
            goto L_0x00ed
        L_0x00e8:
            r14 = r4
            goto L_0x00ed
        L_0x00ea:
            if (r14 <= r13) goto L_0x00e8
            goto L_0x00e6
        L_0x00ed:
            int r4 = r0.viewportStartItemIndex
            if (r32 != 0) goto L_0x00f7
            if (r4 <= r13) goto L_0x00f5
        L_0x00f3:
            r4 = 1
            goto L_0x00fa
        L_0x00f5:
            r4 = 0
            goto L_0x00fa
        L_0x00f7:
            if (r4 >= r13) goto L_0x00f5
            goto L_0x00f3
        L_0x00fa:
            if (r14 == 0) goto L_0x0132
            if (r32 != 0) goto L_0x0107
            int r4 = r0.viewportEndItemIndex
            r14 = 1
            int r4 = r4 + r14
            oOOO0O0O.oO0oOOoO.SJowARcXwM r4 = oOOO0O0O.o0ooO00o.C6676OooO0o.o0000oo(r4, r13)
            goto L_0x010f
        L_0x0107:
            r14 = 1
            int r13 = r13 + r14
            int r4 = r0.viewportEndItemIndex
            oOOO0O0O.oO0oOOoO.SJowARcXwM r4 = oOOO0O0O.o0ooO00o.C6676OooO0o.o0000oo(r13, r4)
        L_0x010f:
            int r13 = r4.HISPj7KHQ7()
            int r4 = r4.DxDJysLV5r()
            r18 = 0
            if (r13 > r4) goto L_0x0126
        L_0x011b:
            int r19 = HISPj7KHQ7(r1, r13, r11)
            int r18 = r19 + r18
            if (r13 == r4) goto L_0x0126
            int r13 = r13 + r14
            r14 = 1
            goto L_0x011b
        L_0x0126:
            int r4 = r0.viewportEndItemNotVisiblePartSize
            int r4 = r4 + r5
            int r4 = r4 + r18
            int r13 = r0.Wja3o2vx62(r6)
        L_0x012f:
            int r18 = r13 + r4
            goto L_0x0167
        L_0x0132:
            if (r4 == 0) goto L_0x0167
            if (r32 != 0) goto L_0x013f
            r4 = 1
            int r13 = r13 + r4
            int r14 = r0.viewportStartItemIndex
            oOOO0O0O.oO0oOOoO.SJowARcXwM r13 = oOOO0O0O.o0ooO00o.C6676OooO0o.o0000oo(r13, r14)
            goto L_0x0147
        L_0x013f:
            r4 = 1
            int r14 = r0.viewportStartItemIndex
            int r14 = r14 + r4
            oOOO0O0O.oO0oOOoO.SJowARcXwM r13 = oOOO0O0O.o0ooO00o.C6676OooO0o.o0000oo(r14, r13)
        L_0x0147:
            int r14 = r13.HISPj7KHQ7()
            int r13 = r13.DxDJysLV5r()
            if (r14 > r13) goto L_0x015e
        L_0x0151:
            int r18 = HISPj7KHQ7(r1, r14, r11)
            int r19 = r18 + r19
            if (r14 == r13) goto L_0x015e
            int r18 = r14 + 1
            r14 = r18
            goto L_0x0151
        L_0x015e:
            int r4 = r0.viewportStartItemNotVisiblePartSize
            int r4 = r4 - r19
            int r13 = r0.Wja3o2vx62(r6)
            goto L_0x012f
        L_0x0167:
            if (r32 == 0) goto L_0x0170
            int r4 = r15.OyIbF7L6XB()
            int r4 = r4 - r17
            goto L_0x0171
        L_0x0170:
            r4 = 0
        L_0x0171:
            int r13 = r18 + r4
        L_0x0173:
            boolean r4 = r0.isVertical
            if (r4 == 0) goto L_0x017e
            r4 = 0
            r14 = 1
            long r17 = oOOO0O0O.o000Ooo.C1492cWbN6pumKk.Wja3o2vx62(r4, r13, r14, r2)
            goto L_0x0184
        L_0x017e:
            r4 = 0
            r14 = 2
            long r17 = oOOO0O0O.o000Ooo.C1492cWbN6pumKk.Wja3o2vx62(r13, r4, r14, r2)
        L_0x0184:
            int r13 = r15.SJowARcXwM()
            r14 = r4
        L_0x0189:
            if (r14 >= r13) goto L_0x01f7
            long r21 = r15.cWbN6pumKk(r14)
            r23 = r5
            r19 = 32
            long r4 = r21 >> r19
            int r4 = (int) r4
            r5 = r8
            r24 = r9
            long r8 = r2 >> r19
            int r8 = (int) r8
            int r4 = r4 - r8
            r25 = r10
            r19 = r11
            r8 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r10 = r21 & r8
            int r10 = (int) r10
            r21 = r6
            r7 = r5
            long r5 = r2 & r8
            int r5 = (int) r5
            int r10 = r10 - r5
            long r4 = oOOO0O0O.oOOO0OO0.Wja3o2vx62.HISPj7KHQ7(r4, r10)
            java.util.List r6 = r12.Wja3o2vx62()
            oOOO0O0O.Oooooo0.OooOOoo r8 = new oOOO0O0O.Oooooo0.OooOOoo
            r9 = 32
            long r10 = r17 >> r9
            int r10 = (int) r10
            r26 = r2
            long r1 = r4 >> r9
            int r1 = (int) r1
            int r10 = r10 + r1
            r3 = r12
            r1 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r11 = r17 & r1
            int r9 = (int) r11
            long r4 = r4 & r1
            int r1 = (int) r4
            int r9 = r9 + r1
            long r1 = oOOO0O0O.oOOO0OO0.Wja3o2vx62.HISPj7KHQ7(r10, r9)
            int r4 = r15.BsUTWEAMAI(r14)
            r8.<init>(r1, r4)
            r6.add(r8)
            kotlin.Unit r1 = kotlin.Unit.INSTANCE
            r1 = 1
            int r2 = r14 + 1
            r1 = r33
            r14 = r2
            r12 = r3
            r8 = r7
            r11 = r19
            r6 = r21
            r5 = r23
            r9 = r24
            r10 = r25
            r2 = r26
            r4 = 0
            goto L_0x0189
        L_0x01f7:
            r23 = r5
            r21 = r6
            r7 = r8
            r24 = r9
            r25 = r10
            r19 = r11
            r3 = r12
            java.util.Map<java.lang.Object, oOOO0O0O.Oooooo0.eyd3OXAZgV> r1 = r0.keyToItemInfoMap
            java.lang.Object r2 = r15.DxDJysLV5r()
            r1.put(r2, r3)
            r0.BsUTWEAMAI(r15, r3)
        L_0x020f:
            r1 = 1
            goto L_0x0262
        L_0x0211:
            r16 = r3
            r23 = r5
            r21 = r6
            r7 = r8
            r24 = r9
            r25 = r10
            r19 = r11
            r1 = r2
            goto L_0x0262
        L_0x0220:
            r16 = r3
            r23 = r5
            r21 = r6
            r7 = r8
            r24 = r9
            r25 = r10
            r19 = r11
            boolean r1 = r15.Wja3o2vx62()
            if (r1 == 0) goto L_0x0258
            long r1 = r12.HISPj7KHQ7()
            int r3 = oOOO0O0O.o000Ooo.C1492cWbN6pumKk.HISPj7KHQ7
            r3 = 32
            long r4 = r1 >> r3
            int r4 = (int) r4
            long r5 = r21 >> r3
            int r3 = (int) r5
            int r4 = r4 + r3
            r5 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r1 = r1 & r5
            int r1 = (int) r1
            long r2 = r21 & r5
            int r2 = (int) r2
            int r1 = r1 + r2
            long r1 = oOOO0O0O.oOOO0OO0.Wja3o2vx62.HISPj7KHQ7(r4, r1)
            r12.DxDJysLV5r(r1)
            r0.BsUTWEAMAI(r15, r12)
            goto L_0x020f
        L_0x0258:
            java.util.Map<java.lang.Object, oOOO0O0O.Oooooo0.eyd3OXAZgV> r1 = r0.keyToItemInfoMap
            java.lang.Object r2 = r15.DxDJysLV5r()
            r1.remove(r2)
            goto L_0x020f
        L_0x0262:
            int r10 = r25 + 1
            r2 = r1
            r8 = r7
            r3 = r16
            r11 = r19
            r6 = r21
            r5 = r23
            r9 = r24
            r4 = 0
            r1 = r33
            goto L_0x0079
        L_0x0275:
            r16 = r3
            r23 = r5
            r21 = r6
            r7 = r8
            if (r32 != 0) goto L_0x029e
            int r1 = r16.eyd3OXAZgV()
            r0.viewportStartItemIndex = r1
            int r1 = r16.R7N8DF4OVS()
            r0.viewportStartItemNotVisiblePartSize = r1
            int r1 = r7.eyd3OXAZgV()
            r0.viewportEndItemIndex = r1
            int r1 = r7.R7N8DF4OVS()
            int r2 = r7.OooO00o()
            int r2 = r2 + r1
            int r2 = r2 - r23
            r0.viewportEndItemNotVisiblePartSize = r2
            goto L_0x02c8
        L_0x029e:
            int r1 = r7.eyd3OXAZgV()
            r0.viewportStartItemIndex = r1
            int r1 = r7.R7N8DF4OVS()
            int r5 = r23 - r1
            int r1 = r7.OyIbF7L6XB()
            int r5 = r5 - r1
            r0.viewportStartItemNotVisiblePartSize = r5
            int r1 = r16.eyd3OXAZgV()
            r0.viewportEndItemIndex = r1
            int r1 = r16.R7N8DF4OVS()
            int r1 = -r1
            int r2 = r16.OooO00o()
            int r3 = r16.OyIbF7L6XB()
            int r2 = r2 - r3
            int r2 = r2 + r1
            r0.viewportEndItemNotVisiblePartSize = r2
        L_0x02c8:
            java.util.Map<java.lang.Object, oOOO0O0O.Oooooo0.eyd3OXAZgV> r1 = r0.keyToItemInfoMap
            java.util.Set r1 = r1.entrySet()
            java.util.Iterator r1 = r1.iterator()
        L_0x02d2:
            boolean r2 = r1.hasNext()
            if (r2 == 0) goto L_0x03c6
            java.lang.Object r2 = r1.next()
            java.util.Map$Entry r2 = (java.util.Map.Entry) r2
            java.util.Set<java.lang.Object> r3 = r0.positionedKeys
            java.lang.Object r4 = r2.getKey()
            boolean r3 = r3.contains(r4)
            if (r3 != 0) goto L_0x03c2
            java.lang.Object r3 = r2.getValue()
            oOOO0O0O.Oooooo0.eyd3OXAZgV r3 = (oOOO0O0O.Oooooo0.C1043eyd3OXAZgV) r3
            long r4 = r3.HISPj7KHQ7()
            int r6 = oOOO0O0O.o000Ooo.C1492cWbN6pumKk.HISPj7KHQ7
            r6 = 32
            long r7 = r4 >> r6
            int r7 = (int) r7
            long r8 = r21 >> r6
            int r6 = (int) r8
            int r7 = r7 + r6
            r8 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r4 = r4 & r8
            int r4 = (int) r4
            long r5 = r21 & r8
            int r5 = (int) r5
            int r4 = r4 + r5
            long r4 = oOOO0O0O.oOOO0OO0.Wja3o2vx62.HISPj7KHQ7(r7, r4)
            r3.DxDJysLV5r(r4)
            java.util.Map r4 = r34.eyd3OXAZgV()
            java.lang.Object r2 = r2.getKey()
            java.lang.Object r2 = r4.get(r2)
            java.lang.Integer r2 = (java.lang.Integer) r2
            java.util.List r4 = r3.Wja3o2vx62()
            int r5 = r4.size()
            r6 = 0
        L_0x0328:
            if (r6 >= r5) goto L_0x036f
            java.lang.Object r7 = r4.get(r6)
            oOOO0O0O.Oooooo0.OooOOoo r7 = (oOOO0O0O.Oooooo0.C1037OooOOoo) r7
            long r8 = r7.DxDJysLV5r()
            long r10 = r3.HISPj7KHQ7()
            r12 = 32
            long r14 = r8 >> r12
            int r13 = (int) r14
            long r14 = r10 >> r12
            int r14 = (int) r14
            int r13 = r13 + r14
            r15 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r8 = r8 & r15
            int r8 = (int) r8
            long r9 = r10 & r15
            int r9 = (int) r9
            int r8 = r8 + r9
            long r8 = oOOO0O0O.oOOO0OO0.Wja3o2vx62.HISPj7KHQ7(r13, r8)
            int r10 = r0.Wja3o2vx62(r8)
            int r7 = r7.eyd3OXAZgV()
            int r7 = r7 + r10
            if (r7 <= 0) goto L_0x0368
            int r7 = r0.Wja3o2vx62(r8)
            r8 = r23
            if (r7 >= r8) goto L_0x0366
            r20 = 1
            goto L_0x037a
        L_0x0366:
            r7 = 1
            goto L_0x036b
        L_0x0368:
            r8 = r23
            goto L_0x0366
        L_0x036b:
            int r6 = r6 + r7
            r23 = r8
            goto L_0x0328
        L_0x036f:
            r8 = r23
            r12 = 32
            r15 = 4294967295(0xffffffff, double:2.1219957905E-314)
            r20 = 0
        L_0x037a:
            java.util.List r4 = r3.Wja3o2vx62()
            int r5 = r4.size()
            r6 = 0
        L_0x0383:
            if (r6 >= r5) goto L_0x0397
            java.lang.Object r7 = r4.get(r6)
            oOOO0O0O.Oooooo0.OooOOoo r7 = (oOOO0O0O.Oooooo0.C1037OooOOoo) r7
            boolean r7 = r7.Wja3o2vx62()
            if (r7 == 0) goto L_0x0394
            r7 = 1
            r14 = 1
            goto L_0x0399
        L_0x0394:
            r7 = 1
            int r6 = r6 + r7
            goto L_0x0383
        L_0x0397:
            r7 = 1
            r14 = 0
        L_0x0399:
            r4 = r14 ^ 1
            if (r20 != 0) goto L_0x03a3
            if (r4 != 0) goto L_0x03a0
            goto L_0x03a3
        L_0x03a0:
            r2 = r34
            goto L_0x03bb
        L_0x03a3:
            if (r2 == 0) goto L_0x03a0
            java.util.List r3 = r3.Wja3o2vx62()
            boolean r3 = r3.isEmpty()
            if (r3 == 0) goto L_0x03b0
            goto L_0x03a0
        L_0x03b0:
            int r1 = r2.intValue()
            r2 = r34
            r2.HISPj7KHQ7(r1)
            r1 = 0
            throw r1
        L_0x03bb:
            r1.remove()
            r23 = r8
            goto L_0x02d2
        L_0x03c2:
            r2 = r34
            goto L_0x02d2
        L_0x03c6:
            r2 = r34
            java.util.Map r1 = r34.eyd3OXAZgV()
            r0.keyToIndexMap = r1
            return
        L_0x03cf:
            r6 = r29
            r1 = r2
            r2 = r34
            int r5 = r5 + r1
            r2 = r1
            r4 = 0
            r1 = r33
            goto L_0x000b
        L_0x03db:
            r28.DxDJysLV5r()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.lazy.eyd3OXAZgV.eyd3OXAZgV(int, int, int, boolean, java.util.ArrayList, oOOO0O0O.Oooooo0.OooOOo0):void");
    }
}
