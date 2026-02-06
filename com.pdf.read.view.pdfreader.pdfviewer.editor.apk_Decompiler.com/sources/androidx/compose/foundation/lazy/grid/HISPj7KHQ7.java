package androidx.compose.foundation.lazy.grid;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Unit;
import kotlinx.coroutines.CoroutineStart;
import oOOO0O0O.Ooooo00.C0844OooOO0O;
import oOOO0O0O.Oooooo.C0997BsUTWEAMAI;
import oOOO0O0O.Oooooo.C1009OooOOoo;
import oOOO0O0O.Oooooo.OooO0o;
import oOOO0O0O.Oooooo.OooOOO;
import oOOO0O0O.o000Ooo.C1492cWbN6pumKk;
import oOOO0O0O.oO0oO0.C8182OooOOOo;
import oOOO0O0O.oO0oO0.OooOO0;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8259OooOO0O;
import oOOO0O0O.oO0oOoO0.C8365OooOo0;
import oOOO0O0O.oOOO0OO0.Wja3o2vx62;
import oOOO0O0O.oOo00OoO.C9869SJowARcXwM;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;

public final class HISPj7KHQ7 {
    /* access modifiers changed from: private */
    public final boolean isVertical;
    private Map<Object, Integer> keyToIndexMap = kotlin.collections.HISPj7KHQ7.BsUTWEAMAI();
    private final Map<Object, C0997BsUTWEAMAI> keyToItemInfoMap = new LinkedHashMap();
    private final Set<Object> positionedKeys = new LinkedHashSet();
    private final C8365OooOo0 scope;
    private int slotsPerLine;
    private int viewportEndItemIndex = -1;
    private int viewportEndItemNotVisiblePartSize;
    private int viewportStartItemIndex = -1;
    private int viewportStartItemNotVisiblePartSize;

    public HISPj7KHQ7(C8365OooOo0 oooOo0, boolean z) {
        C8255OooO0o0.OooOOO0(oooOo0, "scope");
        this.scope = oooOo0;
        this.isVertical = z;
    }

