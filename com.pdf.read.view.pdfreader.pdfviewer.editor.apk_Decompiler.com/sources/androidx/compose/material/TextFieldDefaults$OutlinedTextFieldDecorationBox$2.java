package androidx.compose.material;

import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.OooooOO.C0932OooO0O0;
import oOOO0O0O.OooooOo.C0971OooOoO;
import oOOO0O0O.o0000oo0.C1386OooOOo;
import oOOO0O0O.o00Ooo.C2610o00O0O;
import oOOO0O0O.o00oO0o.C3061cWbN6pumKk;

final class TextFieldDefaults$OutlinedTextFieldDecorationBox$2 extends Lambda implements Function2<C3061cWbN6pumKk, Integer, Unit> {
    final /* synthetic */ int $$changed;
    final /* synthetic */ int $$changed1;
    final /* synthetic */ int $$default;
    final /* synthetic */ Function2<C3061cWbN6pumKk, Integer, Unit> $border;
    final /* synthetic */ C2610o00O0O $colors;
    final /* synthetic */ C0971OooOoO $contentPadding;
    final /* synthetic */ boolean $enabled;
    final /* synthetic */ Function2<C3061cWbN6pumKk, Integer, Unit> $innerTextField;
    final /* synthetic */ C0932OooO0O0 $interactionSource;
    final /* synthetic */ boolean $isError;
    final /* synthetic */ Function2<C3061cWbN6pumKk, Integer, Unit> $label;
    final /* synthetic */ Function2<C3061cWbN6pumKk, Integer, Unit> $leadingIcon;
    final /* synthetic */ Function2<C3061cWbN6pumKk, Integer, Unit> $placeholder;
    final /* synthetic */ boolean $singleLine;
    final /* synthetic */ o000oOoO $tmp0_rcvr;
    final /* synthetic */ Function2<C3061cWbN6pumKk, Integer, Unit> $trailingIcon;
    final /* synthetic */ String $value;
    final /* synthetic */ C1386OooOOo $visualTransformation;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public TextFieldDefaults$OutlinedTextFieldDecorationBox$2(o000oOoO o000oooo, String str, Function2<? super C3061cWbN6pumKk, ? super Integer, Unit> function2, boolean z, boolean z2, C1386OooOOo oooOOo, C0932OooO0O0 oooO0O0, boolean z3, Function2<? super C3061cWbN6pumKk, ? super Integer, Unit> function22, Function2<? super C3061cWbN6pumKk, ? super Integer, Unit> function23, Function2<? super C3061cWbN6pumKk, ? super Integer, Unit> function24, Function2<? super C3061cWbN6pumKk, ? super Integer, Unit> function25, C2610o00O0O o00o0o, C0971OooOoO oooOoO, Function2<? super C3061cWbN6pumKk, ? super Integer, Unit> function26, int i, int i2, int i3) {
        super(2);
        this.$tmp0_rcvr = o000oooo;
        this.$value = str;
        this.$innerTextField = function2;
        this.$enabled = z;
        this.$singleLine = z2;
        this.$visualTransformation = oooOOo;
        this.$interactionSource = oooO0O0;
        this.$isError = z3;
        this.$label = function22;
        this.$placeholder = function23;
        this.$leadingIcon = function24;
        this.$trailingIcon = function25;
        this.$colors = o00o0o;
        this.$contentPadding = oooOoO;
        this.$border = function26;
        this.$$changed = i;
        this.$$changed1 = i2;
        this.$$default = i3;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        invoke((C3061cWbN6pumKk) obj, ((Number) obj2).intValue());
        return Unit.INSTANCE;
    }

    public final void invoke(C3061cWbN6pumKk cwbn6pumkk, int i) {
        C3061cWbN6pumKk cwbn6pumkk2 = cwbn6pumkk;
        o000oOoO o000oooo = this.$tmp0_rcvr;
        o000oOoO o000oooo2 = o000oooo;
        o000oooo2.Wja3o2vx62(this.$value, this.$innerTextField, this.$enabled, this.$singleLine, this.$visualTransformation, this.$interactionSource, this.$isError, this.$label, this.$placeholder, this.$leadingIcon, this.$trailingIcon, this.$colors, this.$contentPadding, this.$border, cwbn6pumkk2, this.$$changed | 1, this.$$changed1, this.$$default);
    }
}
