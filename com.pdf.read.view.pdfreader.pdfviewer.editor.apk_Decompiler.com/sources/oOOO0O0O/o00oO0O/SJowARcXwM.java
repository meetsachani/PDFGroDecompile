package oOOO0O0O.o00OO0O;

import androidx.media3.common.Wja3o2vx62;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import oOOO0O0O.o00O00O.C1913OooOOOo;
import oOOO0O0O.o00O00O.C1919OooOo0o;
import oOOO0O0O.o00O00O.OooO;

public final class SJowARcXwM implements R7N8DF4OVS {
    private final C1913OooOOOo data;
    private final int fixedSampleSize;
    private final int sampleCount;

    public SJowARcXwM(Wja3o2vx62 wja3o2vx62, Wja3o2vx62 wja3o2vx622) {
        C1913OooOOOo oooOOOo = wja3o2vx62.eyd3OXAZgV;
        this.data = oooOOOo;
        oooOOOo.OooOooO(12);
        int OooOo0O = oooOOOo.OooOo0O();
        if (MimeTypes.AUDIO_RAW.equals(wja3o2vx622.OooO0o0)) {
            int OooOOO0 = C1919OooOo0o.OooOOO0(wja3o2vx622.OooOo0, wja3o2vx622.OooOOoo);
            if (OooOo0O == 0 || OooOo0O % OooOOO0 != 0) {
                OooO.R7N8DF4OVS("AtomParsers", "Audio sample size mismatch. stsd sample size: " + OooOOO0 + ", stsz sample size: " + OooOo0O);
                OooOo0O = OooOOO0;
            }
        }
        this.fixedSampleSize = OooOo0O == 0 ? -1 : OooOo0O;
        this.sampleCount = oooOOOo.OooOo0O();
    }

    public final int HISPj7KHQ7() {
        return this.fixedSampleSize;
    }

    public final int getSampleCount() {
        return this.sampleCount;
    }

    public final int readNextSampleSize() {
        int i = this.fixedSampleSize;
        return i == -1 ? this.data.OooOo0O() : i;
    }
}
