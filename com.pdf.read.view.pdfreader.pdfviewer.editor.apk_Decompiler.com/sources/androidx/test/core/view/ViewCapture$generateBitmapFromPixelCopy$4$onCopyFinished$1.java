package androidx.test.core.view;

import android.view.PixelCopy;
import java.util.function.Consumer;
import kotlin.Result;
import kotlin.Wja3o2vx62;
import oOOO0O0O.o00Oo000.HISPj7KHQ7;
import oOOO0O0O.oO0oOoO0.C8346OooO00o;
import oOOO0O0O.oO0oOoO0.C8347OooO0O0;

final class ViewCapture$generateBitmapFromPixelCopy$4$onCopyFinished$1<T> implements Consumer {
    public final /* synthetic */ C8346OooO00o o0000OO0;

    public ViewCapture$generateBitmapFromPixelCopy$4$onCopyFinished$1(C8347OooO0O0 oooO0O0) {
        this.o0000OO0 = oooO0O0;
    }

    public final void accept(Object obj) {
        PixelCopy.Result OooOOO = HISPj7KHQ7.OooOOO(obj);
        int Wja3o2vx62 = OooOOO.getStatus();
        C8346OooO00o oooO00o = this.o0000OO0;
        if (Wja3o2vx62 == 0) {
            oooO00o.resumeWith(Result.m4391constructorimpl(OooOOO.getBitmap()));
        } else {
            oooO00o.resumeWith(Result.m4391constructorimpl(Wja3o2vx62.HISPj7KHQ7(new RuntimeException("PixelCopy failed: $(result.status)"))));
        }
    }
}
