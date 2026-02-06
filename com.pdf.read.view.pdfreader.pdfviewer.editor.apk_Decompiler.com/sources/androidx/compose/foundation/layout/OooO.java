package androidx.compose.foundation.layout;

import androidx.compose.ui.platform.C0348OooO0Oo;
import oOOO0O0O.o000000o.C1079HISPj7KHQ7;
import oOOO0O0O.o000000o.C1080Wja3o2vx62;
import oOOO0O0O.o000000o.DxDJysLV5r;
import oOOO0O0O.o000000o.OooO0O0;
import oOOO0O0O.o000000o.OyIbF7L6XB;
import oOOO0O0O.o000000o.eyd3OXAZgV;
import oOOO0O0O.o000Ooo.C1482DxDJysLV5r;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

public abstract class OooO {
    private static final SJowARcXwM FillWholeMaxHeight;
    private static final SJowARcXwM FillWholeMaxSize = new SJowARcXwM(Direction.Both, 1.0f, new SizeKt$createFillSizeModifier$1(1.0f));
    private static final SJowARcXwM FillWholeMaxWidth;
    public static final /* synthetic */ int HISPj7KHQ7 = 0;
    private static final OooOOOO WrapContentHeightCenter;
    private static final OooOOOO WrapContentHeightTop;
    private static final OooOOOO WrapContentSizeCenter = HISPj7KHQ7(C1079HISPj7KHQ7.BsUTWEAMAI(), false);
    private static final OooOOOO WrapContentSizeTopStart = HISPj7KHQ7(C1079HISPj7KHQ7.OooO0o(), false);
    private static final OooOOOO WrapContentWidthCenter;
    private static final OooOOOO WrapContentWidthStart;

    static {
        Direction direction = Direction.Horizontal;
        FillWholeMaxWidth = new SJowARcXwM(direction, 1.0f, new SizeKt$createFillWidthModifier$1(1.0f));
        Direction direction2 = Direction.Vertical;
        FillWholeMaxHeight = new SJowARcXwM(direction2, 1.0f, new SizeKt$createFillHeightModifier$1(1.0f));
        C1080Wja3o2vx62 cWbN6pumKk = C1079HISPj7KHQ7.cWbN6pumKk();
        WrapContentWidthCenter = new OooOOOO(direction, false, new SizeKt$createWrapContentWidthModifier$1(cWbN6pumKk), cWbN6pumKk, new SizeKt$createWrapContentWidthModifier$2(cWbN6pumKk, false));
        C1080Wja3o2vx62 OooO0O0 = C1079HISPj7KHQ7.OooO0O0();
        WrapContentWidthStart = new OooOOOO(direction, false, new SizeKt$createWrapContentWidthModifier$1(OooO0O0), OooO0O0, new SizeKt$createWrapContentWidthModifier$2(OooO0O0, false));
        eyd3OXAZgV OyIbF7L6XB = C1079HISPj7KHQ7.OyIbF7L6XB();
        WrapContentHeightCenter = new OooOOOO(direction2, false, new SizeKt$createWrapContentHeightModifier$1(OyIbF7L6XB), OyIbF7L6XB, new SizeKt$createWrapContentHeightModifier$2(OyIbF7L6XB, false));
        eyd3OXAZgV OooO0OO = C1079HISPj7KHQ7.OooO0OO();
        WrapContentHeightTop = new OooOOOO(direction2, false, new SizeKt$createWrapContentHeightModifier$1(OooO0OO), OooO0OO, new SizeKt$createWrapContentHeightModifier$2(OooO0OO, false));
    }

    public static OooO0O0 BsUTWEAMAI(OooO0O0 oooO0O0) {
        C8255OooO0o0.OooOOO0(oooO0O0, "<this>");
        return oooO0O0.OoooO0O(FillWholeMaxSize);
    }

    public static OooO0O0 DxDJysLV5r() {
        SJowARcXwM sJowARcXwM = FillWholeMaxHeight;
        C8255OooO0o0.OooOOO0(sJowARcXwM, "other");
        return sJowARcXwM;
    }

