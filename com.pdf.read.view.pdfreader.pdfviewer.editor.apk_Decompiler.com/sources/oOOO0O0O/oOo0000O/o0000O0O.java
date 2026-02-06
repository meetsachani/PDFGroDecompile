package oOOO0O0O.oOo0000O;

import com.ironsource.d9;
import io.grpc.internal.OooO00o;
import java.lang.Thread;
import java.util.logging.Level;
import java.util.logging.Logger;

public final class o0000O0O implements Thread.UncaughtExceptionHandler {
    public final /* synthetic */ OooO00o HISPj7KHQ7;

    public o0000O0O(OooO00o oooO00o) {
        this.HISPj7KHQ7 = oooO00o;
    }

    public final void uncaughtException(Thread thread, Throwable th) {
        Logger logger = OooO00o.eyd3OXAZgV;
        Level level = Level.SEVERE;
        StringBuilder sb = new StringBuilder(d9.i.d);
        OooO00o oooO00o = this.HISPj7KHQ7;
        sb.append(oooO00o.Wja3o2vx62());
        sb.append("] Uncaught exception in the SynchronizationContext. Panic!");
        logger.log(level, sb.toString(), th);
        oooO00o.OooooOo(th);
    }
}
