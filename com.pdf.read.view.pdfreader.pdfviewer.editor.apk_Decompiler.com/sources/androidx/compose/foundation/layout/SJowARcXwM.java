package androidx.compose.foundation.layout;

import androidx.compose.ui.layout.BsUTWEAMAI;
import kotlin.collections.HISPj7KHQ7;
import kotlin.jvm.functions.Function1;
import oOOO0O0O.o0000OO.C1178OooOO0o;
import oOOO0O0O.o0000OO.C1179OooOOOo;
import oOOO0O0O.o0000OO.C1186OooOoO;
import oOOO0O0O.o0000OO.OooOOO;
import oOOO0O0O.o0000Oo0.C1239Oooo;
import oOOO0O0O.o000Ooo.C1483HISPj7KHQ7;
import oOOO0O0O.o0ooO00o.C6676OooO0o;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOOO.C8275HISPj7KHQ7;

public final class SJowARcXwM extends C1239Oooo implements BsUTWEAMAI {
    private final Direction direction;
    private final float fraction;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public SJowARcXwM(Direction direction2, float f, Function1 function1) {
        super(function1);
        C8255OooO0o0.OooOOO0(direction2, "direction");
        this.direction = direction2;
        this.fraction = f;
    }

    public final OooOOO HISPj7KHQ7(C1179OooOOOo oooOOOo, C1178OooOO0o oooOO0o, long j) {
        int i;
        int i2;
        int i3;
        int i4;
        C8255OooO0o0.OooOOO0(oooOOOo, "$this$measure");
        C8255OooO0o0.OooOOO0(oooOO0o, "measurable");
        if (!C1483HISPj7KHQ7.BsUTWEAMAI(j) || this.direction == Direction.Vertical) {
            i2 = C1483HISPj7KHQ7.OooO0O0(j);
            i = C1483HISPj7KHQ7.OyIbF7L6XB(j);
        } else {
            i2 = C6676OooO0o.OoooO00(C8275HISPj7KHQ7.OoooOO0(((float) C1483HISPj7KHQ7.OyIbF7L6XB(j)) * this.fraction), C1483HISPj7KHQ7.OooO0O0(j), C1483HISPj7KHQ7.OyIbF7L6XB(j));
            i = i2;
        }
        if (!C1483HISPj7KHQ7.DxDJysLV5r(j) || this.direction == Direction.Horizontal) {
            int OooO00o = C1483HISPj7KHQ7.OooO00o(j);
            i3 = C1483HISPj7KHQ7.SJowARcXwM(j);
            i4 = OooO00o;
        } else {
            i4 = C6676OooO0o.OoooO00(C8275HISPj7KHQ7.OoooOO0(((float) C1483HISPj7KHQ7.SJowARcXwM(j)) * this.fraction), C1483HISPj7KHQ7.OooO00o(j), C1483HISPj7KHQ7.SJowARcXwM(j));
            i3 = i4;
        }
        C1186OooOoO cWbN6pumKk = oooOO0o.cWbN6pumKk(C8275HISPj7KHQ7.HISPj7KHQ7(i2, i, i4, i3));
        return oooOOOo.OooOooo(cWbN6pumKk.OooOoOO(), cWbN6pumKk.OooO0oO(), HISPj7KHQ7.BsUTWEAMAI(), new FillModifier$measure$1(cWbN6pumKk));
    }

    public final boolean equals(Object obj) {
        if (obj instanceof SJowARcXwM) {
            SJowARcXwM sJowARcXwM = (SJowARcXwM) obj;
            return this.direction == sJowARcXwM.direction && this.fraction == sJowARcXwM.fraction;
        }
    }

    public final int hashCode() {
        return Float.hashCode(this.fraction) + (this.direction.hashCode() * 31);
    }
}