    public final void BsUTWEAMAI(OooO0o oooO0o, C0997BsUTWEAMAI bsUTWEAMAI) {
        List list;
        int i;
        OooO0o oooO0o2 = oooO0o;
        while (bsUTWEAMAI.eyd3OXAZgV().size() > oooO0o.OooO0o0()) {
            C8182OooOOOo.o000OOo(bsUTWEAMAI.eyd3OXAZgV());
        }
        while (bsUTWEAMAI.eyd3OXAZgV().size() < oooO0o.OooO0o0()) {
            int size = bsUTWEAMAI.eyd3OXAZgV().size();
            long OooO0OO = oooO0o.OooO0OO();
            List eyd3OXAZgV = bsUTWEAMAI.eyd3OXAZgV();
            long Wja3o2vx62 = bsUTWEAMAI.Wja3o2vx62();
            int i2 = C1492cWbN6pumKk.HISPj7KHQ7;
            eyd3OXAZgV.add(new C1009OooOOoo(Wja3o2vx62.HISPj7KHQ7(((int) (OooO0OO >> 32)) - ((int) (Wja3o2vx62 >> 32)), ((int) (OooO0OO & 4294967295L)) - ((int) (4294967295L & Wja3o2vx62))), oooO0o2.OooO00o(size)));
        }
        List eyd3OXAZgV2 = bsUTWEAMAI.eyd3OXAZgV();
        int size2 = eyd3OXAZgV2.size();
        int i3 = 0;
        while (i3 < size2) {
            C1009OooOOoo oooOOoo = (C1009OooOOoo) eyd3OXAZgV2.get(i3);
            long DxDJysLV5r = oooOOoo.DxDJysLV5r();
            long Wja3o2vx622 = bsUTWEAMAI.Wja3o2vx62();
            int i4 = C1492cWbN6pumKk.HISPj7KHQ7;
            long HISPj7KHQ7 = Wja3o2vx62.HISPj7KHQ7(((int) (DxDJysLV5r >> 32)) + ((int) (Wja3o2vx622 >> 32)), ((int) (DxDJysLV5r & 4294967295L)) + ((int) (Wja3o2vx622 & 4294967295L)));
            long OooO0Oo = oooO0o.OooO0Oo();
            oooOOoo.R7N8DF4OVS(oooO0o2.OooO00o(i3));
            C0844OooOO0O HISPj7KHQ72 = oooO0o2.HISPj7KHQ7(i3);
            if (HISPj7KHQ7 == OooO0Oo) {
                list = eyd3OXAZgV2;
                i = 1;
            } else {
                long Wja3o2vx623 = bsUTWEAMAI.Wja3o2vx62();
                list = eyd3OXAZgV2;
                oooOOoo.cWbN6pumKk(Wja3o2vx62.HISPj7KHQ7(((int) (OooO0Oo >> 32)) - ((int) (Wja3o2vx623 >> 32)), ((int) (OooO0Oo & 4294967295L)) - ((int) (Wja3o2vx623 & 4294967295L))));
                if (HISPj7KHQ72 != null) {
                    i = 1;
                    oooOOoo.BsUTWEAMAI(true);
                    kotlinx.coroutines.HISPj7KHQ7.SJowARcXwM(this.scope, (C9869SJowARcXwM) null, (CoroutineStart) null, new LazyGridItemPlacementAnimator$startAnimationsIfNeeded$1$1(oooOOoo, HISPj7KHQ72, (C9872eyd3OXAZgV<? super LazyGridItemPlacementAnimator$startAnimationsIfNeeded$1$1>) null), 3);
                } else {
                    i = 1;
                }
            }
            i3 += i;
            eyd3OXAZgV2 = list;
        }
    }

