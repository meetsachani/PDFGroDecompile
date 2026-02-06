package androidx.compose.ui.input.pointer;

import android.view.MotionEvent;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.o000OO.C1418OooOOOo;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

final class PointerInteropFilter$pointerInputFilter$1$dispatchToView$3 extends Lambda implements Function1<MotionEvent, Unit> {
    final /* synthetic */ Wja3o2vx62 this$0;
    final /* synthetic */ C1418OooOOOo this$1;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public PointerInteropFilter$pointerInputFilter$1$dispatchToView$3(Wja3o2vx62 wja3o2vx62, C1418OooOOOo oooOOOo) {
        super(1);
        this.this$0 = wja3o2vx62;
        this.this$1 = oooOOOo;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke((MotionEvent) obj);
        return Unit.INSTANCE;
    }

    public final void invoke(MotionEvent motionEvent) {
        PointerInteropFilter$DispatchToViewState pointerInteropFilter$DispatchToViewState;
        C8255OooO0o0.OooOOO0(motionEvent, "motionEvent");
        if (motionEvent.getActionMasked() == 0) {
            Wja3o2vx62 wja3o2vx62 = this.this$0;
            Function1 function1 = this.this$1.o0000OO0;
            if (function1 != null) {
                if (((Boolean) function1.invoke(motionEvent)).booleanValue()) {
                    pointerInteropFilter$DispatchToViewState = PointerInteropFilter$DispatchToViewState.Dispatching;
                } else {
                    pointerInteropFilter$DispatchToViewState = PointerInteropFilter$DispatchToViewState.NotDispatching;
                }
                wja3o2vx62.state = pointerInteropFilter$DispatchToViewState;
                return;
            }
            C8255OooO0o0.Ooooo00("onTouchEvent");
            throw null;
        }
        Function1 function12 = this.this$1.o0000OO0;
        if (function12 != null) {
            function12.invoke(motionEvent);
        } else {
            C8255OooO0o0.Ooooo00("onTouchEvent");
            throw null;
        }
    }
}
