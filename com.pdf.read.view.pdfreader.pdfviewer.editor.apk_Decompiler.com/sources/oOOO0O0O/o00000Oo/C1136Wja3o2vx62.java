package oOOO0O0O.o00000oO;

import androidx.compose.ui.graphics.painter.HISPj7KHQ7;
import oOOO0O0O.o00000OO.R7N8DF4OVS;
import oOOO0O0O.o00000Oo.C1093OooOO0o;
import oOOO0O0O.o00000Oo.OooOO0O;
import oOOO0O0O.o0000Ooo.C1286SJowARcXwM;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: oOOO0O0O.o00000oO.Wja3o2vx62  reason: case insensitive filesystem */
public final class C1136Wja3o2vx62 extends HISPj7KHQ7 {
    private float alpha = 1.0f;
    private final long color;
    private C1093OooOO0o colorFilter;
    private final long intrinsicSize = R7N8DF4OVS.Unspecified;

    public C1136Wja3o2vx62(long j) {
        this.color = j;
    }

    public final void BsUTWEAMAI(C1093OooOO0o oooOO0o) {
        this.colorFilter = oooOO0o;
    }

    public final void OyIbF7L6XB(C1286SJowARcXwM sJowARcXwM) {
        C8255OooO0o0.OooOOO0(sJowARcXwM, "<this>");
        C1286SJowARcXwM.OoooO00(sJowARcXwM, this.color, 0, 0, this.alpha, this.colorFilter, 0, 86);
    }

    public final long SJowARcXwM() {
        return this.intrinsicSize;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C1136Wja3o2vx62) && OooOO0O.OooO00o(this.color, ((C1136Wja3o2vx62) obj).color);
    }

    public final void eyd3OXAZgV(float f) {
        this.alpha = f;
    }

    public final int hashCode() {
        long j = this.color;
        int i = OooOO0O.HISPj7KHQ7;
        return Long.hashCode(j);
    }

    public final String toString() {
        return "ColorPainter(color=" + OooOO0O.OooO0oO(this.color) + ')';
    }
}
