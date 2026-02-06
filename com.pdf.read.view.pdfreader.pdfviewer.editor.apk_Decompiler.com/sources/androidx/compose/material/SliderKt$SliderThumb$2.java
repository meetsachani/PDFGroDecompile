package androidx.compose.material;

import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.OooooOO.C0933OooO0OO;
import oOOO0O0O.OooooOo.C0953OooO0o0;
import oOOO0O0O.o000000o.OooO0O0;
import oOOO0O0O.o00Ooo.C2593OoooOoo;
import oOOO0O0O.o00oO0o.C3061cWbN6pumKk;

final class SliderKt$SliderThumb$2 extends Lambda implements Function2<C3061cWbN6pumKk, Integer, Unit> {
    final /* synthetic */ int $$changed;
    final /* synthetic */ C2593OoooOoo $colors;
    final /* synthetic */ boolean $enabled;
    final /* synthetic */ C0933OooO0OO $interactionSource;
    final /* synthetic */ OooO0O0 $modifier;
    final /* synthetic */ float $offset;
    final /* synthetic */ C0953OooO0o0 $this_SliderThumb;
    final /* synthetic */ float $thumbSize;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public SliderKt$SliderThumb$2(C0953OooO0o0 oooO0o0, OooO0O0 oooO0O0, float f, C0933OooO0OO oooO0OO, C2593OoooOoo ooooOoo, boolean z, float f2, int i) {
        super(2);
        this.$this_SliderThumb = oooO0o0;
        this.$modifier = oooO0O0;
        this.$offset = f;
        this.$interactionSource = oooO0OO;
        this.$colors = ooooOoo;
        this.$enabled = z;
        this.$thumbSize = f2;
        this.$$changed = i;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        invoke((C3061cWbN6pumKk) obj, ((Number) obj2).intValue());
        return Unit.INSTANCE;
    }

    public final void invoke(C3061cWbN6pumKk cwbn6pumkk, int i) {
        C0325Oooo0O0.eyd3OXAZgV(this.$this_SliderThumb, this.$modifier, this.$offset, this.$interactionSource, this.$colors, this.$enabled, this.$thumbSize, cwbn6pumkk, this.$$changed | 1);
    }
}
