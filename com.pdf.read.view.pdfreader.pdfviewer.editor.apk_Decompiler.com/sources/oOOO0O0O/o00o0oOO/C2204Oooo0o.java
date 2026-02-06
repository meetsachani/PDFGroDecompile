package oOOO0O0O.o00O0OoO;

import androidx.media3.common.Wja3o2vx62;
import oOOO0O0O.o00O000.OooOO0O;
import oOOO0O0O.o00O00O.C1913OooOOOo;
import oOOO0O0O.oO0oOO0O.C8253OooO0Oo;

/* renamed from: oOOO0O0O.o00O0OoO.Oooo0o  reason: case insensitive filesystem */
public final class C2204Oooo0o implements C2185OooOOOo {
    private static final int FIXED_READ_LENGTH = 1024;
    private static final int STATE_ENDED = 2;
    private static final int STATE_READING = 1;
    private C2186OooOOo extractorOutput;
    private final int fileSignature;
    private final int fileSignatureLength;
    private final String sampleMimeType;
    private int size;
    private int state;
    private C2210OoooO00 trackOutput;

    public C2204Oooo0o(int i, int i2, String str) {
        this.fileSignature = i;
        this.fileSignatureLength = i2;
        this.sampleMimeType = str;
    }

    public final boolean R7N8DF4OVS(C2187OooOOo0 oooOOo0) {
        C8253OooO0Oo.OooOOO0((this.fileSignature == -1 || this.fileSignatureLength == -1) ? false : true);
        C1913OooOOOo oooOOOo = new C1913OooOOOo(this.fileSignatureLength);
        ((C2178OooO0oo) oooOOo0).peekFully(oooOOOo.DxDJysLV5r(), 0, this.fileSignatureLength, false);
        return oooOOOo.OooOo() == this.fileSignature;
    }

    public final int Wja3o2vx62(C2187OooOOo0 oooOOo0, C2201Oooo00o oooo00o) {
        int i = this.state;
        if (i == 1) {
            C2210OoooO00 ooooO00 = this.trackOutput;
            ooooO00.getClass();
            int DxDJysLV5r = ooooO00.DxDJysLV5r(oooOOo0, 1024, true);
            if (DxDJysLV5r == -1) {
                this.state = 2;
                this.trackOutput.HISPj7KHQ7(0, 1, this.size, 0, (C2199Oooo) null);
                this.size = 0;
            } else {
                this.size += DxDJysLV5r;
            }
            return 0;
        } else if (i == 2) {
            return -1;
        } else {
            throw new IllegalStateException();
        }
    }

    public final void eyd3OXAZgV(C2186OooOOo oooOOo) {
        this.extractorOutput = oooOOo;
        String str = this.sampleMimeType;
        C2210OoooO00 track = oooOOo.track(1024, 4);
        this.trackOutput = track;
        OooOO0O oooOO0O = new OooOO0O();
        oooOO0O.OooooOo(str);
        track.Wja3o2vx62(new Wja3o2vx62(oooOO0O));
        this.extractorOutput.endTracks();
        this.extractorOutput.SJowARcXwM(new C2206Oooo0oO());
        this.state = 1;
    }

    public final void release() {
    }

    public final void seek(long j, long j2) {
        if (j == 0 || this.state == 1) {
            this.state = 1;
            this.size = 0;
        }
    }
}
