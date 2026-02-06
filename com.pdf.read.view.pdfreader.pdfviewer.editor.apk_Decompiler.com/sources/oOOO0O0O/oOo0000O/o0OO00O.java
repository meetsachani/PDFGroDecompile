package oOOO0O0O.oOo0000O;

import io.grpc.ChannelLogger$ChannelLogLevel;
import io.grpc.ConnectivityState;
import io.grpc.internal.OooO00o;

public final class o0OO00O implements Runnable {
    public final /* synthetic */ o00000O o0000OO;
    public final /* synthetic */ int o0000OO0;

    public /* synthetic */ o0OO00O(o00000O o00000o, int i) {
        this.o0000OO0 = i;
        this.o0000OO = o00000o;
    }

    public final void run() {
        switch (this.o0000OO0) {
            case 0:
                o00000O o00000o = this.o0000OO;
                o00000o.reconnectTask = null;
                o00000o.channelLogger.HISPj7KHQ7(ChannelLogger$ChannelLogLevel.INFO, "CONNECTING after backoff");
                o00000O.OooOo0O(o00000o, ConnectivityState.CONNECTING);
                o00000O.OooOo0o(o00000o);
                return;
            case 1:
                o00000O o00000o2 = this.o0000OO;
                if (o00000o2.state.Wja3o2vx62() == ConnectivityState.IDLE) {
                    o00000o2.channelLogger.HISPj7KHQ7(ChannelLogger$ChannelLogLevel.INFO, "CONNECTING as requested");
                    o00000O.OooOo0O(o00000o2, ConnectivityState.CONNECTING);
                    o00000O.OooOo0o(o00000o2);
                    return;
                }
                return;
            default:
                o00000O o00000o3 = this.o0000OO;
                o00000o3.channelLogger.HISPj7KHQ7(ChannelLogger$ChannelLogLevel.INFO, "Terminated");
                C9660o0000o o0000o = ((C9663o0000o0o) o00000o3.callback).Wja3o2vx62;
                o0000o.OooO00o.subchannels.remove(o00000o3);
                OooO00o oooO00o = o0000o.OooO00o;
                oooO00o.channelz.SJowARcXwM(o00000o3);
                OooO00o.Oooo0OO(oooO00o);
                return;
        }
    }
}
