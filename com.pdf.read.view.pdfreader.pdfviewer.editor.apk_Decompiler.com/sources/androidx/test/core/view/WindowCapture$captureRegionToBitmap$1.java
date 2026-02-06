package androidx.test.core.view;

import android.graphics.Rect;
import android.view.Window;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import oOOO0O0O.oO0oO0Oo.C8241eyd3OXAZgV;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;

@C8241eyd3OXAZgV(c = "androidx.test.core.view.WindowCapture", f = "WindowCapture.kt", l = {57, 58}, m = "captureRegionToBitmap")
final class WindowCapture$captureRegionToBitmap$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    boolean Z$0;
    int label;
    /* synthetic */ Object result;

    public WindowCapture$captureRegionToBitmap$1(C9872eyd3OXAZgV<? super WindowCapture$captureRegionToBitmap$1> eyd3oxazgv) {
        super(eyd3oxazgv);
    }

    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return WindowCapture.HISPj7KHQ7((Window) null, (Rect) null, this);
    }
}
