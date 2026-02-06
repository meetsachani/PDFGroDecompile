package androidx.compose.material;

import androidx.compose.runtime.DxDJysLV5r;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.OooooOO.C0932OooO0O0;
import oOOO0O0O.o00000Oo.OooOO0O;
import oOOO0O0O.o00Ooo.C2564OooOo0O;
import oOOO0O0O.o00Ooo.C2610o00O0O;
import oOOO0O0O.o00oO0o.C3061cWbN6pumKk;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

final class TextFieldImplKt$CommonDecorationBox$labelColor$1 extends Lambda implements Function3<InputPhase, C3061cWbN6pumKk, Integer, OooOO0O> {
    final /* synthetic */ int $$dirty;
    final /* synthetic */ int $$dirty1;
    final /* synthetic */ C2610o00O0O $colors;
    final /* synthetic */ boolean $enabled;
    final /* synthetic */ C0932OooO0O0 $interactionSource;
    final /* synthetic */ boolean $isError;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public TextFieldImplKt$CommonDecorationBox$labelColor$1(C2610o00O0O o00o0o, boolean z, boolean z2, C0932OooO0O0 oooO0O0, int i, int i2) {
        super(3);
        this.$colors = o00o0o;
        this.$enabled = z;
        this.$isError = z2;
        this.$interactionSource = oooO0O0;
        this.$$dirty = i;
        this.$$dirty1 = i2;
    }

    public /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
        return new OooOO0O(m184invokeXeAY9LY((InputPhase) obj, (C3061cWbN6pumKk) obj2, ((Number) obj3).intValue()));
    }

    /* renamed from: invoke-XeAY9LY  reason: not valid java name */
    public final long m184invokeXeAY9LY(InputPhase inputPhase, C3061cWbN6pumKk cwbn6pumkk, int i) {
        C8255OooO0o0.OooOOO0(inputPhase, "it");
        DxDJysLV5r dxDJysLV5r = (DxDJysLV5r) cwbn6pumkk;
        dxDJysLV5r.o0ooOO0(697243846);
        C2610o00O0O o00o0o = this.$colors;
        boolean z = this.$enabled;
        boolean z2 = inputPhase == InputPhase.UnfocusedEmpty ? false : this.$isError;
        C0932OooO0O0 oooO0O0 = this.$interactionSource;
        int i2 = this.$$dirty1;
        long OooO0oo = ((OooOO0O) ((C2564OooOo0O) o00o0o).DxDJysLV5r(z, z2, oooO0O0, dxDJysLV5r, ((this.$$dirty >> 27) & 14) | ((i2 << 3) & 896) | (i2 & 7168)).getValue()).OooO0oo();
        dxDJysLV5r.OooOo(false);
        return OooO0oo;
    }
}
