package it.sephiroth.android.library.imagezoom;

import android.content.Context;
import android.graphics.PointF;
import android.util.AttributeSet;
import android.util.Log;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.ScaleGestureDetector;
import oOOO0O0O.o0O000.HISPj7KHQ7;
import oOOO0O0O.oO0o.C8070HISPj7KHQ7;
import oOOO0O0O.oO0o.C8072Wja3o2vx62;
import oOOO0O0O.oO0o.C8073eyd3OXAZgV;
import oOOO0O0O.oO0o.OyIbF7L6XB;

public class ImageViewTouch extends OyIbF7L6XB {
    private C8070HISPj7KHQ7 mDoubleTapListener;
    private float mScaleFactor;
    /* access modifiers changed from: private */
    public C8072Wja3o2vx62 mSingleTapListener;
    public long o000O;
    public ScaleGestureDetector o000O0;
    public ScaleGestureDetector.OnScaleGestureListener o000O0O0;
    public GestureDetector o000O0Oo;
    public boolean o000O0o0 = true;
    public boolean o000O0oO = true;
    public boolean o000O0oo = true;
    public GestureDetector.OnGestureListener o000OO0O;

    public ImageViewTouch(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public final void BsUTWEAMAI() {
        Log.v("ImageViewTouchBase", "min: " + getMinScale() + ", max: " + getMaxScale() + ", result: " + ((getMaxScale() - getMinScale()) / 2.0f));
        this.mScaleFactor = ((getMaxScale() - getMinScale()) / 2.0f) + 0.5f;
    }

    public final float OooO0o(float f, float f2, float f3) {
        float f4 = this.mScaleFactor;
        return f + f4 <= f2 ? f + f4 : f3;
    }

    public boolean getDoubleTapEnabled() {
        return this.o000O0o0;
    }

    public GestureDetector.OnGestureListener getGestureListener() {
        return new HISPj7KHQ7(1, this);
    }

    public boolean getQuickScaleEnabled() {
        return this.o000O0.isQuickScaleEnabled();
    }

    public float getScaleFactor() {
        return this.mScaleFactor;
    }

    public ScaleGestureDetector.OnScaleGestureListener getScaleListener() {
        return new C8073eyd3OXAZgV(this);
    }

    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (getBitmapChanged()) {
            return false;
        }
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 6) {
            this.o000O = motionEvent.getEventTime();
        }
        this.o000O0.onTouchEvent(motionEvent);
        if (!this.o000O0.isInProgress()) {
            this.o000O0Oo.onTouchEvent(motionEvent);
        }
        if (actionMasked != 1) {
            return true;
        }
        if (getBitmapChanged()) {
            return false;
        }
        if (getScale() < getMinScale()) {
            float minScale = getMinScale();
            PointF center = getCenter();
            OooO0Oo(minScale, center.x, center.y, 50);
        }
        return true;
    }

    public void setDoubleTapEnabled(boolean z) {
        this.o000O0o0 = z;
    }

    public void setDoubleTapListener(C8070HISPj7KHQ7 hISPj7KHQ7) {
    }

    public void setQuickScaleEnabled(boolean z) {
        this.o000O0.setQuickScaleEnabled(z);
    }

    public void setScaleEnabled(boolean z) {
        this.o000O0oO = z;
    }

    public void setScrollEnabled(boolean z) {
        this.o000O0oo = z;
    }

    public void setSingleTapListener(C8072Wja3o2vx62 wja3o2vx62) {
        this.mSingleTapListener = wja3o2vx62;
    }
}
