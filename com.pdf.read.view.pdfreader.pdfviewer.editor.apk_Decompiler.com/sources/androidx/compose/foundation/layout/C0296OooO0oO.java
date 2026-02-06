package androidx.compose.foundation.layout;

import java.util.List;
import kotlin.collections.HISPj7KHQ7;
import kotlin.jvm.functions.Function5;
import kotlin.jvm.internal.Ref$IntRef;
import oOOO0O0O.OooooOo.C0959OooOOO;
import oOOO0O0O.OooooOo.C0972OooOoO0;
import oOOO0O0O.OooooOo.C0975OooOoo0;
import oOOO0O0O.o0000OO.C1178OooOO0o;
import oOOO0O0O.o0000OO.C1179OooOOOo;
import oOOO0O0O.o0000OO.C1186OooOoO;
import oOOO0O0O.o0000OO.OooO0O0;
import oOOO0O0O.o0000OO.OooOOO;
import oOOO0O0O.o0000OO.OooOOO0;
import oOOO0O0O.o000Ooo.C1483HISPj7KHQ7;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOOO.C8275HISPj7KHQ7;
import oOOO0O0O.oOOO0OO0.Wja3o2vx62;

/* renamed from: androidx.compose.foundation.layout.OooO0oO  reason: case insensitive filesystem */
public final class C0296OooO0oO implements OooOOO0 {
    public final /* synthetic */ C0959OooOOO BsUTWEAMAI;
    public final /* synthetic */ Function5 DxDJysLV5r;
    public final /* synthetic */ LayoutOrientation HISPj7KHQ7;
    public final /* synthetic */ float Wja3o2vx62;
    public final /* synthetic */ SizeMode eyd3OXAZgV;

    public C0296OooO0oO(float f, LayoutOrientation layoutOrientation, SizeMode sizeMode, Function5 function5, C0959OooOOO oooOOO) {
        this.HISPj7KHQ7 = layoutOrientation;
        this.Wja3o2vx62 = f;
        this.eyd3OXAZgV = sizeMode;
        this.DxDJysLV5r = function5;
        this.BsUTWEAMAI = oooOOO;
    }

