package androidx.compose.foundation.text;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.o000000o.OooO0O0;
import oOOO0O0O.o0000o0O.OooOO0O;
import oOOO0O0O.o0000o0O.OooOOO;
import oOOO0O0O.o00oO0o.C3061cWbN6pumKk;

final class BasicTextKt$BasicText$3 extends Lambda implements Function2<C3061cWbN6pumKk, Integer, Unit> {
    final /* synthetic */ int $$changed;
    final /* synthetic */ int $$default;
    final /* synthetic */ int $maxLines;
    final /* synthetic */ OooO0O0 $modifier;
    final /* synthetic */ Function1<OooOO0O, Unit> $onTextLayout;
    final /* synthetic */ int $overflow;
    final /* synthetic */ boolean $softWrap;
    final /* synthetic */ OooOOO $style;
    final /* synthetic */ String $text;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public BasicTextKt$BasicText$3(String str, OooO0O0 oooO0O0, OooOOO oooOOO, Function1<? super OooOO0O, Unit> function1, int i, boolean z, int i2, int i3, int i4) {
        super(2);
        this.$text = str;
        this.$modifier = oooO0O0;
        this.$style = oooOOO;
        this.$onTextLayout = function1;
        this.$overflow = i;
        this.$softWrap = z;
        this.$maxLines = i2;
        this.$$changed = i3;
        this.$$default = i4;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        invoke((C3061cWbN6pumKk) obj, ((Number) obj2).intValue());
        return Unit.INSTANCE;
    }

    public final void invoke(C3061cWbN6pumKk cwbn6pumkk, int i) {
        Wja3o2vx62.Wja3o2vx62(this.$text, this.$modifier, this.$style, this.$onTextLayout, this.$overflow, this.$softWrap, this.$maxLines, cwbn6pumkk, this.$$changed | 1, this.$$default);
    }
}
