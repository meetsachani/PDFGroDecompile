package androidx.compose.foundation.text;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.o00O0O.OooO0OO;

final class LongPressTextDragObserverKt$detectDragGesturesWithObserver$4 extends Lambda implements Function0<Unit> {
    final /* synthetic */ OooO0OO $observer;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public LongPressTextDragObserverKt$detectDragGesturesWithObserver$4(OooO0OO oooO0OO) {
        super(0);
        this.$observer = oooO0OO;
    }

    public final void invoke() {
        this.$observer.onCancel();
    }
}
