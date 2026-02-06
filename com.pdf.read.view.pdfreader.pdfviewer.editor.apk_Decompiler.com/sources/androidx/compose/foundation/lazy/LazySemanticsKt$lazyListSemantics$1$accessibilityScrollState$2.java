package androidx.compose.foundation.lazy;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.Oooooo0.C1023OooO0Oo;

final class LazySemanticsKt$lazyListSemantics$1$accessibilityScrollState$2 extends Lambda implements Function0<Float> {
    final /* synthetic */ C1023OooO0Oo $itemProvider;
    final /* synthetic */ R7N8DF4OVS $state;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public LazySemanticsKt$lazyListSemantics$1$accessibilityScrollState$2(R7N8DF4OVS r7n8df4ovs, C1023OooO0Oo oooO0Oo) {
        super(0);
        this.$state = r7n8df4ovs;
        this.$itemProvider = oooO0Oo;
    }

    public final Float invoke() {
        float f;
        if (this.$state.SJowARcXwM()) {
            f = ((float) ((DxDJysLV5r) this.$itemProvider).eyd3OXAZgV()) + 1.0f;
        } else {
            f = ((float) this.$state.OooO00o()) + (((float) this.$state.OooO0O0()) / 100000.0f);
        }
        return Float.valueOf(f);
    }
}
