package oOOO0O0O.oO0o;

import android.view.ScaleGestureDetector;
import it.sephiroth.android.library.imagezoom.ImageViewTouch;

/* renamed from: oOOO0O0O.oO0o.eyd3OXAZgV  reason: case insensitive filesystem */
public final class C8073eyd3OXAZgV extends ScaleGestureDetector.SimpleOnScaleGestureListener {
    public final /* synthetic */ ImageViewTouch o0000OO;
    public boolean o0000OO0 = false;

    public C8073eyd3OXAZgV(ImageViewTouch imageViewTouch) {
        this.o0000OO = imageViewTouch;
    }

    public final boolean onScale(ScaleGestureDetector scaleGestureDetector) {
        float currentSpan = scaleGestureDetector.getCurrentSpan() - scaleGestureDetector.getPreviousSpan();
        ImageViewTouch imageViewTouch = this.o0000OO;
        float scaleFactor = scaleGestureDetector.getScaleFactor() * imageViewTouch.getScale();
        if (imageViewTouch.o000O0oO) {
            boolean z = this.o0000OO0;
            if (z && currentSpan != 0.0f) {
                imageViewTouch.o0000Oo0 = true;
                imageViewTouch.OooO0OO(Math.min(imageViewTouch.getMaxScale(), Math.max(scaleFactor, imageViewTouch.getMinScale() - 0.1f)), scaleGestureDetector.getFocusX(), scaleGestureDetector.getFocusY());
                imageViewTouch.getClass();
                imageViewTouch.invalidate();
                return true;
            } else if (!z) {
                this.o0000OO0 = true;
            }
        }
        return true;
    }
}
