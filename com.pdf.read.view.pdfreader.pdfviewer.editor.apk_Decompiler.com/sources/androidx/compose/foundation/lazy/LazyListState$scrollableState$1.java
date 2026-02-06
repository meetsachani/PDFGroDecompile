package androidx.compose.foundation.lazy;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

final class LazyListState$scrollableState$1 extends Lambda implements Function1<Float, Float> {
    final /* synthetic */ R7N8DF4OVS this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public LazyListState$scrollableState$1(R7N8DF4OVS r7n8df4ovs) {
        super(1);
        this.this$0 = r7n8df4ovs;
    }

    public final Float invoke(float f) {
        return Float.valueOf(-this.this$0.OooO(-f));
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        return invoke(((Number) obj).floatValue());
    }
}
