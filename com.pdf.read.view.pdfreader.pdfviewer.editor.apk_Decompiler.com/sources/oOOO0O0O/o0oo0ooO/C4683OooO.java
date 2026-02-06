package oOOO0O0O.o0Oo0OoO;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import android.view.Choreographer;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import oOOO0O0O.o0Oo0Oo.C4632OooOOOo;
import oOOO0O0O.o0Oo0Oo.C4650Oooo0o0;

/* renamed from: oOOO0O0O.o0Oo0OoO.OooO  reason: case insensitive filesystem */
public final class C4683OooO implements Choreographer.FrameCallback, Handler.Callback {
    private static final int CREATE_CHOREOGRAPHER = 0;
    private static final C4683OooO INSTANCE = new C4683OooO();
    private static final int MSG_ADD_OBSERVER = 1;
    private static final int MSG_REMOVE_OBSERVER = 2;
    private Choreographer choreographer;
    private final HandlerThread choreographerOwnerThread;
    private final Handler handler;
    public volatile long o0000OO0 = C.TIME_UNSET;
    private int observerCount;

    public C4683OooO() {
        HandlerThread handlerThread = new HandlerThread("ExoPlayer:FrameReleaseChoreographer");
        this.choreographerOwnerThread = handlerThread;
        handlerThread.start();
        Looper looper = handlerThread.getLooper();
        int i = C4650Oooo0o0.HISPj7KHQ7;
        Handler handler2 = new Handler(looper, this);
        this.handler = handler2;
        handler2.sendEmptyMessage(0);
    }

    public static C4683OooO Wja3o2vx62() {
        return INSTANCE;
    }

    public final void HISPj7KHQ7() {
        this.handler.sendEmptyMessage(1);
    }

    public final void doFrame(long j) {
        this.o0000OO0 = j;
        Choreographer choreographer2 = this.choreographer;
        choreographer2.getClass();
        choreographer2.postFrameCallbackDelayed(this, 500);
    }

    public final void eyd3OXAZgV() {
        this.handler.sendEmptyMessage(2);
    }

    public final boolean handleMessage(Message message) {
        int i = message.what;
        if (i == 0) {
            try {
                this.choreographer = Choreographer.getInstance();
            } catch (RuntimeException e) {
                C4632OooOOOo.cWbN6pumKk("VideoFrameReleaseHelper", "Vsync sampling disabled due to platform error", e);
            }
            return true;
        } else if (i == 1) {
            Choreographer choreographer2 = this.choreographer;
            if (choreographer2 != null) {
                int i2 = this.observerCount + 1;
                this.observerCount = i2;
                if (i2 == 1) {
                    choreographer2.postFrameCallback(this);
                }
            }
            return true;
        } else if (i != 2) {
            return false;
        } else {
            Choreographer choreographer3 = this.choreographer;
            if (choreographer3 != null) {
                int i3 = this.observerCount - 1;
                this.observerCount = i3;
                if (i3 == 0) {
                    choreographer3.removeFrameCallback(this);
                    this.o0000OO0 = C.TIME_UNSET;
                }
            }
            return true;
        }
    }
}
