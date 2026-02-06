package androidx.test.core.app;

import android.app.UiAutomation;
import android.graphics.Bitmap;
import android.util.Log;
import android.view.Choreographer;
import androidx.test.platform.graphics.HardwareRendererCompat;
import kotlin.Result;
import kotlin.Wja3o2vx62;
import oOOO0O0O.oO0oOoO0.C8346OooO00o;
import oOOO0O0O.oO0oOoO0.C8347OooO0O0;

final class DeviceCapture$takeScreenshotOnNextFrame$2$1 implements Choreographer.FrameCallback {
    public final /* synthetic */ boolean o0000OO;
    public final /* synthetic */ UiAutomation o0000OO0;
    public final /* synthetic */ C8346OooO00o o0000OOO;

    public DeviceCapture$takeScreenshotOnNextFrame$2$1(UiAutomation uiAutomation, boolean z, C8347OooO0O0 oooO0O0) {
        this.o0000OO0 = uiAutomation;
        this.o0000OO = z;
        this.o0000OOO = oooO0O0;
    }

    public final void doFrame(long j) {
        Bitmap bitmap = null;
        int i = 1;
        while (true) {
            if (i >= 4) {
                break;
            }
            bitmap = this.o0000OO0.takeScreenshot();
            if (bitmap != null) {
                Log.i("DeviceCapture", "got bitmap, returning");
                break;
            }
            i++;
        }
        HardwareRendererCompat.Wja3o2vx62(this.o0000OO);
        C8346OooO00o oooO00o = this.o0000OOO;
        if (bitmap == null) {
            Log.w("DeviceCapture", "failed to get bitmap, returning exception");
            oooO00o.resumeWith(Result.m4391constructorimpl(Wja3o2vx62.HISPj7KHQ7(new RuntimeException("uiAutomation.takeScreenshot returned null"))));
            return;
        }
        oooO00o.OooOO0O(AnonymousClass1.INSTANCE, bitmap);
    }
}
