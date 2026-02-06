package oOOO0O0O.oO00ooOo;

import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import oOOO0O0O.o0O000oo.C3595DxDJysLV5r;
import oOOO0O0O.o0Ooo0oO.C5376OooOOO0;
import oOOO0O0O.o0OoooOo.C5505OooOOO0;

public final class o000000O {
    private final C7555OooO0OO channelLogger;
    private final int defaultPort;
    private final Executor executor;
    private final String overrideAuthority;
    private final o0000 proxyDetector;
    private final ScheduledExecutorService scheduledExecutorService;
    private final C7618o00000Oo serviceConfigParser;
    private final o0000OO0 syncContext;

    public o000000O(Integer num, o0000 o0000, o0000OO0 o0000oo0, C7618o00000Oo o00000oo, ScheduledExecutorService scheduledExecutorService2, C7555OooO0OO oooO0OO, Executor executor2, String str) {
        C5505OooOOO0.OoooO0O(num, "defaultPort not set");
        this.defaultPort = num.intValue();
        C5505OooOOO0.OoooO0O(o0000, "proxyDetector not set");
        this.proxyDetector = o0000;
        C5505OooOOO0.OoooO0O(o0000oo0, "syncContext not set");
        this.syncContext = o0000oo0;
        C5505OooOOO0.OoooO0O(o00000oo, "serviceConfigParser not set");
        this.serviceConfigParser = o00000oo;
        this.scheduledExecutorService = scheduledExecutorService2;
        this.channelLogger = oooO0OO;
        this.executor = executor2;
        this.overrideAuthority = str;
    }

    public final C7618o00000Oo BsUTWEAMAI() {
        return this.serviceConfigParser;
    }

    public final ScheduledExecutorService DxDJysLV5r() {
        ScheduledExecutorService scheduledExecutorService2 = this.scheduledExecutorService;
        if (scheduledExecutorService2 != null) {
            return scheduledExecutorService2;
        }
        throw new IllegalStateException("ScheduledExecutorService not set in Builder");
    }

    public final int HISPj7KHQ7() {
        return this.defaultPort;
    }

    public final o0000OO0 R7N8DF4OVS() {
        return this.syncContext;
    }

    public final Executor Wja3o2vx62() {
        return this.executor;
    }

    public final o0000 eyd3OXAZgV() {
        return this.proxyDetector;
    }

    public final String toString() {
        C5376OooOOO0 o000oOoO = C3595DxDJysLV5r.o000oOoO(this);
        o000oOoO.HISPj7KHQ7(this.defaultPort, "defaultPort");
        o000oOoO.eyd3OXAZgV(this.proxyDetector, "proxyDetector");
        o000oOoO.eyd3OXAZgV(this.syncContext, "syncContext");
        o000oOoO.eyd3OXAZgV(this.serviceConfigParser, "serviceConfigParser");
        o000oOoO.eyd3OXAZgV(this.scheduledExecutorService, "scheduledExecutorService");
        o000oOoO.eyd3OXAZgV(this.channelLogger, "channelLogger");
        o000oOoO.eyd3OXAZgV(this.executor, "executor");
        o000oOoO.eyd3OXAZgV(this.overrideAuthority, "overrideAuthority");
        return o000oOoO.toString();
    }
}
