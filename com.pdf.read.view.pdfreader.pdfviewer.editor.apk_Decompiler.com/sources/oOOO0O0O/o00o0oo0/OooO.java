package oOOO0O0O.o00O0OO0;

import androidx.media3.common.Wja3o2vx62;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import oOOO0O0O.o00O000.OooOO0O;
import oOOO0O0O.o00O0OoO.C2185OooOOOo;
import oOOO0O0O.o00O0OoO.C2186OooOOo;
import oOOO0O0O.o00O0OoO.C2187OooOOo0;
import oOOO0O0O.o00O0OoO.C2201Oooo00o;
import oOOO0O0O.o00O0OoO.C2202Oooo0O0;
import oOOO0O0O.o00O0OoO.C2210OoooO00;

public final class OooO implements C2185OooOOOo {
    private final Wja3o2vx62 format;

    public OooO(Wja3o2vx62 wja3o2vx62) {
        this.format = wja3o2vx62;
    }

    public final boolean R7N8DF4OVS(C2187OooOOo0 oooOOo0) {
        return true;
    }

    public final int Wja3o2vx62(C2187OooOOo0 oooOOo0, C2201Oooo00o oooo00o) {
        return oooOOo0.skip(Integer.MAX_VALUE) == -1 ? -1 : 0;
    }

    public final void eyd3OXAZgV(C2186OooOOo oooOOo) {
        C2210OoooO00 track = oooOOo.track(0, 3);
        oooOOo.SJowARcXwM(new C2202Oooo0O0(C.TIME_UNSET));
        oooOOo.endTracks();
        Wja3o2vx62 wja3o2vx62 = this.format;
        wja3o2vx62.getClass();
        OooOO0O oooOO0O = new OooOO0O(wja3o2vx62);
        oooOO0O.OooooOo("text/x-unknown");
        oooOO0O.Oooo000(this.format.OooO0o0);
        track.Wja3o2vx62(new Wja3o2vx62(oooOO0O));
    }

    public final void release() {
    }

    public final void seek(long j, long j2) {
    }
}