    public final OooOOO BsUTWEAMAI(C1179OooOOOo oooOOOo, List list, long j) {
        int i;
        float f;
        int i2;
        int i3;
        C0972OooOoO0 oooOoO0;
        int i4;
        C1179OooOOOo oooOOOo2 = oooOOOo;
        List list2 = list;
        C8255OooO0o0.OooOOO0(oooOOOo2, "$this$measure");
        LayoutOrientation layoutOrientation = LayoutOrientation.Horizontal;
        LayoutOrientation layoutOrientation2 = this.HISPj7KHQ7;
        C0972OooOoO0 oooOoO02 = new C0972OooOoO0(layoutOrientation2 == layoutOrientation ? C1483HISPj7KHQ7.OooO0O0(j) : C1483HISPj7KHQ7.OooO00o(j), layoutOrientation2 == layoutOrientation ? C1483HISPj7KHQ7.OyIbF7L6XB(j) : C1483HISPj7KHQ7.SJowARcXwM(j), layoutOrientation2 == layoutOrientation ? C1483HISPj7KHQ7.OooO00o(j) : C1483HISPj7KHQ7.OooO0O0(j), layoutOrientation2 == layoutOrientation ? C1483HISPj7KHQ7.SJowARcXwM(j) : C1483HISPj7KHQ7.OyIbF7L6XB(j));
        int OooOo00 = oooOOOo2.OooOo00(this.Wja3o2vx62);
        C1186OooOoO[] oooOoOArr = new C1186OooOoO[list.size()];
        int size = list.size();
        C0975OooOoo0[] oooOoo0Arr = new C0975OooOoo0[size];
        for (int i5 = 0; i5 < size; i5++) {
            oooOoo0Arr[i5] = Wja3o2vx62.OooOo((OooO0O0) list2.get(i5));
        }
        int size2 = list.size();
        int i6 = 0;
        int i7 = 0;
        int i8 = 0;
        float f2 = 0.0f;
        int i9 = 0;
        int i10 = 0;
        while (i7 < size2) {
            C1178OooOO0o oooOO0o = (C1178OooOO0o) list2.get(i7);
            float Oooo00O = Wja3o2vx62.Oooo00O(oooOoo0Arr[i7]);
            if (Oooo00O > 0.0f) {
                f2 += Oooo00O;
                i8++;
                oooOoO0 = oooOoO02;
                i4 = size2;
            } else {
                i4 = size2;
                int DxDJysLV5r2 = oooOoO02.DxDJysLV5r();
                oooOoO0 = oooOoO02;
                C1186OooOoO cWbN6pumKk = oooOO0o.cWbN6pumKk(C0972OooOoO0.HISPj7KHQ7(oooOoO02, DxDJysLV5r2 == Integer.MAX_VALUE ? Integer.MAX_VALUE : DxDJysLV5r2 - i9).R7N8DF4OVS(layoutOrientation2));
                i10 = Math.min(OooOo00, (DxDJysLV5r2 - i9) - Wja3o2vx62.OyIbF7L6XB(cWbN6pumKk, layoutOrientation2));
                i9 += Wja3o2vx62.OyIbF7L6XB(cWbN6pumKk, layoutOrientation2) + i10;
                int max = Math.max(i6, layoutOrientation2 == LayoutOrientation.Horizontal ? cWbN6pumKk.OooO0oO() : cWbN6pumKk.OooOoOO());
                oooOoOArr[i7] = cWbN6pumKk;
                i6 = max;
            }
            i7++;
            C1179OooOOOo oooOOOo3 = oooOOOo;
            size2 = i4;
            oooOoO02 = oooOoO0;
        }
        C0972OooOoO0 oooOoO03 = oooOoO02;
        if (i8 == 0) {
            i9 -= i10;
            i = 0;
        } else {
            int i11 = (f2 > 0.0f ? 1 : (f2 == 0.0f ? 0 : -1));
            int i12 = (i8 - 1) * OooOo00;
            int BsUTWEAMAI2 = (((i11 <= 0 || oooOoO03.DxDJysLV5r() == Integer.MAX_VALUE) ? oooOoO03.BsUTWEAMAI() : oooOoO03.DxDJysLV5r()) - i9) - i12;
            float f3 = i11 > 0 ? ((float) BsUTWEAMAI2) / f2 : 0.0f;
            int i13 = 0;
            for (int i14 = 0; i14 < size; i14++) {
                i13 += C8275HISPj7KHQ7.OoooOO0(Wja3o2vx62.Oooo00O(oooOoo0Arr[i14]) * f3);
            }
            int i15 = BsUTWEAMAI2 - i13;
            int size3 = list.size();
            int i16 = 0;
            int i17 = 0;
            while (i16 < size3) {
                if (oooOoOArr[i16] == null) {
                    C1178OooOO0o oooOO0o2 = (C1178OooOO0o) list2.get(i16);
                    C0975OooOoo0 oooOoo0 = oooOoo0Arr[i16];
                    float Oooo00O2 = Wja3o2vx62.Oooo00O(oooOoo0);
                    if (Oooo00O2 > 0.0f) {
                        int signum = Integer.signum(i15);
                        int i18 = i15 - signum;
                        int max2 = Math.max(0, C8275HISPj7KHQ7.OoooOO0(Oooo00O2 * f3) + signum);
                        if (!(oooOoo0 != null ? oooOoo0.Wja3o2vx62() : true) || max2 == Integer.MAX_VALUE) {
                            i2 = i18;
                            i3 = 0;
                        } else {
                            i2 = i18;
                            i3 = max2;
                        }
                        f = f3;
                        C1186OooOoO cWbN6pumKk2 = oooOO0o2.cWbN6pumKk(new C0972OooOoO0(i3, max2, 0, oooOoO03.Wja3o2vx62()).R7N8DF4OVS(layoutOrientation2));
                        i17 += Wja3o2vx62.OyIbF7L6XB(cWbN6pumKk2, layoutOrientation2);
                        int max3 = Math.max(i6, layoutOrientation2 == LayoutOrientation.Horizontal ? cWbN6pumKk2.OooO0oO() : cWbN6pumKk2.OooOoOO());
                        oooOoOArr[i16] = cWbN6pumKk2;
                        i6 = max3;
                        i15 = i2;
                    } else {
                        throw new IllegalStateException("All weights <= 0 should have placeables".toString());
                    }
                } else {
                    f = f3;
                }
                i16++;
                f3 = f;
            }
            int i19 = i17 + i12;
            int DxDJysLV5r3 = oooOoO03.DxDJysLV5r() - i9;
            i = i19 > DxDJysLV5r3 ? DxDJysLV5r3 : i19;
        }
        Ref$IntRef ref$IntRef = new Ref$IntRef();
        int max4 = Math.max(i9 + i, oooOoO03.BsUTWEAMAI());
        int max5 = (oooOoO03.Wja3o2vx62() == Integer.MAX_VALUE || this.eyd3OXAZgV != SizeMode.Expand) ? Math.max(i6, Math.max(oooOoO03.eyd3OXAZgV(), ref$IntRef.element)) : oooOoO03.Wja3o2vx62();
        LayoutOrientation layoutOrientation3 = LayoutOrientation.Horizontal;
        int i20 = layoutOrientation2 == layoutOrientation3 ? max4 : max5;
        int i21 = layoutOrientation2 == layoutOrientation3 ? max5 : max4;
        int size4 = list.size();
        int[] iArr = new int[size4];
        for (int i22 = 0; i22 < size4; i22++) {
            iArr[i22] = 0;
        }
        RowColumnImplKt$rowColumnMeasurePolicy$1$measure$4 rowColumnImplKt$rowColumnMeasurePolicy$1$measure$4 = r1;
        RowColumnImplKt$rowColumnMeasurePolicy$1$measure$4 rowColumnImplKt$rowColumnMeasurePolicy$1$measure$42 = new RowColumnImplKt$rowColumnMeasurePolicy$1$measure$4(list, oooOoOArr, this.DxDJysLV5r, max4, oooOOOo, iArr, this.HISPj7KHQ7, oooOoo0Arr, this.BsUTWEAMAI, max5, ref$IntRef);
        return oooOOOo.OooOooo(i20, i21, HISPj7KHQ7.BsUTWEAMAI(), rowColumnImplKt$rowColumnMeasurePolicy$1$measure$4);
    }

