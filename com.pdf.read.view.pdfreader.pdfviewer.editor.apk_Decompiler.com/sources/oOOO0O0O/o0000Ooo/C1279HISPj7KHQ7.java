package oOOO0O0O.o0000Ooo;

import androidx.compose.ui.unit.LayoutDirection;
import oOOO0O0O.o00000OO.R7N8DF4OVS;
import oOOO0O0O.o00000Oo.OooO0o;
import oOOO0O0O.o000Ooo.C1491Wja3o2vx62;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: oOOO0O0O.o0000Ooo.HISPj7KHQ7  reason: case insensitive filesystem */
public final class C1279HISPj7KHQ7 {
    private OooO0o canvas;
    private C1491Wja3o2vx62 density;
    private LayoutDirection layoutDirection;
    private long size;

    /* JADX WARNING: type inference failed for: r2v0, types: [oOOO0O0O.o00000Oo.OooO0o, java.lang.Object] */
    public C1279HISPj7KHQ7() {
        C1491Wja3o2vx62 HISPj7KHQ7 = C1278DxDJysLV5r.DefaultDensity;
        LayoutDirection layoutDirection2 = LayoutDirection.Ltr;
        ? obj = new Object();
        long Wja3o2vx62 = R7N8DF4OVS.Zero;
        this.density = HISPj7KHQ7;
        this.layoutDirection = layoutDirection2;
        this.canvas = obj;
        this.size = Wja3o2vx62;
    }

    public final OooO0o BsUTWEAMAI() {
        return this.canvas;
    }

    public final long DxDJysLV5r() {
        return this.size;
    }

    public final C1491Wja3o2vx62 HISPj7KHQ7() {
        return this.density;
    }

    public final void OooO00o(C1491Wja3o2vx62 wja3o2vx62) {
        C8255OooO0o0.OooOOO0(wja3o2vx62, "<set-?>");
        this.density = wja3o2vx62;
    }

    public final void OooO0O0(LayoutDirection layoutDirection2) {
        C8255OooO0o0.OooOOO0(layoutDirection2, "<set-?>");
        this.layoutDirection = layoutDirection2;
    }

    public final void OooO0OO(long j) {
        this.size = j;
    }

    public final void OyIbF7L6XB(OooO0o oooO0o) {
        C8255OooO0o0.OooOOO0(oooO0o, "<set-?>");
        this.canvas = oooO0o;
    }

    public final C1491Wja3o2vx62 R7N8DF4OVS() {
        return this.density;
    }

    public final long SJowARcXwM() {
        return this.size;
    }

    public final LayoutDirection Wja3o2vx62() {
        return this.layoutDirection;
    }

    public final LayoutDirection cWbN6pumKk() {
        return this.layoutDirection;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1279HISPj7KHQ7)) {
            return false;
        }
        C1279HISPj7KHQ7 hISPj7KHQ7 = (C1279HISPj7KHQ7) obj;
        return C8255OooO0o0.OooO0o(this.density, hISPj7KHQ7.density) && this.layoutDirection == hISPj7KHQ7.layoutDirection && C8255OooO0o0.OooO0o(this.canvas, hISPj7KHQ7.canvas) && R7N8DF4OVS.DxDJysLV5r(this.size, hISPj7KHQ7.size);
    }

    public final OooO0o eyd3OXAZgV() {
        return this.canvas;
    }

    public final int hashCode() {
        int hashCode = this.layoutDirection.hashCode();
        int hashCode2 = this.canvas.hashCode();
        long j = this.size;
        int i = R7N8DF4OVS.HISPj7KHQ7;
        return Long.hashCode(j) + ((hashCode2 + ((hashCode + (this.density.hashCode() * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "DrawParams(density=" + this.density + ", layoutDirection=" + this.layoutDirection + ", canvas=" + this.canvas + ", size=" + R7N8DF4OVS.OyIbF7L6XB(this.size) + ')';
    }
}