    public static final OooOOOO HISPj7KHQ7(DxDJysLV5r dxDJysLV5r, boolean z) {
        return new OooOOOO(Direction.Both, z, new SizeKt$createWrapContentSizeModifier$1(dxDJysLV5r), dxDJysLV5r, new SizeKt$createWrapContentSizeModifier$2(dxDJysLV5r, z));
    }

    public static OooO0O0 OooO00o(OooO0O0 oooO0O0, float f, float f2) {
        float Wja3o2vx62 = C1482DxDJysLV5r.Unspecified;
        float Wja3o2vx622 = C1482DxDJysLV5r.Unspecified;
        C8255OooO0o0.OooOOO0(oooO0O0, "$this$requiredSizeIn");
        return oooO0O0.OoooO0O(new OooOO0(f, f2, Wja3o2vx62, Wja3o2vx622, false, C0348OooO0Oo.eyd3OXAZgV() ? new SizeKt$requiredSizeInqDBjuR0$$inlined$debugInspectorInfo$1(f, f2, Wja3o2vx62, Wja3o2vx622) : C0348OooO0Oo.HISPj7KHQ7()));
    }

    public static final OooO0O0 OooO0O0(OooO0O0 oooO0O0, float f) {
        C8255OooO0o0.OooOOO0(oooO0O0, "$this$size");
        return oooO0O0.OoooO0O(new OooOO0(f, f, f, f, true, C0348OooO0Oo.eyd3OXAZgV() ? new SizeKt$size3ABfNKs$$inlined$debugInspectorInfo$1(f) : C0348OooO0Oo.HISPj7KHQ7()));
    }

    public static final OooO0O0 OooO0OO(OooO0O0 oooO0O0, float f, float f2) {
        C8255OooO0o0.OooOOO0(oooO0O0, "$this$size");
        return oooO0O0.OoooO0O(new OooOO0(f, f2, f, f2, true, C0348OooO0Oo.eyd3OXAZgV() ? new SizeKt$sizeVpY3zN4$$inlined$debugInspectorInfo$1(f, f2) : C0348OooO0Oo.HISPj7KHQ7()));
    }

    public static final OooO0O0 OooO0Oo(OooO0O0 oooO0O0, float f, float f2, float f3, float f4) {
        C8255OooO0o0.OooOOO0(oooO0O0, "$this$sizeIn");
        return oooO0O0.OoooO0O(new OooOO0(f, f2, f3, f4, true, C0348OooO0Oo.eyd3OXAZgV() ? new SizeKt$sizeInqDBjuR0$$inlined$debugInspectorInfo$1(f, f2, f3, f4) : C0348OooO0Oo.HISPj7KHQ7()));
    }

    public static final OooO0O0 OooO0o(OooO0O0 oooO0O0, float f) {
        C8255OooO0o0.OooOOO0(oooO0O0, "$this$width");
        return oooO0O0.OoooO0O(new OooOO0(f, 0.0f, f, 0.0f, true, C0348OooO0Oo.eyd3OXAZgV() ? new SizeKt$width3ABfNKs$$inlined$debugInspectorInfo$1(f) : C0348OooO0Oo.HISPj7KHQ7(), 10));
    }

    public static OooO0O0 OooO0o0(OooO0O0 oooO0O0, float f, float f2, float f3, float f4, int i) {
        if ((i & 1) != 0) {
            f = C1482DxDJysLV5r.Unspecified;
        }
        if ((i & 2) != 0) {
            f2 = C1482DxDJysLV5r.Unspecified;
        }
        if ((i & 4) != 0) {
            f3 = C1482DxDJysLV5r.Unspecified;
        }
        if ((i & 8) != 0) {
            f4 = C1482DxDJysLV5r.Unspecified;
        }
        return OooO0Oo(oooO0O0, f, f2, f3, f4);
    }

