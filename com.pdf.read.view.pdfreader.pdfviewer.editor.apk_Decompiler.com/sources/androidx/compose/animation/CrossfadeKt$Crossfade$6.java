package androidx.compose.animation;

import androidx.compose.animation.core.cWbN6pumKk;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.Ooooo00.C0844OooOO0O;
import oOOO0O0O.o000000o.OooO0O0;
import oOOO0O0O.o00oO0o.C3061cWbN6pumKk;

final class CrossfadeKt$Crossfade$6 extends Lambda implements Function2<C3061cWbN6pumKk, Integer, Unit> {
    final /* synthetic */ int $$changed;
    final /* synthetic */ int $$default;
    final /* synthetic */ C0844OooOO0O $animationSpec;
    final /* synthetic */ Function3<Object, C3061cWbN6pumKk, Integer, Unit> $content;
    final /* synthetic */ Function1<Object, Object> $contentKey;
    final /* synthetic */ OooO0O0 $modifier;
    final /* synthetic */ cWbN6pumKk $this_Crossfade;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public CrossfadeKt$Crossfade$6(cWbN6pumKk cwbn6pumkk, OooO0O0 oooO0O0, C0844OooOO0O oooOO0O, Function1<Object, ? extends Object> function1, Function3<Object, ? super C3061cWbN6pumKk, ? super Integer, Unit> function3, int i, int i2) {
        super(2);
        this.$this_Crossfade = cwbn6pumkk;
        this.$modifier = oooO0O0;
        this.$animationSpec = oooOO0O;
        this.$contentKey = function1;
        this.$content = function3;
        this.$$changed = i;
        this.$$default = i2;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        invoke((C3061cWbN6pumKk) obj, ((Number) obj2).intValue());
        return Unit.INSTANCE;
    }

    public final void invoke(C3061cWbN6pumKk cwbn6pumkk, int i) {
        HISPj7KHQ7.R7N8DF4OVS(this.$this_Crossfade, this.$modifier, this.$animationSpec, this.$contentKey, this.$content, cwbn6pumkk, this.$$changed | 1, this.$$default);
    }
}
