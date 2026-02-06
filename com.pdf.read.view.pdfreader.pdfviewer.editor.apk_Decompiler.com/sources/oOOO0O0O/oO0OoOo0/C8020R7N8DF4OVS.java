package oOOO0O0O.oO0OooO0;

import android.os.Handler;
import android.os.Message;
import java.util.concurrent.TimeUnit;
import oOOO0O0O.oO0OOO0.C7793OooOOO;
import oOOO0O0O.oO0OOO0.C7794OooOOO0;
import oOOO0O0O.oO0OOOO0.Wja3o2vx62;

/* renamed from: oOOO0O0O.oO0OooO0.R7N8DF4OVS  reason: case insensitive filesystem */
public final class C8020R7N8DF4OVS extends C7793OooOOO {
    private final boolean async = false;
    private final Handler handler;

    public C8020R7N8DF4OVS(Handler handler2) {
        this.handler = handler2;
    }

    public final Wja3o2vx62 DxDJysLV5r(Runnable runnable, long j, TimeUnit timeUnit) {
        if (runnable == null) {
            throw new NullPointerException("run == null");
        } else if (timeUnit != null) {
            Handler handler2 = this.handler;
            C8017BsUTWEAMAI bsUTWEAMAI = new C8017BsUTWEAMAI(handler2, runnable);
            Message obtain = Message.obtain(handler2, bsUTWEAMAI);
            if (this.async) {
                obtain.setAsynchronous(true);
            }
            this.handler.sendMessageDelayed(obtain, timeUnit.toMillis(j));
            return bsUTWEAMAI;
        } else {
            throw new NullPointerException("unit == null");
        }
    }

    public final C7794OooOOO0 Wja3o2vx62() {
        return new C8018DxDJysLV5r(this.handler, this.async);
    }
}
