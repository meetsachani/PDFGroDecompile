package oOOO0O0O.o0OOoOo;

import com.mbridge.msdk.playercommon.exoplayer2.C;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import java.util.Collections;
import java.util.List;
import oOOO0O0O.o0OOo0O.C4166OooOooo;
import oOOO0O0O.o0OOo0O.Oooo000;
import oOOO0O0O.o0OOo0oO.C4319OooO0oo;
import oOOO0O0O.o0OOo0oO.C4330OooOo;
import oOOO0O0O.o0OOo0oO.C4336OooOoO0;
import oOOO0O0O.o0Oo0Oo.C4643OooOoo0;

/* renamed from: oOOO0O0O.o0OOoOo.OyIbF7L6XB  reason: case insensitive filesystem */
public final class C4446OyIbF7L6XB implements C4411OooO00o {
    private int bytesToCheck;
    private final C4336OooOoO0[] outputs;
    private int sampleBytesWritten;
    private long sampleTimeUs = C.TIME_UNSET;
    private final List<C4442Oooo00O> subtitleInfos;
    private boolean writingSample;

    public C4446OyIbF7L6XB(List list) {
        this.subtitleInfos = list;
        this.outputs = new C4336OooOoO0[list.size()];
    }

    public final void HISPj7KHQ7(C4643OooOoo0 oooOoo0) {
        boolean z;
        boolean z2;
        if (this.writingSample) {
            if (this.bytesToCheck == 2) {
                if (oooOoo0.HISPj7KHQ7() == 0) {
                    z2 = false;
                } else {
                    if (oooOoo0.OooOOOo() != 32) {
                        this.writingSample = false;
                    }
                    this.bytesToCheck--;
                    z2 = this.writingSample;
                }
                if (!z2) {
                    return;
                }
            }
            if (this.bytesToCheck == 1) {
                if (oooOoo0.HISPj7KHQ7() == 0) {
                    z = false;
                } else {
                    if (oooOoo0.OooOOOo() != 0) {
                        this.writingSample = false;
                    }
                    this.bytesToCheck--;
                    z = this.writingSample;
                }
                if (!z) {
                    return;
                }
            }
            int BsUTWEAMAI = oooOoo0.BsUTWEAMAI();
            int HISPj7KHQ7 = oooOoo0.HISPj7KHQ7();
            for (C4336OooOoO0 DxDJysLV5r : this.outputs) {
                oooOoo0.OooOoOO(BsUTWEAMAI);
                DxDJysLV5r.DxDJysLV5r(HISPj7KHQ7, oooOoo0);
            }
            this.sampleBytesWritten += HISPj7KHQ7;
        }
    }

    public final void Wja3o2vx62(C4319OooO0oo oooO0oo, Oooo0 oooo0) {
        for (int i = 0; i < this.outputs.length; i++) {
            C4442Oooo00O oooo00O = this.subtitleInfos.get(i);
            oooo0.HISPj7KHQ7();
            C4336OooOoO0 track = oooO0oo.track(oooo0.eyd3OXAZgV(), 3);
            C4166OooOooo oooOooo = new C4166OooOooo();
            oooOooo.Oooo0(oooo0.Wja3o2vx62());
            oooOooo.OoooOO0(MimeTypes.APPLICATION_DVBSUBS);
            oooOooo.Oooo0O0(Collections.singletonList(oooo00O.Wja3o2vx62));
            oooOooo.Oooo0o0(oooo00O.HISPj7KHQ7);
            track.Wja3o2vx62(new Oooo000(oooOooo));
            this.outputs[i] = track;
        }
    }

    public final void eyd3OXAZgV(int i, long j) {
        if ((i & 4) != 0) {
            this.writingSample = true;
            if (j != C.TIME_UNSET) {
                this.sampleTimeUs = j;
            }
            this.sampleBytesWritten = 0;
            this.bytesToCheck = 2;
        }
    }

    public final void packetFinished() {
        if (this.writingSample) {
            if (this.sampleTimeUs != C.TIME_UNSET) {
                for (C4336OooOoO0 HISPj7KHQ7 : this.outputs) {
                    HISPj7KHQ7.HISPj7KHQ7(this.sampleTimeUs, 1, this.sampleBytesWritten, 0, (C4330OooOo) null);
                }
            }
            this.writingSample = false;
        }
    }

    public final void seek() {
        this.writingSample = false;
        this.sampleTimeUs = C.TIME_UNSET;
    }
}
