package oOOO0O0O.o00OOO;

import androidx.media3.common.Wja3o2vx62;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import oOOO0O0O.o00O000.OooOO0O;
import oOOO0O0O.o00O00O.C1913OooOOOo;
import oOOO0O0O.o00O00O.OooO;
import oOOO0O0O.o00O0OoO.C2186OooOOo;
import oOOO0O0O.o00O0OoO.C2199Oooo;
import oOOO0O0O.o00O0OoO.C2210OoooO00;
import oOOO0O0O.oO0oOO0O.C8253OooO0Oo;

public final class OooOOO0 implements OooO0O0 {
    private static final String TAG = "Id3Reader";
    private final C1913OooOOOo id3Header = new C1913OooOOOo(10);
    private C2210OoooO00 output;
    private int sampleBytesRead;
    private int sampleSize;
    private long sampleTimeUs = C.TIME_UNSET;
    private boolean writingSample;

    public final void BsUTWEAMAI(C2186OooOOo oooOOo, C2319Oooo0o oooo0o) {
        oooo0o.HISPj7KHQ7();
        C2210OoooO00 track = oooOOo.track(oooo0o.eyd3OXAZgV(), 5);
        this.output = track;
        OooOO0O oooOO0O = new OooOO0O();
        oooOO0O.OoooO0(oooo0o.Wja3o2vx62());
        oooOO0O.OooooOo(MimeTypes.APPLICATION_ID3);
        track.Wja3o2vx62(new Wja3o2vx62(oooOO0O));
    }

    public final void DxDJysLV5r(boolean z) {
        int i;
        C8253OooO0Oo.OooOOOO(this.output);
        if (this.writingSample && (i = this.sampleSize) != 0 && this.sampleBytesRead == i) {
            C8253OooO0Oo.OooOOO0(this.sampleTimeUs != C.TIME_UNSET);
            this.output.HISPj7KHQ7(this.sampleTimeUs, 1, this.sampleSize, 0, (C2199Oooo) null);
            this.writingSample = false;
        }
    }

    public final void Wja3o2vx62(C1913OooOOOo oooOOOo) {
        C8253OooO0Oo.OooOOOO(this.output);
        if (this.writingSample) {
            int HISPj7KHQ7 = oooOOOo.HISPj7KHQ7();
            int i = this.sampleBytesRead;
            if (i < 10) {
                int min = Math.min(HISPj7KHQ7, 10 - i);
                System.arraycopy(oooOOOo.DxDJysLV5r(), oooOOOo.BsUTWEAMAI(), this.id3Header.DxDJysLV5r(), this.sampleBytesRead, min);
                if (this.sampleBytesRead + min == 10) {
                    this.id3Header.OooOooO(0);
                    if (73 == this.id3Header.OooOOo() && 68 == this.id3Header.OooOOo() && 51 == this.id3Header.OooOOo()) {
                        this.id3Header.OooOooo(3);
                        this.sampleSize = this.id3Header.OooOOo0() + 10;
                    } else {
                        OooO.R7N8DF4OVS(TAG, "Discarding invalid ID3 tag");
                        this.writingSample = false;
                        return;
                    }
                }
            }
            int min2 = Math.min(HISPj7KHQ7, this.sampleSize - this.sampleBytesRead);
            this.output.eyd3OXAZgV(oooOOOo, min2, 0);
            this.sampleBytesRead += min2;
        }
    }

    public final void eyd3OXAZgV(int i, long j) {
        if ((i & 4) != 0) {
            this.writingSample = true;
            this.sampleTimeUs = j;
            this.sampleSize = 0;
            this.sampleBytesRead = 0;
        }
    }

    public final void seek() {
        this.writingSample = false;
        this.sampleTimeUs = C.TIME_UNSET;
    }
}
