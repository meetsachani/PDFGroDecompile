package androidx.compose.animation;

import androidx.compose.animation.core.cWbN6pumKk;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.OoooOoo.C0802BsUTWEAMAI;
import oOOO0O0O.OoooOoo.C0803DxDJysLV5r;
import oOOO0O0O.o000000o.DxDJysLV5r;
import oOOO0O0O.o000000o.OooO0O0;
import oOOO0O0O.o00oO0o.C3061cWbN6pumKk;

final class AnimatedContentKt$AnimatedContent$8 extends Lambda implements Function2<C3061cWbN6pumKk, Integer, Unit> {
    final /* synthetic */ int $$changed;
    final /* synthetic */ int $$default;
    final /* synthetic */ Function4<C0802BsUTWEAMAI, Object, C3061cWbN6pumKk, Integer, Unit> $content;
    final /* synthetic */ DxDJysLV5r $contentAlignment;
    final /* synthetic */ Function1<Object, Object> $contentKey;
    final /* synthetic */ OooO0O0 $modifier;
    final /* synthetic */ cWbN6pumKk $this_AnimatedContent;
    final /* synthetic */ Function1<C0803DxDJysLV5r, R7N8DF4OVS> $transitionSpec;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public AnimatedContentKt$AnimatedContent$8(cWbN6pumKk cwbn6pumkk, OooO0O0 oooO0O0, Function1<? super C0803DxDJysLV5r, R7N8DF4OVS> function1, DxDJysLV5r dxDJysLV5r, Function1<Object, ? extends Object> function12, Function4<? super C0802BsUTWEAMAI, Object, ? super C3061cWbN6pumKk, ? super Integer, Unit> function4, int i, int i2) {
        super(2);
        this.$this_AnimatedContent = cwbn6pumkk;
        this.$modifier = oooO0O0;
        this.$transitionSpec = function1;
        this.$contentAlignment = dxDJysLV5r;
        this.$contentKey = function12;
        this.$content = function4;
        this.$$changed = i;
        this.$$default = i2;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        invoke((C3061cWbN6pumKk) obj, ((Number) obj2).intValue());
        return Unit.INSTANCE;
    }

    public final void invoke(C3061cWbN6pumKk cwbn6pumkk, int i) {
        HISPj7KHQ7.HISPj7KHQ7(this.$this_AnimatedContent, this.$modifier, this.$transitionSpec, this.$contentAlignment, this.$contentKey, this.$content, cwbn6pumkk, this.$$changed | 1, this.$$default);
    }
}
