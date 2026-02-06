package androidx.test.core.view;

import android.util.Log;
import kotlin.Result;
import kotlin.Unit;
import oOOO0O0O.oO0oOoO0.C8346OooO00o;
import oOOO0O0O.oO0oOoO0.C8347OooO0O0;

final class ViewCapture$forceRedraw$2$1 implements Runnable {
    public final /* synthetic */ C8346OooO00o o0000OO0;

    public ViewCapture$forceRedraw$2$1(C8347OooO0O0 oooO0O0) {
        this.o0000OO0 = oooO0O0;
    }

    public final void run() {
        Log.i("forceRedraw", "FrameCommitCallback complete");
        this.o0000OO0.resumeWith(Result.m4391constructorimpl(Unit.INSTANCE));
    }
}
