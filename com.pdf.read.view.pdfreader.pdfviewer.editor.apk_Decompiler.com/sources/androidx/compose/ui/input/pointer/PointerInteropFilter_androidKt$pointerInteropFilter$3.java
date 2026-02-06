package androidx.compose.ui.input.pointer;

import android.view.MotionEvent;
import androidx.compose.ui.viewinterop.eyd3OXAZgV;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

final class PointerInteropFilter_androidKt$pointerInteropFilter$3 extends Lambda implements Function1<MotionEvent, Boolean> {
    final /* synthetic */ eyd3OXAZgV $view;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public PointerInteropFilter_androidKt$pointerInteropFilter$3(eyd3OXAZgV eyd3oxazgv) {
        super(1);
        this.$view = eyd3oxazgv;
    }

    public final Boolean invoke(MotionEvent motionEvent) {
        boolean z;
        C8255OooO0o0.OooOOO0(motionEvent, "motionEvent");
        switch (motionEvent.getActionMasked()) {
            case 0:
            case 1:
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
                z = this.$view.dispatchTouchEvent(motionEvent);
                break;
            default:
                z = this.$view.dispatchGenericMotionEvent(motionEvent);
                break;
        }
        return Boolean.valueOf(z);
    }
}
