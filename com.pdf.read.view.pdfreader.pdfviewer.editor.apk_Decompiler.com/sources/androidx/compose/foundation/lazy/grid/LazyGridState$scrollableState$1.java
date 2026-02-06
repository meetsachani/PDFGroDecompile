package androidx.compose.foundation.lazy.grid;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

final class LazyGridState$scrollableState$1 extends Lambda implements Function1<Float, Float> {
    final /* synthetic */ SJowARcXwM this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public LazyGridState$scrollableState$1(SJowARcXwM sJowARcXwM) {
        super(1);
        this.this$0 = sJowARcXwM;
    }

    public final Float invoke(float f) {
        return Float.valueOf(-this.this$0.OooO0oo(-f));
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        return invoke(((Number) obj).floatValue());
    }
}
