package oOOO0O0O.o0oo0O0o;

import android.os.Handler;
import android.os.Message;
import android.view.MotionEvent;

/* renamed from: oOOO0O0O.o0oo0O0o.OooO0oO  reason: case insensitive filesystem */
public final class C6506OooO0oO extends Handler {
    private static final int MSG_CHECK_ITEM_VIEW_SIZE_UPDATE = 3;
    private static final int MSG_DEFERRED_CANCEL_DRAG = 2;
    private static final int MSG_LONGPRESS = 1;
    private MotionEvent mDownMotionEvent;
    private OooOO0O mHolder;

    public C6506OooO0oO(OooOO0O oooOO0O) {
        this.mHolder = oooOO0O;
    }

    public final void HISPj7KHQ7() {
        removeMessages(1);
        MotionEvent motionEvent = this.mDownMotionEvent;
        if (motionEvent != null) {
            motionEvent.recycle();
            this.mDownMotionEvent = null;
        }
    }

    public final void Wja3o2vx62() {
        removeCallbacksAndMessages((Object) null);
        this.mHolder = null;
    }

    public final void eyd3OXAZgV(MotionEvent motionEvent, int i) {
        HISPj7KHQ7();
        this.mDownMotionEvent = MotionEvent.obtain(motionEvent);
        sendEmptyMessageAtTime(1, motionEvent.getDownTime() + ((long) i));
    }

    public final void handleMessage(Message message) {
        int i = message.what;
        if (i == 1) {
            this.mHolder.OooO0oo(this.mDownMotionEvent);
        } else if (i == 2) {
            this.mHolder.eyd3OXAZgV(true);
        } else if (i == 3) {
            this.mHolder.OooO0oO();
        }
    }
}
