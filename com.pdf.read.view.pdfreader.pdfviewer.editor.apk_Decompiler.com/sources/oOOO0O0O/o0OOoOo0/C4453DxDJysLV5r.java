package oOOO0O0O.o0OOoOo0;

import androidx.annotation.Nullable;
import com.google.android.exoplayer2.metadata.Metadata;
import java.util.Arrays;
import oOOO0O0O.HISPj7KHQ7.Wja3o2vx62;
import oOOO0O0O.o0OOo0oO.C4321OooOO0O;
import oOOO0O0O.o0OOo0oO.C4323OooOOO;
import oOOO0O0O.o0OOo0oO.C4324OooOOO0;
import oOOO0O0O.o0Oo0Oo.C4643OooOoo0;

/* renamed from: oOOO0O0O.o0OOoOo0.DxDJysLV5r  reason: case insensitive filesystem */
public final class C4453DxDJysLV5r extends C4457OooO0OO {
    private static final byte AUDIO_PACKET_TYPE = -1;
    private static final int FRAME_HEADER_SAMPLE_NUMBER_OFFSET = 4;
    @Nullable
    private C4465eyd3OXAZgV flacOggSeeker;
    @Nullable
    private C4323OooOOO streamMetadata;

    public final long BsUTWEAMAI(C4643OooOoo0 oooOoo0) {
        if (oooOoo0.DxDJysLV5r()[0] != -1) {
            return -1;
        }
        int i = (oooOoo0.DxDJysLV5r()[2] & 255) >> 4;
        if (i == 6 || i == 7) {
            oooOoo0.OooOoo0(4);
            oooOoo0.OooOo0o();
        }
        int OoooO0O = Wja3o2vx62.OoooO0O(i, oooOoo0);
        oooOoo0.OooOoOO(0);
        return (long) OoooO0O;
    }

    public final void SJowARcXwM(boolean z) {
        super.SJowARcXwM(z);
        if (z) {
            this.streamMetadata = null;
            this.flacOggSeeker = null;
        }
    }

    public final boolean cWbN6pumKk(C4643OooOoo0 oooOoo0, long j, C4455OooO00o oooO00o) {
        byte[] DxDJysLV5r = oooOoo0.DxDJysLV5r();
        C4323OooOOO oooOOO = this.streamMetadata;
        if (oooOOO == null) {
            C4323OooOOO oooOOO2 = new C4323OooOOO(DxDJysLV5r, 17);
            this.streamMetadata = oooOOO2;
            oooO00o.HISPj7KHQ7 = oooOOO2.DxDJysLV5r(Arrays.copyOfRange(DxDJysLV5r, 9, oooOoo0.R7N8DF4OVS()), (Metadata) null);
            return true;
        }
        byte b2 = DxDJysLV5r[0];
        if ((b2 & Byte.MAX_VALUE) == 3) {
            C4324OooOOO0 HISPj7KHQ7 = C4321OooOO0O.HISPj7KHQ7(oooOoo0);
            C4323OooOOO HISPj7KHQ72 = oooOOO.HISPj7KHQ7(HISPj7KHQ7);
            this.streamMetadata = HISPj7KHQ72;
            this.flacOggSeeker = new C4465eyd3OXAZgV(HISPj7KHQ72, HISPj7KHQ7);
            return true;
        } else if (b2 != -1) {
            return true;
        } else {
            C4465eyd3OXAZgV eyd3oxazgv = this.flacOggSeeker;
            if (eyd3oxazgv != null) {
                eyd3oxazgv.HISPj7KHQ7(j);
                oooO00o.Wja3o2vx62 = this.flacOggSeeker;
            }
            oooO00o.HISPj7KHQ7.getClass();
            return false;
        }
    }
}
