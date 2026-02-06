package oOOO0O0O.oO00ooOo;

import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import oOOO0O0O.oOo0000O.C9662o0000o0O;
import oOOO0O0O.oOo0000O.C9688o000o00;
import oOOO0O0O.oOo0000O.OooOo00;
import oOOO0O0O.oOo0000O.o0000OOO;
import oOOO0O0O.oOo0000O.oOO00O;

public final class o000000 {
    private C7555OooO0OO channelLogger;
    private Integer defaultPort;
    private Executor executor;
    private String overrideAuthority;
    private o0000 proxyDetector;
    private ScheduledExecutorService scheduledExecutorService;
    private C7618o00000Oo serviceConfigParser;
    private o0000OO0 syncContext;

    public final void BsUTWEAMAI() {
        this.overrideAuthority = null;
    }

    public final void DxDJysLV5r(o0000OOO o0000ooo) {
        this.executor = o0000ooo;
    }

    public final o000000O HISPj7KHQ7() {
        return new o000000O(this.defaultPort, this.proxyDetector, this.syncContext, this.serviceConfigParser, this.scheduledExecutorService, this.channelLogger, this.executor, this.overrideAuthority);
    }

    public final void OyIbF7L6XB(o0000OO0 o0000oo0) {
        this.syncContext = o0000oo0;
    }

    public final void R7N8DF4OVS(C9688o000o00 o000o00) {
        o000o00.getClass();
        this.proxyDetector = o000o00;
    }

    public final void SJowARcXwM(oOO00O ooo00o) {
        this.serviceConfigParser = ooo00o;
    }

    public final void Wja3o2vx62(OooOo00 oooOo00) {
        this.channelLogger = oooOo00;
    }

    public final void cWbN6pumKk(C9662o0000o0O o0000o0o) {
        this.scheduledExecutorService = o0000o0o;
    }

    public final void eyd3OXAZgV(int i) {
        this.defaultPort = Integer.valueOf(i);
    }
}
