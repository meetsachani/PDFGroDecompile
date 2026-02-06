package androidx.compose.ui.node;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.o00000Oo.OooOOOO;

final class LayoutNodeWrapper$updateLayerParameters$1 extends Lambda implements Function0<Unit> {
    final /* synthetic */ Function1<OooOOOO, Unit> $layerBlock;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public LayoutNodeWrapper$updateLayerParameters$1(Function1<? super OooOOOO, Unit> function1) {
        super(0);
        this.$layerBlock = function1;
    }

    public final void invoke() {
        this.$layerBlock.invoke(R7N8DF4OVS.graphicsLayerScope);
    }
}
