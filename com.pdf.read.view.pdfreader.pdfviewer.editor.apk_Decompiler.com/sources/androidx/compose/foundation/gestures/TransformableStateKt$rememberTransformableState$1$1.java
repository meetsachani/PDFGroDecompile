package androidx.compose.foundation.gestures;

import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.o00000OO.eyd3OXAZgV;
import oOOO0O0O.o00oO0o.o00000O;

final class TransformableStateKt$rememberTransformableState$1$1 extends Lambda implements Function3<Float, eyd3OXAZgV, Float, Unit> {
    final /* synthetic */ o00000O $lambdaState;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public TransformableStateKt$rememberTransformableState$1$1(o00000O o00000o) {
        super(3);
        this.$lambdaState = o00000o;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
        m89invoked4ec7I(((Number) obj).floatValue(), ((eyd3OXAZgV) obj2).OooO0OO(), ((Number) obj3).floatValue());
        return Unit.INSTANCE;
    }

    /* renamed from: invoke-d-4ec7I  reason: not valid java name */
    public final void m89invoked4ec7I(float f, long j, float f2) {
        ((Function3) this.$lambdaState.getValue()).invoke(Float.valueOf(f), new eyd3OXAZgV(j), Float.valueOf(f2));
    }
}
