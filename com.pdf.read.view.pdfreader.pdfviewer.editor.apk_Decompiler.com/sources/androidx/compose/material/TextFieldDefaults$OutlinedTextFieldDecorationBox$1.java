package androidx.compose.material;

import androidx.compose.runtime.DxDJysLV5r;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.OooooOO.C0932OooO0O0;
import oOOO0O0O.o00000Oo.C1113Oooo0o;
import oOOO0O0O.o00Ooo.C2610o00O0O;
import oOOO0O0O.o00oO0o.C3061cWbN6pumKk;

final class TextFieldDefaults$OutlinedTextFieldDecorationBox$1 extends Lambda implements Function2<C3061cWbN6pumKk, Integer, Unit> {
    final /* synthetic */ int $$dirty;
    final /* synthetic */ int $$dirty1;
    final /* synthetic */ C2610o00O0O $colors;
    final /* synthetic */ boolean $enabled;
    final /* synthetic */ C0932OooO0O0 $interactionSource;
    final /* synthetic */ boolean $isError;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public TextFieldDefaults$OutlinedTextFieldDecorationBox$1(boolean z, boolean z2, C0932OooO0O0 oooO0O0, C2610o00O0O o00o0o, int i, int i2) {
        super(2);
        this.$enabled = z;
        this.$isError = z2;
        this.$interactionSource = oooO0O0;
        this.$colors = o00o0o;
        this.$$dirty = i;
        this.$$dirty1 = i2;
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
        o000oOoO o000oooo = o000oOoO.HISPj7KHQ7;
        boolean z = this.$enabled;
        boolean z2 = this.$isError;
        C0932OooO0O0 oooO0O0 = this.$interactionSource;
        C2610o00O0O o00o0o = this.$colors;
        int i2 = this.$$dirty;
        C3061cWbN6pumKk cwbn6pumkk2 = cwbn6pumkk;
        o000oooo.HISPj7KHQ7(z, z2, oooO0O0, o00o0o, (C1113Oooo0o) null, 0.0f, 0.0f, cwbn6pumkk2, ((i2 >> 9) & 896) | ((i2 >> 6) & 14) | 12582912 | ((i2 >> 15) & 112) | ((this.$$dirty1 << 6) & 7168), 112);
    }
}
