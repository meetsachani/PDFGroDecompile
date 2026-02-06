package oOOO0O0O.o00OOO;

import androidx.media3.common.Wja3o2vx62;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import java.util.Collections;
import java.util.List;
import oOOO0O0O.o00O000.OooOO0O;
import oOOO0O0O.o00O00O.C1913OooOOOo;
import oOOO0O0O.o00O0OoO.C2186OooOOo;
import oOOO0O0O.o00O0OoO.C2199Oooo;
import oOOO0O0O.o00O0OoO.C2210OoooO00;
import oOOO0O0O.oO0oOO0O.C8253OooO0Oo;

public final class OooO00o implements OooO0O0 {
    private int bytesToCheck;
    private final C2210OoooO00[] outputs;
    private int sampleBytesWritten;
    private long sampleTimeUs = C.TIME_UNSET;
    private final List<C2317Oooo0O0> subtitleInfos;
    private boolean writingSample;

    public OooO00o(List list) {
        this.subtitleInfos = list;
        this.outputs = new C2210OoooO00[list.size()];
    }

    public final void BsUTWEAMAI(C2186OooOOo oooOOo, C2319Oooo0o oooo0o) {
        for (int i = 0; i < this.outputs.length; i++) {
            C2317Oooo0O0 oooo0O0 = this.subtitleInfos.get(i);
            oooo0o.HISPj7KHQ7();
            C2210OoooO00 track = oooOOo.track(oooo0o.eyd3OXAZgV(), 3);
            OooOO0O oooOO0O = new OooOO0O();
            oooOO0O.OoooO0(oooo0o.Wja3o2vx62());
            oooOO0O.OooooOo(MimeTypes.APPLICATION_DVBSUBS);
            oooOO0O.OoooO0O(Collections.singletonList(oooo0O0.Wja3o2vx62));
            oooOO0O.o000oOoO(oooo0O0.HISPj7KHQ7);
            track.Wja3o2vx62(new Wja3o2vx62(oooOO0O));
            this.outputs[i] = track;
        }
    }

    public final void DxDJysLV5r(boolean z) {
        if (this.writingSample) {
            C8253OooO0Oo.OooOOO0(this.sampleTimeUs != C.TIME_UNSET);
            for (C2210OoooO00 HISPj7KHQ7 : this.outputs) {
                HISPj7KHQ7.HISPj7KHQ7(this.sampleTimeUs, 1, this.sampleBytesWritten, 0, (C2199Oooo) null);
            }
            this.writingSample = false;
        }
    }

    public final void Wja3o2vx62(C1913OooOOOo oooOOOo) {
        boolean z;
        boolean z2;
        if (this.writingSample) {
            if (this.bytesToCheck == 2) {
                if (oooOOOo.HISPj7KHQ7() == 0) {
                    z2 = false;
                } else {
                    if (oooOOOo.OooOOo() != 32) {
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
                if (oooOOOo.HISPj7KHQ7() == 0) {
                    z = false;
                } else {
                    if (oooOOOo.OooOOo() != 0) {
                        this.writingSample = false;
                    }
                    this.bytesToCheck--;
                    z = this.writingSample;
                }
                if (!z) {
                    return;
                }
            }
            int BsUTWEAMAI = oooOOOo.BsUTWEAMAI();
            int HISPj7KHQ7 = oooOOOo.HISPj7KHQ7();
            for (C2210OoooO00 eyd3OXAZgV : this.outputs) {
                oooOOOo.OooOooO(BsUTWEAMAI);
                eyd3OXAZgV.eyd3OXAZgV(oooOOOo, HISPj7KHQ7, 0);
            }
            this.sampleBytesWritten += HISPj7KHQ7;
        }
    }

    public final void eyd3OXAZgV(int i, long j) {
        if ((i & 4) != 0) {
            this.writingSample = true;
            this.sampleTimeUs = j;
            this.sampleBytesWritten = 0;
            this.bytesToCheck = 2;
        }
    }

    public final void seek() {
        this.writingSample = false;
        this.sampleTimeUs = C.TIME_UNSET;
    }
}
