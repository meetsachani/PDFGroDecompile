package androidx.activity;

import android.view.View;
import android.view.ViewTreeObserver;
import oOOO0O0O.oO0oOooo.C8524OooO0o0;

public final /* synthetic */ class R7N8DF4OVS implements ViewTreeObserver.OnScrollChangedListener {
    public final /* synthetic */ View o0000OO;
    public final /* synthetic */ C8524OooO0o0 o0000OO0;

    public /* synthetic */ R7N8DF4OVS(C8524OooO0o0 oooO0o0, View view) {
        this.o0000OO0 = oooO0o0;
        this.o0000OO = view;
    }

    public final void onScrollChanged() {
        PipHintTrackerKt$trackPipAnimationHintView$flow$1.invokeSuspend$lambda$1(this.o0000OO0, this.o0000OO);
    }
}
