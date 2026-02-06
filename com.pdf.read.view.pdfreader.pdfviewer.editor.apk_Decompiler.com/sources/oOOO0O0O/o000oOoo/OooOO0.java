package oOOO0O0O.o000Oooo;

import android.content.Context;
import android.os.Handler;
import android.view.GestureDetector;
import android.view.MotionEvent;

public final class OooOO0 {
    private final GestureDetector mDetector;

    public OooOO0(Context context, GestureDetector.OnGestureListener onGestureListener) {
        this.mDetector = new GestureDetector(context, onGestureListener, (Handler) null);
    }

    public final void HISPj7KHQ7(MotionEvent motionEvent) {
        this.mDetector.onTouchEvent(motionEvent);
    }
}
