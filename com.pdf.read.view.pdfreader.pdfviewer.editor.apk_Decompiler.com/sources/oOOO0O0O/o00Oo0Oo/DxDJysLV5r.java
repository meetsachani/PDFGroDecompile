package oOOO0O0O.o00OO0OO;

import androidx.media3.common.Metadata;
import java.util.Arrays;
import oOOO0O0O.o00O00O.C1913OooOOOo;
import oOOO0O0O.o00O0OoO.C2189OooOo0;
import oOOO0O0O.o00O0OoO.C2191OooOo0o;
import oOOO0O0O.o00O0OoO.OooOo;
import oOOO0O0O.oO0oOoO0.C8368OooOo0o;

public final class DxDJysLV5r extends OooO0O0 {
    private static final byte AUDIO_PACKET_TYPE = -1;
    private static final int FRAME_HEADER_SAMPLE_NUMBER_OFFSET = 4;
    private eyd3OXAZgV flacOggSeeker;
    private OooOo streamMetadata;

    public final long BsUTWEAMAI(C1913OooOOOo oooOOOo) {
        if (oooOOOo.DxDJysLV5r()[0] != -1) {
            return -1;
        }
        int i = (oooOOOo.DxDJysLV5r()[2] & 255) >> 4;
        if (i == 6 || i == 7) {
            oooOOOo.OooOooo(4);
            oooOOOo.OooOoO0();
        }
        int OoooOOO = C8368OooOo0o.OoooOOO(i, oooOOOo);
        oooOOOo.OooOooO(0);
        return (long) OoooOOO;
    }

    public final void SJowARcXwM(boolean z) {
        super.SJowARcXwM(z);
        if (z) {
            this.streamMetadata = null;
            this.flacOggSeeker = null;
        }
    }

    public final boolean cWbN6pumKk(C1913OooOOOo oooOOOo, long j, OooO00o oooO00o) {
        byte[] DxDJysLV5r = oooOOOo.DxDJysLV5r();
        OooOo oooOo = this.streamMetadata;
        if (oooOo == null) {
            OooOo oooOo2 = new OooOo(DxDJysLV5r, 17);
            this.streamMetadata = oooOo2;
            oooO00o.HISPj7KHQ7 = oooOo2.DxDJysLV5r(Arrays.copyOfRange(DxDJysLV5r, 9, oooOOOo.R7N8DF4OVS()), (Metadata) null);
            return true;
        }
        byte b2 = DxDJysLV5r[0];
        if ((b2 & Byte.MAX_VALUE) == 3) {
            C2191OooOo0o HISPj7KHQ7 = C2189OooOo0.HISPj7KHQ7(oooOOOo);
            OooOo HISPj7KHQ72 = oooOo.HISPj7KHQ7(HISPj7KHQ7);
            this.streamMetadata = HISPj7KHQ72;
            this.flacOggSeeker = new eyd3OXAZgV(HISPj7KHQ72, HISPj7KHQ7);
            return true;
        } else if (b2 != -1) {
            return true;
        } else {
            eyd3OXAZgV eyd3oxazgv = this.flacOggSeeker;
            if (eyd3oxazgv != null) {
                eyd3oxazgv.HISPj7KHQ7(j);
                oooO00o.Wja3o2vx62 = this.flacOggSeeker;
            }
            oooO00o.HISPj7KHQ7.getClass();
            return false;
        }
    }
}
