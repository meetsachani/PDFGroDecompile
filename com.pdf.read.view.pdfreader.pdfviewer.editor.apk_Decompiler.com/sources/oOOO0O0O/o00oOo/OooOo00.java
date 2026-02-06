package oOOO0O0O.o00OOO;

import androidx.media3.common.Wja3o2vx62;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import oOOO0O0O.o00O000.OooOO0O;
import oOOO0O0O.o00O00O.C1913OooOOOo;
import oOOO0O0O.o00O00O.C1918OooOo0O;
import oOOO0O0O.o00O00O.C1919OooOo0o;
import oOOO0O0O.o00O0OoO.C2186OooOOo;
import oOOO0O0O.o00O0OoO.C2199Oooo;
import oOOO0O0O.o00O0OoO.C2210OoooO00;
import oOOO0O0O.oO0oOO0O.C8253OooO0Oo;

public final class OooOo00 implements C2310OooOoOO {
    private Wja3o2vx62 format;
    private C2210OoooO00 output;
    private C1918OooOo0O timestampAdjuster;

    public OooOo00(String str) {
        OooOO0O oooOO0O = new OooOO0O();
        oooOO0O.OooooOo(str);
        this.format = new Wja3o2vx62(oooOO0O);
    }

    public final void HISPj7KHQ7(C1918OooOo0O oooOo0O, C2186OooOOo oooOOo, C2319Oooo0o oooo0o) {
        this.timestampAdjuster = oooOo0O;
        oooo0o.HISPj7KHQ7();
        C2210OoooO00 track = oooOOo.track(oooo0o.eyd3OXAZgV(), 5);
        this.output = track;
        track.Wja3o2vx62(this.format);
    }

    public final void Wja3o2vx62(C1913OooOOOo oooOOOo) {
        C8253OooO0Oo.OooOOOO(this.timestampAdjuster);
        int i = C1919OooOo0o.HISPj7KHQ7;
        long BsUTWEAMAI = this.timestampAdjuster.BsUTWEAMAI();
        long R7N8DF4OVS = this.timestampAdjuster.R7N8DF4OVS();
        if (BsUTWEAMAI != C.TIME_UNSET && R7N8DF4OVS != C.TIME_UNSET) {
            Wja3o2vx62 wja3o2vx62 = this.format;
            if (R7N8DF4OVS != wja3o2vx62.OooOO0) {
                OooOO0O oooOO0O = new OooOO0O(wja3o2vx62);
                oooOO0O.Ooooooo(R7N8DF4OVS);
                Wja3o2vx62 wja3o2vx622 = new Wja3o2vx62(oooOO0O);
                this.format = wja3o2vx622;
                this.output.Wja3o2vx62(wja3o2vx622);
            }
            int HISPj7KHQ7 = oooOOOo.HISPj7KHQ7();
            this.output.eyd3OXAZgV(oooOOOo, HISPj7KHQ7, 0);
            this.output.HISPj7KHQ7(BsUTWEAMAI, 1, HISPj7KHQ7, 0, (C2199Oooo) null);
        }
    }
}
