package oOOO0O0O.o0000Oo0;

import android.view.Choreographer;
import androidx.compose.ui.platform.cWbN6pumKk;
import kotlin.Unit;

/* renamed from: oOOO0O0O.o0000Oo0.OooOo0O  reason: case insensitive filesystem */
public final class C1230OooOo0O implements Choreographer.FrameCallback, Runnable {
    public final /* synthetic */ cWbN6pumKk o0000OO0;

    public C1230OooOo0O(cWbN6pumKk cwbn6pumkk) {
        this.o0000OO0 = cwbn6pumkk;
    }

    public final void doFrame(long j) {
        cWbN6pumKk cwbn6pumkk = this.o0000OO0;
        cwbn6pumkk.handler.removeCallbacks(this);
        cWbN6pumKk.o0OOO0o(cwbn6pumkk);
        cWbN6pumKk.o00ooo(cwbn6pumkk, j);
    }

    public final void run() {
        cWbN6pumKk.o0OOO0o(this.o0000OO0);
        Object Oooo0o = this.o0000OO0.lock;
        cWbN6pumKk cwbn6pumkk = this.o0000OO0;
        synchronized (Oooo0o) {
            try {
                if (cwbn6pumkk.toRunOnFrame.isEmpty()) {
                    cwbn6pumkk.o000000().removeFrameCallback(this);
                    cwbn6pumkk.scheduledFrameDispatch = false;
                }
                Unit unit = Unit.INSTANCE;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
