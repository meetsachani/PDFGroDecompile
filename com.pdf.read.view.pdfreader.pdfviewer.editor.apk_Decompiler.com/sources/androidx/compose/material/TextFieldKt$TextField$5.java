package androidx.compose.material;

import androidx.compose.runtime.DxDJysLV5r;
import androidx.compose.ui.text.input.Wja3o2vx62;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.OooooOO.C0933OooO0OO;
import oOOO0O0O.OooooOo.C0971OooOoO;
import oOOO0O0O.o0000oo0.C1386OooOOo;
import oOOO0O0O.o00Ooo.C2610o00O0O;
import oOOO0O0O.o00oO0o.C3061cWbN6pumKk;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

final class TextFieldKt$TextField$5 extends Lambda implements Function3<Function2<? super C3061cWbN6pumKk, ? super Integer, ? extends Unit>, C3061cWbN6pumKk, Integer, Unit> {
    final /* synthetic */ int $$dirty;
    final /* synthetic */ int $$dirty1;
    final /* synthetic */ C2610o00O0O $colors;
    final /* synthetic */ boolean $enabled;
    final /* synthetic */ C0933OooO0OO $interactionSource;
    final /* synthetic */ boolean $isError;
    final /* synthetic */ Function2<C3061cWbN6pumKk, Integer, Unit> $label;
    final /* synthetic */ Function2<C3061cWbN6pumKk, Integer, Unit> $leadingIcon;
    final /* synthetic */ Function2<C3061cWbN6pumKk, Integer, Unit> $placeholder;
    final /* synthetic */ boolean $singleLine;
    final /* synthetic */ Function2<C3061cWbN6pumKk, Integer, Unit> $trailingIcon;
    final /* synthetic */ Wja3o2vx62 $value;
    final /* synthetic */ C1386OooOOo $visualTransformation;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public TextFieldKt$TextField$5(Wja3o2vx62 wja3o2vx62, boolean z, boolean z2, C1386OooOOo oooOOo, C0933OooO0OO oooO0OO, boolean z3, Function2<? super C3061cWbN6pumKk, ? super Integer, Unit> function2, Function2<? super C3061cWbN6pumKk, ? super Integer, Unit> function22, Function2<? super C3061cWbN6pumKk, ? super Integer, Unit> function23, Function2<? super C3061cWbN6pumKk, ? super Integer, Unit> function24, C2610o00O0O o00o0o, int i, int i2) {
        super(3);
        this.$value = wja3o2vx62;
        this.$enabled = z;
        this.$singleLine = z2;
        this.$visualTransformation = oooOOo;
        this.$interactionSource = oooO0OO;
        this.$isError = z3;
        this.$label = function2;
        this.$placeholder = function22;
        this.$leadingIcon = function23;
        this.$trailingIcon = function24;
        this.$colors = o00o0o;
        this.$$dirty = i;
        this.$$dirty1 = i2;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
        invoke((Function2<? super C3061cWbN6pumKk, ? super Integer, Unit>) (Function2) obj, (C3061cWbN6pumKk) obj2, ((Number) obj3).intValue());
        return Unit.INSTANCE;
    }

    public final void invoke(Function2<? super C3061cWbN6pumKk, ? super Integer, Unit> function2, C3061cWbN6pumKk cwbn6pumkk, int i) {
        int i2;
        Function2<? super C3061cWbN6pumKk, ? super Integer, Unit> function22 = function2;
        C8255OooO0o0.OooOOO0(function22, "innerTextField");
        if ((i & 14) == 0) {
            i2 = i | (((DxDJysLV5r) cwbn6pumkk).OooO0oO(function22) ? 4 : 2);
        } else {
            i2 = i;
        }
        if ((i2 & 91) == 18) {
            DxDJysLV5r dxDJysLV5r = (DxDJysLV5r) cwbn6pumkk;
            if (dxDJysLV5r.OoooO0()) {
                dxDJysLV5r.o0OoOo0();
                return;
            }
        }
        o000oOoO o000oooo = o000oOoO.HISPj7KHQ7;
        String R7N8DF4OVS = this.$value.R7N8DF4OVS();
        boolean z = this.$enabled;
        boolean z2 = this.$singleLine;
        C1386OooOOo oooOOo = this.$visualTransformation;
        C0933OooO0OO oooO0OO = this.$interactionSource;
        boolean z3 = this.$isError;
        Function2<C3061cWbN6pumKk, Integer, Unit> function23 = this.$label;
        Function2<C3061cWbN6pumKk, Integer, Unit> function24 = this.$placeholder;
        Function2<C3061cWbN6pumKk, Integer, Unit> function25 = this.$leadingIcon;
        Function2<C3061cWbN6pumKk, Integer, Unit> function26 = this.$trailingIcon;
        C2610o00O0O o00o0o = this.$colors;
        int i3 = this.$$dirty;
        int i4 = ((i3 >> 3) & 896) | ((i2 << 3) & 112);
        int i5 = this.$$dirty1;
        o000oooo.eyd3OXAZgV(R7N8DF4OVS, function2, z, z2, oooOOo, oooO0OO, z3, function23, function24, function25, function26, o00o0o, (C0971OooOoO) null, cwbn6pumkk, ((i5 >> 3) & 7168) | i4 | ((i5 << 9) & 57344) | ((i5 >> 3) & 458752) | ((i5 << 18) & 3670016) | ((i3 << 3) & 29360128) | ((i3 << 3) & 234881024) | ((i3 << 3) & 1879048192), ((i3 >> 27) & 14) | 3072 | ((i5 >> 21) & 112), 4096);
    }
}
