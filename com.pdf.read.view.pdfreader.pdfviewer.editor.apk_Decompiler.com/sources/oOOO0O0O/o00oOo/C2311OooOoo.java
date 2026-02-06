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

/* renamed from: oOOO0O0O.o00OOO.OooOoo  reason: case insensitive filesystem */
public final class C2311OooOoo {
    private final List<Wja3o2vx62> closedCaptionFormats;
    private final C2210OoooO00[] outputs;

    public C2311OooOoo(List list) {
        this.closedCaptionFormats = list;
        this.outputs = new C2210OoooO00[list.size()];
    }

    public final void HISPj7KHQ7(long j, C1913OooOOOo oooOOOo) {
        C2176OooO0o0.HISPj7KHQ7(j, oooOOOo, this.outputs);
    }

    public final void Wja3o2vx62(C2186OooOOo oooOOo, C2319Oooo0o oooo0o) {
        for (int i = 0; i < this.outputs.length; i++) {
            oooo0o.HISPj7KHQ7();
            C2210OoooO00 track = oooOOo.track(oooo0o.eyd3OXAZgV(), 3);
            Wja3o2vx62 wja3o2vx62 = this.closedCaptionFormats.get(i);
            String str = wja3o2vx62.OooO0o0;
            C8253OooO0Oo.OooO(MimeTypes.APPLICATION_CEA608.equals(str) || MimeTypes.APPLICATION_CEA708.equals(str), "Invalid closed caption MIME type provided: " + str);
            String str2 = wja3o2vx62.HISPj7KHQ7;
            if (str2 == null) {
                str2 = oooo0o.Wja3o2vx62();
            }
            OooOO0O oooOO0O = new OooOO0O();
            oooOO0O.OoooO0(str2);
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
