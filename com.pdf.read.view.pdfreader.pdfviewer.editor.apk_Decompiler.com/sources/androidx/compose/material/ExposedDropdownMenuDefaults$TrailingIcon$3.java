package androidx.compose.material;

import androidx.compose.runtime.DxDJysLV5r;
import androidx.compose.ui.graphics.vector.eyd3OXAZgV;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.o000000o.OooO0O0;
import oOOO0O0O.o000000o.OyIbF7L6XB;
import oOOO0O0O.o00000Oo.C1113Oooo0o;
import oOOO0O0O.o00000Oo.OooOO0O;
import oOOO0O0O.o00000oo.C1137BsUTWEAMAI;
import oOOO0O0O.o00o0O.C2771HISPj7KHQ7;
import oOOO0O0O.o00oO0o.C3061cWbN6pumKk;
import oOOO0O0O.oO0oOO0O.C8252OooO0OO;

final class ExposedDropdownMenuDefaults$TrailingIcon$3 extends Lambda implements Function2<C3061cWbN6pumKk, Integer, Unit> {
    final /* synthetic */ boolean $expanded;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public ExposedDropdownMenuDefaults$TrailingIcon$3(boolean z) {
        super(2);
        this.$expanded = z;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        invoke((C3061cWbN6pumKk) obj, ((Number) obj2).intValue());
        return Unit.INSTANCE;
    }

    public final void invoke(C3061cWbN6pumKk cwbn6pumkk, int i) {
        if ((i & 11) == 2) {
            DxDJysLV5r dxDJysLV5r = (DxDJysLV5r) cwbn6pumkk;
            if (dxDJysLV5r.OoooO0()) {
                dxDJysLV5r.o0OoOo0();
                return;
            }
        }
        C1137BsUTWEAMAI HISPj7KHQ7 = C2771HISPj7KHQ7.HISPj7KHQ7();
        OooO0O0 oooO0O0 = OyIbF7L6XB.o0000OO0;
        float f = this.$expanded ? 180.0f : 360.0f;
        if (f != 0.0f) {
            oooO0O0 = C8252OooO0OO.OooOOO(oooO0O0, 0.0f, 0.0f, 0.0f, 0.0f, f, (C1113Oooo0o) null, false, 65279);
        }
        OooO0O0 oooO0O02 = oooO0O0;
        int i2 = OooOo00.HISPj7KHQ7;
        DxDJysLV5r dxDJysLV5r2 = (DxDJysLV5r) cwbn6pumkk;
        dxDJysLV5r2.o0ooOO0(-800853103);
        OooOo00.HISPj7KHQ7(eyd3OXAZgV.DxDJysLV5r(HISPj7KHQ7, dxDJysLV5r2), "Trailing icon for exposed dropdown menu", oooO0O02, OooOO0O.OyIbF7L6XB(((OooOO0O) dxDJysLV5r2.OooOOOO(OooOO0O.HISPj7KHQ7())).OooO0oo(), ((Number) dxDJysLV5r2.OooOOOO(OooOO0.HISPj7KHQ7())).floatValue()), dxDJysLV5r2, 56, 0);
        dxDJysLV5r2.OooOo(false);
    }
}
