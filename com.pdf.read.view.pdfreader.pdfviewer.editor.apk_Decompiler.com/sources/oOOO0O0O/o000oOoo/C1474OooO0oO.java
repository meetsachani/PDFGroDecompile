package oOOO0O0O.o000OoOo;

import android.os.Handler;
import java.util.concurrent.Callable;
import oOOO0O0O.OooOO0o.R7N8DF4OVS;
import oOOO0O0O.OooOOoo.C0433Wja3o2vx62;
import oOOO0O0O.o000OooO.C1505Wja3o2vx62;

/* renamed from: oOOO0O0O.o000OoOo.OooO0oO  reason: case insensitive filesystem */
public final class C1474OooO0oO implements Runnable {
    private Callable<Object> mCallable;
    private C1505Wja3o2vx62 mConsumer;
    private Handler mHandler;

    public C1474OooO0oO(Handler handler, C0433Wja3o2vx62 wja3o2vx62, C1479cWbN6pumKk cwbn6pumkk) {
        this.mCallable = wja3o2vx62;
        this.mConsumer = cwbn6pumkk;
        this.mHandler = handler;
    }

    public final void run() {
        Object obj;
        try {
            obj = this.mCallable.call();
        } catch (Exception unused) {
            obj = null;
        }
        this.mHandler.post(new R7N8DF4OVS(3, (Object) this.mConsumer, obj));
    }
}
