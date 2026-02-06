package oOOO0O0O.oOo0000O;

import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.logging.Level;
import java.util.logging.Logger;
import oOOO0O0O.o0OOO0O0.Wja3o2vx62;
import oOOO0O0O.o0oo0OoO.C6600OooOo00;
import oOOO0O0O.oO00ooOo.o0000O;
import oOOO0O0O.oO00ooOo.o0000OO0;

public final class OooOOO0 implements o00O000 {
    private static final Logger logger = Logger.getLogger(OooOOO0.class.getName());
    private C9606OooOO0o policy;
    private final OooOO0O policyProvider;
    private final ScheduledExecutorService scheduledExecutorService;
    private o0000O scheduledHandle;
    private final o0000OO0 syncContext;

    public OooOOO0(C9674o000O0oo o000o0oo, ScheduledExecutorService scheduledExecutorService2, o0000OO0 o0000oo0) {
        this.policyProvider = o000o0oo;
        this.scheduledExecutorService = scheduledExecutorService2;
        this.syncContext = o0000oo0;
    }

    public static /* synthetic */ void HISPj7KHQ7(OooOOO0 oooOOO0) {
        o0000O o0000o = oooOOO0.scheduledHandle;
        if (o0000o != null && o0000o.Wja3o2vx62()) {
            oooOOO0.scheduledHandle.HISPj7KHQ7();
        }
        oooOOO0.policy = null;
    }

    public final void Wja3o2vx62() {
        this.syncContext.DxDJysLV5r();
        this.syncContext.execute(new C6600OooOo00((Object) this, 23));
    }

    public final void eyd3OXAZgV(Wja3o2vx62 wja3o2vx62) {
        this.syncContext.DxDJysLV5r();
        if (this.policy == null) {
            ((C9674o000O0oo) this.policyProvider).getClass();
            this.policy = new C9646Oooooo0();
        }
        o0000O o0000o = this.scheduledHandle;
        if (o0000o == null || !o0000o.Wja3o2vx62()) {
            long HISPj7KHQ7 = ((C9646Oooooo0) this.policy).HISPj7KHQ7();
            this.scheduledHandle = this.syncContext.eyd3OXAZgV(wja3o2vx62, HISPj7KHQ7, TimeUnit.NANOSECONDS, this.scheduledExecutorService);
            logger.log(Level.FINE, "Scheduling DNS resolution backoff for {0}ns", Long.valueOf(HISPj7KHQ7));
        }
    }
}
