package oOOO0O0O.o0OOoOOO;

import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import oOOO0O0O.o0OOo0O.Oooo000;
import oOOO0O0O.o0Oo0Oo.C4632OooOOOo;
import oOOO0O0O.o0Oo0Oo.C4643OooOoo0;
import oOOO0O0O.o0Oo0Oo.C4650Oooo0o0;

/* renamed from: oOOO0O0O.o0OOoOOO.R7N8DF4OVS  reason: case insensitive filesystem */
public final class C4402R7N8DF4OVS implements C4383BsUTWEAMAI {
    private final C4643OooOoo0 data;
    private final int fixedSampleSize;
    private final int sampleCount;

    public C4402R7N8DF4OVS(C4404Wja3o2vx62 wja3o2vx62, Oooo000 oooo000) {
        C4643OooOoo0 oooOoo0 = wja3o2vx62.eyd3OXAZgV;
        this.data = oooOoo0;
        oooOoo0.OooOoOO(12);
        int OooOo00 = oooOoo0.OooOo00();
        if (MimeTypes.AUDIO_RAW.equals(oooo000.o0000oO0)) {
            int OooOO0 = C4650Oooo0o0.OooOO0(oooo000.o000O0Oo, oooo000.o000O00O);
            if (OooOo00 == 0 || OooOo00 % OooOO0 != 0) {
                C4632OooOOOo.R7N8DF4OVS("AtomParsers", "Audio sample size mismatch. stsd sample size: " + OooOO0 + ", stsz sample size: " + OooOo00);
                OooOo00 = OooOO0;
            }
        }
        this.fixedSampleSize = OooOo00 == 0 ? -1 : OooOo00;
        this.sampleCount = oooOoo0.OooOo00();
    }

    public final int HISPj7KHQ7() {
        return this.fixedSampleSize;
    }

    public final int getSampleCount() {
        return this.sampleCount;
    }

    public final int readNextSampleSize() {
        int i = this.fixedSampleSize;
        return i == -1 ? this.data.OooOo00() : i;
    }
}
