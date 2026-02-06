package oOOO0O0O.o0OooO0;

import android.view.SurfaceHolder;
import java.lang.ref.WeakReference;

/* renamed from: oOOO0O0O.o0OooO0.BsUTWEAMAI  reason: case insensitive filesystem */
public final class C4750BsUTWEAMAI implements SurfaceHolder.Callback {
    private final WeakReference<SurfaceHolder.Callback> Is;

    public C4750BsUTWEAMAI(SurfaceHolder.Callback callback) {
        this.Is = new WeakReference<>(callback);
    }

    public final SurfaceHolder.Callback HISPj7KHQ7() {
        return this.Is.get();
    }

    public final void surfaceChanged(SurfaceHolder surfaceHolder, int i, int i2, int i3) {
        SurfaceHolder.Callback callback = this.Is.get();
        if (callback != null) {
            callback.surfaceChanged(surfaceHolder, i, i2, i3);
        }
    }

    public final void surfaceCreated(SurfaceHolder surfaceHolder) {
        SurfaceHolder.Callback callback = this.Is.get();
        if (callback != null) {
            callback.surfaceCreated(surfaceHolder);
        }
    }

    public final void surfaceDestroyed(SurfaceHolder surfaceHolder) {
        SurfaceHolder.Callback callback = this.Is.get();
        if (callback != null) {
            callback.surfaceDestroyed(surfaceHolder);
        }
    }
}
