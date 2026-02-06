package androidx.compose.foundation.gestures;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.o00oO0o.o00000O;

final class ScrollableStateKt$rememberScrollableState$1$1 extends Lambda implements Function1<Float, Float> {
    final /* synthetic */ o00000O $lambdaState;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public ScrollableStateKt$rememberScrollableState$1$1(o00000O o00000o) {
        super(1);
        this.$lambdaState = o00000o;
    }

    public final Float invoke(float f) {
        return (Float) ((Function1) this.$lambdaState.getValue()).invoke(Float.valueOf(f));
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        return invoke(((Number) obj).floatValue());
    }
}
