package oOOO0O0O.Ooooo0o;

import androidx.compose.foundation.HISPj7KHQ7;
import kotlin.jvm.functions.Function1;
import oOOO0O0O.o00000O0.R7N8DF4OVS;
import oOOO0O0O.o0000OOo.C1200OooO0oO;
import oOOO0O0O.o0000Oo0.C1239Oooo;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

public final class OooO0O0 extends C1239Oooo implements R7N8DF4OVS {
    private final HISPj7KHQ7 overscrollEffect;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public OooO0O0(HISPj7KHQ7 hISPj7KHQ7, Function1 function1) {
        super(function1);
        C8255OooO0o0.OooOOO0(hISPj7KHQ7, "overscrollEffect");
        C8255OooO0o0.OooOOO0(function1, "inspectorInfo");
        this.overscrollEffect = hISPj7KHQ7;
    }

    public final void OooOOO(C1200OooO0oO oooO0oO) {
        oooO0oO.DxDJysLV5r();
        this.overscrollEffect.OooOO0O(oooO0oO);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof OooO0O0)) {
            return false;
        }
        return C8255OooO0o0.OooO0o(this.overscrollEffect, ((OooO0O0) obj).overscrollEffect);
    }

    public final int hashCode() {
        return this.overscrollEffect.hashCode();
    }

    public final String toString() {
        return "DrawOverscrollModifier(overscrollEffect=" + this.overscrollEffect + ')';
    }
}
