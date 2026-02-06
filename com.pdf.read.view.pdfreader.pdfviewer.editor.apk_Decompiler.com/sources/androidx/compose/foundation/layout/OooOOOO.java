package androidx.compose.foundation.layout;

import androidx.compose.ui.layout.BsUTWEAMAI;
import androidx.compose.ui.unit.LayoutDirection;
import kotlin.collections.HISPj7KHQ7;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import oOOO0O0O.OoooOoo.C0810OooO0o;
import oOOO0O0O.o0000OO.C1178OooOO0o;
import oOOO0O0O.o0000OO.C1179OooOOOo;
import oOOO0O0O.o0000OO.C1186OooOoO;
import oOOO0O0O.o0000OO.OooOOO;
import oOOO0O0O.o0000Oo0.C1239Oooo;
import oOOO0O0O.o000Ooo.C1483HISPj7KHQ7;
import oOOO0O0O.o000Ooo.C1488OyIbF7L6XB;
import oOOO0O0O.o000Ooo.C1492cWbN6pumKk;
import oOOO0O0O.o0ooO00o.C6676OooO0o;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOOO.C8275HISPj7KHQ7;

public final class OooOOOO extends C1239Oooo implements BsUTWEAMAI {
    private final Object align;
    /* access modifiers changed from: private */
    public final Function2<C1488OyIbF7L6XB, LayoutDirection, C1492cWbN6pumKk> alignmentCallback;
    private final Direction direction;
    private final boolean unbounded;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public OooOOOO(Direction direction2, boolean z, Function2 function2, Object obj, Function1 function1) {
        super(function1);
        C8255OooO0o0.OooOOO0(direction2, "direction");
        C8255OooO0o0.OooOOO0(obj, "align");
        this.direction = direction2;
        this.unbounded = z;
        this.alignmentCallback = function2;
        this.align = obj;
    }

    public final OooOOO HISPj7KHQ7(C1179OooOOOo oooOOOo, C1178OooOO0o oooOO0o, long j) {
        C8255OooO0o0.OooOOO0(oooOOOo, "$this$measure");
        C8255OooO0o0.OooOOO0(oooOO0o, "measurable");
        Direction direction2 = this.direction;
        Direction direction3 = Direction.Vertical;
        int i = 0;
        int OooO0O0 = direction2 != direction3 ? 0 : C1483HISPj7KHQ7.OooO0O0(j);
        Direction direction4 = this.direction;
        Direction direction5 = Direction.Horizontal;
        if (direction4 == direction5) {
            i = C1483HISPj7KHQ7.OooO00o(j);
        }
        int i2 = Integer.MAX_VALUE;
        int OyIbF7L6XB = (this.direction == direction3 || !this.unbounded) ? C1483HISPj7KHQ7.OyIbF7L6XB(j) : Integer.MAX_VALUE;
        if (this.direction == direction5 || !this.unbounded) {
            i2 = C1483HISPj7KHQ7.SJowARcXwM(j);
        }
        C1186OooOoO cWbN6pumKk = oooOO0o.cWbN6pumKk(C8275HISPj7KHQ7.HISPj7KHQ7(OooO0O0, OyIbF7L6XB, i, i2));
        int OoooO00 = C6676OooO0o.OoooO00(cWbN6pumKk.OooOoOO(), C1483HISPj7KHQ7.OooO0O0(j), C1483HISPj7KHQ7.OyIbF7L6XB(j));
        int OoooO002 = C6676OooO0o.OoooO00(cWbN6pumKk.OooO0oO(), C1483HISPj7KHQ7.OooO00o(j), C1483HISPj7KHQ7.SJowARcXwM(j));
        return oooOOOo.OooOooo(OoooO00, OoooO002, HISPj7KHQ7.BsUTWEAMAI(), new WrapContentModifier$measure$1(this, OoooO00, cWbN6pumKk, OoooO002, oooOOOo));
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof OooOOOO)) {
            return false;
        }
        OooOOOO oooOOOO = (OooOOOO) obj;
        return this.direction == oooOOOO.direction && this.unbounded == oooOOOO.unbounded && C8255OooO0o0.OooO0o(this.align, oooOOOO.align);
    }

    public final int hashCode() {
        return this.align.hashCode() + C0810OooO0o.R7N8DF4OVS(this.direction.hashCode() * 31, 31, this.unbounded);
    }
}
