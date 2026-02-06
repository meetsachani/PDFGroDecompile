package oOOO0O0O.o00000Oo;

import android.graphics.RenderEffect;
import oOOO0O0O.OoooOoo.C0810OooO0o;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

public final class OooO0OO extends C1109Oooo00O {
    private final int edgeTreatment;
    private final float radiusX;
    private final float radiusY;
    private final C1109Oooo00O renderEffect = null;

    public OooO0OO(float f, float f2, int i) {
        this.radiusX = f;
        this.radiusY = f2;
        this.edgeTreatment = i;
    }

    public final RenderEffect Wja3o2vx62() {
        return Oooo0.HISPj7KHQ7.HISPj7KHQ7(this.renderEffect, this.radiusX, this.radiusY, this.edgeTreatment);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof OooO0OO)) {
            return false;
        }
        OooO0OO oooO0OO = (OooO0OO) obj;
        return this.radiusX == oooO0OO.radiusX && this.radiusY == oooO0OO.radiusY && C1119OoooO00.BsUTWEAMAI(this.edgeTreatment, oooO0OO.edgeTreatment) && C8255OooO0o0.OooO0o(this.renderEffect, oooO0OO.renderEffect);
    }

    public final int hashCode() {
        C1109Oooo00O oooo00O = this.renderEffect;
        return Integer.hashCode(this.edgeTreatment) + C0810OooO0o.HISPj7KHQ7(this.radiusY, C0810OooO0o.HISPj7KHQ7(this.radiusX, (oooo00O != null ? oooo00O.hashCode() : 0) * 31, 31), 31);
    }

    public final String toString() {
        return "BlurEffect(renderEffect=" + this.renderEffect + ", radiusX=" + this.radiusX + ", radiusY=" + this.radiusY + ", edgeTreatment=" + C1119OoooO00.R7N8DF4OVS(this.edgeTreatment) + ')';
    }
}
