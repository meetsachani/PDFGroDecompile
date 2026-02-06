package androidx.compose.ui.input.pointer;

import android.view.MotionEvent;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.o000OO.C1418OooOOOo;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

final class PointerInteropFilter$pointerInputFilter$1$dispatchToView$2 extends Lambda implements Function1<MotionEvent, Unit> {
    final /* synthetic */ C1418OooOOOo this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public PointerInteropFilter$pointerInputFilter$1$dispatchToView$2(C1418OooOOOo oooOOOo) {
        super(1);
        this.this$0 = oooOOOo;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke((MotionEvent) obj);
        return Unit.INSTANCE;
    }

    public final void invoke(MotionEvent motionEvent) {
        C8255OooO0o0.OooOOO0(motionEvent, "motionEvent");
        Function1 function1 = this.this$0.o0000OO0;
        if (function1 != null) {
            function1.invoke(motionEvent);
        } else {
            C8255OooO0o0.Ooooo00("onTouchEvent");
            throw null;
        }
    }
}
