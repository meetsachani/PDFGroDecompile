package oOOO0O0O.o00OOO;

import androidx.media3.common.Wja3o2vx62;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import java.util.List;
import oOOO0O0O.o00O000.OooOO0O;
import oOOO0O0O.o00O00O.C1913OooOOOo;
import oOOO0O0O.o00O0OoO.C2176OooO0o0;
import oOOO0O0O.o00O0OoO.C2186OooOOo;
import oOOO0O0O.o00O0OoO.C2210OoooO00;
import oOOO0O0O.oO0oOO0O.C8253OooO0Oo;

/* renamed from: oOOO0O0O.o00OOO.Oooo0oo  reason: case insensitive filesystem */
public final class C2322Oooo0oo {
    private static final int USER_DATA_START_CODE = 434;
    private final List<Wja3o2vx62> closedCaptionFormats;
    private final C2210OoooO00[] outputs;

    public C2322Oooo0oo(List list) {
        this.closedCaptionFormats = list;
        this.outputs = new C2210OoooO00[list.size()];
    }

    public final void HISPj7KHQ7(long j, C1913OooOOOo oooOOOo) {
        if (oooOOOo.HISPj7KHQ7() >= 9) {
            int OooO0OO = oooOOOo.OooO0OO();
            int OooO0OO2 = oooOOOo.OooO0OO();
            int OooOOo = oooOOOo.OooOOo();
            if (OooO0OO == USER_DATA_START_CODE && OooO0OO2 == 1195456820 && OooOOo == 3) {
                C2176OooO0o0.Wja3o2vx62(j, oooOOOo, this.outputs);
            }
        }
    }

    public final void Wja3o2vx62(C2186OooOOo oooOOo, C2319Oooo0o oooo0o) {
        for (int i = 0; i < this.outputs.length; i++) {
            oooo0o.HISPj7KHQ7();
            C2210OoooO00 track = oooOOo.track(oooo0o.eyd3OXAZgV(), 3);
            Wja3o2vx62 wja3o2vx62 = this.closedCaptionFormats.get(i);
            String str = wja3o2vx62.OooO0o0;
            C8253OooO0Oo.OooO(MimeTypes.APPLICATION_CEA608.equals(str) || MimeTypes.APPLICATION_CEA708.equals(str), "Invalid closed caption MIME type provided: " + str);
            OooOO0O oooOO0O = new OooOO0O();
            oooOO0O.OoooO0(oooo0o.Wja3o2vx62());
            oooOO0O.OooooOo(str);
            oooOO0O.Oooooo(wja3o2vx62.BsUTWEAMAI);
            oooOO0O.o000oOoO(wja3o2vx62.DxDJysLV5r);
            oooOO0O.OooOoo(wja3o2vx62.OooOo);
            oooOO0O.OoooO0O(wja3o2vx62.OooO0oo);
            track.Wja3o2vx62(new Wja3o2vx62(oooOO0O));
            this.outputs[i] = track;
        }
    }
}
