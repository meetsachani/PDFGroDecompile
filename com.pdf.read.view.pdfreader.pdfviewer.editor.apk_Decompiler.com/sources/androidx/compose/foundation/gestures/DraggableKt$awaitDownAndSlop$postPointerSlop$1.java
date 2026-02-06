package androidx.compose.foundation.gestures;

import androidx.core.app.NotificationCompat;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref$FloatRef;
import oOOO0O0O.o0000O.SJowARcXwM;
import oOOO0O0O.o0000O.cWbN6pumKk;
import oOOO0O0O.o000OO.C1415OooO0oO;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

final class DraggableKt$awaitDownAndSlop$postPointerSlop$1 extends Lambda implements Function2<C1415OooO0oO, Float, Unit> {
    final /* synthetic */ Ref$FloatRef $initialDelta;
    final /* synthetic */ cWbN6pumKk $velocityTracker;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public DraggableKt$awaitDownAndSlop$postPointerSlop$1(cWbN6pumKk cwbn6pumkk, Ref$FloatRef ref$FloatRef) {
        super(2);
        this.$velocityTracker = cwbn6pumkk;
        this.$initialDelta = ref$FloatRef;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        invoke((C1415OooO0oO) obj, ((Number) obj2).floatValue());
        return Unit.INSTANCE;
    }

    public final void invoke(C1415OooO0oO oooO0oO, float f) {
        C8255OooO0o0.OooOOO0(oooO0oO, NotificationCompat.CATEGORY_EVENT);
        SJowARcXwM.HISPj7KHQ7(this.$velocityTracker, oooO0oO);
        oooO0oO.HISPj7KHQ7();
        this.$initialDelta.element = f;
    }
}
