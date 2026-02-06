package oOOO0O0O.o0OOoOo;

import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import java.util.List;
import oOOO0O0O.o0O000oo.C3607eyd3OXAZgV;
import oOOO0O0O.o0OOo0O.C4166OooOooo;
import oOOO0O0O.o0OOo0O.Oooo000;
import oOOO0O0O.o0OOo0oO.C4319OooO0oo;
import oOOO0O0O.o0OOo0oO.C4336OooOoO0;
import oOOO0O0O.o0OOo0oO.C4345cWbN6pumKk;
import oOOO0O0O.o0Oo0Oo.C4643OooOoo0;

/* renamed from: oOOO0O0O.o0OOoOo.Oooo0OO  reason: case insensitive filesystem */
public final class C4445Oooo0OO {
    private static final int USER_DATA_START_CODE = 434;
    private final List<Oooo000> closedCaptionFormats;
    private final C4336OooOoO0[] outputs;

    public C4445Oooo0OO(List list) {
        this.closedCaptionFormats = list;
        this.outputs = new C4336OooOoO0[list.size()];
    }

    public final void HISPj7KHQ7(long j, C4643OooOoo0 oooOoo0) {
        if (oooOoo0.HISPj7KHQ7() >= 9) {
            int OooO00o = oooOoo0.OooO00o();
            int OooO00o2 = oooOoo0.OooO00o();
            int OooOOOo = oooOoo0.OooOOOo();
            if (OooO00o == USER_DATA_START_CODE && OooO00o2 == 1195456820 && OooOOOo == 3) {
                C4345cWbN6pumKk.Wja3o2vx62(j, oooOoo0, this.outputs);
            }
        }
    }

    public final void Wja3o2vx62(C4319OooO0oo oooO0oo, Oooo0 oooo0) {
        for (int i = 0; i < this.outputs.length; i++) {
            oooo0.HISPj7KHQ7();
            C4336OooOoO0 track = oooO0oo.track(oooo0.eyd3OXAZgV(), 3);
            Oooo000 oooo000 = this.closedCaptionFormats.get(i);
            String str = oooo000.o0000oO0;
            C3607eyd3OXAZgV.OooO0O0(MimeTypes.APPLICATION_CEA608.equals(str) || MimeTypes.APPLICATION_CEA708.equals(str), "Invalid closed caption mime type provided: " + str);
            C4166OooOooo oooOooo = new C4166OooOooo();
            oooOooo.Oooo0(oooo0.Wja3o2vx62());
            oooOooo.OoooOO0(str);
            oooOooo.OoooOOO(oooo000.o0000OOo);
            oooOooo.Oooo0o0(oooo000.o0000OOO);
            oooOooo.OooOo0O(oooo000.o000O0o0);
            oooOooo.Oooo0O0(oooo000.o0000oOo);
            track.Wja3o2vx62(new Oooo000(oooOooo));
            this.outputs[i] = track;
        }
    }
}
