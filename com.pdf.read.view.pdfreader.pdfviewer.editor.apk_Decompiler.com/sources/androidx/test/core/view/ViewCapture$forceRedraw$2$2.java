package androidx.test.core.view;

import android.view.ViewTreeObserver;
import kotlin.Result;
import kotlin.Unit;
import oOOO0O0O.oO0oOoO0.C8346OooO00o;
import oOOO0O0O.oO0oOoO0.C8347OooO0O0;

public final class ViewCapture$forceRedraw$2$2 implements ViewTreeObserver.OnDrawListener {
    private boolean handled;
    public final /* synthetic */ C8346OooO00o o0000OO0;

    public ViewCapture$forceRedraw$2$2(C8347OooO0O0 oooO0O0) {
        this.o0000OO0 = oooO0O0;
    }

    public final void onDraw() {
        if (!this.handled) {
            this.handled = true;
            this.o0000OO0.resumeWith(Result.m4391constructorimpl(Unit.INSTANCE));
        }
    }
}
