package oOOO0O0O.oO00ooOo;

import com.facebook.gamingservices.cloudgaming.internal.SDKConstants;
import io.grpc.InternalChannelz$ChannelTrace$Event$Severity;
import java.util.Arrays;
import oOOO0O0O.o0O000oo.C3595DxDJysLV5r;
import oOOO0O0O.o0Oo0Oo.C4651Wja3o2vx62;
import oOOO0O0O.o0Ooo0oO.C5376OooOOO0;
import oOOO0O0O.o0OoooOo.C5505OooOOO0;

/* renamed from: oOOO0O0O.oO00ooOo.Oooo0OO  reason: case insensitive filesystem */
public final class C7587Oooo0OO {
    public final C7597OoooOOO BsUTWEAMAI;
    public final C7597OoooOOO DxDJysLV5r;
    public final String HISPj7KHQ7;
    public final InternalChannelz$ChannelTrace$Event$Severity Wja3o2vx62;
    public final long eyd3OXAZgV;

    public C7587Oooo0OO(String str, InternalChannelz$ChannelTrace$Event$Severity internalChannelz$ChannelTrace$Event$Severity, long j, C7597OoooOOO ooooOOO, C7597OoooOOO ooooOOO2) {
        this.HISPj7KHQ7 = str;
        C5505OooOOO0.OoooO0O(internalChannelz$ChannelTrace$Event$Severity, SDKConstants.PARAM_DEBUG_MESSAGE_SEVERITY);
        this.Wja3o2vx62 = internalChannelz$ChannelTrace$Event$Severity;
        this.eyd3OXAZgV = j;
        this.DxDJysLV5r = ooooOOO;
        this.BsUTWEAMAI = ooooOOO2;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C7587Oooo0OO)) {
            return false;
        }
        C7587Oooo0OO oooo0OO = (C7587Oooo0OO) obj;
        return C4651Wja3o2vx62.OooOo00(this.HISPj7KHQ7, oooo0OO.HISPj7KHQ7) && C4651Wja3o2vx62.OooOo00(this.Wja3o2vx62, oooo0OO.Wja3o2vx62) && this.eyd3OXAZgV == oooo0OO.eyd3OXAZgV && C4651Wja3o2vx62.OooOo00(this.DxDJysLV5r, oooo0OO.DxDJysLV5r) && C4651Wja3o2vx62.OooOo00(this.BsUTWEAMAI, oooo0OO.BsUTWEAMAI);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.HISPj7KHQ7, this.Wja3o2vx62, Long.valueOf(this.eyd3OXAZgV), this.DxDJysLV5r, this.BsUTWEAMAI});
    }

    public final String toString() {
        C5376OooOOO0 o000oOoO = C3595DxDJysLV5r.o000oOoO(this);
        o000oOoO.eyd3OXAZgV(this.HISPj7KHQ7, "description");
        o000oOoO.eyd3OXAZgV(this.Wja3o2vx62, SDKConstants.PARAM_DEBUG_MESSAGE_SEVERITY);
        o000oOoO.Wja3o2vx62(this.eyd3OXAZgV, "timestampNanos");
        o000oOoO.eyd3OXAZgV(this.DxDJysLV5r, "channelRef");
        o000oOoO.eyd3OXAZgV(this.BsUTWEAMAI, "subchannelRef");
        return o000oOoO.toString();
    }
}
