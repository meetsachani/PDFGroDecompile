package androidx.compose.foundation.gestures;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.o00oO0o.o00000O;

final class DraggableKt$rememberDraggableState$1$1 extends Lambda implements Function1<Float, Unit> {
    final /* synthetic */ o00000O $onDeltaState;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public DraggableKt$rememberDraggableState$1$1(o00000O o00000o) {
        super(1);
        this.$onDeltaState = o00000o;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke(((Number) obj).floatValue());
        return Unit.INSTANCE;
    }

    public final void invoke(float f) {
        ((Function1) this.$onDeltaState.getValue()).invoke(Float.valueOf(f));
    }
}
