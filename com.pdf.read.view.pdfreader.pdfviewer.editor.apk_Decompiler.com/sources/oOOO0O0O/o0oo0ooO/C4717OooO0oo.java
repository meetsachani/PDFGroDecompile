package oOOO0O0O.o0Oo0oOo;

import android.content.Context;
import android.graphics.PointF;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import oOOO0O0O.o00oO0o.C3038OoooO;

/* renamed from: oOOO0O0O.o0Oo0oOo.OooO0oo  reason: case insensitive filesystem */
public final class C4717OooO0oo extends GestureDetector.SimpleOnGestureListener implements View.OnTouchListener, C4708DxDJysLV5r {
    private final PointF accumulatedTouchOffsetDegrees = new PointF();
    private final GestureDetector gestureDetector;
    private final C4716OooO0oO listener;
    private final PointF previousTouchPointPx = new PointF();
    private final float pxPerDegrees;
    private volatile float roll;

    public C4717OooO0oo(Context context, C4715OooO0o0 oooO0o0) {
        this.listener = oooO0o0;
        this.pxPerDegrees = 25.0f;
        this.gestureDetector = new GestureDetector(context, this);
        this.roll = 3.1415927f;
    }

    public final void HISPj7KHQ7(float[] fArr, float f) {
        this.roll = -f;
    }

    public final boolean onDown(MotionEvent motionEvent) {
        this.previousTouchPointPx.set(motionEvent.getX(), motionEvent.getY());
        return true;
    }

    public final boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        float x = (motionEvent2.getX() - this.previousTouchPointPx.x) / this.pxPerDegrees;
        float y = motionEvent2.getY();
        PointF pointF = this.previousTouchPointPx;
        float f3 = (y - pointF.y) / this.pxPerDegrees;
        pointF.set(motionEvent2.getX(), motionEvent2.getY());
        double d = (double) this.roll;
        float cos = (float) Math.cos(d);
        float sin = (float) Math.sin(d);
        PointF pointF2 = this.accumulatedTouchOffsetDegrees;
        pointF2.x -= (cos * x) - (sin * f3);
        float HISPj7KHQ7 = C3038OoooO.HISPj7KHQ7(cos, f3, sin * x, pointF2.y);
        pointF2.y = HISPj7KHQ7;
        pointF2.y = Math.max(-45.0f, Math.min(45.0f, HISPj7KHQ7));
        ((C4715OooO0o0) this.listener).Wja3o2vx62(this.accumulatedTouchOffsetDegrees);
        return true;
    }

    public final boolean onSingleTapUp(MotionEvent motionEvent) {
        return ((C4715OooO0o0) this.listener).o0000OO0.performClick();
    }

    public final boolean onTouch(View view, MotionEvent motionEvent) {
        return this.gestureDetector.onTouchEvent(motionEvent);
    }
}
