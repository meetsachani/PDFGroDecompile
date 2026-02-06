package androidx.compose.foundation.lazy;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

final class LazySemanticsKt$lazyListSemantics$1$accessibilityScrollState$1 extends Lambda implements Function0<Float> {
    final /* synthetic */ R7N8DF4OVS $state;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public LazySemanticsKt$lazyListSemantics$1$accessibilityScrollState$1(R7N8DF4OVS r7n8df4ovs) {
        super(0);
        this.$state = r7n8df4ovs;
    }

    public final Float invoke() {
        return Float.valueOf((((float) this.$state.OooO0O0()) / 100000.0f) + ((float) this.$state.OooO00o()));
    }
}
