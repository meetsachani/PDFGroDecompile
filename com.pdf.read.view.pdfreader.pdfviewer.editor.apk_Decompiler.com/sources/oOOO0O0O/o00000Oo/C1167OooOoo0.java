package oOOO0O0O.o00000oo;

import java.util.List;
import oOOO0O0O.OoooOoo.C0810OooO0o;
import oOOO0O0O.o00000Oo.C1089OooO0Oo;
import oOOO0O0O.o00000Oo.C1108Oooo;
import oOOO0O0O.o00000Oo.C1116Oooo0oo;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8256OooO0oO;

/* renamed from: oOOO0O0O.o00000oo.OooOoo0  reason: case insensitive filesystem */
public final class C1167OooOoo0 extends C1166OooOoOO {
    private final C1089OooO0Oo fill;
    private final float fillAlpha;
    private final String name;
    private final List<C1157OooOOo0> pathData;
    private final int pathFillType;
    private final C1089OooO0Oo stroke;
    private final float strokeAlpha;
    private final int strokeLineCap;
    private final int strokeLineJoin;
    private final float strokeLineMiter;
    private final float strokeLineWidth;
    private final float trimPathEnd;
    private final float trimPathOffset;
    private final float trimPathStart;

    public C1167OooOoo0(float f, float f2, float f3, float f4, float f5, float f6, float f7, int i, int i2, int i3, String str, List list, C1089OooO0Oo oooO0Oo, C1089OooO0Oo oooO0Oo2) {
        this.name = str;
        this.pathData = list;
        this.pathFillType = i;
        this.fill = oooO0Oo;
        this.fillAlpha = f;
        this.stroke = oooO0Oo2;
        this.strokeAlpha = f2;
        this.strokeLineWidth = f3;
        this.strokeLineCap = i2;
        this.strokeLineJoin = i3;
        this.strokeLineMiter = f4;
        this.trimPathStart = f5;
        this.trimPathEnd = f6;
        this.trimPathOffset = f7;
    }

    public final String BsUTWEAMAI() {
        return this.name;
    }

    public final float DxDJysLV5r() {
        return this.fillAlpha;
    }

    public final C1089OooO0Oo HISPj7KHQ7() {
        return this.fill;
    }

    public final float OooO00o() {
        return this.strokeAlpha;
    }

    public final int OooO0O0() {
        return this.strokeLineCap;
    }

    public final int OooO0OO() {
        return this.strokeLineJoin;
    }

    public final float OooO0Oo() {
        return this.strokeLineMiter;
    }

    public final float OooO0o() {
        return this.trimPathEnd;
    }

    public final float OooO0o0() {
        return this.strokeLineWidth;
    }

    public final float OooO0oO() {
        return this.trimPathOffset;
    }

    public final float OooO0oo() {
        return this.trimPathStart;
    }

    public final List R7N8DF4OVS() {
        return this.pathData;
    }

    public final C1089OooO0Oo SJowARcXwM() {
        return this.stroke;
    }

    public final int cWbN6pumKk() {
        return this.pathFillType;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && C8256OooO0oO.Wja3o2vx62(C1167OooOoo0.class).equals(C8256OooO0oO.Wja3o2vx62(obj.getClass()))) {
            C1167OooOoo0 oooOoo0 = (C1167OooOoo0) obj;
            return C8255OooO0o0.OooO0o(this.name, oooOoo0.name) && C8255OooO0o0.OooO0o(this.fill, oooOoo0.fill) && this.fillAlpha == oooOoo0.fillAlpha && C8255OooO0o0.OooO0o(this.stroke, oooOoo0.stroke) && this.strokeAlpha == oooOoo0.strokeAlpha && this.strokeLineWidth == oooOoo0.strokeLineWidth && C1116Oooo0oo.DxDJysLV5r(this.strokeLineCap, oooOoo0.strokeLineCap) && C1108Oooo.DxDJysLV5r(this.strokeLineJoin, oooOoo0.strokeLineJoin) && this.strokeLineMiter == oooOoo0.strokeLineMiter && this.trimPathStart == oooOoo0.trimPathStart && this.trimPathEnd == oooOoo0.trimPathEnd && this.trimPathOffset == oooOoo0.trimPathOffset && this.pathFillType == oooOoo0.pathFillType && C8255OooO0o0.OooO0o(this.pathData, oooOoo0.pathData);
        }
        return false;
    }

    public final int hashCode() {
        int BsUTWEAMAI = C0810OooO0o.BsUTWEAMAI(this.name.hashCode() * 31, 31, this.pathData);
        C1089OooO0Oo oooO0Oo = this.fill;
        int i = 0;
        int HISPj7KHQ7 = C0810OooO0o.HISPj7KHQ7(this.fillAlpha, (BsUTWEAMAI + (oooO0Oo != null ? oooO0Oo.hashCode() : 0)) * 31, 31);
        C1089OooO0Oo oooO0Oo2 = this.stroke;
        if (oooO0Oo2 != null) {
            i = oooO0Oo2.hashCode();
        }
        return Integer.hashCode(this.pathFillType) + C0810OooO0o.HISPj7KHQ7(this.trimPathOffset, C0810OooO0o.HISPj7KHQ7(this.trimPathEnd, C0810OooO0o.HISPj7KHQ7(this.trimPathStart, C0810OooO0o.HISPj7KHQ7(this.strokeLineMiter, C0810OooO0o.Wja3o2vx62(this.strokeLineJoin, C0810OooO0o.Wja3o2vx62(this.strokeLineCap, C0810OooO0o.HISPj7KHQ7(this.strokeLineWidth, C0810OooO0o.HISPj7KHQ7(this.strokeAlpha, (HISPj7KHQ7 + i) * 31, 31), 31), 31), 31), 31), 31), 31), 31);
    }
}
