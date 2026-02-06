package oOOO0O0O.o0OOoOo;

import com.mbridge.msdk.playercommon.exoplayer2.C;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import oOOO0O0O.o0O000oo.C3607eyd3OXAZgV;
import oOOO0O0O.o0OOo0O.C4166OooOooo;
import oOOO0O0O.o0OOo0O.Oooo000;
import oOOO0O0O.o0OOo0oO.C4319OooO0oo;
import oOOO0O0O.o0OOo0oO.C4330OooOo;
import oOOO0O0O.o0OOo0oO.C4336OooOoO0;
import oOOO0O0O.o0Oo0Oo.C4632OooOOOo;
import oOOO0O0O.o0Oo0Oo.C4643OooOoo0;

/* renamed from: oOOO0O0O.o0OOoOo.OooOO0o  reason: case insensitive filesystem */
public final class C4421OooOO0o implements C4411OooO00o {
    private static final String TAG = "Id3Reader";
    private final C4643OooOoo0 id3Header = new C4643OooOoo0(10);
    private C4336OooOoO0 output;
    private int sampleBytesRead;
    private int sampleSize;
    private long sampleTimeUs = C.TIME_UNSET;
    private boolean writingSample;

    public final void HISPj7KHQ7(C4643OooOoo0 oooOoo0) {
        C3607eyd3OXAZgV.OooO0o0(this.output);
        if (this.writingSample) {
            int HISPj7KHQ7 = oooOoo0.HISPj7KHQ7();
            int i = this.sampleBytesRead;
            if (i < 10) {
                int min = Math.min(HISPj7KHQ7, 10 - i);
                System.arraycopy(oooOoo0.DxDJysLV5r(), oooOoo0.BsUTWEAMAI(), this.id3Header.DxDJysLV5r(), this.sampleBytesRead, min);
                if (this.sampleBytesRead + min == 10) {
                    this.id3Header.OooOoOO(0);
                    if (73 == this.id3Header.OooOOOo() && 68 == this.id3Header.OooOOOo() && 51 == this.id3Header.OooOOOo()) {
                        this.id3Header.OooOoo0(3);
                        this.sampleSize = this.id3Header.OooOOOO() + 10;
                    } else {
                        C4632OooOOOo.R7N8DF4OVS(TAG, "Discarding invalid ID3 tag");
                        this.writingSample = false;
                        return;
                    }
                }
            }
            int min2 = Math.min(HISPj7KHQ7, this.sampleSize - this.sampleBytesRead);
            this.output.DxDJysLV5r(min2, oooOoo0);
            this.sampleBytesRead += min2;
        }
    }

    public final void Wja3o2vx62(C4319OooO0oo oooO0oo, Oooo0 oooo0) {
        oooo0.HISPj7KHQ7();
        C4336OooOoO0 track = oooO0oo.track(oooo0.eyd3OXAZgV(), 5);
        this.output = track;
        C4166OooOooo oooOooo = new C4166OooOooo();
        oooOooo.Oooo0(oooo0.Wja3o2vx62());
        oooOooo.OoooOO0(MimeTypes.APPLICATION_ID3);
        track.Wja3o2vx62(new Oooo000(oooOooo));
    }

    public final void eyd3OXAZgV(int i, long j) {
        if ((i & 4) != 0) {
            this.writingSample = true;
            if (j != C.TIME_UNSET) {
                this.sampleTimeUs = j;
            }
            this.sampleSize = 0;
            this.sampleBytesRead = 0;
        }
    }

    public final void packetFinished() {
        int i;
        C3607eyd3OXAZgV.OooO0o0(this.output);
        if (this.writingSample && (i = this.sampleSize) != 0 && this.sampleBytesRead == i) {
            long j = this.sampleTimeUs;
            if (j != C.TIME_UNSET) {
                this.output.HISPj7KHQ7(j, 1, i, 0, (C4330OooOo) null);
            }
            this.writingSample = false;
        }
    }

    public final void seek() {
        this.writingSample = false;
        this.sampleTimeUs = C.TIME_UNSET;
    }
}
