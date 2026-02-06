package oOOO0O0O.o0O000;

import android.os.SystemClock;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import com.balysv.materialripple.MaterialRippleLayout;
import it.sephiroth.android.library.imagezoom.ImageViewTouch;
import oOOO0O0O.o0OO.SJowARcXwM;
import oOOO0O0O.o0oOoooo.C6441HISPj7KHQ7;
import oOOO0O0O.oO0o.OyIbF7L6XB;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

public final class HISPj7KHQ7 extends GestureDetector.SimpleOnGestureListener {
    public final /* synthetic */ View o0000OO;
    public final /* synthetic */ int o0000OO0;

    public /* synthetic */ HISPj7KHQ7(int i, View view) {
        this.o0000OO0 = i;
        this.o0000OO = view;
    }

    public boolean onDoubleTap(MotionEvent motionEvent) {
        View view = this.o0000OO;
        switch (this.o0000OO0) {
            case 1:
                int i = OyIbF7L6XB.o000O00O;
                ImageViewTouch imageViewTouch = (ImageViewTouch) view;
                if (imageViewTouch.o000O0o0) {
                    if (imageViewTouch.o000O0.isQuickScaleEnabled()) {
                        return true;
                    }
                    imageViewTouch.o0000Oo0 = true;
                    ImageViewTouch imageViewTouch2 = (ImageViewTouch) view;
                    imageViewTouch2.OooO0Oo(Math.min(imageViewTouch.getMaxScale(), Math.max(imageViewTouch.OooO0o(imageViewTouch.getScale(), imageViewTouch.getMaxScale(), imageViewTouch.getMinScale()), imageViewTouch.getMinScale())), motionEvent.getX(), motionEvent.getY(), (long) imageViewTouch.o0000oo0);
                }
                imageViewTouch.getClass();
                return super.onDoubleTap(motionEvent);
            default:
                return super.onDoubleTap(motionEvent);
        }
    }

    public final boolean onDown(MotionEvent motionEvent) {
        View view = this.o0000OO;
        switch (this.o0000OO0) {
            case 0:
                ((MaterialRippleLayout) view).hasPerformedLongPress = false;
                return super.onDown(motionEvent);
            default:
                int i = OyIbF7L6XB.o000O00O;
                ImageViewTouch imageViewTouch = (ImageViewTouch) view;
                imageViewTouch.OooO00o();
                return !imageViewTouch.getBitmapChanged();
        }
    }

    public boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        boolean z;
        switch (this.o0000OO0) {
            case 1:
                ImageViewTouch imageViewTouch = (ImageViewTouch) this.o0000OO;
                if (!imageViewTouch.o000O0oo || motionEvent == null || motionEvent2 == null || motionEvent.getPointerCount() > 1 || motionEvent2.getPointerCount() > 1 || imageViewTouch.o000O0.isInProgress() || SystemClock.uptimeMillis() - imageViewTouch.o000O <= 150) {
                    return false;
                }
                if (imageViewTouch.getScale() > 1.0f) {
                    z = true;
                } else {
                    z = !imageViewTouch.o000Oo0.contains(imageViewTouch.getBitmapRect());
                }
                if (!z) {
                    return false;
                }
                if (Math.abs(f) <= ((float) (imageViewTouch.o0000ooO * 4)) && Math.abs(f2) <= ((float) (imageViewTouch.o0000ooO * 4))) {
                    return false;
                }
                float min = Math.min(Math.max(2.0f, imageViewTouch.getScale() / 2.0f), 3.0f);
                float width = ((float) imageViewTouch.getWidth()) * min * (f / ((float) imageViewTouch.o000));
                float height = ((float) imageViewTouch.getHeight()) * min * (f2 / ((float) imageViewTouch.o000));
                imageViewTouch.o0000Oo0 = true;
                imageViewTouch.SJowARcXwM(width, height, (long) Math.min(Math.max(300.0d, Math.sqrt(Math.pow((double) height, 2.0d) + Math.pow((double) width, 2.0d)) / 5.0d), 800.0d));
                imageViewTouch.postInvalidate();
                return true;
            default:
                return super.onFling(motionEvent, motionEvent2, f, f2);
        }
    }

    public final void onLongPress(MotionEvent motionEvent) {
        switch (this.o0000OO0) {
            case 0:
                MaterialRippleLayout materialRippleLayout = (MaterialRippleLayout) this.o0000OO;
                materialRippleLayout.hasPerformedLongPress = materialRippleLayout.childView.performLongClick();
                if (materialRippleLayout.hasPerformedLongPress) {
                    if (materialRippleLayout.rippleHover) {
                        materialRippleLayout.OooO0o((Runnable) null);
                    }
                    materialRippleLayout.OooO0OO();
                    return;
                }
                return;
            default:
                ImageViewTouch imageViewTouch = (ImageViewTouch) this.o0000OO;
                if (imageViewTouch.isLongClickable() && !imageViewTouch.o000O0.isInProgress()) {
                    imageViewTouch.setPressed(true);
                    imageViewTouch.performLongClick();
                    return;
                }
                return;
        }
    }

    public boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        boolean z;
        switch (this.o0000OO0) {
            case 1:
                ImageViewTouch imageViewTouch = (ImageViewTouch) this.o0000OO;
                if (!imageViewTouch.o000O0oo || motionEvent == null || motionEvent2 == null || motionEvent.getPointerCount() > 1 || motionEvent2.getPointerCount() > 1 || imageViewTouch.o000O0.isInProgress()) {
                    return false;
                }
                if (imageViewTouch.getScale() > 1.0f) {
                    z = true;
                } else {
                    z = !imageViewTouch.o000Oo0.contains(imageViewTouch.getBitmapRect());
                }
                if (!z) {
                    return false;
                }
                imageViewTouch.o0000Oo0 = true;
                imageViewTouch.R7N8DF4OVS((double) (-f), (double) (-f2));
                imageViewTouch.invalidate();
                return true;
            default:
                return super.onScroll(motionEvent, motionEvent2, f, f2);
        }
    }

    public boolean onSingleTapConfirmed(MotionEvent motionEvent) {
        switch (this.o0000OO0) {
            case 1:
                ImageViewTouch imageViewTouch = (ImageViewTouch) this.o0000OO;
                if (imageViewTouch.mSingleTapListener != null) {
                    C6441HISPj7KHQ7 hISPj7KHQ7 = (C6441HISPj7KHQ7) ((SJowARcXwM) imageViewTouch.mSingleTapListener).o0000OO;
                    if (hISPj7KHQ7.mListener != null) {
                        C8255OooO0o0.OooOO0(hISPj7KHQ7.mListener);
                    }
                }
                imageViewTouch.getClass();
                return true;
            default:
                return super.onSingleTapConfirmed(motionEvent);
        }
    }

    public boolean onSingleTapUp(MotionEvent motionEvent) {
        switch (this.o0000OO0) {
            case 1:
                return !((ImageViewTouch) this.o0000OO).getBitmapChanged();
            default:
                return super.onSingleTapUp(motionEvent);
        }
    }
}
