package oOOO0O0O.oOo0000O;

import io.grpc.ChannelLogger$ChannelLogLevel;
import io.grpc.InternalChannelz$ChannelTrace$Event$Severity;
import io.grpc.internal.eyd3OXAZgV;
import java.text.MessageFormat;
import java.util.logging.Level;
import oOOO0O0O.o0OoooOo.C5505OooOOO0;
import oOOO0O0O.oO00ooOo.C7555OooO0OO;
import oOOO0O0O.oO00ooOo.C7595OoooO0O;

public final class OooOo00 extends C7555OooO0OO {
    private final oo0oOO0 time;
    private final eyd3OXAZgV tracer;

    public OooOo00(eyd3OXAZgV eyd3oxazgv, oo0oOO0 oo0ooo0) {
        this.tracer = eyd3oxazgv;
        C5505OooOOO0.OoooO0O(oo0ooo0, "time");
        this.time = oo0ooo0;
    }

    public static Level eyd3OXAZgV(ChannelLogger$ChannelLogLevel channelLogger$ChannelLogLevel) {
        int i = C9610OooOOoo.HISPj7KHQ7[channelLogger$ChannelLogLevel.ordinal()];
        return (i == 1 || i == 2) ? Level.FINE : i != 3 ? Level.FINEST : Level.FINER;
    }

    /* JADX WARNING: type inference failed for: r1v3, types: [java.lang.Object, oOOO0O0O.oO00ooOo.Oooo0O0] */
    public final void HISPj7KHQ7(ChannelLogger$ChannelLogLevel channelLogger$ChannelLogLevel, String str) {
        C7595OoooO0O Wja3o2vx62 = this.tracer.Wja3o2vx62();
        Level eyd3OXAZgV = eyd3OXAZgV(channelLogger$ChannelLogLevel);
        if (eyd3OXAZgV.HISPj7KHQ7.isLoggable(eyd3OXAZgV)) {
            eyd3OXAZgV.DxDJysLV5r(Wja3o2vx62, eyd3OXAZgV, str);
        }
        ChannelLogger$ChannelLogLevel channelLogger$ChannelLogLevel2 = ChannelLogger$ChannelLogLevel.DEBUG;
        if (channelLogger$ChannelLogLevel != channelLogger$ChannelLogLevel2 && this.tracer.eyd3OXAZgV() && channelLogger$ChannelLogLevel != channelLogger$ChannelLogLevel2) {
            eyd3OXAZgV eyd3oxazgv = this.tracer;
            ? obj = new Object();
            obj.Wja3o2vx62(str);
            int i = C9610OooOOoo.HISPj7KHQ7[channelLogger$ChannelLogLevel.ordinal()];
            obj.eyd3OXAZgV(i != 1 ? i != 2 ? InternalChannelz$ChannelTrace$Event$Severity.CT_INFO : InternalChannelz$ChannelTrace$Event$Severity.CT_WARNING : InternalChannelz$ChannelTrace$Event$Severity.CT_ERROR);
            obj.BsUTWEAMAI(((C9674o000O0oo) this.time).OooO0o());
            eyd3oxazgv.R7N8DF4OVS(obj.HISPj7KHQ7());
        }
    }

    public final void Wja3o2vx62(ChannelLogger$ChannelLogLevel channelLogger$ChannelLogLevel, String str, Object... objArr) {
        HISPj7KHQ7(channelLogger$ChannelLogLevel, ((channelLogger$ChannelLogLevel == ChannelLogger$ChannelLogLevel.DEBUG || !this.tracer.eyd3OXAZgV()) && !eyd3OXAZgV.HISPj7KHQ7.isLoggable(eyd3OXAZgV(channelLogger$ChannelLogLevel))) ? null : MessageFormat.format(str, objArr));
    }
}
