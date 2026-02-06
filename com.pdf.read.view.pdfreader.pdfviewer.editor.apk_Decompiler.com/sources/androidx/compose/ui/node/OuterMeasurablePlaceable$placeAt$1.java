package androidx.compose.ui.node;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.o00000Oo.OooOOOO;

final class OuterMeasurablePlaceable$placeAt$1 extends Lambda implements Function0<Unit> {
    final /* synthetic */ Function1<OooOOOO, Unit> $layerBlock;
    final /* synthetic */ long $position;
    final /* synthetic */ float $zIndex;
    final /* synthetic */ OyIbF7L6XB this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public OuterMeasurablePlaceable$placeAt$1(OyIbF7L6XB oyIbF7L6XB, long j, float f, Function1<? super OooOOOO, Unit> function1) {
        super(0);
        this.this$0 = oyIbF7L6XB;
        this.$position = j;
        this.$zIndex = f;
        this.$layerBlock = function1;
    }

    public final void invoke() {
        this.this$0.OoooooO(this.$position, this.$zIndex, this.$layerBlock);
    }
}
