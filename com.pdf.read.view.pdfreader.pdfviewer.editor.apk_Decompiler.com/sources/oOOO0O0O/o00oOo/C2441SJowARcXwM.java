package oOOO0O0O.o00OoO;

import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.Executor;
import oOOO0O0O.o00o0oo0.C2951Wja3o2vx62;

/* renamed from: oOOO0O0O.o00OoO.SJowARcXwM  reason: case insensitive filesystem */
public final class C2441SJowARcXwM implements Executor {
    public Object o0000OO;
    public final /* synthetic */ int o0000OO0;

    public C2441SJowARcXwM(C2951Wja3o2vx62 wja3o2vx62) {
        this.o0000OO0 = 2;
        this.o0000OO = wja3o2vx62;
    }

    public final void execute(Runnable runnable) {
        switch (this.o0000OO0) {
            case 0:
                ((Handler) this.o0000OO).post(runnable);
                return;
            case 1:
                ((Handler) this.o0000OO).post(runnable);
                return;
            default:
                ((C2951Wja3o2vx62) this.o0000OO).HISPj7KHQ7.post(runnable);
                return;
        }
    }

    public C2441SJowARcXwM(int i) {
        this.o0000OO0 = i;
        switch (i) {
            case 1:
                return;
            default:
                this.o0000OO = new Handler(Looper.getMainLooper());
                return;
        }
    }
}
