package oOOO0O0O.oO00ooOo;

import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.ConcurrentNavigableMap;
import java.util.concurrent.ConcurrentSkipListMap;
import java.util.logging.Logger;
import oOOO0O0O.oOo0000O.o000000;
import oOOO0O0O.oOo0000O.o00000O;

/* renamed from: oOOO0O0O.oO00ooOo.Oooo0oO  reason: case insensitive filesystem */
public final class C7590Oooo0oO {
    private static final C7590Oooo0oO INSTANCE = new C7590Oooo0oO();
    /* access modifiers changed from: private */
    public static final Logger log = Logger.getLogger(C7590Oooo0oO.class.getName());
    private final ConcurrentMap<Long, C7593OoooO0> otherSockets = new ConcurrentHashMap();
    private final ConcurrentMap<Long, InternalChannelz$ServerSocketMap> perServerSockets = new ConcurrentHashMap();
    private final ConcurrentNavigableMap<Long, C7593OoooO0> rootChannels = new ConcurrentSkipListMap();
    private final ConcurrentNavigableMap<Long, C7593OoooO0> servers = new ConcurrentSkipListMap();
    private final ConcurrentMap<Long, C7593OoooO0> subchannels = new ConcurrentHashMap();

    public static C7590Oooo0oO BsUTWEAMAI() {
        return INSTANCE;
    }

    public final void DxDJysLV5r(o00000O o00000o) {
        C7593OoooO0 put = this.subchannels.put(Long.valueOf(o00000o.Wja3o2vx62().eyd3OXAZgV()), o00000o);
    }

    public final void R7N8DF4OVS(o000000 o000000) {
        C7593OoooO0 remove = this.otherSockets.remove(Long.valueOf(o000000.Wja3o2vx62().eyd3OXAZgV()));
    }

    public final void SJowARcXwM(C7593OoooO0 ooooO0) {
        C7593OoooO0 remove = this.subchannels.remove(Long.valueOf(ooooO0.Wja3o2vx62().eyd3OXAZgV()));
    }

    public final void Wja3o2vx62(o000000 o000000) {
        C7593OoooO0 put = this.otherSockets.put(Long.valueOf(o000000.Wja3o2vx62().eyd3OXAZgV()), o000000);
    }

    public final void cWbN6pumKk(C7593OoooO0 ooooO0) {
        C7593OoooO0 remove = this.rootChannels.remove(Long.valueOf(ooooO0.Wja3o2vx62().eyd3OXAZgV()));
    }

    public final void eyd3OXAZgV(C7593OoooO0 ooooO0) {
        C7593OoooO0 put = this.rootChannels.put(Long.valueOf(ooooO0.Wja3o2vx62().eyd3OXAZgV()), ooooO0);
    }
}
