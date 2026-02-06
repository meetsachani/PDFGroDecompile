package androidx.test.core.view;

import android.graphics.Rect;
import android.view.Window;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import oOOO0O0O.oO0oO0Oo.C8241eyd3OXAZgV;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;

@C8241eyd3OXAZgV(c = "androidx.test.core.view.WindowCapture", f = "WindowCapture.kt", l = {84}, m = "generateBitmap")
final class WindowCapture$generateBitmap$1 extends ContinuationImpl {
    Object L$0;
    int label;
    /* synthetic */ Object result;

    public WindowCapture$generateBitmap$1(C9872eyd3OXAZgV<? super WindowCapture$generateBitmap$1> eyd3oxazgv) {
        super(eyd3oxazgv);
    }

    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return WindowCapture.Wja3o2vx62((Window) null, (Rect) null, this);
    }
}
