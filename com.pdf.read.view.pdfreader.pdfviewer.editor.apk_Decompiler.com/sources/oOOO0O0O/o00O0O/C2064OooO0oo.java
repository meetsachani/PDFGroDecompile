package oOOO0O0O.o00O0O;

import androidx.compose.ui.unit.LayoutDirection;
import oOOO0O0O.o0000o0O.OooOOO;
import oOOO0O0O.o0000oOo.C1358OyIbF7L6XB;
import oOOO0O0O.o000Ooo.C1491Wja3o2vx62;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: oOOO0O0O.o00O0O.OooO0oo  reason: case insensitive filesystem */
public final class C2064OooO0oo {
    private C1491Wja3o2vx62 density;
    private C1358OyIbF7L6XB fontFamilyResolver;
    private LayoutDirection layoutDirection;
    private long minSize;
    private OooOOO resolvedStyle;
    private Object typeface;

    public C2064OooO0oo(LayoutDirection layoutDirection2, C1491Wja3o2vx62 wja3o2vx62, C1358OyIbF7L6XB oyIbF7L6XB, OooOOO oooOOO, Object obj) {
        C8255OooO0o0.OooOOO0(layoutDirection2, "layoutDirection");
        C8255OooO0o0.OooOOO0(wja3o2vx62, "density");
        C8255OooO0o0.OooOOO0(oyIbF7L6XB, "fontFamilyResolver");
        C8255OooO0o0.OooOOO0(oooOOO, "resolvedStyle");
        C8255OooO0o0.OooOOO0(obj, "typeface");
        this.layoutDirection = layoutDirection2;
        this.density = wja3o2vx62;
        this.fontFamilyResolver = oyIbF7L6XB;
        this.resolvedStyle = oooOOO;
        this.typeface = obj;
        this.minSize = C2062OooO0o0.HISPj7KHQ7(oooOOO, wja3o2vx62, oyIbF7L6XB, C2062OooO0o0.EmptyTextReplacement, 1);
    }

    public final long HISPj7KHQ7() {
        return this.minSize;
    }

    public final void Wja3o2vx62(LayoutDirection layoutDirection2, C1491Wja3o2vx62 wja3o2vx62, C1358OyIbF7L6XB oyIbF7L6XB, OooOOO oooOOO, Object obj) {
        C8255OooO0o0.OooOOO0(layoutDirection2, "layoutDirection");
        C8255OooO0o0.OooOOO0(wja3o2vx62, "density");
        C8255OooO0o0.OooOOO0(oyIbF7L6XB, "fontFamilyResolver");
        C8255OooO0o0.OooOOO0(oooOOO, "resolvedStyle");
        C8255OooO0o0.OooOOO0(obj, "typeface");
        if (layoutDirection2 != this.layoutDirection || !wja3o2vx62.equals(this.density) || !oyIbF7L6XB.equals(this.fontFamilyResolver) || !oooOOO.equals(this.resolvedStyle) || !obj.equals(this.typeface)) {
            this.layoutDirection = layoutDirection2;
            this.density = wja3o2vx62;
            this.fontFamilyResolver = oyIbF7L6XB;
            this.resolvedStyle = oooOOO;
            this.typeface = obj;
            this.minSize = C2062OooO0o0.HISPj7KHQ7(oooOOO, wja3o2vx62, oyIbF7L6XB, C2062OooO0o0.EmptyTextReplacement, 1);
        }
    }
}