    public static OooO0O0 OooO0oO(OooO0O0 oooO0O0, float f, float f2, int i) {
        if ((i & 1) != 0) {
            f = C1482DxDJysLV5r.Unspecified;
        }
        float f3 = f;
        if ((i & 2) != 0) {
            f2 = C1482DxDJysLV5r.Unspecified;
        }
        float f4 = f2;
        C8255OooO0o0.OooOOO0(oooO0O0, "$this$widthIn");
        return oooO0O0.OoooO0O(new OooOO0(f3, 0.0f, f4, 0.0f, true, C0348OooO0Oo.eyd3OXAZgV() ? new SizeKt$widthInVpY3zN4$$inlined$debugInspectorInfo$1(f3, f4) : C0348OooO0Oo.HISPj7KHQ7(), 10));
    }

    public static OooO0O0 OooO0oo(OooO0O0 oooO0O0, DxDJysLV5r dxDJysLV5r) {
        C8255OooO0o0.OooOOO0(oooO0O0, "<this>");
        C8255OooO0o0.OooOOO0(dxDJysLV5r, "align");
        return oooO0O0.OoooO0O(dxDJysLV5r.equals(C1079HISPj7KHQ7.BsUTWEAMAI()) ? WrapContentSizeCenter : dxDJysLV5r.equals(C1079HISPj7KHQ7.OooO0o()) ? WrapContentSizeTopStart : HISPj7KHQ7(dxDJysLV5r, false));
    }

    public static final OooO0O0 OyIbF7L6XB(OooO0O0 oooO0O0, float f) {
        C8255OooO0o0.OooOOO0(oooO0O0, "$this$requiredSize");
        return oooO0O0.OoooO0O(new OooOO0(f, f, f, f, false, C0348OooO0Oo.eyd3OXAZgV() ? new SizeKt$requiredSize3ABfNKs$$inlined$debugInspectorInfo$1(f) : C0348OooO0Oo.HISPj7KHQ7()));
    }

    public static OooO0O0 R7N8DF4OVS(OooO0O0 oooO0O0) {
        C8255OooO0o0.OooOOO0(oooO0O0, "<this>");
        return oooO0O0.OoooO0O(FillWholeMaxWidth);
    }

    public static OooO0O0 SJowARcXwM(OooO0O0 oooO0O0, float f, float f2, int i) {
        if ((i & 1) != 0) {
            f = C1482DxDJysLV5r.Unspecified;
        }
        float f3 = f;
        if ((i & 2) != 0) {
            f2 = C1482DxDJysLV5r.Unspecified;
        }
        float f4 = f2;
        C8255OooO0o0.OooOOO0(oooO0O0, "$this$heightIn");
        return oooO0O0.OoooO0O(new OooOO0(0.0f, f3, 0.0f, f4, true, C0348OooO0Oo.eyd3OXAZgV() ? new SizeKt$heightInVpY3zN4$$inlined$debugInspectorInfo$1(f3, f4) : C0348OooO0Oo.HISPj7KHQ7(), 5));
    }

    public static final OooO0O0 Wja3o2vx62(OooO0O0 oooO0O0, float f, float f2) {
        C8255OooO0o0.OooOOO0(oooO0O0, "$this$defaultMinSize");
        return oooO0O0.OoooO0O(new OooOO0O(f, f2, C0348OooO0Oo.eyd3OXAZgV() ? new SizeKt$defaultMinSizeVpY3zN4$$inlined$debugInspectorInfo$1(f, f2) : C0348OooO0Oo.HISPj7KHQ7()));
    }

    public static final OooO0O0 cWbN6pumKk(OooO0O0 oooO0O0, float f) {
        C8255OooO0o0.OooOOO0(oooO0O0, "$this$height");
        return oooO0O0.OoooO0O(new OooOO0(0.0f, f, 0.0f, f, true, C0348OooO0Oo.eyd3OXAZgV() ? new SizeKt$height3ABfNKs$$inlined$debugInspectorInfo$1(f) : C0348OooO0Oo.HISPj7KHQ7(), 5));
    }

    public static OooO0O0 eyd3OXAZgV(float f, int i) {
        OyIbF7L6XB oyIbF7L6XB = OyIbF7L6XB.o0000OO0;
        float Wja3o2vx62 = C1482DxDJysLV5r.Unspecified;
        if ((i & 2) != 0) {
            f = C1482DxDJysLV5r.Unspecified;
        }
        return Wja3o2vx62(oyIbF7L6XB, Wja3o2vx62, f);
    }
}
