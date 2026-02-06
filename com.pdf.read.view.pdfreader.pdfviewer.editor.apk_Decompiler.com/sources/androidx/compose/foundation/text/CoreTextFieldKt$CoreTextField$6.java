package androidx.compose.foundation.text;

import androidx.compose.ui.text.input.Wja3o2vx62;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.OooooOO.C0933OooO0OO;
import oOOO0O0O.o000000o.OooO0O0;
import oOOO0O0O.o00000Oo.C1089OooO0Oo;
import oOOO0O0O.o0000o0O.OooOO0O;
import oOOO0O0O.o0000o0O.OooOOO;
import oOOO0O0O.o0000oo0.C1371OooO00o;
import oOOO0O0O.o0000oo0.C1386OooOOo;
import oOOO0O0O.o00O0O.BsUTWEAMAI;
import oOOO0O0O.o00oO0o.C3061cWbN6pumKk;

final class CoreTextFieldKt$CoreTextField$6 extends Lambda implements Function2<C3061cWbN6pumKk, Integer, Unit> {
    final /* synthetic */ int $$changed;
    final /* synthetic */ int $$changed1;
    final /* synthetic */ int $$default;
    final /* synthetic */ C1089OooO0Oo $cursorBrush;
    final /* synthetic */ Function3<Function2<? super C3061cWbN6pumKk, ? super Integer, Unit>, C3061cWbN6pumKk, Integer, Unit> $decorationBox;
    final /* synthetic */ boolean $enabled;
    final /* synthetic */ C1371OooO00o $imeOptions;
    final /* synthetic */ C0933OooO0OO $interactionSource;
    final /* synthetic */ BsUTWEAMAI $keyboardActions;
    final /* synthetic */ int $maxLines;
    final /* synthetic */ OooO0O0 $modifier;
    final /* synthetic */ Function1<OooOO0O, Unit> $onTextLayout;
    final /* synthetic */ Function1<Wja3o2vx62, Unit> $onValueChange;
    final /* synthetic */ boolean $readOnly;
    final /* synthetic */ boolean $softWrap;
    final /* synthetic */ OooOOO $textStyle;
    final /* synthetic */ Wja3o2vx62 $value;
    final /* synthetic */ C1386OooOOo $visualTransformation;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public CoreTextFieldKt$CoreTextField$6(Wja3o2vx62 wja3o2vx62, Function1<? super Wja3o2vx62, Unit> function1, OooO0O0 oooO0O0, OooOOO oooOOO, C1386OooOOo oooOOo, Function1<? super OooOO0O, Unit> function12, C0933OooO0OO oooO0OO, C1089OooO0Oo oooO0Oo, boolean z, int i, C1371OooO00o oooO00o, BsUTWEAMAI bsUTWEAMAI, boolean z2, boolean z3, Function3<? super Function2<? super C3061cWbN6pumKk, ? super Integer, Unit>, ? super C3061cWbN6pumKk, ? super Integer, Unit> function3, int i2, int i3, int i4) {
        super(2);
        this.$value = wja3o2vx62;
        this.$onValueChange = function1;
        this.$modifier = oooO0O0;
        this.$textStyle = oooOOO;
        this.$visualTransformation = oooOOo;
        this.$onTextLayout = function12;
        this.$interactionSource = oooO0OO;
        this.$cursorBrush = oooO0Oo;
        this.$softWrap = z;
        this.$maxLines = i;
        this.$imeOptions = oooO00o;
        this.$keyboardActions = bsUTWEAMAI;
        this.$enabled = z2;
        this.$readOnly = z3;
        this.$decorationBox = function3;
        this.$$changed = i2;
        this.$$changed1 = i3;
        this.$$default = i4;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        invoke((C3061cWbN6pumKk) obj, ((Number) obj2).intValue());
        return Unit.INSTANCE;
    }

    public final void invoke(C3061cWbN6pumKk cwbn6pumkk, int i) {
        C3061cWbN6pumKk cwbn6pumkk2 = cwbn6pumkk;
        Wja3o2vx62 wja3o2vx62 = this.$value;
        Wja3o2vx62 wja3o2vx622 = wja3o2vx62;
        Wja3o2vx62.cWbN6pumKk(wja3o2vx622, this.$onValueChange, this.$modifier, this.$textStyle, this.$visualTransformation, this.$onTextLayout, this.$interactionSource, this.$cursorBrush, this.$softWrap, this.$maxLines, this.$imeOptions, this.$keyboardActions, this.$enabled, this.$readOnly, this.$decorationBox, cwbn6pumkk2, this.$$changed | 1, this.$$changed1, this.$$default);
    }
}
