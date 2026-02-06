package io.grpc.internal;

import com.ironsource.d9;
import io.grpc.InternalChannelz$ChannelTrace$Event$Severity;
import java.util.Collection;
import java.util.logging.Level;
import java.util.logging.LogRecord;
import java.util.logging.Logger;
import oOOO0O0O.o0OoooOo.C5505OooOOO0;
import oOOO0O0O.oO00ooOo.C7555OooO0OO;
import oOOO0O0O.oO00ooOo.C7587Oooo0OO;
import oOOO0O0O.oO00ooOo.C7595OoooO0O;
import oOOO0O0O.oOo0000O.C9611OooOo0;

public final class eyd3OXAZgV {
    public static final Logger HISPj7KHQ7 = Logger.getLogger(C7555OooO0OO.class.getName());
    private final long channelCreationTimeNanos;
    private final Collection<C7587Oooo0OO> events;
    private int eventsLogged;
    private final Object lock = new Object();
    private final C7595OoooO0O logId;

    /* JADX WARNING: type inference failed for: r2v1, types: [java.lang.Object, oOOO0O0O.oO00ooOo.Oooo0O0] */
    public eyd3OXAZgV(C7595OoooO0O ooooO0O, int i, long j, String str) {
        C5505OooOOO0.OoooO0O(str, "description");
        this.logId = ooooO0O;
        if (i > 0) {
            this.events = new ChannelTracer$1(this, i);
        } else {
            this.events = null;
        }
        this.channelCreationTimeNanos = j;
        ? obj = new Object();
        obj.Wja3o2vx62(str.concat(" created"));
        obj.eyd3OXAZgV(InternalChannelz$ChannelTrace$Event$Severity.CT_INFO);
        obj.BsUTWEAMAI(j);
        BsUTWEAMAI(obj.HISPj7KHQ7());
    }

    public static void DxDJysLV5r(C7595OoooO0O ooooO0O, Level level, String str) {
        Logger logger = HISPj7KHQ7;
        if (logger.isLoggable(level)) {
            LogRecord logRecord = new LogRecord(level, d9.i.d + ooooO0O + "] " + str);
            logRecord.setLoggerName(logger.getName());
            logRecord.setSourceClassName(logger.getName());
            logRecord.setSourceMethodName("log");
            logger.log(logRecord);
        }
    }

    public static /* synthetic */ void HISPj7KHQ7(eyd3OXAZgV eyd3oxazgv) {
        eyd3oxazgv.eventsLogged++;
    }

    public final void BsUTWEAMAI(C7587Oooo0OO oooo0OO) {
        int i = C9611OooOo0.HISPj7KHQ7[oooo0OO.Wja3o2vx62.ordinal()];
        Level level = i != 1 ? i != 2 ? Level.FINEST : Level.FINER : Level.FINE;
        R7N8DF4OVS(oooo0OO);
        DxDJysLV5r(this.logId, level, oooo0OO.HISPj7KHQ7);
    }

    public final void R7N8DF4OVS(C7587Oooo0OO oooo0OO) {
        synchronized (this.lock) {
            try {
                Collection<C7587Oooo0OO> collection = this.events;
                if (collection != null) {
                    collection.add(oooo0OO);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final C7595OoooO0O Wja3o2vx62() {
        return this.logId;
    }

    public final boolean eyd3OXAZgV() {
        boolean z;
        synchronized (this.lock) {
            z = this.events != null;
        }
        return z;
    }
}