    public final void DxDJysLV5r() {
        this.keyToItemInfoMap.clear();
        this.keyToIndexMap = kotlin.collections.HISPj7KHQ7.BsUTWEAMAI();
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

    public final void eyd3OXAZgV(int i, int i2, int i3, int i4, boolean z, ArrayList arrayList, OooOOO oooOOO) {
        long j;
        int i5;
        boolean z2;
        boolean z3;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        long j2;
        int i11;
        ArrayList arrayList2 = arrayList;
        int i12 = 1;
        int size = arrayList.size();
        int i13 = 0;
        while (i13 < size) {
            if (((OooO0o) arrayList2.get(i13)).BsUTWEAMAI()) {
                this.slotsPerLine = i4;
                boolean z4 = this.isVertical;
                int i14 = z4 ? i3 : i2;
                int i15 = i;
                int i16 = z ? -i15 : i15;
                int i17 = z4 ? 0 : i16;
                if (!z4) {
                    i16 = 0;
                }
                long HISPj7KHQ7 = Wja3o2vx62.HISPj7KHQ7(i17, i16);
                OooO0o oooO0o = (OooO0o) OooOO0.o00000oO(arrayList);
                OooO0o oooO0o2 = (OooO0o) OooOO0.o000OO(arrayList);
                int size2 = arrayList.size();
                for (int i18 = 0; i18 < size2; i18 += i12) {
                    OooO0o oooO0o3 = (OooO0o) arrayList2.get(i18);
                    C0997BsUTWEAMAI bsUTWEAMAI = this.keyToItemInfoMap.get(oooO0o3.cWbN6pumKk());
                    if (bsUTWEAMAI != null) {
                        bsUTWEAMAI.R7N8DF4OVS(oooO0o3.R7N8DF4OVS());
                        bsUTWEAMAI.BsUTWEAMAI(oooO0o3.DxDJysLV5r());
                        bsUTWEAMAI.DxDJysLV5r(oooO0o3.eyd3OXAZgV());
                    }
                }
                LazyGridItemPlacementAnimator$onMeasured$averageLineMainAxisSize$1$lineOf$1 lazyGridItemPlacementAnimator$onMeasured$averageLineMainAxisSize$1$lineOf$1 = new LazyGridItemPlacementAnimator$onMeasured$averageLineMainAxisSize$1$lineOf$1(this, arrayList2);
                int i19 = 0;
                int i20 = 0;
                int i21 = 0;
                while (i19 < arrayList.size()) {
                    int intValue = ((Number) lazyGridItemPlacementAnimator$onMeasured$averageLineMainAxisSize$1$lineOf$1.invoke(Integer.valueOf(i19))).intValue();
                    if (intValue == -1) {
                        i19 += i12;
                    } else {
                        int i22 = 0;
                        while (i19 < arrayList.size() && ((Number) lazyGridItemPlacementAnimator$onMeasured$averageLineMainAxisSize$1$lineOf$1.invoke(Integer.valueOf(i19))).intValue() == intValue) {
                            i22 = Math.max(i22, ((OooO0o) arrayList2.get(i19)).OooO0O0());
                            i19 += i12;
                        }
                        i20 += i22;
                        i21 += i12;
                    }
                }
                int i23 = i20 / i21;
                this.positionedKeys.clear();
                int size3 = arrayList.size();
                int i24 = 0;
                while (i24 < size3) {
                    OooO0o oooO0o4 = (OooO0o) arrayList2.get(i24);
                    this.positionedKeys.add(oooO0o4.cWbN6pumKk());
                    C0997BsUTWEAMAI bsUTWEAMAI2 = this.keyToItemInfoMap.get(oooO0o4.cWbN6pumKk());
                    if (bsUTWEAMAI2 != null) {
                        i7 = size3;
                        if (oooO0o4.BsUTWEAMAI()) {
                            long Wja3o2vx62 = bsUTWEAMAI2.Wja3o2vx62();
                            int i25 = C1492cWbN6pumKk.HISPj7KHQ7;
                            i6 = i14;
                            bsUTWEAMAI2.cWbN6pumKk(Wja3o2vx62.HISPj7KHQ7(((int) (Wja3o2vx62 >> 32)) + ((int) (HISPj7KHQ7 >> 32)), ((int) (Wja3o2vx62 & 4294967295L)) + ((int) (4294967295L & HISPj7KHQ7))));
                            BsUTWEAMAI(oooO0o4, bsUTWEAMAI2);
                        } else {
                            i6 = i14;
                            this.keyToItemInfoMap.remove(oooO0o4.cWbN6pumKk());
                        }
                    } else if (oooO0o4.BsUTWEAMAI()) {
                        C0997BsUTWEAMAI bsUTWEAMAI3 = new C0997BsUTWEAMAI(oooO0o4.R7N8DF4OVS(), oooO0o4.DxDJysLV5r(), oooO0o4.eyd3OXAZgV());
                        Integer num = this.keyToIndexMap.get(oooO0o4.cWbN6pumKk());
                        long OooO0Oo = oooO0o4.OooO0Oo();
                        if (num == null) {
                            i10 = Wja3o2vx62(OooO0Oo);
                            i9 = i12;
                        } else {
                            int Wja3o2vx622 = !z ? Wja3o2vx62(OooO0Oo) : Wja3o2vx62(OooO0Oo) - oooO0o4.OooO0O0();
                            int OooO0O0 = oooO0o4.OooO0O0();
                            int intValue2 = num.intValue();
                            if (this.slotsPerLine != 0) {
                                int i26 = this.viewportEndItemIndex;
                                boolean z5 = z ? i26 > intValue2 : i26 < intValue2;
                                int i27 = this.viewportStartItemIndex;
                                boolean z6 = z ? i27 < intValue2 : i27 > intValue2;
                                if (z5) {
                                    int abs = Math.abs(intValue2 - this.viewportEndItemIndex);
                                    int i28 = this.slotsPerLine;
                                    i10 = Wja3o2vx62(HISPj7KHQ7) + (((((abs + i28) - 1) / i28) - 1) * i23) + this.viewportEndItemNotVisiblePartSize + i14;
                                    i9 = 1;
                                } else if (z6) {
                                    int abs2 = Math.abs(this.viewportStartItemIndex - intValue2);
                                    int i29 = this.slotsPerLine;
                                    i9 = 1;
                                    i10 = Wja3o2vx62(HISPj7KHQ7) + ((this.viewportStartItemNotVisiblePartSize - OooO0O0) - (((((abs2 + i29) - 1) / i29) - 1) * i23));
                                } else {
                                    i9 = 1;
                                    i10 = Wja3o2vx622;
                                }
                            } else {
                                throw new IllegalArgumentException("Failed requirement.".toString());
                            }
                        }
                        if (this.isVertical) {
                            i11 = 0;
                            j2 = C1492cWbN6pumKk.Wja3o2vx62(0, i10, i9, OooO0Oo);
                        } else {
                            i11 = 0;
                            j2 = C1492cWbN6pumKk.Wja3o2vx62(i10, 0, 2, OooO0Oo);
                        }
                        int OooO0o0 = oooO0o4.OooO0o0();
                        int i30 = i11;
                        while (i30 < OooO0o0) {
                            int i31 = OooO0o0;
                            bsUTWEAMAI3.eyd3OXAZgV().add(new C1009OooOOoo(j2, oooO0o4.OooO00o(i30)));
                            Unit unit = Unit.INSTANCE;
                            i30++;
                            OooO0o0 = i31;
                            size3 = size3;
                        }
                        i7 = size3;
                        this.keyToItemInfoMap.put(oooO0o4.cWbN6pumKk(), bsUTWEAMAI3);
                        BsUTWEAMAI(oooO0o4, bsUTWEAMAI3);
                        i6 = i14;
                    } else {
                        i7 = size3;
                        i8 = i12;
                        i6 = i14;
                        i24 += i8;
                        size3 = i7;
                        i14 = i6;
                        i12 = i8;
                        arrayList2 = arrayList;
                    }
                    i8 = 1;
                    i24 += i8;
                    size3 = i7;
                    i14 = i6;
                    i12 = i8;
                    arrayList2 = arrayList;
                }
                int i32 = i14;
                if (!z) {
                    this.viewportStartItemIndex = oooO0o.R7N8DF4OVS();
                    this.viewportStartItemNotVisiblePartSize = Wja3o2vx62(oooO0o.OooO0OO());
                    this.viewportEndItemIndex = oooO0o2.R7N8DF4OVS();
                    this.viewportEndItemNotVisiblePartSize = (oooO0o2.OyIbF7L6XB() + Wja3o2vx62(oooO0o2.OooO0OO())) - i32;
                } else {
                    this.viewportStartItemIndex = oooO0o2.R7N8DF4OVS();
                    this.viewportStartItemNotVisiblePartSize = (i32 - Wja3o2vx62(oooO0o2.OooO0OO())) - oooO0o2.SJowARcXwM();
                    this.viewportEndItemIndex = oooO0o.R7N8DF4OVS();
                    this.viewportEndItemNotVisiblePartSize = (oooO0o.OyIbF7L6XB() - ((int) (this.isVertical ? oooO0o.OooO0oO() & 4294967295L : oooO0o.OooO0oO() >> 32))) + (-Wja3o2vx62(oooO0o.OooO0OO()));
                }
                Iterator<Map.Entry<Object, C0997BsUTWEAMAI>> it2 = this.keyToItemInfoMap.entrySet().iterator();
                while (it2.hasNext()) {
                    Map.Entry next = it2.next();
                    if (!this.positionedKeys.contains(next.getKey())) {
                        C0997BsUTWEAMAI bsUTWEAMAI4 = (C0997BsUTWEAMAI) next.getValue();
                        long Wja3o2vx623 = bsUTWEAMAI4.Wja3o2vx62();
                        int i33 = C1492cWbN6pumKk.HISPj7KHQ7;
                        bsUTWEAMAI4.cWbN6pumKk(Wja3o2vx62.HISPj7KHQ7(((int) (Wja3o2vx623 >> 32)) + ((int) (HISPj7KHQ7 >> 32)), ((int) (Wja3o2vx623 & 4294967295L)) + ((int) (HISPj7KHQ7 & 4294967295L))));
                        Integer num2 = (Integer) oooOOO.Wja3o2vx62().get(next.getKey());
                        List eyd3OXAZgV = bsUTWEAMAI4.eyd3OXAZgV();
                        int size4 = eyd3OXAZgV.size();
                        int i34 = 0;
                        while (true) {
                            if (i34 >= size4) {
                                j = HISPj7KHQ7;
                                i5 = i32;
                                z2 = false;
                                break;
                            }
                            C1009OooOOoo oooOOoo = (C1009OooOOoo) eyd3OXAZgV.get(i34);
                            long DxDJysLV5r = oooOOoo.DxDJysLV5r();
                            long Wja3o2vx624 = bsUTWEAMAI4.Wja3o2vx62();
                            List list = eyd3OXAZgV;
                            int i35 = size4;
                            j = HISPj7KHQ7;
                            long HISPj7KHQ72 = Wja3o2vx62.HISPj7KHQ7(((int) (DxDJysLV5r >> 32)) + ((int) (Wja3o2vx624 >> 32)), ((int) (DxDJysLV5r & 4294967295L)) + ((int) (Wja3o2vx624 & 4294967295L)));
                            if (oooOOoo.eyd3OXAZgV() + Wja3o2vx62(HISPj7KHQ72) > 0) {
                                i5 = i32;
                                if (Wja3o2vx62(HISPj7KHQ72) < i5) {
                                    z2 = true;
                                    break;
                                }
                            } else {
                                i5 = i32;
                            }
                            i34++;
                            eyd3OXAZgV = list;
                            size4 = i35;
                            i32 = i5;
                            HISPj7KHQ7 = j;
                        }
                        List eyd3OXAZgV2 = bsUTWEAMAI4.eyd3OXAZgV();
                        int size5 = eyd3OXAZgV2.size();
                        int i36 = 0;
                        while (true) {
                            if (i36 >= size5) {
                                z3 = false;
                                break;
                            } else if (((C1009OooOOoo) eyd3OXAZgV2.get(i36)).Wja3o2vx62()) {
                                z3 = true;
                                break;
                            } else {
                                i36++;
                            }
                        }
                        boolean z7 = !z3;
                        if ((z2 || !z7) && num2 != null && !bsUTWEAMAI4.eyd3OXAZgV().isEmpty()) {
                            int intValue3 = num2.intValue();
                            if (this.isVertical) {
                                C8259OooOO0O.OooOoO(bsUTWEAMAI4.HISPj7KHQ7());
                            } else {
                                C8259OooOO0O.OooOoO0(bsUTWEAMAI4.HISPj7KHQ7());
                            }
                            oooOOO.HISPj7KHQ7(intValue3);
                            throw null;
                        }
                        OooOOO oooOOO2 = oooOOO;
                        it2.remove();
                        i32 = i5;
                        HISPj7KHQ7 = j;
                    } else {
                        OooOOO oooOOO3 = oooOOO;
                    }
                }
                OooOOO oooOOO4 = oooOOO;
                this.keyToIndexMap = oooOOO.Wja3o2vx62();
                return;
            }
            int i37 = i;
            int i38 = i4;
            int i39 = i12;
            OooOOO oooOOO5 = oooOOO;
            i13 += i39;
            i12 = i39;
            arrayList2 = arrayList;
        }
        DxDJysLV5r();
    }
}