    public final int DxDJysLV5r(C1179OooOOOo oooOOOo, List list, int i) {
        C8255OooO0o0.OooOOO0(oooOOOo, "<this>");
        return ((Number) (this.HISPj7KHQ7 == LayoutOrientation.Horizontal ? OooO00o.Wja3o2vx62() : OooO00o.R7N8DF4OVS()).invoke(list, Integer.valueOf(i), Integer.valueOf(oooOOOo.OooOo00(this.Wja3o2vx62)))).intValue();
    }

    public final int HISPj7KHQ7(C1179OooOOOo oooOOOo, List list, int i) {
        C8255OooO0o0.OooOOO0(oooOOOo, "<this>");
        return ((Number) (this.HISPj7KHQ7 == LayoutOrientation.Horizontal ? OooO00o.DxDJysLV5r() : OooO00o.SJowARcXwM()).invoke(list, Integer.valueOf(i), Integer.valueOf(oooOOOo.OooOo00(this.Wja3o2vx62)))).intValue();
    }

    public final int Wja3o2vx62(C1179OooOOOo oooOOOo, List list, int i) {
        C8255OooO0o0.OooOOO0(oooOOOo, "<this>");
        return ((Number) (this.HISPj7KHQ7 == LayoutOrientation.Horizontal ? OooO00o.eyd3OXAZgV() : OooO00o.cWbN6pumKk()).invoke(list, Integer.valueOf(i), Integer.valueOf(oooOOOo.OooOo00(this.Wja3o2vx62)))).intValue();
    }

    public final int eyd3OXAZgV(C1179OooOOOo oooOOOo, List list, int i) {
        C8255OooO0o0.OooOOO0(oooOOOo, "<this>");
        return ((Number) (this.HISPj7KHQ7 == LayoutOrientation.Horizontal ? OooO00o.HISPj7KHQ7() : OooO00o.BsUTWEAMAI()).invoke(list, Integer.valueOf(i), Integer.valueOf(oooOOOo.OooOo00(this.Wja3o2vx62)))).intValue();
    }
}
