package androidx.test.core.view;

import android.view.View;
import android.view.ViewTreeObserver;
import kotlin.jvm.internal.Ref$ObjectRef;

final class ViewCapture$forceRedraw$3 implements Runnable {
    public final /* synthetic */ Ref$ObjectRef o0000OO;
    public final /* synthetic */ View o0000OO0;

    public ViewCapture$forceRedraw$3(View view, Ref$ObjectRef ref$ObjectRef) {
        this.o0000OO0 = view;
        this.o0000OO = ref$ObjectRef;
    }

    public final void run() {
        this.o0000OO0.getViewTreeObserver().removeOnDrawListener((ViewTreeObserver.OnDrawListener) this.o0000OO.element);
    }
}
