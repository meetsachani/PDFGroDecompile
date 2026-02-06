package androidx.test.core.view;

import android.view.View;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import oOOO0O0O.oO0oO0Oo.C8241eyd3OXAZgV;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;

@C8241eyd3OXAZgV(c = "androidx.test.core.view.ViewCapture", f = "ViewCapture.kt", l = {322}, m = "forceRedraw")
final class ViewCapture$forceRedraw$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    int label;
    /* synthetic */ Object result;

    public ViewCapture$forceRedraw$1(C9872eyd3OXAZgV<? super ViewCapture$forceRedraw$1> eyd3oxazgv) {
        super(eyd3oxazgv);
    }

    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return ViewCapture.Wja3o2vx62((View) null, this);
    }
}
