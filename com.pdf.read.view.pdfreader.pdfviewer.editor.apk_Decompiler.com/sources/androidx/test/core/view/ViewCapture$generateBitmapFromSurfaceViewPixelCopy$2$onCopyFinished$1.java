package androidx.test.core.view;

import android.graphics.Bitmap;
import android.view.PixelCopy;
import java.util.Arrays;
import kotlin.Result;
import kotlin.Wja3o2vx62;
import oOOO0O0O.oO0oOoO0.C8346OooO00o;
import oOOO0O0O.oO0oOoO0.C8347OooO0O0;

final class ViewCapture$generateBitmapFromSurfaceViewPixelCopy$2$onCopyFinished$1 implements PixelCopy.OnPixelCopyFinishedListener {
    public final /* synthetic */ C8346OooO00o HISPj7KHQ7;
    public final /* synthetic */ Bitmap Wja3o2vx62;

    public ViewCapture$generateBitmapFromSurfaceViewPixelCopy$2$onCopyFinished$1(C8347OooO0O0 oooO0O0, Bitmap bitmap) {
        this.HISPj7KHQ7 = oooO0O0;
        this.Wja3o2vx62 = bitmap;
    }

    public final void onPixelCopyFinished(int i) {
        C8346OooO00o oooO00o = this.HISPj7KHQ7;
        if (i == 0) {
            oooO00o.resumeWith(Result.m4391constructorimpl(this.Wja3o2vx62));
        } else {
            oooO00o.resumeWith(Result.m4391constructorimpl(Wja3o2vx62.HISPj7KHQ7(new RuntimeException(String.format("PixelCopy failed: %d", Arrays.copyOf(new Object[]{Integer.valueOf(i)}, 1))))));
        }
    }
}
