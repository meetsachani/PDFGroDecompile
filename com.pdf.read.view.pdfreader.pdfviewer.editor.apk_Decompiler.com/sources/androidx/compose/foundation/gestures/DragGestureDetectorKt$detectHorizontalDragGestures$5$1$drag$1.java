package androidx.compose.foundation.gestures;

import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref$FloatRef;
import oOOO0O0O.o000OO.C1415OooO0oO;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

public final class DragGestureDetectorKt$detectHorizontalDragGestures$5$1$drag$1 extends Lambda implements Function2<C1415OooO0oO, Float, Unit> {
    final /* synthetic */ Ref$FloatRef $overSlop;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public DragGestureDetectorKt$detectHorizontalDragGestures$5$1$drag$1(Ref$FloatRef ref$FloatRef) {
        super(2);
        this.$overSlop = ref$FloatRef;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        invoke((C1415OooO0oO) obj, ((Number) obj2).floatValue());
        return Unit.INSTANCE;
    }

    public final void invoke(C1415OooO0oO oooO0oO, float f) {
        C8255OooO0o0.OooOOO0(oooO0oO, "change");
        oooO0oO.HISPj7KHQ7();
        this.$overSlop.element = f;
    }
}
