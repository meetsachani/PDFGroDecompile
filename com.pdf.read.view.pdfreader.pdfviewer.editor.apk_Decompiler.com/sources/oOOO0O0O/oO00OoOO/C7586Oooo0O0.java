package oOOO0O0O.oO00ooOo;

import com.facebook.gamingservices.cloudgaming.internal.SDKConstants;
import io.grpc.InternalChannelz$ChannelTrace$Event$Severity;
import oOOO0O0O.o0OoooOo.C5505OooOOO0;
import oOOO0O0O.oOo0000O.o00000O;

/* renamed from: oOOO0O0O.oO00ooOo.Oooo0O0  reason: case insensitive filesystem */
public final class C7586Oooo0O0 {
    private C7597OoooOOO channelRef;
    private String description;
    private InternalChannelz$ChannelTrace$Event$Severity severity;
    private C7597OoooOOO subchannelRef;
    private Long timestampNanos;

    public final void BsUTWEAMAI(long j) {
        this.timestampNanos = Long.valueOf(j);
    }

    public final void DxDJysLV5r(o00000O o00000o) {
        this.subchannelRef = o00000o;
    }

    public final C7587Oooo0OO HISPj7KHQ7() {
        C5505OooOOO0.OoooO0O(this.description, "description");
        C5505OooOOO0.OoooO0O(this.severity, SDKConstants.PARAM_DEBUG_MESSAGE_SEVERITY);
        C5505OooOOO0.OoooO0O(this.timestampNanos, "timestampNanos");
        C5505OooOOO0.OoooOoO(this.channelRef == null || this.subchannelRef == null, "at least one of channelRef and subchannelRef must be null");
        return new C7587Oooo0OO(this.description, this.severity, this.timestampNanos.longValue(), this.channelRef, this.subchannelRef);
    }

    public final void Wja3o2vx62(String str) {
        this.description = str;
    }

    public final void eyd3OXAZgV(InternalChannelz$ChannelTrace$Event$Severity internalChannelz$ChannelTrace$Event$Severity) {
        this.severity = internalChannelz$ChannelTrace$Event$Severity;
    }
}
